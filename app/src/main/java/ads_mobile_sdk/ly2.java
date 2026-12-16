package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final enum ly2 extends Enum {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ly2 f9843c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ly2 f9844d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ly2 f9845e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ly2 f9846f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ly2 f9847g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ly2 f9848h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ ly2[] f9849i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fy2 f9851b;

    static {
        n84[] r3 = n84.f10693a;
        ly2 r4 = new ly2("POLLED_IN_AD_PRELOADED_CALLBACK", 0, "pollAd() was called synchronously inside the onAdPreloaded() callback. Call pollAd from an application or UI event instead.", fy2.f5199b);
        f9843c = r4;
        ly2 r5 = new ly2("STARTED_OR_STOPPED_IN_AD_FAILED_CALLBACK", 1, "startPreload() or stopPreload() was called synchronously inside the onAdFailedToPreload() callback. Zenith automatically manages retries with exponential backoff; do not restart preloading on failure.", fy2.f5201d);
        f9844d = r5;
        ly2 r6 = new ly2("HELD_TOO_LONG_AFTER_POLL", 2, "An ad was polled without being immediately shown. Show polled ads immediately, do not cache a polled ad. If you want to inspect an ad response use the peekAd API instead.", fy2.f5204g);
        f9845e = r6;
        ly2 r7 = new ly2("EXCESSIVE_AVAILABILITY_CHECKS", 3, "Do not call isAdAvailable in a loop. Call isAdAvailable from an application or UI event instead.", fy2.f5202e);
        f9846f = r7;
        ly2 r8 = new ly2("RAPID_REINITIALIZATION", 4, "Frequent start/stop preloading calls detected. Avoid rapid startPreload/stopPreload cycles; initialize preloading once per app lifecycle or user journey.", fy2.f5203f);
        f9847g = r8;
        ly2 r9 = new ly2("EXCESSIVE_BUFFER", 5, "Buffer size exceeds recommended maximum.", fy2.f5200c);
        f9848h = r9;
        ly2[] r10 = {r4, r5, r6, r7, r8, r9};
        f9849i = r10;
        EnumEntriesKt.a(r10);
    }

    public ly2(String r3, int r4, String r5, fy2 r6) {
        n84[] r7 = n84.f10693a;
        super(r3, r4);
        this.f9850a = r5;
        this.f9851b = r6;
    }

    public static ly2[] values() {
        return (ly2[]) f9849i.clone();
    }

    public final String a(String r4, String r5) {
        Intrinsics.h(r4, "preloadId");
        n84[] r3 = n84.f10693a;
        if (r5 == null) goto L5;
        String r6 = " [" + r5 + "]";
    L7:
        return "[GMA Validator WARNING] Violation detected (" + this + ") for preload ID '" + r4 + "': " + this.f9850a + r6;
    L5:
        r6 = "";
        goto L7
    }
}
