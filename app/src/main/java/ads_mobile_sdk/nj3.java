package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.SdkEnvironment;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class nj3 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10960g;

    public nj3(String r3, String r4, int r5, String r6, boolean r7, boolean r8, boolean r9) {
        Intrinsics.h(r3, "afmaVersion");
        Intrinsics.h(r4, "additionalCapabilities");
        Intrinsics.h(r6, "externalVersion");
        this.f10954a = r3;
        this.f10955b = r4;
        this.f10956c = r5;
        this.f10957d = r6;
        this.f10958e = r7;
        this.f10959f = r8;
        this.f10960g = r9;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.afmaVersion = this.f10954a;
        r3.isDecagon = true;
        r3.additionalCapabilities = this.f10955b;
        r3.targetApi = Integer.valueOf(this.f10956c);
        r3.granularVersion = this.f10957d;
        SdkEnvironment r4 = r3.sdkEnvironment;
        r4.isInstantApp = Boolean.valueOf(this.f10958e);
        SdkEnvironment r5 = r3.sdkEnvironment;
        r5.isPrivilegedProcess = this.f10959f;
        if (this.f10960g == false) goto L6;
        r3.d();
        return;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof nj3) == true) goto L8;
        return false;
    L8:
        nj3 r6 = (nj3) r5;
        if (Intrinsics.c(this.f10954a, r6.f10954a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f10955b, r6.f10955b) == true) goto L15;
        return false;
    L15:
        if (this.f10956c == r6.f10956c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f10957d, r6.f10957d) == true) goto L21;
        return false;
    L21:
        if (this.f10958e == r6.f10958e) goto L24;
        return false;
    L24:
        if (this.f10959f == r6.f10959f) goto L27;
        return false;
    L27:
        if (this.f10960g == r6.f10960g) goto L29;
        return false;
    L29:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int r3 = bc.a(this.f10957d, b2.a(this.f10956c, bc.a(this.f10955b, this.f10954a.hashCode() * 31, 31), 31), 31);
        boolean r4 = this.f10958e;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.f10959f;
        ?? r9 = r8;
        if (r8 == false) goto L8;
        r9 = 1;
    L8:
        int r10 = (r7 + r9) * 31;
        boolean r11 = this.f10960g;
        if (r11 == true) goto L13;
        r5 = r11;
    L13:
        return r10 + r5;
    }

    public final String toString() {
        return "SdkEnvironmentSignal(afmaVersion=" + this.f10954a + ", additionalCapabilities=" + this.f10955b + ", targetApi=" + this.f10956c + ", externalVersion=" + this.f10957d + ", isInstantApp=" + this.f10958e + ", isPrivilegedProcess=" + this.f10959f + ", isAdapterInitConfigSet=" + this.f10960g + ")";
    }
}
