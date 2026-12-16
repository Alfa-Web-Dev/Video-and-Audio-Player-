package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hl2 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f6353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6359i;

    public hl2(String r3, String r4, Integer r5, String r6, String r7, String r8, String r9, String r10, String r11) {
        Intrinsics.h(r3, "packageName");
        Intrinsics.h(r9, "appName");
        this.f6351a = r3;
        this.f6352b = r4;
        this.f6353c = r5;
        this.f6354d = r6;
        this.f6355e = r7;
        this.f6356f = r8;
        this.f6357g = r9;
        this.f6358h = r10;
        this.f6359i = r11;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.packageName = this.f6351a;
        r3.versionName = this.f6352b;
        r3.versionCode = this.f6353c;
        r3.displayLabel = this.f6354d;
        r3.installerPackage = this.f6355e;
        r3.initiatorPackage = this.f6356f;
        r3.appName = this.f6357g;
        r3.appWebPropertyCode = this.f6358h;
        r3.applicationCode = this.f6359i;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof hl2) == true) goto L8;
        return false;
    L8:
        hl2 r6 = (hl2) r5;
        if (Intrinsics.c(this.f6351a, r6.f6351a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f6352b, r6.f6352b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f6353c, r6.f6353c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f6354d, r6.f6354d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f6355e, r6.f6355e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f6356f, r6.f6356f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f6357g, r6.f6357g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f6358h, r6.f6358h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f6359i, r6.f6359i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f6351a.hashCode() * 31;
        String r4 = this.f6352b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        Integer r8 = this.f6353c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f6354d;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        String r14 = this.f6355e;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        String r17 = this.f6356f;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = bc.a(this.f6357g, (r16 + r18) * 31, 31);
        String r20 = this.f6358h;
        if (r20 != null) goto L25;
        int r21 = 0;
    L26:
        int r22 = (r19 + r21) * 31;
        String r23 = this.f6359i;
        if (r23 == null) goto L31;
        r5 = r23.hashCode();
    L31:
        return r22 + r5;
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
        return "PackageInfoSignal(packageName=" + this.f6351a + ", versionName=" + this.f6352b + ", versionCode=" + this.f6353c + ", displayLabel=" + this.f6354d + ", installerPackage=" + this.f6355e + ", initiatorPackage=" + this.f6356f + ", appName=" + this.f6357g + ", appWebPropertyCode=" + this.f6358h + ", applicationCode=" + this.f6359i + ")";
    }
}
