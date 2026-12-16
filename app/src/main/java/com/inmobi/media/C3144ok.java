package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: renamed from: com.inmobi.media.ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3144ok {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3050l1 f48914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f48915b;

    public C3144ok(AbstractC3050l1 r3) {
        Intrinsics.h(r3, "timeOutInformer");
        this.f48914a = r3;
        this.f48915b = new HashMap();
    }

    public final boolean a(byte r6, long r7) {
        Intrinsics.g("ok", AbstractID3v1Tag.TAG);
        if (this.f48915b.containsKey(Byte.valueOf(r6)) == false) goto L11;
        a(r6);
    L11:
        Timer r3 = new Timer("ok");     // Catch: InternalError -> L8
        Byte r4 = Byte.valueOf(r6);     // Catch: InternalError -> L8
        this.f48915b.put(r4, r3);     // Catch: InternalError -> L8
        r3.schedule(new C3119nk(this, r6), r7);     // Catch: InternalError -> L8
        return true;
    L8:
        e = move-exception;
        Intrinsics.g("ok", AbstractID3v1Tag.TAG);
        e.toString();
        return false;
    }

    public final void b(final byte r3) {
        new Handler(Looper.getMainLooper()).post(new i0.ga(this, r3));
    }

    public static final void a(C3144ok r3, byte r4) {
        r3.f48914a.a(r4);
    }

    public final void a(byte r3) {
        Intrinsics.g("ok", AbstractID3v1Tag.TAG);
        Timer r4 = (Timer) this.f48915b.get(Byte.valueOf(r3));
        if (r4 == null) goto L6;
        r4.cancel();
        this.f48915b.remove(Byte.valueOf(r3));
        return;
    }
}
