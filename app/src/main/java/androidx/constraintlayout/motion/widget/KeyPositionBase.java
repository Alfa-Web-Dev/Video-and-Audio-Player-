package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
abstract class KeyPositionBase extends Key {
    protected static final float SELECTION_SLOPE = 20.0f;
    int mCurveFit;

    KeyPositionBase() {
        this.mCurveFit = Key.UNSET;
    }

    abstract void calcPosition(int r3, int r4, float r5, float r6, float r7, float r8);

    @Override // androidx.constraintlayout.motion.widget.Key
    void getAttributeNames(HashSet<String> r3) {
    }

    abstract float getPositionX();

    abstract float getPositionY();

    public abstract boolean intersects(int r3, int r4, RectF r5, RectF r6, float r7, float r8);

    abstract void positionAttributes(View r3, RectF r4, RectF r5, float r6, float r7, String[] r8, float[] r9);
}
