package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends SplitInstallSessionState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f34840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f34841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f34842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f34843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final PendingIntent f34844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f34845i;

    zza(int r3, int r4, int r5, long r6, long r7, List r8, List r9, PendingIntent r10, List r11) {
        this.f34837a = r3;
        this.f34838b = r4;
        this.f34839c = r5;
        this.f34840d = r6;
        this.f34841e = r7;
        this.f34842f = r8;
        this.f34843g = r9;
        this.f34844h = r10;
        this.f34845i = r11;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final long a() {
        return this.f34840d;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final int c() {
        return this.f34839c;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof SplitInstallSessionState) == false) goto L47;
        SplitInstallSessionState r9 = (SplitInstallSessionState) r8;
        if (this.f34837a != r9.h()) goto L47;
        if (this.f34838b != r9.i()) goto L47;
        if (this.f34839c != r9.c()) goto L47;
        if (this.f34840d != r9.a()) goto L47;
        if (this.f34841e != r9.j()) goto L47;
        List r3 = this.f34842f;
        if (r3 != null) goto L23;
        if (r9.l() != null) goto L47;
    L24:
        List r4 = this.f34843g;
        if (r4 != null) goto L30;
        if (r9.k() != null) goto L47;
    L31:
        PendingIntent r5 = this.f34844h;
        if (r5 != null) goto L37;
        if (r9.g() != null) goto L47;
    L38:
        List r6 = this.f34845i;
        if (r6 != null) goto L44;
        if (r9.m() != null) goto L47;
    L46:
        return true;
    L44:
        if (r6.equals(r9.m()) == true) goto L46;
    L37:
        if (r5.equals(r9.g()) == false) goto L47;
    L30:
        if (r4.equals(r9.k()) == false) goto L47;
    L23:
        if (r3.equals(r9.l()) == true) goto L24;
    L47:
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final PendingIntent g() {
        return this.f34844h;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final int h() {
        return this.f34837a;
    }

    public final int hashCode() {
        int r3 = ((((this.f34837a ^ 1000003) * 1000003) ^ this.f34838b) * 1000003) ^ this.f34839c;
        long r4 = this.f34840d;
        long r5 = r4 ^ (r4 >>> 32);
        long r6 = this.f34841e;
        long r7 = (r6 >>> 32) ^ r6;
        List r8 = this.f34842f;
        int r9 = 0;
        if (r8 != null) goto L5;
        int r10 = 0;
    L6:
        int r11 = ((((((r3 * 1000003) ^ ((int) r5)) * 1000003) ^ ((int) r7)) * 1000003) ^ r10) * 1000003;
        List r12 = this.f34843g;
        if (r12 != null) goto L9;
        int r13 = 0;
    L10:
        int r14 = (r11 ^ r13) * 1000003;
        PendingIntent r15 = this.f34844h;
        if (r15 != null) goto L13;
        int r16 = 0;
    L14:
        int r17 = (r14 ^ r16) * 1000003;
        List r18 = this.f34845i;
        if (r18 == null) goto L19;
        r9 = r18.hashCode();
    L19:
        return r17 ^ r9;
    L13:
        r16 = r15.hashCode();
        goto L14
    L9:
        r13 = r12.hashCode();
        goto L10
    L5:
        r10 = r8.hashCode();
        goto L6
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final int i() {
        return this.f34838b;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final long j() {
        return this.f34841e;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    final List k() {
        return this.f34843g;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    final List l() {
        return this.f34842f;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    final List m() {
        return this.f34845i;
    }

    public final String toString() {
        return "SplitInstallSessionState{sessionId=" + this.f34837a + ", status=" + this.f34838b + ", errorCode=" + this.f34839c + ", bytesDownloaded=" + this.f34840d + ", totalBytesToDownload=" + this.f34841e + ", moduleNamesNullable=" + String.valueOf(this.f34842f) + ", languagesNullable=" + String.valueOf(this.f34843g) + ", resolutionIntent=" + String.valueOf(this.f34844h) + ", splitFileIntents=" + String.valueOf(this.f34845i) + "}";
    }
}
