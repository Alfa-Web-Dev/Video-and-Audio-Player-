package com.vungle.ads.internal.embeddedbrowser;

import com.facebook.internal.AnalyticsEvents;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes6.dex */
public final enum e0 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f80504b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f80505c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e0[] f80506d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80507a;

    static {
        e0 r3 = new e0("TEMPLATE", 0, "template");
        f80504b = r3;
        e0 r4 = new e0(SmartPlaylistEntity.ORIGIN_NATIVE, 1, AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
        f80505c = r4;
        f80506d = new e0[]{r3, r4};
    }

    public e0(String r3, int r4, String r5) {
        super(r3, r4);
        this.f80507a = r5;
    }

    public static e0 valueOf(String r3) {
        return (e0) Enum.valueOf(e0.class, r3);
    }

    public static e0[] values() {
        return (e0[]) f80506d.clone();
    }

    public final String a() {
        return this.f80507a;
    }
}
