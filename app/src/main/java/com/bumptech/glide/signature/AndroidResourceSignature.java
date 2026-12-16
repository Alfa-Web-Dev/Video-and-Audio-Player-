package com.bumptech.glide.signature;

import android.content.Context;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class AndroidResourceSignature implements Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f25563c;

    private AndroidResourceSignature(int r3, Key r4) {
        this.f25562b = r3;
        this.f25563c = r4;
    }

    public static Key c(Context r3) {
        Key r4 = ApplicationVersionSignature.c(r3);
        return new AndroidResourceSignature(r3.getResources().getConfiguration().uiMode & 48, r4);
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        this.f25563c.b(r3);
        r3.update(ByteBuffer.allocate(4).putInt(this.f25562b).array());
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r4) {
        if ((r4 instanceof AndroidResourceSignature) == false) goto L10;
        AndroidResourceSignature r5 = (AndroidResourceSignature) r4;
        if (this.f25562b != r5.f25562b) goto L10;
        if (this.f25563c.equals(r5.f25563c) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.q(this.f25563c, this.f25562b);
    }
}
