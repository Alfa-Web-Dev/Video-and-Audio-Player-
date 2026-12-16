package com.inmobi.media;

import android.app.KeyguardManager;
import android.content.Context;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.PowerManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Rm {
    public static final boolean a(Context r4, boolean r5) {
        Intrinsics.h(r4, "<this>");
        Object r3 = r4.getSystemService("power");
        KeyguardManager r6 = null;
        if ((r3 instanceof PowerManager) == false) goto L5;
        PowerManager r7 = (PowerManager) r3;
    L7:
        if (r7 != null) goto L9;
        return false;
    L9:
        Object r8 = r4.getSystemService("keyguard");
        if ((r8 instanceof KeyguardManager) == false) goto L12;
        r6 = (KeyguardManager) r8;
    L12:
        if (r6 != null) goto L14;
        return false;
    L14:
        boolean r9 = r6.isKeyguardLocked();
        if (r7.isInteractive() == false) goto L20;
        if (r5 == true) goto L18;
        if (r9 == true) goto L20;
        return true;
    L18:
        return true;
    L20:
        return false;
    L5:
        r7 = null;
        goto L7
    }

    public static final MediaPlayer a(Context r3) {
        Intrinsics.h(r3, "context");
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return i0.i4.a(r3);
    L7:
        return new MediaPlayer();
    }

    public static final void a(MediaPlayer r3, Q1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "audioFocusManager");
        if (Build.VERSION.SDK_INT < 26) goto L6;
        r3.setAudioAttributes(r4.f47271d);
        return;
    L6:
        r3.setAudioStreamType(3);
    }
}
