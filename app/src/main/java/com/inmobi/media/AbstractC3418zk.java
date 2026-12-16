package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: renamed from: com.inmobi.media.zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3418zk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C3249t1 f49772a;

    public static void a() {
        c();     // Catch: Exception -> L4
        b();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Intrinsics.g("zk", AbstractID3v1Tag.TAG);
        e.getMessage();
    }

    public static void b() {
        C3249t1 r3 = f49772a;     // Catch: Exception -> L9
        if (r3 == null) goto L11;
        String r4 = r3.f49273b;     // Catch: Exception -> L9
        if (r4 == null) goto L16;
        Intrinsics.g("zk", AbstractID3v1Tag.TAG);     // Catch: Exception -> L9
        Kb.a((byte) 2, "zk", "Publisher device Id is " + r4);     // Catch: Exception -> L9
        return;
    L16:
        return;
    L11:
        return;
    L9:
        e = move-exception;
        Intrinsics.g("zk", AbstractID3v1Tag.TAG);
        e.getMessage();
    }

    public static void c() {
        Context r3 = Ji.f46860a;     // Catch: Exception -> L26
        if (r3 == null) goto L36;
        C3249t1 r4 = new C3249t1();     // Catch: Exception -> L26
        Reflection.b(AdvertisingIdClient.class).r();     // Catch: Exception -> L26 NoClassDefFoundError -> L29
        AdvertisingIdClient.Info r5 = AdvertisingIdClient.getAdvertisingIdInfo(r3);     // Catch: Exception -> L10
        Intrinsics.g(r5, "getAdvertisingIdInfo(...)");     // Catch: Exception -> L10
        r4.f49273b = r5.getId();     // Catch: Exception -> L10
        r4.a(r5.isLimitAdTrackingEnabled());     // Catch: Exception -> L10
        f49772a = r4;     // Catch: Exception -> L10
        Boolean r6 = Tg.f47474b;     // Catch: Exception -> L10
        if (r6 == null) goto L12;
        boolean r7 = r6.booleanValue();     // Catch: Exception -> L10
    L18:
        boolean r8 = r7;
    L19:
        if (r8 == false) goto L37;
        C3249t1 r9 = f49772a;     // Catch: Exception -> L10
        if (r9 == null) goto L38;
        r9.f49273b = null;     // Catch: Exception -> L10
        return;
    L38:
        return;
    L37:
        return;
    L12:
        Context r10 = Ji.f46860a;     // Catch: Exception -> L10
        r8 = false;
        if (r10 == null) goto L15;
        ConcurrentHashMap r11 = Ea.f46485b;     // Catch: Exception -> L10
        Ea r12 = Da.a(r10, "user_info_store");     // Catch: Exception -> L10
        Intrinsics.h("user_age_restricted", "key");     // Catch: Exception -> L10
        Tg.f47474b = Boolean.valueOf(r12.f46486a.getBoolean("user_age_restricted", false));     // Catch: Exception -> L10
    L15:
        Boolean r13 = Tg.f47474b;     // Catch: Exception -> L10
        if (r13 == null) goto L19;
        r7 = r13.booleanValue();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Intrinsics.g("zk", AbstractID3v1Tag.TAG);     // Catch: Exception -> L26
        e.getMessage();     // Catch: Exception -> L26
        return;
    L40:
        return;
    L36:
        return;
    L26:
        e = move-exception;
        Intrinsics.g("zk", AbstractID3v1Tag.TAG);
        e.getMessage();
    }

    public static final void d() {
        c();
    }

    public static void a(boolean r3) {
        C3249t1 r4 = f49772a;
        if (r4 == null) goto L13;
        if (r3 == false) goto L9;
        r4.f49273b = null;
        return;
    L9:
        if (r4.f49273b != null) goto L12;
        Runnable r5 = new i0.jd();
        Context r6 = Ji.f46860a;
        Intrinsics.h(r5, "runnable");
        Ji.f46866g.submit(r5);
        return;
    L12:
        return;
    }
}
