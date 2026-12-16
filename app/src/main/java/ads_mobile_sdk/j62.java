package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.VideoOptionsSignal;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j62 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f7570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f7571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f7572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f7573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f7575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f7576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f7577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final VideoOptions f7578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f7579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f7580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Boolean f7581l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f7582m;

    public j62(Integer r3, List r4, List r5, Boolean r6, String r7, Boolean r8, Integer r9, Boolean r10, VideoOptions r11, Boolean r12, Integer r13, Boolean r14, Integer r15) {
        this.f7570a = r3;
        this.f7571b = r4;
        this.f7572c = r5;
        this.f7573d = r6;
        this.f7574e = r7;
        this.f7575f = r8;
        this.f7576g = r9;
        this.f7577h = r10;
        this.f7578i = r11;
        this.f7579j = r12;
        this.f7580k = r13;
        this.f7581l = r14;
        this.f7582m = r15;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r5) {
        Intrinsics.h(r5, "signals");
        r5.nativeVersion = this.f7570a;
        List<String> r3 = this.f7571b;
        if (r3 == null) goto L5;
        r5.nativeTemplates = r3;
    L5:
        r5.nativeCustomTemplates = this.f7572c;
        r5.enableNativeMediaOrientation = this.f7573d;
        r5.nativeMediaOrientation = this.f7574e;
        r5.customMuteThisAdRequested = this.f7575f;
        r5.customClickGestureDirection = this.f7576g;
        r5.customClickGestureAllowTaps = this.f7577h;
        VideoOptions r4 = this.f7578i;
        if (r4 == null) goto L8;
        boolean r6 = r4.c();
        boolean r7 = r4.b();
        VideoOptionsSignal r8 = new VideoOptionsSignal(r6, r4.a(), r7);
    L9:
        r5.videoOptionsSignal = r8;
        r5.isImageLoadingDisabled = this.f7579j;
        r5.adChoicesPlacement = this.f7580k;
        r5.usesMediaView = this.f7581l;
        r5.numberOfAdsRequested = this.f7582m;
        return;
    L8:
        r8 = null;
        goto L9
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof j62) == true) goto L8;
        return false;
    L8:
        j62 r6 = (j62) r5;
        if (Intrinsics.c(this.f7570a, r6.f7570a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f7571b, r6.f7571b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f7572c, r6.f7572c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f7573d, r6.f7573d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f7574e, r6.f7574e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f7575f, r6.f7575f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f7576g, r6.f7576g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f7577h, r6.f7577h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f7578i, r6.f7578i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f7579j, r6.f7579j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.f7580k, r6.f7580k) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.f7581l, r6.f7581l) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.f7582m, r6.f7582m) == true) goto L47;
        return false;
    L47:
        return true;
    }

    public final int hashCode() {
        Integer r3 = this.f7570a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        List r7 = this.f7571b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        List r10 = this.f7572c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Boolean r13 = this.f7573d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.f7574e;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        Boolean r19 = this.f7575f;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        Integer r22 = this.f7576g;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        Boolean r25 = this.f7577h;
        if (r25 != null) goto L33;
        int r26 = 0;
    L34:
        int r27 = (r24 + r26) * 31;
        VideoOptions r28 = this.f7578i;
        if (r28 != null) goto L37;
        int r29 = 0;
    L38:
        int r30 = (r27 + r29) * 31;
        Boolean r31 = this.f7579j;
        if (r31 != null) goto L41;
        int r32 = 0;
    L42:
        int r33 = (r30 + r32) * 31;
        Integer r34 = this.f7580k;
        if (r34 != null) goto L45;
        int r35 = 0;
    L46:
        int r36 = (r33 + r35) * 31;
        Boolean r37 = this.f7581l;
        if (r37 != null) goto L49;
        int r38 = 0;
    L50:
        int r39 = (r36 + r38) * 31;
        Integer r40 = this.f7582m;
        if (r40 == null) goto L55;
        r4 = r40.hashCode();
    L55:
        return r39 + r4;
    L49:
        r38 = r37.hashCode();
        goto L50
    L45:
        r35 = r34.hashCode();
        goto L46
    L41:
        r32 = r31.hashCode();
        goto L42
    L37:
        r29 = r28.hashCode();
        goto L38
    L33:
        r26 = r25.hashCode();
        goto L34
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "NativeAdSignal(nativeVersion=" + this.f7570a + ", nativeTemplateIds=" + this.f7571b + ", nativeCustomTemplates=" + this.f7572c + ", enableNativeMediaOrientation=" + this.f7573d + ", nativeMediaOrientation=" + this.f7574e + ", customMuteThisAdRequested=" + this.f7575f + ", customClickGestureDirection=" + this.f7576g + ", customClickGestureAllowTaps=" + this.f7577h + ", videoOptions=" + this.f7578i + ", isImageLoadingDisabled=" + this.f7579j + ", adChoicesPlacement=" + this.f7580k + ", usesMediaView=" + this.f7581l + ", numberOfAdsRequested=" + this.f7582m + ")";
    }
}
