// SPDX-License-Identifier: GPL-3.0-or-later

package dev.idroid.panel;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/**
 * Twinboot's boot picture: two phones slide in from the sides and settle overlapping, the
 * front one in ECOMHUTSY orange, then it breathes softly while iOS starts. It is a function of
 * the time alone, drawn in its own units around the origin, like the picture it replaces.
 * (iDroid's own robot-and-apple picture is reserved to that project by its TRADEMARKS.md.)
 */
final class BootAnimation {
    /** Seconds until the picture has settled: the splash shows at least this long. */
    static final float INTRO = 2.0f;
    /** Extent of the picture in its own units (used by PanelView to size and centre it). */
    static final float WIDTH = 232, TOP = -150, BOTTOM = 74;

    private static final int WHITE = 0xFFF5F5F7, ORANGE = 0xFFF7941D, NAVY = 0xFF0B1A4A;
    private static final float PHONE_W = 96, PHONE_H = 196, CORNER = 22, STROKE = 9;
    private static final float CENTER_Y = (TOP + BOTTOM) / 2, OFFSET = 34, FROM = 170;
    private static final float TAU = (float) (2 * Math.PI), BREATH = 2.6f;

    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint stroke = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF r = new RectF();

    BootAnimation() {
        fill.setStyle(Paint.Style.FILL);
        stroke.setStyle(Paint.Style.STROKE);
        stroke.setStrokeWidth(STROKE);
    }

    /** Draws the picture at `t` seconds, its origin at (cx, cy), `unit` pixels to a unit. */
    void draw(Canvas c, float cx, float cy, float unit, float t) {
        c.save();
        c.translate(cx, cy);
        c.scale(unit, unit);
        float in = cubicOut(seg(t, 0, 1.1f));
        float breath = t < INTRO ? 0 : 0.5f - 0.5f * (float) Math.cos(TAU * (t - INTRO) / BREATH);
        int alpha = (int) (255 * smooth(seg(t, 0, 0.5f)));
        // The back phone (outline) comes from the left; the front one (orange) from the right.
        phone(c, -OFFSET - (1 - in) * FROM, -6 * in, WHITE, alpha, false);
        phone(c, OFFSET + (1 - in) * FROM, 6 * in, ORANGE, (int) (alpha * (1 - 0.18f * breath)), true);
        c.restore();
    }

    private void phone(Canvas c, float x, float tilt, int color, int alpha, boolean solid) {
        c.save();
        c.rotate(tilt, x, CENTER_Y);
        r.set(x - PHONE_W / 2, CENTER_Y - PHONE_H / 2, x + PHONE_W / 2, CENTER_Y + PHONE_H / 2);
        Paint p = solid ? fill : stroke;
        p.setColor(color);
        p.setAlpha(alpha);
        c.drawRoundRect(r, CORNER, CORNER, p);
        // A small speaker slot at the top of each phone.
        fill.setColor(solid ? NAVY : WHITE);
        fill.setAlpha(alpha);
        r.set(x - 14, CENTER_Y - PHONE_H / 2 + 14, x + 14, CENTER_Y - PHONE_H / 2 + 22);
        c.drawRoundRect(r, 4, 4, fill);
        c.restore();
    }

    private static float seg(float t, float a, float b) { return Math.max(0, Math.min(1, (t - a) / (b - a))); }
    private static float smooth(float x) { return x * x * (3 - 2 * x); }
    private static float cubicOut(float x) { float y = 1 - x; return 1 - y * y * y; }
}
