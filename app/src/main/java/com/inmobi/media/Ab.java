package com.inmobi.media;

import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import com.google.android.gms.cast.MediaError;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Ab extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ab f46264a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ab f46265b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ab f46266c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ab f46267d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ Ab[] f46268e = null;

    static {
        Ab r3 = new Ab("INFO", 0);
        f46264a = r3;
        Ab r4 = new Ab("DEBUG", 1);
        f46265b = r4;
        Ab r5 = new Ab(MediaError.ERROR_TYPE_ERROR, 2);
        f46266c = r5;
        Ab r6 = new Ab(InMobiNetworkKeys.STATE, 3);
        f46267d = r6;
        Ab[] r7 = {r3, r4, r5, r6};
        f46268e = r7;
        EnumEntriesKt.a(r7);
    }

    public Ab(String r3, int r4) {
        super(r3, r4);
    }

    public static Ab valueOf(String r3) {
        return (Ab) Enum.valueOf(Ab.class, r3);
    }

    public static Ab[] values() {
        return (Ab[]) f46268e.clone();
    }
}
