package com.inmobi.media;

import android.content.Context;
import com.iab.omid.library.inmobi.Omid;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.kf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3039kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f48584a = 0;

    static {
        Intrinsics.g(AbstractC3039kf.class.getSimpleName(), "getSimpleName(...)");
    }

    public static boolean a(Context r3) {
        Intrinsics.h(r3, "applicationContext");
    L8:
        th = move-exception;
        th.getStackTrace();
        return false;
    L4:
        if (Omid.isActive() == true) goto L6;
        Omid.activate(r3);     // Catch: Throwable -> L8
    L6:
        return Omid.isActive();
    }
}
