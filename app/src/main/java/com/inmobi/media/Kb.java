package com.inmobi.media;

import android.util.Log;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Kb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static byte f46920a;

    public static final void a(byte r4, String r5, String r6) {
        Intrinsics.h(r5, ViewHierarchyConstants.TAG_KEY);
        if (r6 != null) goto L6;
        return;
    L6:
        if (r4 != 1) goto L13;
        byte r7 = f46920a;
        if (2 == r7) goto L11;
        if (1 == r7) goto L11;
        if (3 == r7) goto L11;
        return;
    L11:
        Log.e("[InMobi]", r6);
        return;
    L13:
        if (r4 != 2) goto L19;
        byte r8 = f46920a;
        if (2 == r8) goto L17;
        if (3 == r8) goto L17;
        return;
    L17:
        Log.d("[InMobi]", r6);
        return;
    L19:
        if (r4 != 3) goto L24;
        a(r5, r6);
        return;
    }

    public static void a(String r3, String r4) {
        if (r4.length() <= 4000) goto L6;
        String r5 = r4.substring(0, 4000);
        Intrinsics.g(r5, "substring(...)");
        Log.d(r3, r5);
        String r6 = r4.substring(4000);
        Intrinsics.g(r6, "substring(...)");
        a(r3, r6);
        return;
    L6:
        Log.d(r3, r4);
    }
}
