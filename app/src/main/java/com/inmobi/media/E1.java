package com.inmobi.media;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
public abstract class E1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LinkedHashSet f46471a;

    public static void a(boolean r4) {
        if (Ji.f46860a == null) goto L22;
        LinkedHashSet r3 = f46471a;
        if (r3 == null) goto L15;
        Iterator r5 = r3.iterator();
    L9:
        if (r5.hasNext() == false) goto L23;
        ((Sk) r5.next()).getClass();     // Catch: Exception -> L13
        Sk.a(r4);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        Intrinsics.g("E1", AbstractID3v1Tag.TAG);
        e.getMessage();
        goto L9
    L23:
        return;
    L15:
        return;
    }

    public static void b(Context r3) {
        Sk r4 = Yk.f47776c;
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (f46471a != null) goto L10;
        f46471a = new LinkedHashSet();
        Context r5 = r3.getApplicationContext();
        if ((r5 instanceof Application) == false) goto L7;
        Application r6 = (Application) r5;
    L8:
        if (r6 == null) goto L10;
        r6.registerActivityLifecycleCallbacks(new D1(r3));     // Catch: Throwable -> L14
        goto L10
    L7:
        r6 = null;
    L10:
        LinkedHashSet r7 = f46471a;
        if (r7 == null) goto L17;
        r7.add(r4);
        return;
    }

    public static boolean a(Context r3) {
        Object r4 = r3.getSystemService("activity");     // Catch: Exception -> L17
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.ActivityManager");     // Catch: Exception -> L17
        List<ActivityManager.RunningAppProcessInfo> r5 = ((ActivityManager) r4).getRunningAppProcesses();     // Catch: Exception -> L17
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.isEmpty() == true) goto L27;
        String r6 = r3.getPackageName();     // Catch: Exception -> L17
        Iterator<ActivityManager.RunningAppProcessInfo> r7 = r5.iterator();     // Catch: Exception -> L17
    L9:
        if (r7.hasNext() == false) goto L29;
        ActivityManager.RunningAppProcessInfo r8 = r7.next();     // Catch: Exception -> L17
        if (r6.equals(r8.processName) == false) goto L9;
        if (r8.importance != 100) goto L28;
        return true;
    L28:
        return false;
    L29:
        return false;
    L27:
        return false;
    L17:
        e = move-exception;
        Intrinsics.g("E1", AbstractID3v1Tag.TAG);
        e.getMessage();
        return false;
    }
}
