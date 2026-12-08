package com.paytondev.launchpad;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

import java.util.List;

/** Session trace of received readings; breaks where polling stopped, never interpolates. */
final class TemperatureChart extends View {
    static final long MIN_SPAN_MS = 5 * 60 * 1000L;
    static final long MAX_PROJECTION_MS = 90 * 60 * 1000L;
    private static final int PROJECTION_STEPS = 24;
    private final Paint line = new Paint(Paint.ANTI_ALIAS_FLAG), fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint dashed = new Paint(Paint.ANTI_ALIAS_FLAG), projectionPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint label = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final float dp;
    private TemperatureHistory.Trace trace = TemperatureHistory.Trace.EMPTY;
    private long now;
    private int thresholdC = BatteryTemperature.EXPECTED_HEATING_THRESHOLD_C;
    private boolean heating;
    private BatteryHeatingModel.Projection projection;
    private BatteryDisplayUnit displayUnit = BatteryDisplayUnit.FAHRENHEIT;
    private Palette palette = Palette.DARK;
    private LanguagePack languagePack;
    void setLanguagePack(LanguagePack value) {
        languagePack = value;
        setContentDescription(tr("chart.description", "Battery temperature this session"));
        invalidate();
    }
    private String tr(String key, String fallback) { return languagePack == null ? fallback : languagePack.text(key, fallback); }

    TemperatureChart(Context context) {
        super(context); dp = context.getResources().getDisplayMetrics().density;
        line.setStyle(Paint.Style.STROKE); line.setStrokeCap(Paint.Cap.ROUND); line.setStrokeJoin(Paint.Join.ROUND);
        dashed.setStyle(Paint.Style.STROKE); dashed.setStrokeWidth(1.5f * dp);
        dashed.setPathEffect(new DashPathEffect(new float[]{4 * dp, 5 * dp}, 0));
        projectionPaint.setStyle(Paint.Style.STROKE); projectionPaint.setStrokeWidth(2.5f * dp);
        projectionPaint.setStrokeCap(Paint.Cap.ROUND); projectionPaint.setStrokeJoin(Paint.Join.ROUND);
        projectionPaint.setPathEffect(new DashPathEffect(new float[]{6 * dp, 5 * dp}, 0));
        label.setTextSize(13 * dp); label.setTypeface(Fonts.get(context, Fonts.Weight.REGULAR));
        setContentDescription("Battery temperature this session");
    }
    void setDisplayUnit(BatteryDisplayUnit value) { if (value != displayUnit) { displayUnit = value; invalidate(); } }
    void setPalette(Palette value) {
        if (value == palette) return;
        palette = value; label.setColor(palette.muted); invalidate();
    }
    /** {@code heating} draws the lowest-pack line amber instead of cold blue. */
    void setTrace(TemperatureHistory.Trace trace, long now, int thresholdC, boolean heating) {
        setTrace(trace, now, thresholdC, heating, null);
    }
    void setTrace(TemperatureHistory.Trace trace, long now, int thresholdC, boolean heating,
                  BatteryHeatingModel.Projection projection) {
        this.trace = trace; this.now = now; this.thresholdC = thresholdC;
        this.heating = heating; this.projection = projection; invalidate();
    }

