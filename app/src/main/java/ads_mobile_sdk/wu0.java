package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class wu0 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17893e;

    public wu0(String r3, String r4, String r5, String r6, boolean r7) {
        this.f17889a = r3;
        this.f17890b = r4;
        this.f17891c = r5;
        this.f17892d = r6;
        this.f17893e = r7;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        if (this.f17893e == false) goto L16;
        String r4 = this.f17889a;
        String r5 = "";
        if (r4 != null) goto L7;
        r4 = "";
    L7:
        r3.gmpAppId = r4;
        String r6 = this.f17890b;
        if (r6 != null) goto L10;
        r6 = "";
    L10:
        r3.appInstanceId = r6;
        String r7 = this.f17891c;
        if (r7 == null) goto L14;
        r5 = r7;
    L14:
        r3.adEventId = r5;
        r3.appIdOrigin = this.f17892d;
        return;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof wu0) == true) goto L8;
        return false;
    L8:
        wu0 r6 = (wu0) r5;
        if (Intrinsics.c(this.f17889a, r6.f17889a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f17890b, r6.f17890b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f17891c, r6.f17891c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f17892d, r6.f17892d) == true) goto L21;
        return false;
    L21:
        if (this.f17893e == r6.f17893e) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final int hashCode() {
        String r3 = this.f17889a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f17890b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f17891c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.f17892d;
        if (r13 == null) goto L18;
        r4 = r13.hashCode();
    L18:
        int r14 = (r12 + r4) * 31;
        boolean r15 = this.f17893e;
        ?? r16 = r15;
        if (r15 == false) goto L22;
        r16 = 1;
    L22:
        return r14 + r16;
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
        return "FirebaseAnalyticsSignal(firebaseAppId=" + this.f17889a + ", firebaseAppInstanceId=" + this.f17890b + ", firebaseAdEventId=" + this.f17891c + ", firebaseAppIdOrigin=" + this.f17892d + ", isFirebaseIntegrationEnabled=" + this.f17893e + ")";
    }
}
