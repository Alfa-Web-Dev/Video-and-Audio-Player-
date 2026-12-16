package androidx.constraintlayout.motion.utils;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ViewState {
    public int bottom;
    public int left;
    public int right;
    public float rotation;
    public int top;

    public ViewState() {
    }

    public void getState(View r3) {
        this.left = r3.getLeft();
        this.top = r3.getTop();
        this.right = r3.getRight();
        this.bottom = r3.getBottom();
        this.rotation = r3.getRotation();
    }

    public int height() {
        return this.bottom - this.top;
    }

    public int width() {
        return this.right - this.left;
    }
}
