package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class oj1 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11703e;

    public oj1(String r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        this.f11699a = r3;
        this.f11700b = r4;
        this.f11701c = r5;
        this.f11702d = r6;
        this.f11703e = r7;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        String r4 = this.f11699a;
        if (r4 == null) goto L5;
        r3.inspectorExtras = r4;
    L5:
        boolean r5 = this.f11700b;
        r3.testMode = r5 ? 1 : 0;
        boolean r6 = this.f11701c;
        r3.linkedDevice = r6 ? 1 : 0;
        if (r5 == true) goto L11;
        if (r6 == true) goto L11;
        return;
    L11:
        if (this.f11702d == false) goto L14;
        int r7 = 0;
    L15:
        r3.requestServerData = Integer.valueOf(r7);
        r3.shouldCollectAdResponseLogs = Boolean.valueOf(this.f11703e);
        return;
    L14:
        r7 = 1;
        goto L15
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof oj1) == true) goto L8;
        return false;
    L8:
        oj1 r6 = (oj1) r5;
        if (Intrinsics.c(this.f11699a, r6.f11699a) == true) goto L12;
        return false;
    L12:
        if (this.f11700b == r6.f11700b) goto L15;
        return false;
    L15:
        if (this.f11701c == r6.f11701c) goto L18;
        return false;
    L18:
        if (this.f11702d == r6.f11702d) goto L21;
        return false;
    L21:
        if (this.f11703e == r6.f11703e) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        String r3 = this.f11699a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        int r5 = r4 * 31;
        boolean r6 = this.f11700b;
        ?? r7 = 1;
        ?? r8 = r6;
        if (r6 == false) goto L9;
        r8 = 1;
    L9:
        int r9 = (r5 + r8) * 31;
        boolean r10 = this.f11701c;
        ?? r11 = r10;
        if (r10 == false) goto L12;
        r11 = 1;
    L12:
        int r12 = (r9 + r11) * 31;
        boolean r13 = this.f11702d;
        ?? r14 = r13;
        if (r13 == false) goto L15;
        r14 = 1;
    L15:
        int r15 = (r12 + r14) * 31;
        boolean r16 = this.f11703e;
        if (r16 == true) goto L20;
        r7 = r16;
    L20:
        return r15 + r7;
    L5:
        r4 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "InspectorSignal(requestExtras=" + this.f11699a + ", isTestMode=" + this.f11700b + ", isLinkedDevice=" + this.f11701c + ", hasServerData=" + this.f11702d + ", shouldCollectAdResponseLogs=" + this.f11703e + ")";
    }
}
