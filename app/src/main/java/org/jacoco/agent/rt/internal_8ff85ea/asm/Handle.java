package org.jacoco.agent.rt.internal_8ff85ea.asm;

/* JADX INFO: loaded from: classes7.dex */
public final class Handle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f98754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f98755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f98756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f98757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f98758e;

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Handle) == true) goto L8;
        return false;
    L8:
        Handle r6 = (Handle) r5;
        if (this.f98754a == r6.f98754a) goto L11;
    L19:
        return false;
    L11:
        if (this.f98758e != r6.f98758e) goto L19;
        if (this.f98755b.equals(r6.f98755b) == false) goto L19;
        if (this.f98756c.equals(r6.f98756c) == false) goto L19;
        if (this.f98757d.equals(r6.f98757d) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r3 = this.f98754a;
        if (this.f98758e == false) goto L5;
        int r4 = 64;
    L7:
        return (r3 + r4) + ((this.f98755b.hashCode() * this.f98756c.hashCode()) * this.f98757d.hashCode());
    L5:
        r4 = 0;
        goto L7
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f98755b);
        r3.append('.');
        r3.append(this.f98756c);
        r3.append(this.f98757d);
        r3.append(" (");
        r3.append(this.f98754a);
        if (this.f98758e == false) goto L5;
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
