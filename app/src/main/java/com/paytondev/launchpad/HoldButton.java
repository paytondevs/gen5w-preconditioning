package com.paytondev.launchpad;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/**
 * Button that behaves normally when enabled, or requires a continuous 3-second press-and-hold
 * with a live fill sweep and countdown when placed in hold-only mode.
 */
final class HoldButton extends TextView {
    static final long HOLD_DURATION_MS = 3000L;

    interface CountdownFormatter {
        String format(int seconds);
    }

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF bounds = new RectF();
    private final float dp;
    private boolean holdMode;
    private boolean holding;
    private boolean holdCompleted;
    private long holdDownAt = -1;
    private float restingAlpha = 1f;
    private int fillTint, barColor, cornerRadiusPx;
    private int restingTextColor, holdingTextColor;
    private CharSequence restingLabel = "";
    private CountdownFormatter formatter;
    private Runnable onHoldComplete;
    private Runnable onShortTap;

    private final Runnable tickCountdown = new Runnable() {
        @Override public void run() {
            if (!holding || holdDownAt < 0) return;
            long now = SystemClock.uptimeMillis();
            if (now - holdDownAt >= HOLD_DURATION_MS) {
                finishHold();
                return;
            }
            updateHoldLabel(now);
            postDelayed(this, 100);
        }
    };

    HoldButton(Context context) {
        super(context);
        dp = context.getResources().getDisplayMetrics().density;
        cornerRadiusPx = Math.round(12 * dp);
    }

    static float progress(long downAt, long now) {
        if (downAt < 0 || now <= downAt) return 0f;
        return Math.min(1f, (float) (now - downAt) / HOLD_DURATION_MS);
    }

    static int remainingSeconds(long downAt, long now) {
        if (downAt < 0) return (int) (HOLD_DURATION_MS / 1000L);
        long remaining = HOLD_DURATION_MS - Math.max(0L, now - downAt);
        return remaining <= 0 ? 0 : (int) ((remaining + 999L) / 1000L);
    }

    void setHoldStyle(int fillTint, int barColor, int cornerRadiusPx, int restingTextColor, int holdingTextColor) {
        this.fillTint = fillTint;
        this.barColor = barColor;
        this.cornerRadiusPx = cornerRadiusPx;
        this.restingTextColor = restingTextColor;
        this.holdingTextColor = holdingTextColor;
        if (!holding && holdMode && restingTextColor != 0) setTextColor(restingTextColor);
        invalidate();
    }

    void setCountdownFormatter(CountdownFormatter formatter) { this.formatter = formatter; }
    void setOnHoldComplete(Runnable action) { this.onHoldComplete = action; }
    void setOnShortTap(Runnable action) { this.onShortTap = action; }

    void setRestingLabel(CharSequence label) {
        this.restingLabel = label == null ? "" : label;
        if (!holding) setText(this.restingLabel);
    }

    void setHoldMode(boolean enabled, float restingAlpha) {
        this.restingAlpha = restingAlpha;
        if (this.holdMode == enabled) {
            if (!holding && enabled) setAlpha(restingAlpha);
            return;
        }
        cancelHold();
        this.holdMode = enabled;
        if (enabled) {
            setAlpha(restingAlpha);
            if (restingTextColor != 0) setTextColor(restingTextColor);
        }
    }

    boolean isHoldMode() { return holdMode; }
    boolean isHolding() { return holding; }

    void cancelHold() {
        removeCallbacks(tickCountdown);
        boolean wasHolding = holding;
        holding = false;
        holdDownAt = -1;
        if (wasHolding) {
            setPressed(false);
            if (holdMode) {
                setAlpha(restingAlpha);
                if (restingTextColor != 0) setTextColor(restingTextColor);
            }
            setText(restingLabel);
            invalidate();
        }
    }

    private void updateHoldLabel(long now) {
        int seconds = Math.max(1, remainingSeconds(holdDownAt, now));
        setText(formatter != null ? formatter.format(seconds) : "Hold · " + seconds + "s");
    }

    private void finishHold() {
        removeCallbacks(tickCountdown);
        holding = false;
        holdCompleted = true;
        holdDownAt = -1;
        setPressed(false);
        if (holdMode) {
            setAlpha(restingAlpha);
            if (restingTextColor != 0) setTextColor(restingTextColor);
        }
        setText(restingLabel);
        invalidate();
        performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
        if (onHoldComplete != null) onHoldComplete.run();
    }

    private boolean inside(float x, float y) {
        float slop = 8f * dp;
        return x >= -slop && x <= getWidth() + slop && y >= -slop && y <= getHeight() + slop;
    }

    @Override public boolean onTouchEvent(MotionEvent event) {
        if (!holdMode || !isEnabled()) return super.onTouchEvent(event);
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                holdCompleted = false;
                holding = true;
                holdDownAt = SystemClock.uptimeMillis();
                setPressed(true);
                setAlpha(1f);
                if (holdingTextColor != 0) setTextColor(holdingTextColor);
                updateHoldLabel(holdDownAt);
                removeCallbacks(tickCountdown);
                postDelayed(tickCountdown, 100);
                invalidate();
                return true;
            case MotionEvent.ACTION_MOVE:
                if (holding && !inside(event.getX(), event.getY())) cancelHold();
                return true;
            case MotionEvent.ACTION_UP:
                boolean wasHolding = holding;
                boolean within = inside(event.getX(), event.getY());
                cancelHold();
                if (wasHolding && !holdCompleted && within && onShortTap != null) onShortTap.run();
                return true;
            case MotionEvent.ACTION_CANCEL:
                cancelHold();
                return true;
            default:
                return true;
        }
    }

    @Override protected void onDraw(Canvas canvas) {
        if (holding && holdDownAt >= 0) {
            float fraction = progress(holdDownAt, SystemClock.uptimeMillis());
            if (fraction > 0f) {
                float w = getWidth(), h = getHeight();
                bounds.set(0, 0, w, h);
                canvas.save();
                canvas.clipRect(0, 0, w * fraction, h);
                if (fillTint != 0) {
                    paint.setColor(fillTint);
                    canvas.drawRoundRect(bounds, cornerRadiusPx, cornerRadiusPx, paint);
                }
                if (barColor != 0) {
                    float barH = 4f * dp;
                    canvas.save();
                    canvas.clipRect(0, h - barH, w * fraction, h);
                    paint.setColor(barColor);
                    canvas.drawRoundRect(bounds, cornerRadiusPx, cornerRadiusPx, paint);
                    canvas.restore();
                }
                canvas.restore();
            }
            postInvalidateOnAnimation();
        }
        super.onDraw(canvas);
    }

    @Override protected void onVisibilityChanged(View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        if (visibility != VISIBLE) cancelHold();
    }

    @Override protected void onDetachedFromWindow() {
        cancelHold();
        super.onDetachedFromWindow();
    }
}
