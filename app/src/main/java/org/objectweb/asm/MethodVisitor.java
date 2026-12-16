package org.objectweb.asm;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MethodVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f99574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected MethodVisitor f99575b;

    public MethodVisitor(int r3, MethodVisitor r4) {
        if (r3 != 589824) goto L5;
    L18:
        if (r3 != 17432576) goto L20;
        Constants.a(this);
    L20:
        this.f99574a = r3;
        this.f99575b = r4;
        return;
    L5:
        if (r3 == 524288) goto L18;
        if (r3 == 458752) goto L18;
        if (r3 == 393216) goto L18;
        if (r3 == 327680) goto L18;
        if (r3 == 262144) goto L18;
        if (r3 == 17432576) goto L18;
        throw new IllegalArgumentException("Unsupported api " + r3);
    }
}
