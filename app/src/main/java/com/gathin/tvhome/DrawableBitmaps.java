package com.gathin.tvhome;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/**
 * Bitmap for a drawable resource, rasterising vector drawables (the Android 6 fork replaces the
 * upstream Halloween .webp pictures with vectors, which BitmapFactory cannot decode).
 */
final class DrawableBitmaps {
    private DrawableBitmaps() {}

    static Bitmap decode(Resources res, int id) {
        Drawable d = res.getDrawable(id, null);
        if (d instanceof BitmapDrawable) return ((BitmapDrawable) d).getBitmap();
        int w = Math.max(1, d.getIntrinsicWidth());
        int h = Math.max(1, d.getIntrinsicHeight());
        Bitmap b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(b);
        d.setBounds(0, 0, w, h);
        d.draw(c);
        return b;
    }
}
