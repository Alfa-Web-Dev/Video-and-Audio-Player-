package com.google.android.play.core.splitinstall.internal;

import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
final class zzc implements zzb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileChannel f34729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34731c;

    public zzc(FileChannel r3, long r4, long r5) {
        this.f34729a = r3;
        this.f34730b = r4;
        this.f34731c = r5;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzb
    public final void a(MessageDigest[] r9, long r10, int r12) {
        MappedByteBuffer r11 = this.f34729a.map(FileChannel.MapMode.READ_ONLY, this.f34730b + r10, r12);
        r11.load();
        int r13 = 0;
    L4:
        if (r13 >= r9.length) goto L6;
        MessageDigest r3 = r9[r13];
        r11.position(0);
        r3.update(r11);
        r13 = r13 + 1;
        goto L4
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzb
    public final long zza() {
        return this.f34731c;
    }
}
