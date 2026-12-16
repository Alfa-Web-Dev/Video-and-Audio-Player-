package com.malmstein.fenster.cromecast;

import android.database.Cursor;
import com.google.android.gms.cast.MediaQueueItem;

/* JADX INFO: loaded from: classes5.dex */
public final enum CastQueueHolder extends Enum<CastQueueHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CastQueueHolder f50426c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ CastQueueHolder[] f50427d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaQueueItem[] f50428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Cursor f50429b;

    static {
        f50426c = new CastQueueHolder("INSTANCE", 0);
        f50427d = d();
    }

    private CastQueueHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ CastQueueHolder[] d() {
        return new CastQueueHolder[]{f50426c};
    }

    public static Cursor h() {
        return f50426c.f50429b;
    }

    public static MediaQueueItem[] i() {
        return f50426c.f50428a;
    }

    public static void k(MediaQueueItem[] r3) {
        f50426c.f50428a = r3;
    }

    public static void o(Cursor r3) {
        f50426c.f50429b = r3;
    }

    public static CastQueueHolder valueOf(String r3) {
        return (CastQueueHolder) Enum.valueOf(CastQueueHolder.class, r3);
    }

    public static CastQueueHolder[] values() {
        return (CastQueueHolder[]) f50427d.clone();
    }
}
