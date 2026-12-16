package com.vungle.ads.internal.embeddedbrowser;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes6.dex */
public final enum e extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f80498b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f80499c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f80500d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f80501e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e[] f80502f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80503a;

    static {
        e r3 = new e("CLICK_URL", 0, CampaignEx.JSON_KEY_CLICK_URL);
        f80498b = r3;
        e r4 = new e("REDIRECT", 1, "redirect");
        f80499c = r4;
        e r5 = new e("USER_TAP", 2, "user_tap");
        f80500d = r5;
        e r6 = new e("CUSTOM_SCHEME", 3, "custom_scheme");
        f80501e = r6;
        f80502f = new e[]{r3, r4, r5, r6};
    }

    public e(String r3, int r4, String r5) {
        super(r3, r4);
        this.f80503a = r5;
    }

    public static e valueOf(String r3) {
        return (e) Enum.valueOf(e.class, r3);
    }

    public static e[] values() {
        return (e[]) f80502f.clone();
    }

    public final String a() {
        return this.f80503a;
    }
}
