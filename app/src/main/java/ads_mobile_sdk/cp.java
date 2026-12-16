package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class cp implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pair f2252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Double f2257j;

    public cp(int r3, boolean r4, boolean r5, int r6, Pair r7, int r8, int r9, float r10, boolean r11, Double r12) {
        this.f2248a = r3;
        this.f2249b = r4;
        this.f2250c = r5;
        this.f2251d = r6;
        this.f2252e = r7;
        this.f2253f = r8;
        this.f2254g = r9;
        this.f2255h = r10;
        this.f2256i = r11;
        this.f2257j = r12;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.audioMode = this.f2248a;
        r3.isMusicActive = this.f2249b;
        r3.isSpeakerPhoneOn = this.f2250c;
        r3.musicVolume = this.f2251d;
        Pair r4 = this.f2252e;
        if (r4 == null) goto L5;
        r3.minMusicVolume = (Integer) r4.j();
        r3.maxMusicVolume = (Integer) r4.k();
    L5:
        r3.ringerMode = this.f2253f;
        r3.ringerVolume = this.f2254g;
        r3.appVolume = this.f2255h;
        r3.isAppMuted = this.f2256i;
        r3.musicVolumePercent = this.f2257j;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof cp) == true) goto L8;
        return false;
    L8:
        cp r6 = (cp) r5;
        if (this.f2248a == r6.f2248a) goto L12;
        return false;
    L12:
        if (this.f2249b == r6.f2249b) goto L15;
        return false;
    L15:
        if (this.f2250c == r6.f2250c) goto L18;
        return false;
    L18:
        if (this.f2251d == r6.f2251d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f2252e, r6.f2252e) == true) goto L24;
        return false;
    L24:
        if (this.f2253f == r6.f2253f) goto L27;
        return false;
    L27:
        if (this.f2254g == r6.f2254g) goto L30;
        return false;
    L30:
        if (Float.compare(this.f2255h, r6.f2255h) == 0) goto L33;
        return false;
    L33:
        if (this.f2256i == r6.f2256i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f2257j, r6.f2257j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int r3 = Integer.hashCode(this.f2248a) * 31;
        boolean r4 = this.f2249b;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.f2250c;
        ?? r9 = r8;
        if (r8 == false) goto L8;
        r9 = 1;
    L8:
        int r10 = b2.a(this.f2251d, (r7 + r9) * 31, 31);
        Pair r11 = this.f2252e;
        int r12 = 0;
        if (r11 != null) goto L11;
        int r13 = 0;
    L12:
        int r14 = (Float.hashCode(this.f2255h) + b2.a(this.f2254g, b2.a(this.f2253f, (r10 + r13) * 31, 31), 31)) * 31;
        boolean r15 = this.f2256i;
        if (r15 == true) goto L16;
        r5 = r15;
    L16:
        int r16 = (r14 + r5) * 31;
        Double r17 = this.f2257j;
        if (r17 == null) goto L21;
        r12 = r17.hashCode();
    L21:
        return r16 + r12;
    L11:
        r13 = r11.hashCode();
        goto L12
    }

    public final String toString() {
        return "AudioSignal(audioMode=" + this.f2248a + ", isMusicActive=" + this.f2249b + ", isSpeakerPhoneOn=" + this.f2250c + ", musicVolume=" + this.f2251d + ", minMaxMusicVolume=" + this.f2252e + ", ringerMode=" + this.f2253f + ", ringerVolume=" + this.f2254g + ", appVolume=" + this.f2255h + ", isAppMuted=" + this.f2256i + ", musicVolumePercent=" + this.f2257j + ")";
    }
}
