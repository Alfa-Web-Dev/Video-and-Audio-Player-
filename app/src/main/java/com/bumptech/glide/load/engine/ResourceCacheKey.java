package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
final class ResourceCacheKey implements Key {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final LruCache f24824j = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayPool f24825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f24826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Key f24827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f24828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f24829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f24830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Options f24831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Transformation f24832i;

    static {
        f24824j = new LruCache(50);
    }

    ResourceCacheKey(ArrayPool r3, Key r4, Key r5, int r6, int r7, Transformation r8, Class r9, Options r10) {
        this.f24825b = r3;
        this.f24826c = r4;
        this.f24827d = r5;
        this.f24828e = r6;
        this.f24829f = r7;
        this.f24832i = r8;
        this.f24830g = r9;
        this.f24831h = r10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private byte[] c() {
        LruCache r3 = f24824j;
        byte[] r4 = (byte[]) r3.h(this.f24830g);
        if (r4 != null) goto L6;
        byte[] r5 = this.f24830g.getName().getBytes(Key.f24562a);
        r3.k(this.f24830g, r5);
        return r5;
    L6:
        return r4;
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r4) {
        byte[] r3 = (byte[]) this.f24825b.d(8, byte[].class);
        ByteBuffer.wrap(r3).putInt(this.f24828e).putInt(this.f24829f).array();
        this.f24827d.b(r4);
        this.f24826c.b(r4);
        r4.update(r3);
        Transformation r5 = this.f24832i;
        if (r5 == null) goto L5;
        r5.b(r4);
    L5:
        this.f24831h.b(r4);
        r4.update(c());
        this.f24825b.put(r3);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r4) {
        if ((r4 instanceof ResourceCacheKey) == false) goto L20;
        ResourceCacheKey r5 = (ResourceCacheKey) r4;
        if (this.f24829f != r5.f24829f) goto L20;
        if (this.f24828e != r5.f24828e) goto L20;
        if (Util.e(this.f24832i, r5.f24832i) == false) goto L20;
        if (this.f24830g.equals(r5.f24830g) == false) goto L20;
        if (this.f24826c.equals(r5.f24826c) == false) goto L20;
        if (this.f24827d.equals(r5.f24827d) == false) goto L20;
        if (this.f24831h.equals(r5.f24831h) == false) goto L20;
        return true;
    L20:
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int r3 = (((((this.f24826c.hashCode() * 31) + this.f24827d.hashCode()) * 31) + this.f24828e) * 31) + this.f24829f;
        Transformation r4 = this.f24832i;
        if (r4 == null) goto L6;
        r3 = (r3 * 31) + r4.hashCode();
    L6:
        return (((r3 * 31) + this.f24830g.hashCode()) * 31) + this.f24831h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f24826c + ", signature=" + this.f24827d + ", width=" + this.f24828e + ", height=" + this.f24829f + ", decodedResourceClass=" + this.f24830g + ", transformation='" + this.f24832i + "', options=" + this.f24831h + '}';
    }
}
