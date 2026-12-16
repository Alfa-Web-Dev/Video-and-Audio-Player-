package org.objectweb.asm;

/* JADX INFO: loaded from: classes4.dex */
public final class Handle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f99568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f99570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f99571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f99572e;

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Handle) == true) goto L8;
        return false;
    L8:
        Handle r6 = (Handle) r5;
        if (this.f99568a == r6.f99568a) goto L11;
    L19:
        return false;
    L11:
        if (this.f99572e != r6.f99572e) goto L19;
        if (this.f99569b.equals(r6.f99569b) == false) goto L19;
        if (this.f99570c.equals(r6.f99570c) == false) goto L19;
        if (this.f99571d.equals(r6.f99571d) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r3 = this.f99568a;
        if (this.f99572e == false) goto L5;
        int r4 = 64;
    L7:
        return (r3 + r4) + ((this.f99569b.hashCode() * this.f99570c.hashCode()) * this.f99571d.hashCode());
    L5:
        r4 = 0;
        goto L7
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f99569b);
        r3.append('.');
        r3.append(this.f99570c);
        r3.append(this.f99571d);
        r3.append(" (");
        r3.append(this.f99568a);
        if (this.f99572e == false) goto L5;
        String r4 = " itf";
    L6:
        r3.append(r4);
        r3.append(')');
        return r3.toString();
    L5:
        r4 = "";
        goto L6
    }
}
