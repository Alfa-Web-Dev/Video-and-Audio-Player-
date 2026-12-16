package ads_mobile_sdk;

import android.hardware.SensorEvent;

/* JADX INFO: loaded from: classes.dex */
public final class hl3 {
    public static final float a(SensorEvent r3) {
        float[] r4 = r3.values;
        float r5 = r4[0];
        float r6 = r5 / 9.80665f;
        float r7 = r4[1] / 9.80665f;
        float r8 = r4[2] / 9.80665f;
        return (float) Math.sqrt((r8 * r8) + ((r7 * r7) + (r6 * r6)));
    }
}
