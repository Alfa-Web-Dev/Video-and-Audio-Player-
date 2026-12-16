package androidx.media3.exoplayer.video.spherical;

import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.TimedValueQueue;

/* JADX INFO: loaded from: classes2.dex */
final class FrameRotationQueue {
    private final float[] recenterMatrix;
    private boolean recenterMatrixComputed;
    private final float[] rotationMatrix;
    private final TimedValueQueue<float[]> rotations;

    public FrameRotationQueue() {
        this.recenterMatrix = new float[16];
        this.rotationMatrix = new float[16];
        this.rotations = new TimedValueQueue();
    }

    public static void computeRecenterMatrix(float[] r6, float[] r7) {
        GlUtil.setToIdentity(r6);
        float r3 = r7[10];
        float r4 = r7[8];
        float r5 = (float) Math.sqrt((r3 * r3) + (r4 * r4));
        float r8 = r7[10];
        r6[0] = r8 / r5;
        float r9 = r7[8];
        r6[2] = r9 / r5;
        r6[8] = (-r9) / r5;
        r6[10] = r8 / r5;
    }

    private static void getRotationMatrixFromAngleAxis(float[] r11, float[] r12) {
        float r3 = r12[0];
        float r4 = -r12[1];
        float r13 = -r12[2];
        float r5 = Matrix.length(r3, r4, r13);
        if (r5 == 0.0f) goto L6;
        Matrix.setRotateM(r11, 0, (float) Math.toDegrees(r5), r3 / r5, r4 / r5, r13 / r5);
        return;
    L6:
        GlUtil.setToIdentity(r11);
    }

    public boolean pollRotationMatrix(float[] r8, long r9) {
        float[] r10 = this.rotations.pollFloor(r9);
        if (r10 != null) goto L6;
        return false;
    L6:
        getRotationMatrixFromAngleAxis(this.rotationMatrix, r10);
        if (this.recenterMatrixComputed == true) goto L9;
        computeRecenterMatrix(this.recenterMatrix, this.rotationMatrix);
        this.recenterMatrixComputed = true;
    L9:
        Matrix.multiplyMM(r8, 0, this.recenterMatrix, 0, this.rotationMatrix, 0);
        return true;
    }

    public void reset() {
        this.rotations.clear();
        this.recenterMatrixComputed = false;
    }

    public void setRotation(long r3, float[] r4) {
        this.rotations.add(r3, r4);
    }
}
