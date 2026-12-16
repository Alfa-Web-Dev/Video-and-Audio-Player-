package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class zzcc implements zzbq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbs f98455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f98456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f98457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f98458d;

    zzcc(zzbs r4, String r5, Object[] r6) {
        this.f98455a = r4;
        this.f98456b = r5;
        this.f98457c = r6;
        char r7 = r5.charAt(0);
        if (r7 >= 55296) goto L6;
        this.f98458d = r7;
        return;
    L6:
        int r8 = r7 & 8191;
        int r3 = 1;
        int r9 = 13;
    L7:
        int r10 = r3 + 1;
        char r11 = r5.charAt(r3);
        if (r11 < 55296) goto L10;
        r8 = r8 | ((r11 & 8191) << r9);
        r9 = r9 + 13;
        r3 = r10;
        goto L7
    L10:
        this.f98458d = r8 | (r11 << r9);
    }

    final String a() {
        return this.f98456b;
    }

    final Object[] b() {
        return this.f98457c;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbq
    public final zzbs zza() {
        return this.f98455a;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbq
    public final boolean zzb() {
        if ((this.f98458d & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbq
    public final int zzc() {
        int r3 = this.f98458d;
        if ((r3 & 1) == 0) goto L7;
        return 1;
    L7:
        if ((r3 & 4) != 4) goto L10;
        return 3;
    L10:
        return 2;
    }
}
