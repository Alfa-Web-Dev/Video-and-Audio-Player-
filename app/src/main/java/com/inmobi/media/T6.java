package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
public abstract class T6 {
    public static final void a(Context r13) {
        Intrinsics.h(r13, "context");
        ConcurrentHashMap r3 = Ea.f46485b;
        Iterator r4 = CollectionsKt.q(new String[]{Da.a("carb_store"), Da.a("aes_key_store"), Da.a("mraid_js_store"), Da.a("omid_js_store"), Da.a("user_info_store"), Da.a("coppa_store"), Da.a("gesture_info_store"), Da.a("display_info_store"), Da.a("unified_id_info_store"), Da.a("app_bundle_store"), Da.a("pub_signals_store"), Da.a("CrashSession-store")}).iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r13.deleteSharedPreferences((String) r4.next());
        goto L4
    }

    public static final void a(File r5) {
        Intrinsics.h(r5, "path");
    L13:
        e = move-exception;
        Intrinsics.g("T6", AbstractID3v1Tag.TAG);
        e.getMessage();
        return;
    L4:
        if (r5.exists() == false) goto L34;
        File[] r3 = r5.listFiles();     // Catch: Exception -> L13
        if (r3 == null) goto L19;
        Iterator r4 = ArrayIteratorKt.a(r3);     // Catch: Exception -> L13
    L9:
        if (r4.hasNext() == false) goto L19;
        File r6 = (File) r4.next();     // Catch: Exception -> L13
        if (r6.isDirectory() == true) goto L12;
        if (r6.delete() == false) goto L9;
        Intrinsics.g("T6", AbstractID3v1Tag.TAG);     // Catch: Exception -> L13
        r6.getName();     // Catch: Exception -> L13
        goto L9
    L12:
        Intrinsics.e(r6);     // Catch: Exception -> L13
        a(r6);     // Catch: Exception -> L13
    L19:
        if (r5.delete() == false) goto L35;
        Intrinsics.g("T6", AbstractID3v1Tag.TAG);     // Catch: Exception -> L13
        r5.getName();     // Catch: Exception -> L13
        return;
    L35:
        return;
    }
}
