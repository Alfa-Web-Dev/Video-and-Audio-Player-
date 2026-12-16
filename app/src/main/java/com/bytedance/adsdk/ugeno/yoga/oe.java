package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public class oe extends YogaNodeJNIBase {
    public oe() {
    }

    protected void finalize() throws Throwable {
        mug();     // Catch: Throwable -> L5
        super.finalize();
        return;
    L5:
        th = move-exception;
        super.finalize();
        throw th;
    }

    public void mug() {
        long r3 = this.qam;
        if (r3 == 0) goto L6;
        this.qam = 0;
        YogaNative.jni_YGNodeFinalizeJNI(r3);
        return;
    }
}
