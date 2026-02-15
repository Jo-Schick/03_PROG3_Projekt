package de.hsos.prog3.habity.util;

import android.content.Context;
import android.util.TypedValue;

public class UiUtil {

    private UiUtil() {
    }

    public static int dp(Context context, int value) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value, context.getResources().getDisplayMetrics());
    }
}
