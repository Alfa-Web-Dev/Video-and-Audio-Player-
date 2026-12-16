package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class EngineKey implements Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f24778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f24781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f24782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Key f24783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f24784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Options f24785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f24786j;

    EngineKey(Object r3, Key r4, int r5, int r6, Map r7, Class r8, Class r9, Options r10) {
        this.f24778b = Preconditions.d(r3);
        this.f24783g = (Key) Preconditions.e(r4, "Signature must not be null");
        this.f24779c = r5;
        this.f24780d = r6;
        this.f24784h = (Map) Preconditions.d(r7);
        this.f24781e = (Class) Preconditions.e(r8, "Resource class must not be null");
        this.f24782f = (Class) Preconditions.e(r9, "Transcode class must not be null");
        this.f24785i = (Options) Preconditions.d(r10);
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r4) {
        if ((r4 instanceof EngineKey) == false) goto L22;
        EngineKey r5 = (EngineKey) r4;
        if (this.f24778b.equals(r5.f24778b) == false) goto L22;
        if (this.f24783g.equals(r5.f24783g) == false) goto L22;
        if (this.f24780d != r5.f24780d) goto L22;
        if (this.f24779c != r5.f24779c) goto L22;
        if (this.f24784h.equals(r5.f24784h) == false) goto L22;
        if (this.f24781e.equals(r5.f24781e) == false) goto L22;
        if (this.f24782f.equals(r5.f24782f) == false) goto L22;
        if (this.f24785i.equals(r5.f24785i) == false) goto L22;
        return true;
    L22:
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f24786j != 0) goto L6;
        int r3 = this.f24778b.hashCode();
        this.f24786j = r3;
        int r4 = (((((r3 * 31) + this.f24783g.hashCode()) * 31) + this.f24779c) * 31) + this.f24780d;
        this.f24786j = r4;
        int r5 = (r4 * 31) + this.f24784h.hashCode();
        this.f24786j = r5;
        int r6 = (r5 * 31) + this.f24781e.hashCode();
        this.f24786j = r6;
        int r7 = (r6 * 31) + this.f24782f.hashCode();
        this.f24786j = r7;
        this.f24786j = (r7 * 31) + this.f24785i.hashCode();
    L6:
        return this.f24786j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f24778b + ", width=" + this.f24779c + ", height=" + this.f24780d + ", resourceClass=" + this.f24781e + ", transcodeClass=" + this.f24782f + ", signature=" + this.f24783g + ", hashCode=" + this.f24786j + ", transformations=" + this.f24784h + ", options=" + this.f24785i + '}';
    }
}
