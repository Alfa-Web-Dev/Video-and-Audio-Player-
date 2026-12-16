package org.jacoco.agent.rt.internal_8ff85ea.asm;

import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes7.dex */
public class Type {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Type f98761e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Type f98762f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Type f98763g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Type f98764h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Type f98765i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Type f98766j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Type f98767k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Type f98768l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Type f98769m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f98770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f98771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f98772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f98773d;

    static {
        f98761e = new Type(0, null, 1443168256, 1);
        f98762f = new Type(1, null, 1509950721, 1);
        f98763g = new Type(2, null, 1124075009, 1);
        f98764h = new Type(3, null, 1107297537, 1);
        f98765i = new Type(4, null, 1392510721, 1);
        f98766j = new Type(5, null, 1224736769, 1);
        f98767k = new Type(6, null, 1174536705, 1);
        f98768l = new Type(7, null, 1241579778, 1);
        f98769m = new Type(8, null, 1141048066, 1);
    }

    private Type(int r3, char[] r4, int r5, int r6) {
        this.f98770a = r3;
        this.f98771b = r4;
        this.f98772c = r5;
        this.f98773d = r6;
    }

    private void b(StringBuilder r4) {
        char[] r3 = this.f98771b;
        if (r3 != null) goto L7;
        r4.append((char) ((this.f98772c & ViewCompat.MEASURED_STATE_MASK) >>> 24));
        return;
    L7:
        if (this.f98770a != 10) goto L10;
        r4.append('L');
        r4.append(this.f98771b, this.f98772c, this.f98773d);
        r4.append(';');
        return;
    L10:
        r4.append(r3, this.f98772c, this.f98773d);
    }

    public String a() {
        StringBuilder r3 = new StringBuilder();
        b(r3);
        return r3.toString();
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Type) == true) goto L8;
        return false;
    L8:
        Type r9 = (Type) r8;
        int r3 = this.f98770a;
        if (r3 == r9.f98770a) goto L12;
        return false;
    L12:
        if (r3 < 9) goto L22;
        int r4 = this.f98773d;
        if (r4 == r9.f98773d) goto L16;
        return false;
    L16:
        int r5 = this.f98772c;
        int r6 = r9.f98772c;
        int r7 = r4 + r5;
    L17:
        if (r5 >= r7) goto L22;
        if (this.f98771b[r5] != r9.f98771b[r6]) goto L20;
        r5 = r5 + 1;
        r6 = r6 + 1;
        goto L17
    L20:
        return false;
    L22:
        return true;
    }

    public int hashCode() {
        int r3 = this.f98770a;
        int r4 = r3 * 13;
        if (r3 < 9) goto L7;
        int r5 = this.f98772c;
        int r6 = this.f98773d + r5;
    L5:
        if (r5 >= r6) goto L7;
        r4 = (r4 + this.f98771b[r5]) * 17;
        r5 = r5 + 1;
    L7:
        return r4;
    }

    public String toString() {
        return a();
    }
}
