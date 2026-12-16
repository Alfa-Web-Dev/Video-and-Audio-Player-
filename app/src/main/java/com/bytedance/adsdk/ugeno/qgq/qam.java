package com.bytedance.adsdk.ugeno.qgq;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class qam {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qgq.qam$qam, reason: collision with other inner class name */
    public static class C0046qam {
        public float[] lej;
        public int[] nf;
        public GradientDrawable.Orientation qam;

        public C0046qam() {
        }
    }

    public static boolean lej(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return false;
    L6:
        if (r3.startsWith("linear-gradient") == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static C0046qam nf(String r13) {
    L23:
        return null;
    L4:
        if (TextUtils.isEmpty(r13) == false) goto L6;
        return null;
    L6:
        String r14 = r13.substring(r13.indexOf("(") + 1, r13.lastIndexOf(")"));     // Catch: Throwable -> L23
        if (TextUtils.isEmpty(r14) == false) goto L9;
        return null;
    L9:
        int r3 = qam(r14, '%');     // Catch: Throwable -> L23
        int r4 = r14.indexOf(",");     // Catch: Throwable -> L23
        String r6 = r14.substring(0, r4);     // Catch: Throwable -> L23
        C0046qam r7 = new C0046qam();     // Catch: Throwable -> L23
        r7.qam = sh(r6);     // Catch: Throwable -> L23
        String r15 = r14.substring(r4 + 1);     // Catch: Throwable -> L23
        int[] r5 = new int[r3];     // Catch: Throwable -> L23
        float[] r8 = new float[r3];     // Catch: Throwable -> L23
        int r9 = 0;
    L10:
        if (r9 >= r3) goto L19;
        int r10 = r15.indexOf("%");     // Catch: Throwable -> L23
        String r11 = r15.substring(0, r10 + 1).trim();     // Catch: Throwable -> L23
        if (r11.contains("rgba") == false) goto L14;
        int r12 = r11.indexOf(")");     // Catch: Throwable -> L23
    L15:
        int r16 = r12 + 1;     // Catch: Throwable -> L23
        r5[r9] = qam(r11.substring(0, r16).trim());     // Catch: Throwable -> L23
        r8[r9] = lej.qam(r11.substring(r16, r11.indexOf("%")).trim(), 0.0f) / 100.0f;     // Catch: Throwable -> L23
        int r17 = r10 + 2;     // Catch: Throwable -> L23
        if (r15.length() <= r17) goto L19;
        r15 = r15.substring(r17);     // Catch: Throwable -> L23
        r9 = r9 + 1;     // Catch: Throwable -> L23
        goto L10
    L14:
        r12 = r11.indexOf(" ");     // Catch: Throwable -> L23
    L19:
        if (r3 >= 2) goto L21;
        return null;
    L21:
        r7.nf = r5;     // Catch: Throwable -> L23
        r7.lej = r8;     // Catch: Throwable -> L23
        return r7;
    }

    public static int qam(String r3) {
        return qam(r3, ViewCompat.MEASURED_STATE_MASK);
    }

    public static GradientDrawable.Orientation sh(String r3) {
        if (r3.contains("deg") == false) goto L5;
        int r4 = Integer.parseInt(r3.substring(0, r3.length() - 3).trim());     // Catch: Exception -> L28
    L7:
        if (r4 != 90) goto L11;
        return GradientDrawable.Orientation.LEFT_RIGHT;
    L11:
        if (r4 != 180) goto L15;
        return GradientDrawable.Orientation.TOP_BOTTOM;
    L15:
        if (r4 != 270) goto L19;
        return GradientDrawable.Orientation.RIGHT_LEFT;
    L19:
        if (r4 != 135) goto L23;
        return GradientDrawable.Orientation.TL_BR;
    L23:
        if (r4 != 45) goto L27;
        return GradientDrawable.Orientation.BL_TR;
    L27:
        return GradientDrawable.Orientation.BOTTOM_TOP;
    L5:
        r4 = Integer.parseInt(r3);     // Catch: Exception -> L28
        goto L7
    L29:
        return GradientDrawable.Orientation.LEFT_RIGHT;
    }

    public static int qam(String r6, int r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
    L40:
        return r7;
    L6:
        if (r6.equals("transparent") == false) goto L8;
        return 0;
    L8:
        int r4 = 1;
        if (r6.charAt(0) != '#') goto L19;
        if (r6.length() != 4) goto L19;
        StringBuilder r8 = new StringBuilder("#");
        char[] r9 = r6.toCharArray();
    L14:
        if (r4 >= r9.length) goto L17;
        r8.append(r9[r4]);
        r8.append(r9[r4]);
        r4 = r4 + 1;
        goto L14
    L17:
        return Color.parseColor(r8.toString());
    L19:
        if (r6.charAt(0) != '#') goto L25;
        if (r6.length() != 7) goto L25;
        return Color.parseColor(r6);
    L25:
        if (r6.charAt(0) != '#') goto L31;
        if (r6.length() != 9) goto L31;
        return Color.parseColor(r6);
    L31:
        if (r6.startsWith("rgba") == true) goto L34;
        return ViewCompat.MEASURED_STATE_MASK;
    L34:
        String[] r10 = r6.substring(r6.indexOf("(") + 1, r6.indexOf(")")).split(",");
        if (r10 == null) goto L40;
        if (r10.length != 4) goto L40;
        float r11 = Float.parseFloat(r10[0]);
        float r3 = Float.parseFloat(r10[1]);
        float r5 = Float.parseFloat(r10[2]);
        return (((((int) ((Float.parseFloat(r10[3]) * 255.0f) + 0.5f)) << 24) | (((int) r11) << 16)) | (((int) r3) << 8)) | ((int) r5);
    }

    public static int qam(String r3, char r4) {
        int r5 = 0;
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return 0;
    L5:
        int r6 = 0;
    L7:
        if (r5 >= r3.length()) goto L12;
        if (r3.charAt(r5) != r4) goto L11;
        r6 = r6 + 1;
    L11:
        r5 = r5 + 1;
        goto L7
    L12:
        return r6;
    }

    public static int qam(int r3, int r4) {
        if (r4 < 0) goto L5;
        if (r4 > 255) goto L5;
    L7:
        return (r3 & ViewCompat.MEASURED_SIZE_MASK) | (r4 << 24);
    L5:
        Log.e("ColorUtils", "alpha must be between 0 and 255. ");
        r4 = 255;
        goto L7
    }
}
