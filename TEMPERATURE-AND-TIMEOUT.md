# Battery temperature, warm advisory, and pending-request timeout

This source contribution follows the exact EV6 US 260507 profile in
[upstream PR #2](https://github.com/paytondevs/ioniq5-preconditioning/pull/2).
It has no new signed release or public version bump. The
[EV6 quick-start guide](EV6-QUICK-START.md) describes the user-facing behavior.

## Scope

| Behavior | EV6 exact profile | EV6 251120 exact profile | EV6 241120 exact profile | Ioniq 5 NEEV US exact profile | Ioniq 5 NEEV US 240822 exact profile | Ioniq 5 NEEV US 260903 exact profile | Ioniq 5 NEEV23 US profile | Ioniq 5 NEEV23 US 260206 exact profile | Ioniq 5 NEEV23 US 260903 exact profile | Ioniq 6 CEEV US exact profile | Ioniq 5 NEEV KR exact profile | EV6 KR exact profile |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Native minimum-temperature read/display | Enabled after firmware validation | Enabled after firmware validation; same contract per the porting kit report | Enabled after firmware validation; same contract per the porting kit report | Enabled after firmware validation | Enabled after firmware validation; same contract per both porting kit reports | Enabled after firmware validation; same contract per the porting kit report; a live reading was shown in the car | Enabled after firmware validation; same contract, confirmed from the hashed framework (not yet field-tested) | Enabled after firmware validation; same contract per the porting kit report | Enabled after firmware validation; same contract per both porting kit reports | Enabled after firmware validation; same contract per the porting kit report | Enabled after firmware validation; same contract per the porting kit report | Enabled after firmware validation; same contract per the porting kit report |
| Warm advisory and ten-second reset | At 20°C / 68°F | At 20°C / 68°F | At 20°C / 68°F | At 21°C / 70°F | At 21°C / 70°F | At 21°C / 70°F | At 21°C / 70°F | At 21°C / 70°F | At 21°C / 70°F | At 20°C / 68°F | At 21°C / 70°F | At 21°C / 70°F |
| Cancellation of an unconfirmed request | After five minutes | After five minutes (shared EV6 deadline) | After five minutes (shared EV6 deadline) | After two minutes (shared Ioniq 5 deadline; not yet exercised on this car) | After two minutes (shared Ioniq 5 deadline) | After two minutes (shared Ioniq 5 deadline) | After two minutes (activation normally follows in about 60–70 seconds) | After two minutes (shared Ioniq 5 deadline) | After two minutes (shared Ioniq 5 deadline) | After two minutes (shared Ioniq 5 deadline) | After two minutes (shared Ioniq 5 deadline) | After two minutes (shared Ioniq 5 deadline) |
| Existing Start/maintain/Stop command arguments and TUNE mapping | Preserved | Preserved | Preserved | Preserved | Command arguments preserved; no TUNE mapping (neither porting kit report confirmed a TUNE hold); Start stays unavailable on the port request #44 car, which reads conditioning Off in EV settings (raw 0) | Preserved (key 17 on `daudio_wp_daudioplus_neev_us`); Start stays unavailable on the reporting car, which reports conditioning not enabled (raw 0) | Preserved | Preserved | Preserved | Preserved | Command arguments preserved; no TUNE mapping (the porting kit report recorded no TUNE press) | Preserved |

The normal Start path requires READY, enabled conditioning, and an Off indicator (holding a disabled Start button for 3 seconds overrides these checks for a manual request). Unverified vehicles/firmware may also use preconditioning and native cluster battery temperature reads after the user holds through the first-startup warning (defaulting to the 21°C / 70°F warm advisory and two-minute pending timeout). The BMS remains responsible for actual activation. No OBD adapter, phone bridge, raw CAN write, heater override, or navigation route is added.

## Native read contract and bounds

Verified profiles reach `ClusterBatteryTemperatureReader` immediately; unverified vehicles reach it after accepting the first-startup warning for their current firmware.
The reader returns no reading unless the service's descriptor matches. Its
contract is service `com.hkmc.micom.cluster`, descriptor
`com.hkmc.cluster.IClusterService`, registration 37, request 109 without
arguments, and removal 38. The listener descriptor is
`com.hkmc.cluster.INavigationClusterListener`; callback 16 carries an
eight-integer array. Index 1 is interpreted as minimum temperature in whole
degrees Celsius. Other array fields are not exposed as calibrated readings.

The Ioniq 5 NEEV23 US 260507 framework (`automotive.odex` / `automotive-service.odex`
matching the profile hashes, collected read-only from a vehicle over USB) names
these codes `addNavigationClusterListener`, `requestBatteryInfoReq()`,
`removeNavigationClusterListener` and `onHandleBatteryInfoResp(int[])`. Its
`Navigation.BATTERY_INFO_RX` constants index the array as 0 `XEV_SOCDIS`,
1 `XEV_MIN_BATT_TEMP`, 2 `EV_AVLBL_ENRG`, 3 `VCRM_SW_VER`, 4 `DATC_OUT_TEMP_SNSR`,
5 `VCU_BATT_COND_IND_STA`, 6 `VCU_DTE_BASE`, 7 `VCU_DTE_ADD`, and the service
logs index 1 as the minimum battery temperature. No maximum pack temperature is
exposed by either framework. The EV6 contract and decoder are unchanged.

The decoder rejects the wrong length, implausible temperature (-40 to 60°C is
the accepted envelope), or a first field outside 0 to 200. These are plausibility
checks, not a calibration proof. Reply payloads must match the expected shape;
callbacks before the explicit request is armed do not supply a reading.

Reads use one helper at a time, including across service recreation. Overlapping
display and Start callers may share an in-flight request with its original
1.8-second deadline. They never extend the deadline or reuse a completed late
result. Registration cleanup is attempted in `finally`; a permanently hung
Binder call cannot be forcibly cleaned up, but does not create additional
helpers. A missing or failed read returns unknown rather than zero or warm.

## Display behavior

While Launchpad is bound/visible, a separate worker polls about ten seconds
after each response. The temperature worker is separate from the serialized
control worker. Unbinding removes future polls unless a schedule is armed (see
below); a generation check discards completions from an earlier binding. Closing
the app does not stop a requested conditioning session.

Home shows `Battery temp: 61°F`. Advanced shows
`Lowest Battery Pack Temperature: 61°F (16°C)` and response age. Equal values
still refresh the receipt time. A failed refresh marks the old reading stale
immediately, and 30 seconds without a successful response also marks it stale.
Home hides the old number while stale; Advanced retains the number and age.
No sample shows checking/unavailable instead of an invented zero.

Receipt age is the app's response time, not a verified vehicle sensor timestamp.
Whole-degree Celsius readings yield stepped Fahrenheit values (16°C -> 61°F,
17°C -> 63°F). Constant readings do not by themselves establish a polling fault.

## Warm advisory

A normal Start requests temperature and then rechecks READY/Off before sending
control commands. A plausible value at or above the profile's threshold
(`PreconditioningProfile.warmThresholdC`: 20°C on the US EV6, 21°C on the Ioniq 5
profiles and the KR EV6) shows a ten-second notice
without journaling ownership or sending Start, maintain, or cancel. Start returns
when the notice expires if vehicle conditions still permit it. A duplicate normal
Start cannot accept the warning; the user must choose the separate Start anyway
action while it is offered. An expired override or lost eligibility cannot send.
Unknown/late temperature follows the normal manual-request path.

The 20°C / 68°F working threshold is an advisory assumption informed by
[Kia US bulletin ELE291 Rev 1, page 1](https://static.nhtsa.gov/odi/tsbs/2023/MC-10238481-0001.pdf),
which describes heating below 68°F for its specified 2022-model-year retrofit
scope. It does not establish this 2023 vehicle's exact BMS calibration or which
temperature aggregation the BMS uses. The app does not claim that the BMS
explicitly refused heating because of temperature, that the pack has reached a
charging target, or that a certain charging speed is guaranteed. Start anyway
preserves a manual request path; vehicle constraints still apply.

On the Ioniq 5 NEEV23 US and NEEV US profiles the owner reports that the car
stops heating at 70°F. Readings are whole degrees Celsius, so the threshold is
21°C (69.8°F, shown as 70°F). The EV6 keeps 20°C / 68°F until its cutoff is
confirmed. The EV6 251120 and 241120 profiles run on the same EV6 head unit and use its
20°C / 68°F. The Ioniq 6 uses the same 20°C / 68°F. The NEEV23 US 260206 and 260903 profiles run
on the same NEEV23 US head unit and use its 21°C / 70°F.
The NEEV US 240822 and 260903 profiles run on the same NEEV US head unit and use its 21°C / 70°F.
The NEEV KR 260902 profile is an Ioniq 5 head unit too and uses the same 21°C / 70°F.
The EV6 KR 260902 profile runs on its own EV6 head unit (`wp_daudioplus_cvev_kr`), not the
US EV6 one, so it uses the 21°C / 70°F every device outside the EV6 US and Ioniq 6 gets.

## Pending-request timeout

At the first status refresh at or after the profile deadline (five minutes on the
EV6, including the EV6 251120 and 241120 profiles on the same head unit, two on the Ioniq 5,
including the NEEV US 240822 profile, and Ioniq 6 and EV6 KR), a request with no observed
Active indication sends the existing cancel sequence. A fresh Active indication
at the deadline wins. Sessions that have already been observed Active have no
pending cutoff. Unknown/missing feedback cannot indefinitely extend a pending
request. No repeated Start pulses or automatic retry loop are introduced.

Cancellation is not completion: ownership stays recorded until cancellation has
succeeded and a fresh Off indication is received. A failed cancellation retains
Stop for a user retry. An uncertain Off leaves the request unresolved. Only
confirmed completion restores Start and displays No activation. Recovery still
cancels uncertain ownership and never automatically restarts conditioning.

## Scheduled preconditioning

The user can arm one schedule from the clock button on the Preconditioning tab.
It is the only automatic Start, and it goes through the same path as the Start
button: the READY/enabled/Off checks, the minimum-temperature precheck, the
ownership journal, the pending-request timeout and Stop all apply unchanged.

- **Start by** sends Start 70 seconds before the chosen time (activation
  normally follows in about 60–70 seconds).
- **Arrive by** plans backwards from the arrival time using `BatteryHeatingModel`,
  a two-stage lumped thermal RC model with no 30-minute cap (plus the 70-second
  lead):
  1. **Coolant loop thermal dead-time:** `clamp(4.0 - 0.08 * T0, 3.0, 5.6)` min
     from a cold loop (scaled down when the loop is already warm or an optional
     heater temperature is supplied).
  2. **Exponential ambient-loss curve:** `dT/dt = r0 - k * (T - T_out)` with
     default `r0 = 0.72 °C/min` and `k = 0.009 /min`, giving exact time
     `lag + (1 / k) * ln((T_inf - T0) / (T_inf - T_target))` where
     `T_inf = T_out + r0 / k`.
  It is re-planned from every temperature reading using half-degree outside air
  (`DATC_OUT_TEMP_SNSR`, `raw / 2 - 40 °C`) and a per-vehicle learned `r0`
  (EMA-updated after completed heating sessions climbing ≥ 3 °C past the initial
  lag). Within 5 minutes of the send time the plan may only move earlier. An
  unknown pack temperature plans a 30-minute fallback until the first sample.

While conditioning is active, the Battery screen and `TemperatureChart` display a
live ETA (blending the model with observed post-lag slope) and a dashed warm-up
projection curve to the warm threshold.

With **Background temperature log** enabled (default on), `PreconditioningService`
remains running passively in the background even when unbound and no schedule is
armed, polling `BATTERY_INFO_RX` every 15 seconds (10 seconds while bound,
scheduled, or heating) and persisting a 30-minute `TemperatureHistory` snapshot.

At the send time:

- The car not READY, not enabled, or with an unknown indicator defers the send;
  it is retried every second until 5 minutes after the chosen time, then logged
  as missed. A schedule is never sent later than that.
- A pack at or above the warm threshold is skipped and nothing is sent, the same
  advisory as a manual Start but with no Start anyway.
- The car already reporting Active is skipped.
- The stored schedule is removed before Start is transmitted, like the ownership
  journal, so a restart can never send it twice.

While a schedule is armed the service stays in the foreground, refreshes vehicle
status every second and polls temperature every ten seconds even with Launchpad
closed. An `AlarmManager.setExact` alarm at the send time restarts the service if
its process was killed, and `BootReceiver` restores a stored schedule after a
head-unit restart; it does nothing when none is stored. Pressing Start or Start
anyway cancels an armed schedule first. Every decision is kept in a 24-entry log
that survives process death (not shown on the card); outcomes are also posted
as notifications, which may not be visible on the head unit.

Not yet verified in a car: the outside-temperature scale, the heating rates,
whether the head unit stays awake for an alarm while the car is off, and
notification visibility.

## Evidence and release checks

Field observations are from a US 2023 EV6 Wind RWD on the exact 260507 profile,
using the local development build:

- App Start/Active/Stop/Off and Ready after restart following Stop were confirmed
  previously. TUNE opened Launchpad after reboot.
- The native minimum response matched an owner-supplied OBD minimum-temperature
  reading at one comparison point. OBD is not used by the app.
- On October 25, 2026, the owner confirmed the new labels, successful responses
  about every ten seconds in Advanced, and a temperature increase after a little
  over five minutes of conditioning. Exact before/after numbers were not supplied.
- The owner also confirmed that temperature display refresh resumes after
  leaving and reopening Launchpad. This verifies the observed reopen behavior,
  not independently that native polling ceased while the app was hidden.
- In a later October 25 test, the owner reported a displayed 68°F, tapped Start,
  saw Battery warm, chose Start anyway, and observed conditioning begin. It
  appeared to stop when the displayed temperature reached 70°F, suggesting a
  possible temperature-based stop. This verifies
  the observed notice and explicit manual-request path. No logs or exact Off
  transition were supplied for the apparent stop. It does not establish 70°F
  as a fixed BMS cutoff; it also shows that the 68°F advisory is not a hard
  activation boundary on this vehicle. In follow-up, the owner also confirmed
  that the warm notice reset.
- During that session the owner left Launchpad and returned before conditioning
  stopped. The temperature reading was then stale for about 350 seconds and
  recovered after closing and reopening Launchpad. This is a known display
  refresh issue; its cause is described below. Reopening Launchpad is the
  observed workaround.
  The owner considers this a low-priority issue for the intended pre-charger
  use. A stale reading is not evidence of the battery's current temperature or
  whether conditioning is still active.
- On 2026-10-28, on a US 2022 Ioniq 5 SE AWD (NEEV US profile) using a local
  build, battery conditioning ran for about 15 minutes while driving, then ended
  on its own, and Launchpad detected the end of the session. The temperature
  display went stale during the session and refreshed correctly after reopening
  Launchpad. This records conditioning running while driving on that car; it
  does not establish when the car ends conditioning or verify Start while
  driving.
- Cause of the stale display: `MainActivity.onStop` unbinds, and `onUnbind`
  stops the poll. It returned false, so when Launchpad returned to a service kept
  alive by an active session, Android reused the cached binder without calling
  `onBind` or `onRebind`, and nothing restarted polling until the session ended
  and a later reopen created a new service. The service now returns true from
  `onUnbind` and restarts polling from both `onBind` and `onRebind`.
  `tools/test_service_rebind.py` covers unbind and return during a session with
  host fixtures. On 2026-10-28 the owner confirmed the fix in the Ioniq 5 using
  a local 1.3.1 build: after starting conditioning, leaving Launchpad for more
  than 30 seconds and returning, the reading resumed updating without reopening
  the app. The fix is in shared service code but has not been rechecked on the
  EV6.
- Also on 2026-10-28, on the Ioniq 5 with the battery already warm, tapping Start
  showed the Battery warm notice. Start anyway and the notice reset were not
  separately reported on that car.

Host tests cover the warm notice, override, unknown-temperature fallback,
eligibility loss, timeout boundaries, cancellation failure, retained ownership,
stale/equal-value display samples, and native registration/request/removal. Host
Binder fixtures also cover a hung call and overlapping readers, and the outside
temperature riding the same round trip. `tools/test_service_rebind.py` runs the
real service through arming, sending at the planned time with Launchpad closed,
cancel, restore after a simulated kill, a missed window, a car that is not READY
yet, a warm pack, a manual Start while armed, and an arrive-by re-plan. They do
not execute the Android service/activity lifecycle on a vehicle.

The five-minute pending timeout has host-test coverage but has not been verified
in the car. The owner clarified that the observed stop followed Active, so it
does not test this timeout. Release preparation is proceeding with this limit
disclosed; no artificial vehicle failure is required to test it. Failed-read
recovery also remains unverified. The display-resume issue above is fixed and
confirmed on the Ioniq 5; reopening Launchpad remains a harmless workaround on
older builds.

Before publishing binaries, verify the public install/update USB bundle,
including an update over a build signed with a different key, and removal from
NEMESIS Manager. Active-session process/power-loss
behavior, native-navigation coexistence, and driving activation remain unverified.
These limits do not negate the owner's successful manual conditioning/display
tests; they keep separate behaviors from being marked tested by inference.

On the Ioniq 5 NEEV US 260507 profile, `automotive.odex` (hash `dd72e04b…3661338`)
declares the same transaction numbers and signatures: `addNavigationClusterListener`
37, `requestBatteryInfoReq()` 109, `removeNavigationClusterListener` 38, and
listener `onHandleBatteryInfoResp(int[])` 16, with the same service and listener
descriptors. The array layout is not part of that interface, so it was checked
in the car: on 2026-10-28, on a US 2022 Ioniq 5 SE AWD using a local build, the
owner confirmed the reading appeared on Launchpad and agreed with an OBD reader's
temperature. Exact values were not recorded, and the comparison was not repeated
across a wide temperature range. During a longer conditioning session the
displayed value no longer matched the OBD reading; after relaunching Launchpad
it updated and agreed again once the pack had cooled. Whether the display showed
the stale label was not recorded; it was consistent with the refresh issue above,
which is now fixed. The Battery warm notice was later shown on that car (see the
evidence list); the pending timeout has not been exercised there.

Native reads remain unverified on other firmware, trims, model years or markets.
The deadline is per profile (`PreconditioningProfile.activationTimeoutMs`): five minutes on the
EV6 and two minutes on the Ioniq 5 profiles and the Ioniq 6, where the NEEV23 US owner reports activation in
about 60–70 seconds.
No proprietary firmware/disassembly, raw vehicle logs, APKs, private updater,
signing key, or password is included in this contribution.

EV6 development, documentation, and vehicle testing: **Abro86**. Development,
documentation, and host-test assistance: **OpenAI Codex**. Original application:
**paytondevs** and contributors.
