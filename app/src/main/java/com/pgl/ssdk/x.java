package com.pgl.ssdk;

import android.content.Context;
import android.hardware.camera2.CameraManager;

/* JADX INFO: loaded from: classes5.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f58763a = -1;

    static {
    }

    public static int a(Context r3) {
        int r4 = f58763a;
        if (r4 == (-1)) goto L5;
        return r4;
    L5:
        CameraManager r5 = (CameraManager) r3.getSystemService("camera");
        if (r5 != null) goto L13;
        f58763a = -2;
    L12:
        return f58763a;
    L13:
        f58763a = r5.getCameraIdList().length;     // Catch: Throwable -> L9
    L9:
        f58763a = -1;
        goto L12
    }
}
