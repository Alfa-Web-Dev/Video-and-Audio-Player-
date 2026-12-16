package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes2.dex */
public class MultiClassKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f25598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f25599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class f25600c;

    public MultiClassKey() {
    }

    public void a(Class r3, Class r4, Class r5) {
        this.f25598a = r3;
        this.f25599b = r4;
        this.f25600c = r5;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L20;
        MultiClassKey r6 = (MultiClassKey) r5;
        if (this.f25598a.equals(r6.f25598a) == true) goto L14;
        return false;
    L14:
        if (this.f25599b.equals(r6.f25599b) == true) goto L17;
        return false;
    L17:
        if (Util.e(this.f25600c, r6.f25600c) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public int hashCode() {
        int r3 = ((this.f25598a.hashCode() * 31) + this.f25599b.hashCode()) * 31;
        Class r4 = this.f25600c;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return r3 + r5;
    L5:
        r5 = 0;
        goto L7
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f25598a + ", second=" + this.f25599b + '}';
    }

    public MultiClassKey(Class r3, Class r4, Class r5) {
        a(r3, r4, r5);
    }
}
