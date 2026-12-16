package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Pm extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ Pm[] f47257b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f47258c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47259a;

    static {
        Pm[] r3 = {new Pm("SHOW_VIDEO", 0, "show"), new Pm("HIDE_VIDEO", 1, "hide"), new Pm("PLAY_VIDEO", 2, CampaignEx.JSON_NATIVE_VIDEO_RESUME), new Pm("PAUSE_VIDEO", 3, CampaignEx.JSON_NATIVE_VIDEO_PAUSE), new Pm("MUTE_VIDEO", 4, CampaignEx.JSON_NATIVE_VIDEO_MUTE), new Pm("UNMUTE_VIDEO", 5, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE), new Pm("SKIP_VIDEO", 6, "skip")};
        f47257b = r3;
        f47258c = EnumEntriesKt.a(r3);
    }

    public Pm(String r3, int r4, String r5) {
        super(r3, r4);
        this.f47259a = r5;
    }

    public static Pm valueOf(String r3) {
        return (Pm) Enum.valueOf(Pm.class, r3);
    }

    public static Pm[] values() {
        return (Pm[]) f47257b.clone();
    }
}
