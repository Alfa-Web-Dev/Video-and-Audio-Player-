package com.vungle.ads.internal.presenter;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.n3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f81110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n3 f81111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f81112c;

    public a(b r3, n3 r4) {
        this.f81110a = r3;
        this.f81111b = r4;
    }

    public final void a(String r3, String r4, String r5) {
        Intrinsics.h(r3, CmcdData.STREAMING_FORMAT_SS);
        boolean r6 = com.vungle.ads.internal.util.v.f81488a;
        com.vungle.ads.internal.util.u.a("AdEventListener", "s=" + r3 + ", value=" + r4 + ", id=" + r5);
        switch(r3.hashCode()) {
            case -1912374177: goto L42;
            case -1627831289: goto L35;
            case 100571: goto L28;
            case 3417674: goto L13;
            case 109757538: goto L6;
            default: goto L64;
        };
    L64:
        return;
    L6:
        if (r3.equals("start") == false) goto L65;
        b r7 = this.f81110a;
        if (r7 == null) goto L54;
        r7.onAdStart(r5);
        return;
    L54:
        return;
    L65:
        return;
    L13:
        if (r3.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN) == true) goto L16;
        return;
    L16:
        if (Intrinsics.c(r4, "adClick") == false) goto L22;
        b r8 = this.f81110a;
        if (r8 == null) goto L55;
        r8.onAdClick(r5);
        return;
    L55:
        return;
    L22:
        if (Intrinsics.c(r4, "adLeftApplication") == false) goto L56;
        b r9 = this.f81110a;
        if (r9 == null) goto L57;
        r9.onAdLeftApplication(r5);
        return;
    L57:
        return;
    L56:
        return;
    L28:
        if (r3.equals("end") == false) goto L67;
        b r10 = this.f81110a;
        if (r10 == null) goto L58;
        r10.onAdEnd(r5);
        return;
    L58:
        return;
    L67:
        return;
    L35:
        if (r3.equals("adViewed") == false) goto L68;
        b r11 = this.f81110a;
        if (r11 == null) goto L59;
        r11.onAdImpression(r5);
        return;
    L59:
        return;
    L68:
        return;
    L42:
        if (r3.equals("successfulView") == false) goto L69;
        n3 r12 = this.f81111b;
        if (r12 != null) goto L47;
        return;
    L47:
        if (r12.j() == true) goto L49;
        return;
    L49:
        if (this.f81112c == true) goto L62;
        this.f81112c = true;
        b r13 = this.f81110a;
        if (r13 == null) goto L63;
        r13.onAdRewarded(r5);
        return;
    L63:
        return;
    L62:
        return;
    }

    public final void a(VungleError r3, String r4) {
        Intrinsics.h(r3, "error");
        b r5 = this.f81110a;
        if (r5 == null) goto L6;
        r5.onFailure(r3);
        boolean r6 = com.vungle.ads.internal.util.v.f81488a;
        com.vungle.ads.internal.util.u.a("AdEventListener", "AdEventListener#PlayAdCallback " + r4, r3);
        return;
    }
}
