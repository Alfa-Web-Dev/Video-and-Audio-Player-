package com.vungle.ads.internal.util;

import android.util.Log;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class u {
    public static /* synthetic */ void a(boolean r3) {
        v.f81488a = r3;
    }

    public static void b(String r3, String r4) {
        Intrinsics.h(r3, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        if (v.a() == true) goto L5;
        return;
    L5:
        Intrinsics.h(r4, "<this>");
        Log.e(r3, v.b().m(r4, "xxx.xxx.xxx.xxx"));
    }

    public static void c(String r3, String r4) {
        Intrinsics.h(r3, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        if (v.a() == true) goto L5;
        return;
    L5:
        Intrinsics.h(r4, "<this>");
        Log.w(r3, v.b().m(r4, "xxx.xxx.xxx.xxx"));
    }

    public static int a(String r3, String r4) {
        Intrinsics.h(r3, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        if (v.a() == true) goto L6;
        return -1;
    L6:
        Intrinsics.h(r4, "<this>");
        return Log.d(r3, v.b().m(r4, "xxx.xxx.xxx.xxx"));
    }

    public static void a(String r3, String r4, Throwable r5) {
        Intrinsics.h(r3, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r5, "throwable");
        if (v.a() == true) goto L5;
        return;
    L5:
        StringBuilder r6 = new StringBuilder();
        Intrinsics.h(r4, "<this>");
        r6.append(v.b().m(r4, "xxx.xxx.xxx.xxx"));
        r6.append("; error: ");
        r6.append(r5.getLocalizedMessage());
        Log.e(r3, r6.toString());
    }

    public static void a(String r3, Function0 r4) {
        Intrinsics.h(r3, ViewHierarchyConstants.TAG_KEY);
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        if (v.a() == true) goto L5;
        return;
    L5:
        String r5 = (String) r4.invoke();
        Intrinsics.h(r5, "<this>");
        Log.w(r3, v.b().m(r5, "xxx.xxx.xxx.xxx"));
    }
}
