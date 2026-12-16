package ads_mobile_sdk;

import android.os.Bundle;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes.dex */
public final class f42 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d42 f4308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f4310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Double f4311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public lp1 f4312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public lp1 f4313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public sm1 f4314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f4315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d61 f4316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f4317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c71 f4318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public VideoController f4319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public mj2 f4320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Deferred f4321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f4322p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ip1 f4323q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bundle f4324r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4325s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f4326t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AdChoicesPlacement f4327u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f4328v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public JsonObject f4329w;

    public /* synthetic */ f42() {
        this(-1, null, null, new LinkedHashMap(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, new ArrayList(), null, new Bundle(), 0.0f, null, null, null, null);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f42) == true) goto L8;
        return false;
    L8:
        f42 r6 = (f42) r5;
        if (this.f4307a == r6.f4307a) goto L12;
        return false;
    L12:
        if (this.f4308b == r6.f4308b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f4309c, r6.f4309c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f4310d, r6.f4310d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f4311e, r6.f4311e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f4312f, r6.f4312f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f4313g, r6.f4313g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f4314h, r6.f4314h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f4315i, r6.f4315i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f4316j, r6.f4316j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.f4317k, r6.f4317k) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.f4318l, r6.f4318l) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.f4319m, r6.f4319m) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.f4320n, r6.f4320n) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.f4321o, r6.f4321o) == true) goto L54;
        return false;
    L54:
        if (Intrinsics.c(this.f4322p, r6.f4322p) == true) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.f4323q, r6.f4323q) == true) goto L60;
        return false;
    L60:
        if (Intrinsics.c(this.f4324r, r6.f4324r) == true) goto L63;
        return false;
    L63:
        if (Float.compare(this.f4325s, r6.f4325s) == 0) goto L66;
        return false;
    L66:
        if (Intrinsics.c(this.f4326t, r6.f4326t) == true) goto L69;
        return false;
    L69:
        if (this.f4327u == r6.f4327u) goto L72;
        return false;
    L72:
        if (Intrinsics.c(this.f4328v, r6.f4328v) == true) goto L75;
        return false;
    L75:
        if (Intrinsics.c(this.f4329w, r6.f4329w) == true) goto L77;
        return false;
    L77:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f4307a) * 31;
        d42 r4 = this.f4308b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f4309c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (this.f4310d.hashCode() + ((r7 + r9) * 31)) * 31;
        Double r11 = this.f4311e;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        lp1 r14 = this.f4312f;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        lp1 r17 = this.f4313g;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 + r18) * 31;
        sm1 r20 = this.f4314h;
        if (r20 != null) goto L25;
        int r21 = 0;
    L26:
        int r22 = (this.f4315i.hashCode() + ((r19 + r21) * 31)) * 31;
        d61 r23 = this.f4316j;
        if (r23 != null) goto L29;
        int r24 = 0;
    L30:
        int r25 = (r22 + r24) * 31;
        View r26 = this.f4317k;
        if (r26 != null) goto L33;
        int r27 = 0;
    L34:
        int r28 = (r25 + r27) * 31;
        c71 r29 = this.f4318l;
        if (r29 != null) goto L37;
        int r30 = 0;
    L38:
        int r31 = (r28 + r30) * 31;
        VideoController r32 = this.f4319m;
        if (r32 != null) goto L41;
        int r33 = 0;
    L42:
        int r34 = (r31 + r33) * 31;
        mj2 r35 = this.f4320n;
        if (r35 != null) goto L45;
        int r36 = 0;
    L46:
        int r37 = (r34 + r36) * 31;
        Deferred r38 = this.f4321o;
        if (r38 != null) goto L49;
        int r39 = 0;
    L50:
        int r40 = ke3.a(this.f4322p, (r37 + r39) * 31, 31);
        ip1 r41 = this.f4323q;
        if (r41 != null) goto L53;
        int r42 = 0;
    L54:
        int r43 = (Float.hashCode(this.f4325s) + ((this.f4324r.hashCode() + ((r40 + r42) * 31)) * 31)) * 31;
        View r44 = this.f4326t;
        if (r44 != null) goto L57;
        int r45 = 0;
    L58:
        int r46 = (r43 + r45) * 31;
        AdChoicesPlacement r47 = this.f4327u;
        if (r47 != null) goto L61;
        int r48 = 0;
    L62:
        int r49 = (r46 + r48) * 31;
        String r50 = this.f4328v;
        if (r50 != null) goto L65;
        int r51 = 0;
    L66:
        int r52 = (r49 + r51) * 31;
        JsonObject r53 = this.f4329w;
        if (r53 == null) goto L71;
        r5 = r53.hashCode();
    L71:
        return r52 + r5;
    L65:
        r51 = r50.hashCode();
        goto L66
    L61:
        r48 = r47.hashCode();
        goto L62
    L57:
        r45 = r44.hashCode();
        goto L58
    L53:
        r42 = r41.hashCode();
        goto L54
    L49:
        r39 = r38.hashCode();
        goto L50
    L45:
        r36 = r35.hashCode();
        goto L46
    L41:
        r33 = r32.hashCode();
        goto L42
    L37:
        r30 = r29.hashCode();
        goto L38
    L33:
        r27 = r26.hashCode();
        goto L34
    L29:
        r24 = r23.hashCode();
        goto L30
    L25:
        r21 = r20.hashCode();
        goto L26
    L21:
        r18 = r17.hashCode();
        goto L22
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "NativeAdAssets(templateId=" + this.f4307a + ", nativeAdType=" + this.f4308b + ", customTemplateId=" + this.f4309c + ", stringAssets=" + this.f4310d + ", starRating=" + this.f4311e + ", image=" + this.f4312f + ", icon=" + this.f4313g + ", attributionInfo=" + this.f4314h + ", customImageAssets=" + this.f4315i + ", mediaWebView=" + this.f4316j + ", mediaView=" + this.f4317k + ", gmaWebViewVideoController=" + this.f4318l + ", videoController=" + this.f4319m + ", omidSettings=" + this.f4320n + ", omidDisplayWebView=" + this.f4321o + ", muteThisAdReasons=" + this.f4322p + ", defaultMuteThisAdReason=" + this.f4323q + ", extras=" + this.f4324r + ", mediaContentAspectRatio=" + this.f4325s + ", adChoicesContent=" + this.f4326t + ", pubProvidedAttributionInfoPlacement=" + this.f4327u + ", watermark=" + this.f4328v + ", adSpecificResponseInfoExtras=" + this.f4329w + ")";
    }

    public f42(int r4, d42 r5, String r6, Map r7, Double r8, lp1 r9, lp1 r10, sm1 r11, Map r12, d61 r13, View r14, c71 r15, VideoController r16, mj2 r17, Deferred r18, List r19, ip1 r20, Bundle r21, float r22, View r23, AdChoicesPlacement r24, String r25, JsonObject r26) {
        Intrinsics.h(r7, "stringAssets");
        Intrinsics.h(r12, "customImageAssets");
        Intrinsics.h(r19, "muteThisAdReasons");
        Intrinsics.h(r21, "extras");
        this.f4307a = r4;
        this.f4308b = r5;
        this.f4309c = r6;
        this.f4310d = r7;
        this.f4311e = r8;
        this.f4312f = r9;
        this.f4313g = r10;
        this.f4314h = r11;
        this.f4315i = r12;
        this.f4316j = r13;
        this.f4317k = r14;
        this.f4318l = r15;
        this.f4319m = r16;
        this.f4320n = r17;
        this.f4321o = r18;
        this.f4322p = r19;
        this.f4323q = r20;
        this.f4324r = r21;
        this.f4325s = r22;
        this.f4326t = r23;
        this.f4327u = r24;
        this.f4328v = r25;
        this.f4329w = r26;
    }
}
