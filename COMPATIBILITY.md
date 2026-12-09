# compatibility

## compatibility chart

The cars and head-unit software versions below are **verified ports**: Launchpad recognizes them automatically, opens with no startup warning, and applies any vehicle-specific settings (TUNE shortcut, warm advisory threshold, and pending timeout). Your head unit's **software version** is what identifies a port, not the model year.

**Other Gen5W vehicles and software versions can still try Launchpad.** On an unverified vehicle or firmware, Launchpad sends nothing to the car until you accept a first-startup warning (by holding the proceed button for 3 seconds) explaining that it may not work and, in extreme cases, may damage your vehicle. Once accepted, it won't prompt again unless the head unit's firmware changes. Every feature — preconditioning, live battery temperature, and scheduling — is available on unverified vehicles using the common Gen5W command and cluster interface (with the default 21°C / 70°F warm advisory and 2-minute pending timeout).

**Finding your software version:** the car's settings show the full version, for example `NEEV23.USA.S5W_M.V015.011.260206`. The software version is the **last six digits** (`260206` here). Find the table for that number, then your car in it.

### 260907

| vehicle | model years | market | head unit | preconditioning | battery temperature | status |
| --- | --- | --- | --- | --- | --- | --- |
| Hyundai IONIQ 5 | — | ID | NEEV ID (`wp_daudioplus_neev_id`) | ✅ | ✅ | ✅ supported |

### older software versions

<details>
<summary><b>260903</b></summary>

| vehicle | model years | market | head unit | preconditioning | battery temperature | status |
| --- | --- | --- | --- | --- | --- | --- |
| Hyundai IONIQ 5 | 2023–2024 | US | NEEV23 (`wp_daudioplus_neev23_us`) | ✅ | ✅ | ✅ supported |
| Hyundai IONIQ 5 | 2022 | US | NEEV (`wp_daudioplus_neev_us`) | ⚠️ see below | ✅ | ✅ supported |
| Hyundai IONIQ 5 | 2022, 2024 | CA | NEEV CA (`wp_daudioplus_neev_ca`) | ✅ | ✅ | ✅ supported |
| Hyundai IONIQ 6 | 2024–2025 | US | CEEV (`wp_daudioplus_ceev_us`) | ✅ | ✅ | ✅ supported |
| Kia EV6 | 2022 | CA | CVEV CA (`wp_daudioplus_cvev_ca`) | ✅ | ✅ | ✅ supported |

</details>

<details>
<summary><b>260902</b></summary>

| vehicle | model years | market | head unit | preconditioning | battery temperature | status |
| --- | --- | --- | --- | --- | --- | --- |
| Hyundai IONIQ 5 | 2022 | KR | NEEV KR (`wp_daudioplus_neev_kr`) | ✅ | ✅ | ✅ supported |
| Kia EV6 | 2022 | KR | CVEV KR (`wp_daudioplus_cvev_kr`) | ✅ | ✅ | ✅ supported |

</details>

<details>
<summary><b>260507</b></summary>

| vehicle | model years | market | head unit | preconditioning | battery temperature | status |
| --- | --- | --- | --- | --- | --- | --- |
| Hyundai IONIQ 5 | 2022–2024 | US | NEEV (`wp_daudioplus_neev_us`) or NEEV23 (`wp_daudioplus_neev23_us`) | ✅ | ✅ | ✅ supported |
| Kia EV6 | 2022–2023 | US | CVEV (`wp_daudioplus_cvev_us`) | ✅ | ✅ | ✅ supported |
| Kia EV6 | 2022 | CA | CVEV CA (`wp_daudioplus_cvev_ca`) | ✅ | ✅ | ✅ supported |
| Hyundai IONIQ 6 | 2023 | US | CEEV (`wp_daudioplus_ceev_us`) | ✅ | ✅ | ✅ supported |

</details>

<details>
<summary><b>260206</b></summary>

| vehicle | model years | market | head unit | preconditioning | battery temperature | status |
| --- | --- | --- | --- | --- | --- | --- |
| Hyundai IONIQ 5 | 2023–2024 | US | NEEV23 (`wp_daudioplus_neev23_us`) | ✅ | ✅ | ✅ supported |
| Hyundai IONIQ 5 | 2023 | CA | NEEV CA (`wp_daudioplus_neev_ca`) | ✅ | ✅ | ✅ supported |
| Hyundai IONIQ 6 | 2023 | US | CEEV (`wp_daudioplus_ceev_us`) | ✅ | ✅ | ✅ supported |
| Kia EV6 | 2023–2024 | CA | CVEV CA (`wp_daudioplus_cvev_ca`) | ✅ | ✅ | ✅ supported |

</details>

<details>
<summary><b>251120</b></summary>

| vehicle | model years | market | head unit | preconditioning | battery temperature | status |
| --- | --- | --- | --- | --- | --- | --- |
| Kia EV6 | 2022–2023 | US | CVEV (`wp_daudioplus_cvev_us`) | ✅ | ✅ | ✅ supported |
| Hyundai IONIQ 5 | 2022, 2024 | US | NEEV (`wp_daudioplus_neev_us`) or NEEV23 (`wp_daudioplus_neev23_us`) | ✅ | ✅ | ✅ supported |

</details>

<details>
<summary><b>241120</b></summary>

| vehicle | model years | market | head unit | preconditioning | battery temperature | status |
| --- | --- | --- | --- | --- | --- | --- |
| Kia EV6 | 2022 | US | CVEV (`wp_daudioplus_cvev_us`) | ✅ | ✅ | ✅ supported |

</details>

<details>
<summary><b>240822</b></summary>

| vehicle | model years | market | head unit | preconditioning | battery temperature | status |
| --- | --- | --- | --- | --- | --- | --- |
| Hyundai IONIQ 5 | 2021 | US | NEEV (`wp_daudioplus_neev_us`) | ⚠️ see below | ✅ | ✅ supported |

</details>

- **NEEV ID on 260907: TUNE shortcut ❌.** Holding TUNE doesn't open Launchpad on this head unit, because its porting kit report recorded no TUNE press. Preconditioning and battery temperature work as listed; open it from NEMESIS Manager instead, where it's on the home screen as **Precondition** (NEMESIS 1.16 or newer) or under **Packages → Precondition → Launch**. A porting kit report taken while holding TUNE would let us add the shortcut.
- **NEEV US on 260903: preconditioning ⚠️.** On the car this profile comes from, Launchpad recognizes the head unit and shows the battery temperature, but **Start** stays unavailable: the car reports battery conditioning as not enabled even with Winter Mode on, and its EV settings have no Battery conditioning item. Launchpad sends nothing to the car in that state. Holding TUNE opens Launchpad.
- **CEEV US on 260903: TUNE shortcut ❌.** Holding TUNE doesn't open Launchpad on this software, because its porting kit reports didn't confirm a TUNE push-in hold. Preconditioning and battery temperature work as listed; open it from NEMESIS Manager instead, where it's on the home screen as **Precondition** (NEMESIS 1.16 or newer) or under **Packages → Precondition → Launch**. A porting kit report taken while pressing and holding the TUNE knob inward would let us add the shortcut.
- **CVEV CA on 260903: TUNE shortcut ❌.** Holding TUNE doesn't open Launchpad on this head unit, because its porting kit report recorded no TUNE press. Preconditioning and battery temperature work as listed; open it from NEMESIS Manager instead, as above. A porting kit report taken while holding TUNE would let us add the shortcut.
- **NEEV KR on 260902: TUNE shortcut ❌.** Holding TUNE doesn't open Launchpad on this head unit, because its porting kit report recorded no TUNE press. Preconditioning and battery temperature work as listed; open it from NEMESIS Manager instead, where it's on the home screen as **Precondition** (NEMESIS 1.16 or newer) or under **Packages → Precondition → Launch**. A porting kit report taken while holding TUNE would let us add the shortcut.
- **CVEV CA on 260507: TUNE shortcut ❌.** Holding TUNE doesn't open Launchpad on this head unit, because its porting kit report recorded no TUNE press. Preconditioning and battery temperature work as listed; open it from NEMESIS Manager instead, as above. A porting kit report taken while holding TUNE would let us add the shortcut.
- **NEEV CA on 260206: TUNE shortcut ❌.** Holding TUNE doesn't open Launchpad on this software, because its porting kit report recorded no TUNE hold. Preconditioning and battery temperature work as listed; open it from NEMESIS Manager instead, where it's on the home screen as **Precondition** (NEMESIS 1.16 or newer) or under **Packages → Precondition → Launch**. A porting kit report taken while holding TUNE would let us add the shortcut.
- **CVEV CA on 260206: TUNE shortcut ❌.** Holding TUNE doesn't open Launchpad on this head unit, because its porting kit report recorded no TUNE press. Preconditioning and battery temperature work as listed; open it from NEMESIS Manager instead, as above. A porting kit report taken while holding TUNE would let us add the shortcut.
- **NEEV US on 240822: preconditioning ⚠️, TUNE shortcut ❌.** On a 2021 IONIQ 5 AWD with this software, Launchpad recognizes the head unit, but **Start** stays unavailable: the car reports battery conditioning as off in its EV settings (raw 0), and the owner found no battery conditioning item in the EV settings, only Winter Mode, which was already on. Launchpad sends no command to the car in that state. Holding TUNE doesn't open Launchpad on this software, because its porting kit reports didn't confirm a TUNE hold; open it from NEMESIS Manager instead, as above. Battery temperature works as listed.
- **Other model years with the same head unit and software** will probably work, but haven't been tested.
- **Unlisted vehicles and software versions** can still run Precondition after holding through the first-startup warning for 3 seconds (re-prompted if your head-unit firmware changes). Launchpad sends nothing to the car until you accept the warning.
- **Overriding a disabled Start button:** if **Start** is disabled (for example on cars that report conditioning `raw 0` in EV settings or while not READY), you can hold **Start** for 3 seconds to force-send a manual request anyway.
- **EV6 owners** can follow the [EV6 guide](EV6-QUICK-START.md). On the KR EV6 (260902) and CA EV6 (260903, 260507, 260206) the pending timeout is two minutes and the warm notice is at 21°C / 70°F.

