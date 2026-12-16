package com.malmstein.fenster.helper;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes5.dex */
public class VolumeUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f50617a = false;

    static {
    }

    public static void a(Context r3, boolean r4) {
        if (r3 == null) goto L10;
        AudioManager r5 = (AudioManager) r3.getSystemService("audio");     // Catch: Exception -> L7
        if (r5 == null) goto L11;
        r5.setStreamMute(3, r4);     // Catch: Exception -> L7
        return;
    L11:
        return;
    L12:
        return;
    }
}