    /** Visible time span: at least five minutes, at most the history window. */
    static long start(List<TemperatureHistory.Sample> samples, long now) {
        long span = samples.isEmpty() ? MIN_SPAN_MS : now - samples.get(0).at;
        return now - Math.max(MIN_SPAN_MS, Math.min(TemperatureHistory.WINDOW_MS, span));
    }
    /** Right edge of the chart timeline: extends past now when a live warm-up projection is active. */
    static long end(long now, boolean heating, BatteryHeatingModel.Projection projection) {
        if (!heating || projection == null || projection.atTarget || projection.etaMs <= 0L) return now;
        return now + Math.min(projection.etaMs, MAX_PROJECTION_MS);
    }
    /** °C bounds that always include the threshold, padded, spanning at least 10°C. */
    static float[] range(List<TemperatureHistory.Sample> samples, int thresholdC) {
        float lo = thresholdC, hi = lo;
        for (TemperatureHistory.Sample s : samples) {
            lo = Math.min(lo, s.minimumC); hi = Math.max(hi, s.maximumC == null ? s.minimumC : s.maximumC);
        }
        lo -= 2; hi += 2;
        if (hi - lo < 10) { float mid = (lo + hi) / 2; lo = mid - 5; hi = mid + 5; }
        return new float[]{lo, hi};
    }
    static float x(long at, long start, long end, float left, float width) {
        return end <= start ? left + width : left + width * Math.max(0f, Math.min(1f, (at - start) / (float) (end - start)));
    }
    static float y(float celsius, float lo, float hi, float top, float height) {
        return top + height * (1f - Math.max(0f, Math.min(1f, (celsius - lo) / (hi - lo))));
    }

