package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class MediaStoreSignature implements Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f25567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f25568d;

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r4) {
        r4.update(ByteBuffer.allocate(12).putLong(this.f25567c).putInt(this.f25568d).array());
        r4.update(this.f25566b.getBytes(Key.f24562a));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L20;
        MediaStoreSignature r8 = (MediaStoreSignature) r7;
        if (this.f25567c == r8.f25567c) goto L14;
        return false;
    L14:
        if (this.f25568d == r8.f25568d) goto L17;
        return false;
    L17:
        if (this.f25566b.equals(r8.f25566b) == true) goto L19;
        return false;
    L19:
        return true;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int r3 = this.f25566b.hashCode() * 31;
        long r4 = this.f25567c;
        return ((r3 + ((int) (r4 ^ (r4 >>> 32)))) * 31) + this.f25568d;
    }
}
