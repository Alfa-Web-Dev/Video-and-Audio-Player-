package com.bumptech.glide.request.target;

import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class SimpleTarget<Z> extends BaseTarget<Z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25527c;

    public SimpleTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void c(SizeReadyCallback r3) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void j(SizeReadyCallback r3) {
        if (Util.v(this.f25526b, this.f25527c) == false) goto L7;
        r3.d(this.f25526b, this.f25527c);
        return;
    L7:
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f25526b + " and height: " + this.f25527c + ", either provide dimensions in the constructor or call override()");
    }

    public SimpleTarget(int r3, int r4) {
        this.f25526b = r3;
        this.f25527c = r4;
    }
}
