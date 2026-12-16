package ads_mobile_sdk;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class g34 implements SensorEventListener {
    public g34() {
    }

    public abstract void a(Sensor r3);

    public abstract void a(SensorEvent r3);

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor r3, int r4) {
        a(r3);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent r3) {
        a(r3);
    }
}
