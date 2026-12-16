package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class wx3 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f17948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f17949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f17950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f17951e;

    public wx3(boolean r3, Integer r4, Boolean r5, Integer r6, Boolean r7) {
        this.f17947a = r3;
        this.f17948b = r4;
        this.f17949c = r5;
        this.f17950d = r6;
        this.f17951e = r7;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r4) {
        Intrinsics.h(r4, "signals");
        if (this.f17947a == false) goto L15;
        r4.isSwipeableInterstitial = Boolean.TRUE;
        r4.maxScreenHoldDurationSeconds = this.f17948b;
        Boolean r3 = this.f17949c;
        Boolean r5 = null;
        if (r3 != null) goto L7;
    L9:
        r3 = null;
    L10:
        r4.customClickGestureEnabled = r3;
        Integer r6 = this.f17950d;
        r4.customClickGestureDirection = r6;
        if (r6 == null) goto L13;
        r5 = this.f17951e;
    L13:
        r4.customClickGestureAllowTaps = r5;
        return;
    L7:
        if (r3.booleanValue() == false) goto L9;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof wx3) == true) goto L8;
        return false;
    L8:
        wx3 r6 = (wx3) r5;
        if (this.f17947a == r6.f17947a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f17948b, r6.f17948b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f17949c, r6.f17949c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f17950d, r6.f17950d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f17951e, r6.f17951e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public final int hashCode() {
        boolean r3 = this.f17947a;
        ?? r4 = r3;
        if (r3 == false) goto L5;
        r4 = 1;
    L5:
        int r5 = r4 * 31;
        Integer r6 = this.f17948b;
        int r7 = 0;
        if (r6 != null) goto L8;
        int r8 = 0;
    L9:
        int r9 = (r5 + r8) * 31;
        Boolean r10 = this.f17949c;
        if (r10 != null) goto L12;
        int r11 = 0;
    L13:
        int r12 = (r9 + r11) * 31;
        Integer r13 = this.f17950d;
        if (r13 != null) goto L16;
        int r14 = 0;
    L17:
        int r15 = (r12 + r14) * 31;
        Boolean r16 = this.f17951e;
        if (r16 == null) goto L22;
        r7 = r16.hashCode();
    L22:
        return r15 + r7;
    L16:
        r14 = r13.hashCode();
        goto L17
    L12:
        r11 = r10.hashCode();
        goto L13
    L8:
        r8 = r6.hashCode();
        goto L9
    }

    public final String toString() {
        return "SwipeableInterstitialSignal(isSwipeableInterstitial=" + this.f17947a + ", maxScreenHoldDurationSeconds=" + this.f17948b + ", customClickGestureEnabled=" + this.f17949c + ", customClickSwipeGestureDirection=" + this.f17950d + ", customClickSwipeGestureTapsAllowed=" + this.f17951e + ")";
    }
}