    @Override protected void onDraw(Canvas canvas) {
        fill.setStyle(Paint.Style.FILL); label.setColor(palette.muted); dashed.setColor(palette.faint);
        List<TemperatureHistory.Sample> samples = trace.samples;
        if (samples.isEmpty()) {
            label.setTextAlign(Paint.Align.CENTER); label.setTextSize(17 * dp);
            canvas.drawText(tr("chart.wait", "Waiting for readings"), getWidth() / 2f, getHeight() / 2f + 6 * dp, label);
            label.setTextSize(13 * dp); return;
        }
        float left = 44 * dp, top = 8 * dp, width = getWidth() - left, height = getHeight() - top - 26 * dp;
        float[] range = range(samples, thresholdC);
        long start = start(samples, now);
        long end = end(now, heating, projection);
        boolean projecting = end > now && projection != null;
        label.setTextAlign(Paint.Align.RIGHT);
        line.setStrokeWidth(dp); line.setColor(palette.line);
        for (float c : range) {
            float yy = y(c, range[0], range[1], top, height);
            canvas.drawLine(left, yy, left + width, yy, line);
            canvas.drawText(displayUnit.format(c), left - 8 * dp, yy + 5 * dp, label);
        }
        float threshold = y(thresholdC, range[0], range[1], top, height);
        path.reset(); path.moveTo(left, threshold); path.lineTo(left + width, threshold);
        canvas.drawPath(path, dashed);
        label.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText(tr("chart.warm", "Warm at ") + displayUnit.format(thresholdC), left + width, threshold - 6 * dp, label);

        // The session marker's label sits in the time axis row, replacing an end label it would hit.
        float axis = top + height + 20 * dp, sx = -1, nx = -1;
        if (trace.sessionStart >= 0 && trace.sessionStart >= start) {
            sx = x(trace.sessionStart, start, end, left, width);
            line.setColor(palette.muted); line.setStrokeWidth(1.5f * dp);
            canvas.drawLine(sx, top, sx, top + height + 6 * dp, line);
            label.setTextAlign(Paint.Align.CENTER); label.setColor(palette.ink);
            canvas.drawText(tr("chart.start", "Start"), Math.max(left + 18 * dp, Math.min(left + width - 18 * dp, sx)), axis, label);
            label.setColor(palette.muted);
        }
        if (projecting) {
            nx = x(now, start, end, left, width);
            line.setColor(palette.line); line.setStrokeWidth(1.25f * dp);
            canvas.drawLine(nx, top, nx, top + height + 6 * dp, line);
        }
        trace(canvas, samples, true, range, start, end, left, top, width, height);
        trace(canvas, samples, false, range, start, end, left, top, width, height);
        if (projecting) {
            drawProjection(canvas, samples.get(samples.size() - 1), projection, range, start, end, left, top, width, height);
        }
        label.setTextAlign(Paint.Align.LEFT);
        if ((sx < 0 || sx > left + 90 * dp) && (nx < 0 || nx > left + 75 * dp))
            canvas.drawText("−" + Math.round((now - start) / 60000f) + tr("chart.minutes", " min"), left, axis, label);
        if (projecting) {
            if (sx < 0 || Math.abs(nx - sx) > 54 * dp) {
                label.setTextAlign(Paint.Align.CENTER);
                canvas.drawText(tr("chart.now", "Now"), Math.max(left + 18 * dp, Math.min(left + width - 48 * dp, nx)), axis, label);
            }
            long shownMin = Math.max(1L, Math.round((end - now) / 60000.0));
            label.setTextAlign(Paint.Align.RIGHT);
            label.setColor(palette.warm);
            canvas.drawText("+" + shownMin + tr("chart.minutes", " min"), left + width, axis, label);
            label.setColor(palette.muted);
        } else {
            label.setTextAlign(Paint.Align.RIGHT);
            if (sx < 0 || sx < left + width - 70 * dp) canvas.drawText(tr("chart.now", "Now"), left + width, axis, label);
        }
    }
    private void drawProjection(Canvas canvas, TemperatureHistory.Sample latest, BatteryHeatingModel.Projection proj,
                                float[] range, long start, long end, float left, float top, float width, float height) {
        projectionPaint.setColor(palette.warm);
        projectionPaint.setAlpha(210);
        path.reset();
        float startX = x(latest.at, start, end, left, width);
        float startY = y(latest.minimumC, range[0], range[1], top, height);
        path.moveTo(startX, startY);
        float nowX = x(now, start, end, left, width);
        float nowY = y((float) proj.startTempC, range[0], range[1], top, height);
        if (now > latest.at) path.lineTo(nowX, nowY);
        double horizonMin = (end - now) / 60000.0;
        double lastX = nowX, lastY = nowY;
        for (int i = 1; i <= PROJECTION_STEPS; i++) {
            double aheadMin = horizonMin * i / PROJECTION_STEPS;
            double tempC = Math.min(thresholdC, BatteryHeatingModel.projectC(
                proj.startTempC, proj.outsideC, proj.r0, proj.loopWarmth, aheadMin));
            long at = now + Math.round(aheadMin * 60000.0);
            float px = x(at, start, end, left, width);
            float py = y((float) tempC, range[0], range[1], top, height);
            path.lineTo(px, py);
            lastX = px; lastY = py;
        }
        canvas.drawPath(path, projectionPaint);
        projectionPaint.setAlpha(255);
        // Hollow target ring where the projection meets the warm threshold.
        if (now + proj.etaMs <= end + 30_000L) {
            fill.setColor(palette.surface);
            canvas.drawCircle((float) lastX, (float) lastY, 5 * dp, fill);
            line.setColor(palette.warm); line.setStrokeWidth(2.5f * dp);
            canvas.drawCircle((float) lastX, (float) lastY, 5 * dp, line);
        }
    }
    private void trace(Canvas canvas, List<TemperatureHistory.Sample> samples, boolean maximum, float[] range,
                       long start, long end, float left, float top, float width, float height) {
        int color = maximum ? palette.faint : heating ? palette.warm : palette.cold;
        line.setColor(color); line.setStrokeWidth((maximum ? 2 : 3) * dp); fill.setColor(color);
        path.reset();
        TemperatureHistory.Sample previous = null;
        for (int i = 0; i < samples.size(); i++) {
            TemperatureHistory.Sample s = samples.get(i);
            Integer value = maximum ? s.maximumC : Integer.valueOf(s.minimumC);
            if (value == null || s.at < start) { previous = null; continue; }
            float px = x(s.at, start, end, left, width), py = y(value, range[0], range[1], top, height);
            boolean joined = previous != null && s.at - previous.at <= TemperatureHistory.GAP_MS;
            if (joined) path.lineTo(px, py); else path.moveTo(px, py);
            TemperatureHistory.Sample next = i + 1 < samples.size() ? samples.get(i + 1) : null;
            boolean isolated = !joined && (next == null || next.at - s.at > TemperatureHistory.GAP_MS
                || (maximum && next.maximumC == null));
            if (isolated || next == null) canvas.drawCircle(px, py, (maximum ? 3 : 4.5f) * dp, fill);
            previous = s;
        }
        canvas.drawPath(path, line);
    }
}
