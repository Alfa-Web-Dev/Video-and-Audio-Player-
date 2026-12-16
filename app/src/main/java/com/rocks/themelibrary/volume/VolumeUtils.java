package com.rocks.themelibrary.volume;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes6.dex */
public class VolumeUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f76686a = false;

    static {
    }

    public static void a(Context r3, boolean r4) {
        if (r3 == null) goto L7;
        AudioManager r5 = (AudioManager) r3.getSystemService("audio");
        if (r5 == null) goto L8;
        r5.setStreamMute(3, r4);
        return;
    L8:
        return;
    }
}
