package com.google.android.play.core.splitinstall.internal;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
final class zza implements zzb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f34686a;

    public zza(ByteBuffer r3) {
        this.f34686a = r3.slice();
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzb
    public final void a(MessageDigest[] r3, long r4, int r6) {
        ByteBuffer r5 = this.f34686a;
        monitor-enter(r5);
        int r7 = (int) r4;     // Catch: Throwable -> L10
        this.f34686a.position(r7);     // Catch: Throwable -> L10
        this.f34686a.limit(r7 + r6);     // Catch: Throwable -> L10
        ByteBuffer r8 = this.f34686a.slice();     // Catch: Throwable -> L10
        monitor-exit(r5);     // Catch: Throwable -> L10
        int r9 = r3.length;
        int r10 = 0;
    L7:
        if (r10 >= r9) goto L9;
        MessageDigest r11 = r3[r10];
        r8.position(0);
        r11.update(r8);
        r10 = r10 + 1;
        goto L7
    L9:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzb
    public final long zza() {
        return this.f34686a.capacity();
    }
}
