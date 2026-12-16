package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Na extends Enum {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Na f47133d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Na f47134e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Na f47135f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Na f47136g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Na f47137h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Na f47138i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Na f47139j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ Na[] f47140k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47143c;

    static {
        Na r3 = new Na("LPClickStart", 0, "clickStartCalled", "sdk_click_detected", 0);
        f47133d = r3;
        Na r4 = new Na("LPStartFailed", 1, "landingsStartFailed", "valid_click_failed", 1);
        f47134e = r4;
        Na r5 = new Na("LPStartSuccess", 2, "landingsStartSuccess", "browser_open_success", 2);
        f47135f = r5;
        Na r6 = new Na("LPBrowserOpenFailed", 3, "browserOpenFailed", "browser_open_failed", 2);
        f47136g = r6;
        Na r7 = new Na("LPPageStart", 4, "landingsPageStarted", "on_page_started", 3);
        f47137h = r7;
        Na r8 = new Na("LPCompleteSuccess", 5, "landingsCompleteSuccess", "landing_success", 4);
        f47138i = r8;
        Na r9 = new Na("LPCompleteFailed", 6, "landingsCompleteFailed", "landing_failed", 4);
        f47139j = r9;
        Na[] r10 = {r3, r4, r5, r6, r7, r8, r9};
        f47140k = r10;
        EnumEntriesKt.a(r10);
    }

    public Na(String r3, int r4, String r5, String r6, int r7) {
        super(r3, r4);
        this.f47141a = r5;
        this.f47142b = r6;
        this.f47143c = r7;
    }

    public static Na valueOf(String r3) {
        return (Na) Enum.valueOf(Na.class, r3);
    }

    public static Na[] values() {
        return (Na[]) f47140k.clone();
    }
}
