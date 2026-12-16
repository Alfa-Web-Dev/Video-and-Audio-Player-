package androidx.media3.exoplayer.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.annotation.BinderThread;

/* JADX INFO: loaded from: classes2.dex */
final class OrientationListener implements SensorEventListener {
    private final float[] angles;
    private final float[] deviceOrientationMatrix4x4;
    private final Display display;
    private final Listener[] listeners;
    private final float[] recenterMatrix4x4;
    private boolean recenterMatrixComputed;
    private final float[] tempMatrix4x4;

    public interface Listener {
        void onOrientationChange(float[] r3, float r4);
    }

    public OrientationListener(Display r3, Listener... r4) {
        this.deviceOrientationMatrix4x4 = new float[16];
        this.tempMatrix4x4 = new float[16];
        this.recenterMatrix4x4 = new float[16];
        this.angles = new float[3];
        this.display = r3;
        this.listeners = r4;
    }

    private float extractRoll(float[] r4) {
        SensorManager.remapCoordinateSystem(r4, 1, 131, this.tempMatrix4x4);
        SensorManager.getOrientation(this.tempMatrix4x4, this.angles);
        return this.angles[2];
    }

    private void notifyListeners(float[] r5, float r6) {
        Listener[] r3 = this.listeners;
        int r4 = r3.length;
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L5;
        r3[r7].onOrientationChange(r5, r6);
        r7 = r7 + 1;
        goto L3
    }

    private void recenter(float[] r10) {
        if (this.recenterMatrixComputed == true) goto L5;
        FrameRotationQueue.computeRecenterMatrix(this.recenterMatrix4x4, r10);
        this.recenterMatrixComputed = true;
    L5:
        float[] r3 = this.tempMatrix4x4;
        System.arraycopy(r10, 0, r3, 0, r3.length);
        Matrix.multiplyMM(r10, 0, this.tempMatrix4x4, 0, this.recenterMatrix4x4, 0);
    }

    private void rotateAroundZ(float[] r5, int r6) {
        if (r6 == 0) goto L16;
        int r3 = 129;
        int r4 = 1;
        if (r6 != 1) goto L6;
        r4 = 129;
        r3 = 2;
    L14:
        float[] r7 = this.tempMatrix4x4;
        System.arraycopy(r5, 0, r7, 0, r7.length);
        SensorManager.remapCoordinateSystem(this.tempMatrix4x4, r3, r4, r5);
        return;
    L6:
        if (r6 != 2) goto L8;
        r4 = 130;
        goto L14
    L8:
        if (r6 != 3) goto L11;
        r3 = 130;
        goto L14
    L11:
        throw new IllegalStateException();
    }

    private static void rotateYtoSky(float[] r6) {
        Matrix.rotateM(r6, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r3, int r4) {
    }

    @Override // android.hardware.SensorEventListener
    @BinderThread
    public void onSensorChanged(SensorEvent r3) {
        SensorManager.getRotationMatrixFromVector(this.deviceOrientationMatrix4x4, r3.values);
        rotateAroundZ(this.deviceOrientationMatrix4x4, this.display.getRotation());
        float r4 = extractRoll(this.deviceOrientationMatrix4x4);
        rotateYtoSky(this.deviceOrientationMatrix4x4);
        recenter(this.deviceOrientationMatrix4x4);
        notifyListeners(this.deviceOrientationMatrix4x4, r4);
    }
}