## car not listed or needs a vehicle-specific fix? run the vehicle porting kit

The vehicle porting kit is a USB drive that reads the details needed to classify your car, add a TUNE shortcut, or fix vehicle-specific differences (like battery temperature or command codes) and saves them to a text file on the drive. **It's read-only:** it doesn't install anything, doesn't change any files on the car, and doesn't start preconditioning. It also works on cars that are already verified.

You need [NEMESIS](README.md#1-install-nemesis) installed first, same as for Launchpad.

1. Download **`Launchpad-port-kit-usb.zip`** from the [releases page](../../releases).
2. Extract it so its **contents** sit at the **root** of an empty FAT32 or exFAT USB drive. It should look like this:
   ```text
   USB drive/
   ├── README.txt
   ├── NEMESIS.data
   └── launchpad-port/
   ```
   Move any other `NEMESIS.data` or Launchpad installer files off the drive first.
3. Park, turn the car on, and wait for the screen to finish starting. Plug the drive into the USB **data** port and tap **Yes** when NEMESIS asks.
4. **Optional, but it helps:** right after tapping **Yes**, hold the right-hand knob that changes radio stations (TUNE) for about 2 seconds, let go, and repeat until the result appears. This shows which button can open Launchpad on your car. Skip it if your car has no such knob.
5. Wait for the result, about 30 seconds. No reboot is needed.

The drive now has **`launchpad-port-report.txt`**. It's plain text, so you can open it and see everything in it. It contains no VIN, serial number or location.

### send it in

Open a **[Vehicle port request](../../issues/new?template=vehicle-port.yml)** issue on GitHub and include:

- **your vehicle:** model, model year, trim and market, e.g. *US 2024 IONIQ 5 Limited AWD*
- **your head unit's software version**, as shown in the car's settings
- **the report:** drag `launchpad-port-report.txt` into the issue. If the kit said it failed, attach `launchpad-collect.log` from the drive too.

A report doesn't guarantee your car can be supported, but it's everything needed to find out. Developers adding a car from a report: see [CONTRIBUTING.md](CONTRIBUTING.md#vehicle-ports).

## technical details

This part is for developers. It covers how each supported head unit is identified, the checks Launchpad makes before it enables **Start**, and what was tested in which car.

Three Ioniq 5 head units are supported, identified by their device codes:
`wp_daudioplus_neev23_us` (NEEV23 US), `wp_daudioplus_neev_us` (NEEV US,
below) and `wp_daudioplus_neev_kr` (NEEV KR, below). The NEEV23 US model year
is unconfirmed; the NEEV US profile was verified on a US 2022 Ioniq 5 SE AWD,
and the NEEV KR profile comes from a KR 2022 Ioniq 5 Prestige.

The NEEV23 US profile, the first one in this project, targets
`wp_daudioplus_neev23_us` on Android 4.4/API 19 and
`ro.build.product=NEEV23.USA.0000.V015.012.260507`, the NEEV US 260507 string
with `NEEV23` in place of `NEEV`. It validates these firmware files before enabling Start:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `dd72e04bce0a2b4bda1506308ac21f91002c1436553b8156c345cc4313661338` |
| `/system/framework/automotive-service.odex` | `3cf40fb00854c63afa49abea1dad18a0afcbc0dd68b17de9ed7ea3f5aeab4222` |

It checks HEV service `com.hkmc.micom.hev` / descriptor
`com.hkmc.hev.IHEVService` and BCM service `com.hkmc.micom.bcm` / descriptor
`com.hkmc.bcm.IBCMService`. An incompatible or unreadable interface leaves the
feature unavailable. Do not remove these checks to support another firmware;
establish its command and feedback profile first.

### NEEV US 260507 profile

Verified vehicle: **US 2022 Hyundai Ioniq 5 SE AWD**.

The additional profile requires Android API 19, device `wp_daudioplus_neev_us`,
and `ro.build.product=NEEV.USA.0000.V015.012.260507` (build `KVT49L`). A
read-only USB capture on 2026-10-27 found both framework files byte-identical to
the NEEV23 US profile, so it requires those same two fingerprints above.
`com.hkmc.micom.hev` / `com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` /
`com.hkmc.bcm.IBCMService` were both present. No command or enum remapping was
made.

Holding TUNE was verified on that car on 2026-10-27: key 17 arrives on the main
`daudio_wp_daudioplus_neev_us` input device (not its `_can` or `_knob`
devices), so `knob.conf` selects that name on the exact NEEV US identity with
the original 800 ms hold.

Field testing on that car repeated the EV6 physical tests below, parked with no
active navigation route, using a local build of this profile signed with a
personal key:

- The installed app observed Off -> Active -> Off using the existing command
  arguments and feedback mapping, first on 2026-10-27.
- The owner confirmed app Start/Stop and Ready after an infotainment restart
  following Stop. A cool-battery morning test also activated.
- Holding TUNE opened Launchpad after reboot. Recorded input was key 17 on
  `daudio_wp_daudioplus_neev_us`; holding TUNE opens the screen and does not
  issue Start.

Matching framework files show the Binder interface is the same code; they do not
prove the vehicle MICOM/BMS behind it responds identically on other cars. The
same items left unverified on the EV6 (driving activation, navigation
interaction, active-session power loss, and a public release cycle) remain
unverified here. No firmware, raw logs, or disassembly are included.

**Battery temperature:** read-only USB captures on
2026-10-28 found `com.hkmc.micom.cluster` / `com.hkmc.cluster.IClusterService`
present, and this profile's `automotive.odex` declares the same cluster contract
the EV6 reader uses: `addNavigationClusterListener` 37,
`requestBatteryInfoReq()` 109, `removeNavigationClusterListener` 38, and
listener `onHandleBatteryInfoResp(int[])` 16. The temperature display and warm
advisory are therefore enabled for this exact profile. The interface does not
define the array layout, so the EV6 decoding (eight values, index 1 as minimum
pack temperature) was checked in the car: on 2026-10-28 the owner confirmed
the Launchpad reading appeared and agreed with an OBD reader's temperature.
Exact values were not recorded. On the same day, with the battery already
warm, tapping Start showed the Battery warm notice. NEEV23 US shares these
framework files and reads the same contract; its in-car temperature check is
still pending.

**Other model years:** other US-market Ioniq 5 vehicles reporting this exact
device, software version, and both firmware fingerprints may also be
compatible, but have not been tested beyond the verified **US 2022 Ioniq 5 SE AWD**.
Model year alone does not establish compatibility.

### NEEV23 US 260206 profile

Vehicle: **US 2024 Hyundai Ioniq 5 Limited AWD**
([port request #16](../../issues/16)).

The profile requires Android API 19, the NEEV23 US device
`wp_daudioplus_neev23_us`, and `ro.build.product=NEEV23.USA.0000.V015.011.260206`
(build `KVT49L`; the settings screen shows `ro.build.product2`,
`NEEV23.USA.S5W_M.V015.011.260206`), plus both fingerprints from a read-only
porting kit report (kit 1.4.0) collected on 2026-10-29:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `301b134d231b1ca1d0aa75ae090d219ac963fc935c3f3bc0b3b1393c6614703e` |
| `/system/framework/automotive-service.odex` | `efb949ec92fff388cbbb78e5bf4e16df3cc8d417dbf5cb5e87e62fb46d542549` |

These framework files differ from the 260507 NEEV23 US ones. The original
NEEV23 US check (its own software and hashes) is unchanged; this profile is a
separate exact match on the same device, and neither hash pair can be mixed
with the other. `OemVehicleClient` reads `ro.build.product` on NEEV23 US for
it. The report shows `com.hkmc.micom.hev` / `com.hkmc.hev.IHEVService` and
`com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService` present, and every
transaction Launchpad uses keeps its code: HEV 3 `getHEVStatus`, 62
`setBattCondEvStation`, 65 `setBattCondRouteDis`, 66 `setBattCondRemainTime`,
and BCM 109 `getBattCondIndSta`. No command or enum remapping was made. Status
reads use the same `getHEVStatus` ID arguments as the other profiles (94
enabled, 44 ready, 115 failure).

Holding TUNE during the kit run recorded key 17 on the main
`daudio_wp_daudioplus_neev23_us` input device, which is already the `knob.conf`
default, so TUNE opens Launchpad with the original 800 ms hold and `knob.conf`
is unchanged.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on the NEEV23 US device's
260507 release, the warm notice uses 21°C / 70°F and the pending timeout is two
minutes.

No report, firmware, raw logs, or disassembly are included.

### NEEV23 US 260903 profile

Vehicles: **US 2024 Hyundai Ioniq 5 Limited RWD**
([port request #23](../../issues/23)), **US 2024 Hyundai Ioniq 5 SEL AWD**
([port request #24](../../issues/24)), **US 2023 Hyundai Ioniq 5 SE AWD**
([port request #30](../../issues/30)) and **US 2023 Hyundai Ioniq 5 SEL AWD**
([port request #35](../../issues/35)). The reports for #30 and #35 (kit 1.5.0,
2026-10-30 and 2026-10-31) gave the same identity, the same two fingerprints and
the same transaction tables as #23 and #24, so the 2023 cars match this profile
unchanged.

The profile requires Android API 19, the NEEV23 US device
`wp_daudioplus_neev23_us`, and `ro.build.product=NEEV23.USA.0000.V016.010.260903`
(build `KVT49L`; the settings screen shows `ro.build.product2`,
`NEEV23.USA.S5W_M.V016.010.260903`), plus both fingerprints from read-only
porting kit reports (kit 1.5.0) collected on 2026-10-29 and 2026-10-30:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `c52e0825956880d627b32979022705a618200f059476c094d729133d1ff6a3be` |
| `/system/framework/automotive-service.odex` | `bf17e682d1beb349ae8ef2acaae6d6e908fe42e88853d7145ee16b29bb4d9ec1` |

The two reports came from two cars with different trims and drivetrains, and
gave the same identity, the same two fingerprints and the same transaction
tables. These framework files differ from both the 260507 and the 260206
NEEV23 US ones. The original NEEV23 US check (its own software and hashes) and
the 260206 check are unchanged; this profile is a separate exact match on the
same device, and no hash pair can be mixed with another. `OemVehicleClient`
already reads `ro.build.product` on NEEV23 US. The reports show
`com.hkmc.micom.hev` / `com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` /
`com.hkmc.bcm.IBCMService` present, and every transaction Launchpad uses keeps
its code: HEV 3 `getHEVStatus`, 62 `setBattCondEvStation`, 65
`setBattCondRouteDis`, 66 `setBattCondRemainTime`, and BCM 109
`getBattCondIndSta`. No command or enum remapping was made. Status reads use
the same `getHEVStatus` ID arguments as the other profiles (94 enabled, 44
ready, 115 failure).

Holding TUNE during both kit runs recorded key 17 on the main
`daudio_wp_daudioplus_neev23_us` input device, which is already the `knob.conf`
default, so TUNE opens Launchpad with the original 800 ms hold and `knob.conf`
is unchanged.

**Battery temperature:** both reports show `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on the NEEV23 US device's
260507 and 260206 releases, the warm notice uses 21°C / 70°F and the pending
timeout is two minutes.

No report, firmware, raw logs, or disassembly are included.

### NEEV US 260903 profile

Vehicle: **US 2022 Hyundai Ioniq 5 SEL AWD**.

The profile requires Android API 19, the NEEV US device `wp_daudioplus_neev_us`,
and `ro.build.product=NEEV.USA.0000.V016.010.260903` (build `KVT49L`; the
settings screen shows `ro.build.product2`, `NEEV.USA.S5W_M.V016.010.260903`). A
read-only porting kit report (kit 1.5.0) collected on 2026-11-01 found both
framework files byte-identical to the NEEV23 US 260903 profile above
(`c52e0825…d1ff6a3be` and `bf17e682…bb4d9ec1`), so it requires those same two
fingerprints. The NEEV US 260507 check (its own software and the 260507 hashes)
is unchanged; this is a separate exact match on the same device, and its
software string doesn't unlock the 260507 files or the NEEV23 US device.
`OemVehicleClient` already reads `ro.build.product` on NEEV US. The report
shows `com.hkmc.micom.hev` / `com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm`
/ `com.hkmc.bcm.IBCMService` present, and every transaction Launchpad uses keeps
its code: HEV 3 `getHEVStatus`, 62 `setBattCondEvStation`, 65
`setBattCondRouteDis`, 66 `setBattCondRemainTime`, and BCM 109
`getBattCondIndSta`. No command or enum remapping was made. Status reads use
the same `getHEVStatus` ID arguments as the other profiles (94 enabled, 44
ready, 115 failure).

**TUNE:** on this car TUNE is a roller that also presses in. A second kit run
on 2026-11-01, pressing it in and holding it, recorded key 17 on the main
`daudio_wp_daudioplus_neev_us` input device (`likely_knob`, holds of up to
2.8 s), the same device and key as NEEV US 260507. `knob.conf` selects that
name on the exact NEEV US 260903 identity with the original 800 ms hold.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on NEEV US 260507, the warm
notice uses 21°C / 70°F and the pending timeout is two minutes. With a build of
this profile installed on 2026-11-01, the Preconditioning tab showed
**Firmware profile: Supported** and a live native reading (16°C / 61°F).

**Preconditioning on this car:** in the same session, the conditioning-enabled
status (`getHEVStatus` 94) read **0**, both with Winter Mode off and with it on.
Launchpad enables **Start** only on 2 (1 is the car's Off), so Start stayed
unavailable and no command was sent. This car's EV settings list Max. % Charge,
AC Charging Current, Winter Mode, Utility Mode, Smart Regeneration System,
Charging Connector Locking Mode and Charging Voice Prompts, with no Battery
conditioning item; its dealer history records the battery conditioning update
campaign (T9Q, 2023). The owner also reports that the car's own navigation-based
preconditioning never ran on a sub-freezing trip with Winter Mode on and DC
fast chargers as route stops. What 0 means is not established.

No report, firmware, raw logs, or disassembly are included.

### NEEV US 251120 profile

Vehicle: **US 2022 Hyundai Ioniq 5 Limited AWD**
([port request #63](../../issues/63)).

The profile requires Android API 19, the NEEV US device `wp_daudioplus_neev_us`,
and `ro.build.product=NEEV.USA.0000.V014.011.251120` (build `KVT49L`; the
settings screen shows `ro.build.product2`, `NEEV.USA.S5W_M.V014.011.251120`). A
read-only porting kit report (kit 2.0.0) collected on 2026-11-15 found both
framework files byte-identical to the NEEV23 US 251120 profile, so it requires
those same two fingerprints:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `adf81f0967b6ea400bea54b70ea0bba65bce98b10da19f9765ee8fe80efe17c1` |
| `/system/framework/automotive-service.odex` | `f6dd0c443217ac2f15437d9843f4cff53b63d9aa74e88b28ca0f934dd68d22ab` |

The existing NEEV US checks (260903, 260507 and 240822) and the NEEV23 US
251120 check are unchanged; this profile is a separate exact match on the NEEV
US device, and its software string doesn't unlock another software version's
files or the NEEV23 US device. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

**TUNE:** holding TUNE during the kit run recorded four holds of key 17 (up to
2.1 s) on the main `daudio_wp_daudioplus_neev_us` input device (`likely_knob`,
`event1`), not its `_can` or `_knob` devices, the same device and key as NEEV US
260507 and 260903. `knob.conf` selects that device on the exact NEEV US 251120
identity (API 19, `wp_daudioplus_neev_us`, `NEEV.USA.0000.V014.011.251120`) with
key 17 and the original 800 ms hold.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on the other NEEV US
releases, the warm notice uses 21°C / 70°F and the pending timeout is two
minutes.

No report, firmware, raw logs, or disassembly are included.

### NEEV CA 260903 profile

Vehicle: **CA 2022 Hyundai Ioniq 5 Preferred Long Range AWD**.

The profile requires Android API 19, the NEEV CA device `wp_daudioplus_neev_ca`,
and `ro.build.product=NEEV.CAN.0000.V016.010.260903` (build `KVT49L`; the
settings screen shows `ro.build.product2`, `NEEV.CAN.S5W_M.V016.010.260903`). A
read-only porting kit report (kit 2.0.0) collected on 2026-12-03 found both
framework files byte-identical to the NEEV23 US 260903 profile above
(`c52e0825…d1ff6a3be` and `bf17e682…bb4d9ec1`), so it requires those same two
fingerprints. Only the device and the market in the software string differ from
NEEV US 260903; the software string doesn't unlock the NEEV US device, and the
NEEV US string doesn't unlock this one. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

**TUNE:** the same report, with the kit's 30-second capture running while TUNE
was pressed in and released, recorded key 17 on the main
`daudio_wp_daudioplus_neev_ca` input device (`likely_knob`; five holds, the
longest 1.7 s), not on its `_can` or `_knob` devices. `knob.conf` selects that
name on the exact NEEV CA 260903 identity with the original 800 ms hold.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As a new device, the warm
notice uses 21°C / 70°F and the pending timeout is two minutes.

**On the car (2026-12-04):** a build of this profile was installed on the
reporting car and tested parked. The head unit's firmware was accepted, the
battery temperature reading showed a sensible value, a manual **Start** and
**Stop** both worked, and holding TUNE opened Launchpad. The porting kit report
remains the source for the interface evidence above; the car test confirms the
profile on the car, not the transaction table.

**Additional 2024 reports:** three read-only porting kit reports (kit 2.0.0)
from 2024 Canadian cars — two **CA 2024 Hyundai Ioniq 5 Preferred Long Range
RWD** reports collected on 2026-11-22 ([port request #72](../../issues/72),
with the second report also recording push-in TUNE key 17 on
`daudio_wp_daudioplus_neev_ca`) and one **CA 2024 Hyundai Ioniq 5 Ultimate
Package AWD** report collected on 2026-11-24
([port request #75](../../issues/75)) — confirmed the exact same Android API
19, device `wp_daudioplus_neev_ca`, software `NEEV.CAN.0000.V016.010.260903`,
both firmware fingerprints, and HEV, BCM, and cluster transaction codes, so
those 2024 models match this profile unchanged.

No report, firmware, raw logs, or disassembly are included.

### NEEV CA 260206 profile

Vehicle: **CA 2023 Hyundai Ioniq 5 Preferred Long Range RWD**
([port request #65](../../issues/65)).

The profile requires Android API 19, the NEEV CA device `wp_daudioplus_neev_ca`,
and `ro.build.product=NEEV.CAN.0000.V015.011.260206` (build `KVT49L`; the
settings screen shows `ro.build.product2`, `NEEV.CAN.S5W_M.V015.011.260206`). A
read-only porting kit report (kit 2.0.0) collected on 2026-11-17 found both
framework files byte-identical to the NEEV23 US 260206 profile above
(`301b134d…6614703e` and `efb949ec…46d542549`), so it requires those same two
fingerprints. The NEEV CA 260903 check (its own software and the 260903 hashes)
is unchanged; this is a separate exact match on the same device, and neither
hash pair can be mixed with the other. The NEEV CA 260206 software string
doesn't unlock the NEEV US or NEEV23 US devices, and the NEEV23 US 260206
string doesn't unlock this one. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

**TUNE:** no TUNE shortcut on this software. The kit's key capture recorded no
held key (`likely_knob=none`; TUNE wasn't held during the run, with only
touchscreen events and brief presses of key 5 on `daudio_wp_daudioplus_neev_ca`),
so `knob.conf` has no entry for this identity (its NEEV CA entry matches only
`NEEV.CAN.0000.V016.010.260903`), and its default device
`daudio_wp_daudioplus_neev23_us` isn't among this head unit's input devices
(`daudio_wp_daudioplus_neev_ca` and its `_can` and `_knob` devices), so holding
TUNE doesn't open Launchpad. The TUNE service only waits for its device; it
never starts conditioning. A report collected while holding TUNE would let a
later change add an exact-identity `knob.conf` entry.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on NEEV CA 260903, the warm
notice uses 21°C / 70°F and the pending timeout is two minutes.

No report, firmware, raw logs, or disassembly are included.

### CEEV US 260507 (Ioniq 6) profile

Vehicle: **US 2023 Hyundai Ioniq 6 SEL**
([port request #18](../../issues/18)).

The profile requires Android API 19, device `wp_daudioplus_ceev_us`, and
`ro.build.product=CEEV.USA.0000.V015.012.260507` (build `KVT49L`; the settings
screen shows `ro.build.product2`, `CEEV.USA.S5W_M.V015.012.260507`), plus both
fingerprints from a read-only porting kit report (kit 1.4.0) collected on
2026-10-29:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `408b426e14b3f8dfdf1926e608e4f02689e89fc386b7f93a97f261ac5b6e4287` |
| `/system/framework/automotive-service.odex` | `afbc60509dd8a8fbac842523bf618424c088685d832a125a84d1d11dc1770bd4` |

These framework files differ from both the Ioniq 5 and EV6 profiles, and no
profile accepts another's hashes. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

Holding TUNE during the kit run recorded key 17 on the main
`daudio_wp_daudioplus_ceev_us` input device (not its `_can` or `_knob`
devices), so `knob.conf` selects that name on the exact CEEV US identity with
the original 800 ms hold.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. The warm notice uses the 20°C /
68°F default, and the pending timeout is two minutes, the same as the Ioniq 5.

No report, firmware, raw logs, or disassembly are included.

### CEEV US 260206 profile

Vehicle: **US 2023 Hyundai Ioniq 6 Limited AWD**
([port request #70](../../issues/70)).

The profile requires Android API 19, the CEEV US device `wp_daudioplus_ceev_us`,
and `ro.build.product=CEEV.USA.0000.V015.011.260206` (build `KVT49L`; the
settings screen shows `ro.build.product2` / `ro.build.product3`,
`CEEV.USA.S5W_M.V015.011.260206`), plus both fingerprints from a read-only
porting kit report (kit 2.0.0) collected on 2026-11-21:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `0eee07a43891c97ee87721965014d22611b5f49785a2e959b891a7e6f8c70681` |
| `/system/framework/automotive-service.odex` | `f2d869607dae1440607e5b5b12f77077d4dc747838adf93ed31e9b1c741e07ed` |

These framework files differ from the CEEV US 260507 ones and from every other
profile's. The CEEV US 260507 check (its own software and hashes) is unchanged;
this profile is a separate exact match on the same device, and neither hash pair
can be mixed with the other. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

**TUNE:** holding TUNE during the kit run recorded one hold of key 17 (3.7 s) on
the main `daudio_wp_daudioplus_ceev_us` input device (event1), not its `_can` or
`_knob` devices, as on CEEV US 260507. `knob.conf` selects that device on this
exact identity (API 19, `wp_daudioplus_ceev_us`,
`CEEV.USA.0000.V015.011.260206`), with key 17 and the original 800 ms hold.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on the CEEV US device's
260507 release, the warm notice uses 20°C / 68°F and the pending timeout is two
minutes.
No report, firmware, raw logs, or disassembly are included.

### CEEV US 260903 (Ioniq 6) profile

Vehicles: **US 2024 Hyundai Ioniq 6 SEL**
([port request #67](../../issues/67)) and **US 2025 Hyundai Ioniq 6 SE RWD**
([port request #68](../../issues/68)).

The profile requires Android API 19, the CEEV US device `wp_daudioplus_ceev_us`,
and `ro.build.product=CEEV.USA.0000.V016.010.260903` (build `KVT49L`; the
settings screen shows `ro.build.product2` / `ro.build.product3`,
`CEEV.USA.S5W_M.V016.010.260903`), plus both fingerprints from read-only porting
kit reports (kit 2.0.0) collected on 2026-11-18 and 2026-11-19:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `c2d3ae2375ed96f951f4eb4f29f15424d58779c18148a6ab08e491703ea96f2e` |
| `/system/framework/automotive-service.odex` | `c06c9dc292371a7614ff037755b8e62d9fe4afa05141f1f6688f9c37bc722664` |

The two reports came from two cars of different model years and trims, and gave
the same identity, the same two fingerprints and the same transaction tables.
These framework files differ from the CEEV US 260507 ones and from every other
profile's. The CEEV US 260507 check (its own software and hashes) is unchanged;
this profile is a separate exact match on the same device, and neither hash pair
can be mixed with the other. The reports show `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` /
`com.hkmc.bcm.IBCMService` present, and every transaction Launchpad uses keeps
its code: HEV 3 `getHEVStatus`, 62 `setBattCondEvStation`, 65
`setBattCondRouteDis`, 66 `setBattCondRemainTime`, and BCM 109
`getBattCondIndSta`. No command or enum remapping was made. Status reads use the
same `getHEVStatus` ID arguments as the other profiles (94 enabled, 44 ready,
115 failure).

**TUNE:** no TUNE shortcut on this software, because neither porting kit report
confirmed a TUNE push-in hold. On the main `daudio_wp_daudioplus_ceev_us` input
device, key 23 is the TUNE rocker toggle and key 17 is the TUNE push-in press
(as on CEEV US 260507). The first report (#67) recorded eight holds of key 23
and no key 17 events; the second report (#68) recorded one 4.6-second hold of
key 23 and a single 508 ms tap of key 17 (below the 800 ms hold threshold).
`knob.conf` therefore has no entry for `CEEV.USA.0000.V016.010.260903` (its CEEV
US entry matches only `CEEV.USA.0000.V015.012.260507`), and its default device
`daudio_wp_daudioplus_neev23_us` isn't among this head unit's input devices, so
holding TUNE doesn't open Launchpad. The TUNE service only waits for its device;
it never starts conditioning. A report collected while pressing and holding TUNE
inward (key 17) for at least 800 ms would let a later change add an
exact-identity `knob.conf` entry.

**Battery temperature:** both reports show `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on CEEV US 260507, the warm
notice uses 20°C / 68°F and the pending timeout is two minutes.

No report, firmware, raw logs, or disassembly are included.

### NEEV KR 260902 profile

Vehicle: **KR 2022 Hyundai Ioniq 5 Prestige**
([port request #25](../../issues/25)), the first Korean-market head unit in
this project.

The profile requires Android API 19, device `wp_daudioplus_neev_kr`, and
`ro.build.product=NEEV.KOR.0000.V039.001.260902` (build `KVT49L`; the settings
screen shows `ro.build.product2`, `NEEV.KOR.S5W_M.V039.001.260902`), plus both
fingerprints from a read-only porting kit report (kit 1.5.0) collected on
2026-10-30:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `8186fec9601a216e8e3015b77c13b4d18c2fd2dfc2d3a6b7e42dac55b7a22c06` |
| `/system/framework/automotive-service.odex` | `176e2375ef9e2c8b1df16b600f0434df7e2ce7bb7378779e7180e5c23651f80d` |

These framework files differ from every other profile's, and no profile
accepts another's hashes. `OemVehicleClient` reads `ro.build.product` on this
device for the software check. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

**TUNE:** no TUNE shortcut on this head unit. The kit's key capture recorded no
key events (`likely_knob=none`; TUNE wasn't held during the run), so there is
no record of which input device and key code TUNE uses here. `knob.conf` has no
entry for this identity, and its default device
`daudio_wp_daudioplus_neev23_us` isn't among this head unit's input devices
(`daudio_wp_daudioplus_neev_kr` and its `_can` and `_knob` devices), so holding
TUNE doesn't open Launchpad. The TUNE service only waits for its device; it
never starts conditioning. A report collected while holding TUNE would let a
later change add an exact-identity `knob.conf` entry.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on the other Ioniq 5
profiles, the warm notice uses 21°C / 70°F and the pending timeout is two
minutes.

No report, firmware, raw logs, or disassembly are included.

### NEEV ID 260907 profile

Vehicle: **IDN Hyundai Ioniq 5 AWD** ([port request #76](../../issues/76)), the
first Indonesian-market head unit in this project. The owner didn't list a model
year (`ro.product.sop_year` is `2023` and `ro.product.vehicleinfo` is
`NE1AE.S5BM`).

The profile requires Android API 19, device `wp_daudioplus_neev_id`, and
`ro.build.product=NEEV.IDN.0000.V005.001.260907` (build `KVT49L`; the settings
screen shows `ro.build.product2`, `NEEV.IDN.S5W_M.V005.001.260907`), plus both
fingerprints from a read-only porting kit report (kit 2.0.0) collected on
2026-11-27:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `be4d928adc245c16f43c6585ee9c83366beee492b75bf80d688384d474bc67fe` |
| `/system/framework/automotive-service.odex` | `e771c1830a8ffa73b9f3fddc7535e585509cda2ab9735ab0570ab79a658b172d` |

These framework files differ from every other profile's, and no profile accepts
another's hashes. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

**TUNE:** no TUNE shortcut on this head unit. The kit's key capture recorded
only touchscreen taps (`siw_touch_input`) and no held key (`likely_knob=none`;
TUNE wasn't held during the run), so there is no record of which input device
and key code TUNE uses here. `knob.conf` has no entry for this identity, and its
default device `daudio_wp_daudioplus_neev23_us` isn't among this head unit's
input devices (`daudio_wp_daudioplus_neev_id` and its `_can` and `_knob`
devices), so holding TUNE doesn't open Launchpad. The TUNE service only waits
for its device; it never starts conditioning. A report collected while holding
TUNE would let a later change add an exact-identity `knob.conf` entry.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on the other Ioniq 5
profiles, the warm notice uses 21°C / 70°F and the pending timeout is two
minutes.

No report, firmware, raw logs, or disassembly are included.

### EV6 US 260507 profile

**Other model years:** US-market 2022–2024 EV6 vehicles with the same Gen5W
hardware and exact supported firmware may also be compatible, but have not
been tested beyond the verified **US 2023 EV6 Wind RWD**. The app checks device
identity, software version, and both firmware fingerprints before allowing
preconditioning. Reports from owners of matching 2022 and 2024 vehicles are
welcome. Model year alone does not establish compatibility.

The additional profile requires Android API 19, device `wp_daudioplus_cvev_us`,
and `ro.build.product=CVEV.USA.0000.V015.012.260507`, plus both fingerprints:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `b9e7e02b81e1a8cfcf767c6b8bbb28bcf1d2c411a208fbf6a465e7f0c662774a` |
| `/system/framework/automotive-service.odex` | `8af745b41aa28f490953d61531215cd94e059f104b31f6236a8f6c7af23b8062` |

The property is read directly: Android `Build.PRODUCT` exposes a different
property. The NEEV23 US checks remain unchanged. Neither profile accepts
the other profile's hashes. The HEV/BCM descriptors are checked for both.

Field testing on October 24-25, 2026 used a US 2023 Kia EV6 Wind RWD, Gen5W
software `CV_E.USA.S5W_M.V015.012.260507`, with NEMESIS 1.15:

- Supervised Start/Stop scripts and the installed app observed Off -> Active ->
  Off using the existing command arguments and feedback mapping below.
- The owner confirmed app Start/Stop and Ready after an infotainment restart
  following Stop. A subsequent cool-battery morning test also activated.
- Holding TUNE opened Launchpad after reboot. Recorded input was key 17 on
  `daudio_wp_daudioplus_cvev_us`; the original 800 ms hold and passive event
  handling are retained. Holding TUNE opens the screen; it does not issue Start.
- The first installer attempt failed because this head unit's toolbox `cmp`
  rejects `-s`. Quiet byte comparisons now redirect output instead, including
  staging, installation, rollback, and USB completion checks.

These observations came from local builds carrying these changes, not from a
published upstream release. This follow-up now includes the temperature display,
warm advisory and timeout from later local builds; their separate evidence and
limits are in [TEMPERATURE-AND-TIMEOUT.md](TEMPERATURE-AND-TIMEOUT.md). The
extracted source combination has host build/test coverage but has not itself
been installed as a new vehicle build.

No EV6 command/enum remapping was needed. Start/Stop command arguments, package
IDs, release version, and original Ioniq TUNE default remain unchanged. The
controller adds a pending timeout: five minutes on the EV6 and two minutes on
the Ioniq 5 profiles and the Ioniq 6. Native temperature reads and the warm advisory run on
every supported profile once its firmware check passes.
No raw vehicle logs, firmware, disassembly, APKs, or signing material
are included. This is evidence for the listed profile, not blanket EV6 support.

Tests used no active Kia navigation route. Driving activation, interaction with
native navigation, other trims/regions/software, active-session process/power
loss, and a public fresh-install/update/uninstall cycle remain unverified.
Closing the app is not Stop. Do not update or uninstall during an active or
pending request; stop it and confirm Off first. Public APKs should be built and
signed through the maintainer's release process. Local test keys differ from the
upstream key and do not establish cross-signed update compatibility.

A read-only porting kit report (kit 2.0.0), collected on 2026-11-15 from a
**US 2022 Kia EV6 Wind AWD** ([port request #62](../../issues/62)), shows the
same Android API 19, device `wp_daudioplus_cvev_us`, software
`CVEV.USA.0000.V015.012.260507` (settings screen `ro.build.product3`,
`CV_E.USA.S5W_M.V015.012.260507`), and both framework SHA-256 fingerprints,
with the build that ran the kit already accepting the car
(`matches_existing_profile=yes`). Its HEV, BCM and cluster services, the five
HEV/BCM transactions (`3 getHEVStatus`, `62 setBattCondEvStation`, `65
setBattCondRouteDis`, `66 setBattCondRemainTime`, `109 getBattCondIndSta`),
and the battery temperature contract (`37 addNavigationClusterListener`, `109
requestBatteryInfoReq`, `38 removeNavigationClusterListener`) are unchanged,
and holding TUNE recorded key 17 on `daudio_wp_daudioplus_cvev_us`
(`likely_knob`, 1.9 s hold), matching the existing `knob.conf` entry, so the
profile is unchanged.

### EV6 US 251120 profile

Vehicle: **US 2023 Kia EV6 Wind**
([port request #26](../../issues/26)).

The profile requires Android API 19, the EV6 device `wp_daudioplus_cvev_us`,
and `ro.build.product=CVEV.USA.0000.V014.011.251120` (build `KVT49L`; the
settings screen shows `ro.build.product3`, `CV_E.USA.S5W_M.V014.011.251120`),
plus both fingerprints from a read-only porting kit report (kit 1.5.0)
collected on 2026-10-30:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `6919d451f299c1bf8e3d49aead4fcdcd60e055a32cf107d224e56e5cdd5072c0` |
| `/system/framework/automotive-service.odex` | `8a3523882752935a2d607101794a0037e1bfda1d6df0082e61ed71706778e41f` |

These framework files differ from the EV6 260507 ones and from every other
profile's. The EV6 260507 check (its own software and hashes) is unchanged;
this profile is a separate exact match on the same device, and neither hash
pair can be mixed with the other. `OemVehicleClient` already reads
`ro.build.product` on the EV6 device. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

A second read-only porting kit report (kit 2.0.0), collected on 2026-11-17 from
a **US 2022 Kia EV6 Wind AWD** for [port request #50](../../issues/50), shows
the same API, device, software and both fingerprints, and the build that ran the
kit already accepted the car (`matches_existing_profile=yes`). Its HEV, BCM and
cluster services, the five transactions above and the battery temperature
contract are unchanged, so the profile is unchanged.

Holding TUNE during the kit run recorded key 17 on the main
`daudio_wp_daudioplus_cvev_us` input device, as on EV6 260507. `knob.conf`
selects that device on this exact identity (API 19, `wp_daudioplus_cvev_us`,
`CVEV.USA.0000.V014.011.251120`), with key 17 and the original 800 ms hold.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on the EV6 device's 260507
release, the warm notice uses 20°C / 68°F and the pending timeout is five
minutes.

No report, firmware, raw logs, or disassembly are included.

### EV6 US 241120 profile

Vehicle: **US 2022 Kia EV6 GT-Line AWD**
([port request #54](../../issues/54)).

The profile requires Android API 19, the EV6 device `wp_daudioplus_cvev_us`,
and `ro.build.product=CVEV.USA.0000.V013.010.241120` (build `KVT49L`; the
settings screen shows `ro.build.product3`, `CV_E.USA.S5W_M.V013.010.241120`,
and `ro.build.product2` is `CVEV.USA.S5W_M.V013.010.241120`), plus both
fingerprints from a read-only porting kit report (kit 2.0.0) collected on
2026-11-08:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `a56e6f3ae6918178cb2761169d123db4d973afc9f72598ae05b05f77f08e6761` |
| `/system/framework/automotive-service.odex` | `94ed2da330916f41e9b751731b4abb7564711a77ae18c565807a97a0711e8c32` |

These framework files differ from the EV6 260507 and 251120 ones and from
every other profile's. The EV6 260507 and 251120 checks (each with its own
software and hashes) are unchanged; this profile is a separate exact match on
the same device, and no hash pair can be mixed with another. `OemVehicleClient`
already reads `ro.build.product` on the EV6 device. The report shows
`com.hkmc.micom.hev` / `com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` /
`com.hkmc.bcm.IBCMService` present, and every transaction Launchpad uses keeps
its code: HEV 3 `getHEVStatus`, 62 `setBattCondEvStation`, 65
`setBattCondRouteDis`, 66 `setBattCondRemainTime`, and BCM 109
`getBattCondIndSta`. No command or enum remapping was made. Status reads use
the same `getHEVStatus` ID arguments as the other profiles (94 enabled, 44
ready, 115 failure).

**TUNE:** holding TUNE during the kit run recorded four holds of key 17 (up to
3.6 s) on the main `daudio_wp_daudioplus_cvev_us` input device, not its `_can`
or `_knob` devices, as on EV6 260507. `knob.conf` selects that device on this
exact identity (API 19, `wp_daudioplus_cvev_us`,
`CVEV.USA.0000.V013.010.241120`), with key 17 and the original 800 ms hold.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. The timeout and warm threshold
are keyed on device, so as on the EV6 device's 260507 and 251120 releases, the
warm notice uses 20°C / 68°F and the pending timeout is five minutes.

No report, firmware, raw logs, or disassembly are included.

### NEEV US 240822 profile

Vehicle: **US 2021 Hyundai Ioniq 5 AWD**
([port request #34](../../issues/34)).

The profile requires Android API 19, the NEEV US device `wp_daudioplus_neev_us`,
and `ro.build.product=NEEV.USA.0000.V012.010.240822` (build `KVT49L`; the
settings screen shows `ro.build.product3`, `NEEV.USA.S5W_M.V012.010.240822`),
plus both fingerprints from a read-only porting kit report (kit 1.5.0)
collected on 2026-10-31:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `0f6786b9c8c167f09c08c559afea7da1e2137e2a1968b9ab372def65762674f9` |
| `/system/framework/automotive-service.odex` | `2758a413c184855bf92080cfdc6decbfcd6f09775128a982b1eee211993772a1` |

These framework files differ from the NEEV US 260507 ones (which are the NEEV23
US files) and from every other profile's. The NEEV US 260507 check (its own
software and the NEEV23 US hashes) is unchanged; this profile is a separate
exact match on the same device, and neither hash pair can be mixed with the
other. `OemVehicleClient` already reads `ro.build.product` on the NEEV US
device. The report shows `com.hkmc.micom.hev` / `com.hkmc.hev.IHEVService` and
`com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService` present, and every
transaction Launchpad uses keeps its code: HEV 3 `getHEVStatus`, 62
`setBattCondEvStation`, 65 `setBattCondRouteDis`, 66 `setBattCondRemainTime`,
and BCM 109 `getBattCondIndSta`. No command or enum remapping was made. Status
reads use the same `getHEVStatus` ID arguments as the other profiles (94
enabled, 44 ready, 115 failure).

A second read-only porting kit report (kit 1.6.0), collected on 2026-11-02 from
a US 2021 Ioniq 5 AWD for [port request #44](../../issues/44), shows the same
API, device, software and both fingerprints, and the build that ran the kit
already accepted the car (`matches_existing_profile=yes`). Its HEV, BCM and
cluster services, the five transactions above and the battery temperature
contract are unchanged, so the profile is unchanged.

**TUNE:** the TUNE shortcut isn't set up for this software, because the capture
didn't confirm a TUNE hold. The owner's port request says TUNE was not held
during the kit run; the key capture recorded one 5.5-second hold of key 23 on
the main `daudio_wp_daudioplus_neev_us` input device, while TUNE on the NEEV US
260507 release is key 17 on that same device. `knob.conf` has no entry for
this identity (its NEEV US entry matches only `NEEV.USA.0000.V015.012.260507`),
and its default device `daudio_wp_daudioplus_neev23_us` isn't among this head
unit's input devices (`daudio_wp_daudioplus_neev_us` and its `_can` and `_knob`
devices), so holding TUNE doesn't open Launchpad. The TUNE service only waits
for its device; it never starts conditioning. A report collected while holding
TUNE would let a later change add an exact-identity `knob.conf` entry. The
second report's port request says TUNE was held, but its key capture recorded
only touchscreen events (`siw_touch_input`) and no hold, so it doesn't confirm
a TUNE hold either.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. As on the NEEV US device's
260507 release, the warm notice uses 21°C / 70°F and the pending timeout is two
minutes.

**Preconditioning on this car:** with Launchpad installed, the owner of port
request #44 reports that every vehicle check was green except **Battery
conditioning**, which read **Off in EV settings (raw 0)**: the
conditioning-enabled status (`getHEVStatus` 94) read 0. Launchpad enables
**Start** only when that status reads 2, so Start stayed unavailable with
"Enable battery conditioning in the vehicle’s EV settings first.", and no
command was sent. Launchpad reads that status only after the firmware check
passes, so the profile matched in the car. The owner found no battery
conditioning option in the car's EV settings, only Winter Mode, which was
already on. What 0 means is not established.

No report, firmware, raw logs, or disassembly are included.

### EV6 KR 260902 profile

Vehicle: **KR 2022 Kia EV6 Long Range AWD Earth**
([port request #37](../../issues/37)), the first Korean-market EV6 head unit in
this project.

The profile requires Android API 19, device `wp_daudioplus_cvev_kr`, and
`ro.build.product=CVEV.KOR.0000.V039.001.260902` (build `KVT49L`; the settings
screen shows `ro.build.product3`, `CV_E.KOR.S5W_M.V039.001.260902`, and
`ro.build.product2` is `CVEV.KOR.S5W_M.V039.001.260902`), plus both
fingerprints from a read-only porting kit report (kit 1.5.0) collected on
2026-11-01:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `e9ff63f7b456327b9a1c683dc2bacf4b30679bb8ff08279799918233ad1de25d` |
| `/system/framework/automotive-service.odex` | `f830984e0401d24156a7101bb6ec03896ce1a70ff7ec732ad9e65072d8b717eb` |

These framework files differ from every other profile's, including the EV6 US
and NEEV KR 260902 ones, and no profile accepts another's hashes. This is a
separate device from the US EV6 (`wp_daudioplus_cvev_us`), so the EV6 US checks
are unchanged. `OemVehicleClient` reads `ro.build.product` on this device for
the software check. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

**TUNE:** holding TUNE during the kit run recorded three holds of key 17 on the
main `daudio_wp_daudioplus_cvev_kr` input device, not its `_can` or `_knob`
devices. `knob.conf` selects that device on this exact identity (API 19,
`wp_daudioplus_cvev_kr`, `CVEV.KOR.0000.V039.001.260902`), with key 17 and the
original 800 ms hold.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. The timeout and warm threshold
are keyed on device, and this device isn't the US EV6 one: the pending timeout
is the two minutes every new port uses, and the warm notice uses 21°C / 70°F
(the US EV6 device uses five minutes and 20°C / 68°F).

No report, firmware, raw logs, or disassembly are included.

### EV6 CA 260903 profile

Vehicle: **CA 2022 Kia EV6 Long Range AWD**
([port request #88](../../issues/88)), the first Canadian-market EV6 head unit in
this project.

The profile requires Android API 19, device `wp_daudioplus_cvev_ca`, and
`ro.build.product=CVEV.CAN.0000.V016.010.260903` (build `KVT49L`; the settings
screen shows `ro.build.product3`, `CV_E.CAN.S5W_M.V016.010.260903`, and
`ro.build.product2` is `CVEV.CAN.S5W_M.V016.010.260903`), plus both
fingerprints from a read-only porting kit report (kit 2.0.0) collected on
2026-12-05:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `bb996960b89e37ebe8cc206841c70e5f53aa8121e9ccb46c8c433c01fe727bbb` |
| `/system/framework/automotive-service.odex` | `9b8bee4f7a8111c78d89c93186f2bcdf4e7175115a8895ce62251319b0cc6190` |

These framework files differ from every other profile's, including the EV6 US,
EV6 KR and NEEV CA 260903 ones, and no profile accepts another's hashes. This
is a separate device from the US EV6 (`wp_daudioplus_cvev_us`) and KR EV6
(`wp_daudioplus_cvev_kr`), so those checks are unchanged. The report shows
`com.hkmc.micom.hev` / `com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` /
`com.hkmc.bcm.IBCMService` present, and every transaction Launchpad uses keeps
its code: HEV 3 `getHEVStatus`, 62 `setBattCondEvStation`, 65
`setBattCondRouteDis`, 66 `setBattCondRemainTime`, and BCM 109
`getBattCondIndSta`. No command or enum remapping was made. Status reads use
the same `getHEVStatus` ID arguments as the other profiles (94 enabled, 44
ready, 115 failure).

**TUNE:** no TUNE shortcut on this head unit. The kit's key capture recorded no
key events (`likely_knob=none`), so there is no record of which input device
and key code TUNE uses here. `knob.conf` has no entry for this identity, and
its default device `daudio_wp_daudioplus_neev23_us` isn't among this head
unit's input devices (`daudio_wp_daudioplus_cvev_ca` and its `_can` and `_knob`
devices), so holding TUNE doesn't open Launchpad. The TUNE service only waits
for its device; it never starts conditioning. A report collected while holding
TUNE would let a later change add an exact-identity `knob.conf` entry.
**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. The timeout and warm threshold
are keyed on device, and this device isn't the US EV6 one: the pending timeout
is the two minutes every new port uses, and the warm notice uses 21°C / 70°F
(the US EV6 device uses five minutes and 20°C / 68°F).

No report, firmware, raw logs, or disassembly are included.

### EV6 CA 260507 profile

Vehicle: **CA 2022 Kia EV6 GT-Line**
([port request #85](../../issues/85)), the first Canadian-market EV6 head unit in
this project.

The profile requires Android API 19, device `wp_daudioplus_cvev_ca`, and
`ro.build.product=CVEV.CAN.0000.V015.012.260507` (build `KVT49L`; the settings
screen shows `ro.build.product3`, `CV_E.CAN.S5W_M.V015.012.260507`, and
`ro.build.product2` is `CVEV.CAN.S5W_M.V015.012.260507`). A read-only porting
kit report (kit 2.0.0) collected on 2026-12-04 found both framework files
byte-identical to the EV6 US 260507 profile above
(`b9e7e02b…662774a` and `8af745b4…f23b8062`), so it requires those same two
fingerprints. Only the device and the market in the software string differ from
EV6 US 260507; the software string doesn't unlock the US EV6 device, and the US
EV6 string doesn't unlock this one. The report shows `com.hkmc.micom.hev` /
`com.hkmc.hev.IHEVService` and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService`
present, and every transaction Launchpad uses keeps its code: HEV 3
`getHEVStatus`, 62 `setBattCondEvStation`, 65 `setBattCondRouteDis`, 66
`setBattCondRemainTime`, and BCM 109 `getBattCondIndSta`. No command or enum
remapping was made. Status reads use the same `getHEVStatus` ID arguments as the
other profiles (94 enabled, 44 ready, 115 failure).

**TUNE:** no TUNE shortcut on this head unit. The kit's key capture recorded no
key events (`likely_knob=none`; TUNE wasn't held during the run), so there is
no record of which input device and key code TUNE uses here. `knob.conf` has no
entry for this identity, and its default device
`daudio_wp_daudioplus_neev23_us` isn't among this head unit's input devices
(`daudio_wp_daudioplus_cvev_ca` and its `_can` and `_knob` devices), so holding
TUNE doesn't open Launchpad. The TUNE service only waits for its device; it
never starts conditioning. A report collected while holding TUNE would let a
later change add an exact-identity `knob.conf` entry.
**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. The timeout and warm threshold
are keyed on device, and this device isn't the US EV6 one: the pending timeout
is the two minutes every new port uses, and the warm notice uses 21°C / 70°F
(the US EV6 device uses five minutes and 20°C / 68°F).

No report, firmware, raw logs, or disassembly are included.

### EV6 CA 260206 profile

Vehicle: **CA 2023 Kia EV6 GT-Line 2 AWD**
([port request #66](../../issues/66)); another owner also reported the same
software (`CV_E.CAN.S5W_M.V015.011.260206`) on a **CA 2024 Kia EV6 Land AWD**.

The profile requires Android API 19, device `wp_daudioplus_cvev_ca`, and
`ro.build.product=CVEV.CAN.0000.V015.011.260206` (build `KVT49L`; the settings
screen shows `ro.build.product3`, `CV_E.CAN.S5W_M.V015.011.260206`, and
`ro.build.product2` is `CVEV.CAN.S5W_M.V015.011.260206`), plus both fingerprints
from a read-only porting kit report (kit 2.0.0) collected on 2026-11-19:

| File | SHA-256 |
| --- | --- |
| `/system/framework/automotive.odex` | `347d05034e6b25e38f8d0446a6e9f02f4c8f5b786c09e583a500235613514c18` |
| `/system/framework/automotive-service.odex` | `80bc04d04822464cfedb8878592f04eab8b16351be7aef6c70ff1ec9aa14d021` |

These framework files differ from every other profile's, including the EV6 US
and EV6 KR ones, and no profile accepts another's hashes. This is a separate
device from the US EV6 (`wp_daudioplus_cvev_us`), so the EV6 US checks are
unchanged. The report shows `com.hkmc.micom.hev` / `com.hkmc.hev.IHEVService`
and `com.hkmc.micom.bcm` / `com.hkmc.bcm.IBCMService` present, and every
transaction Launchpad uses keeps its code: HEV 3 `getHEVStatus`, 62
`setBattCondEvStation`, 65 `setBattCondRouteDis`, 66 `setBattCondRemainTime`,
and BCM 109 `getBattCondIndSta`. No command or enum remapping was made. Status
reads use the same `getHEVStatus` ID arguments as the other profiles (94
enabled, 44 ready, 115 failure).

**TUNE:** no TUNE shortcut on this head unit. The kit's key capture recorded no
key events (`likely_knob=none`; TUNE wasn't held during the run), so there is no
record of which input device and key code TUNE uses here. `knob.conf` has no
entry for this identity, and its default device `daudio_wp_daudioplus_neev23_us`
isn't among this head unit's input devices (`daudio_wp_daudioplus_cvev_ca` and
its `_can` and `_knob` devices), so holding TUNE doesn't open Launchpad. The
TUNE service only waits for its device; it never starts conditioning. A report
collected while holding TUNE would let a later change add an exact-identity
`knob.conf` entry.

**Battery temperature:** the report shows `com.hkmc.micom.cluster` /
`com.hkmc.cluster.IClusterService` present with an unchanged contract:
`addNavigationClusterListener` 37, `requestBatteryInfoReq()` 109 and
`removeNavigationClusterListener` 38. Launchpad reads it with the same listener
callback and array layout as the other profiles. The timeout and warm threshold
are keyed on device, and this device isn't the US EV6 one: the pending timeout
is the two minutes every new port uses, and the warm notice uses 21°C / 70°F
(the US EV6 device uses five minutes and 20°C / 68°F).

No report, firmware, raw logs, or disassembly are included.

### Command profile

The Binder argument mapping was derived from the inspected OEM framework and
native navigation implementation, using the public
[gen5w-utils decryption implementation](https://github.com/Helloyunho/gen5w-utils/blob/master/decrypt_navi.py).
Proprietary firmware binaries and disassembly are not included in this repository.
The upstream [CAN reference logs](https://github.com/tylerharvey/Ioniq5_CAN/tree/main/preconditioning_messages)
are corroborating evidence; their bytes are not sent as raw Binder arguments.

- Start: HEV transactions 65(9), 66(18), wait 10 ms, then 62(2,3).
- Maintain: refresh only 65(9), 66(18) every 5 seconds.
- Cancel: stop refreshing, then attempt 65(2047), 66(1023), 62(0,0).
- Station events have an OEM 120 ms reset; command sequences are serialized
  through a 130 ms window.
- The 9 km / 18 minute values are synthetic request metadata, not a heating
  countdown or a changed navigation destination.
- BCM transaction 109 reports the conditioning indicator: 0 Off, 1 Active,
  other values Unknown. The failure field is kept raw; enum meanings are not
  invented.

The app does not transmit raw CAN/UART, write the global conditioning
preference, or coordinate with native navigation in V1. Start requires the
existing enable setting, EV READY, and an Off indicator. The BMS retains control
of temperature, charge, and other operating constraints.

### Session behavior and verification limits

A foreground service owns a requested session after the activity closes. Stop
is available while waiting. Recovery cancels uncertain ownership and never
automatically starts conditioning. The only automatic Start is a schedule the
user armed, sent once through the same checks as the Start button (see
[scheduled preconditioning](TEMPERATURE-AND-TIMEOUT.md#scheduled-preconditioning)). A successful Binder call or elapsed 60–120
seconds does not establish activation; only vehicle feedback can show Active.

The source includes unit tests for the request/feedback distinction, cancellation,
communication failures, recovery, navigation between app pages, favorites,
connection formatting, and TUNE event parsing/hold detection. Emulator tests
and static profile derivation do not establish real battery heating. At source
publication, the NEEV23 US profile had not been verified in a parked car
in this workspace. The later EV6 field observations are scoped separately above.
