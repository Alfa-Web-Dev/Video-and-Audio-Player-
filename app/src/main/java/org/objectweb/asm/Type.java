package org.objectweb.asm;

/* JADX INFO: loaded from: classes4.dex */
public final class Type {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Type f99577e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Type f99578f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Type f99579g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Type f99580h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Type f99581i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Type f99582j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Type f99583k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Type f99584l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Type f99585m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f99586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f99588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f99589d;

    static {
        f99577e = new Type(0, "VZCBSIFJD", 0, 1);
        f99578f = new Type(1, "VZCBSIFJD", 1, 2);
        f99579g = new Type(2, "VZCBSIFJD", 2, 3);
        f99580h = new Type(3, "VZCBSIFJD", 3, 4);
        f99581i = new Type(4, "VZCBSIFJD", 4, 5);
        f99582j = new Type(5, "VZCBSIFJD", 5, 6);
        f99583k = new Type(6, "VZCBSIFJD", 6, 7);
        f99584l = new Type(7, "VZCBSIFJD", 7, 8);
        f99585m = new Type(8, "VZCBSIFJD", 8, 9);
    }

    private Type(int r3, String r4, int r5, int r6) {
        this.f99586a = r3;
        this.f99587b = r4;
        this.f99588c = r5;
        this.f99589d = r6;
    }

    public static Type b(String r4) {
        if (r4.charAt(0) != '[') goto L5;
        int r3 = 9;
    L7:
        return new Type(r3, r4, 0, r4.length());
    L5:
        r3 = 12;
        goto L7
    }

    public static Type c(String r3) {
        return d(r3, 0, r3.length());
    }

    private static Type d(String r3, int r4, int r5) {
        char r6 = r3.charAt(r4);
        if (r6 == '(') goto L46;
        if (r6 == 'F') goto L44;
        if (r6 == 'L') goto L42;
        if (r6 == 'S') goto L40;
        if (r6 == 'V') goto L38;
        if (r6 == 'I') goto L36;
        if (r6 == 'J') goto L34;
        if (r6 == 'Z') goto L32;
        if (r6 == '[') goto L30;
        switch(r6) {
            case 66: goto L28;
            case 67: goto L26;
            case 68: goto L24;
            default: goto L22;
        };
    L22:
        throw new IllegalArgumentException();
    L24:
        return f99585m;
    L26:
        return f99579g;
    L28:
        return f99580h;
    L30:
        return new Type(9, r3, r4, r5);
    L32:
        return f99578f;
    L34:
        return f99584l;
    L36:
        return f99582j;
    L38:
        return f99577e;
    L40:
        return f99581i;
    L42:
        return new Type(10, r3, r4 + 1, r5 - 1);
    L44:
        return f99583k;
    L46:
        return new Type(11, r3, r4, r5);
    }

    public String a() {
        int r3 = this.f99586a;
        if (r3 != 10) goto L7;
        return this.f99587b.substring(this.f99588c - 1, this.f99589d + 1);
    L7:
        if (r3 != 12) goto L11;
        return 'L' + this.f99587b.substring(this.f99588c, this.f99589d) + ';';
    L11:
        return this.f99587b.substring(this.f99588c, this.f99589d);
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Type) == true) goto L8;
        return false;
    L8:
        Type r9 = (Type) r8;
        int r3 = this.f99586a;
        int r4 = 10;
        if (r3 != 12) goto L11;
        r3 = 10;
    L11:
        int r5 = r9.f99586a;
        if (r5 == 12) goto L15;
        r4 = r5;
    L15:
        if (r3 == r4) goto L17;
        return false;
    L17:
        int r6 = this.f99588c;
        int r7 = this.f99589d;
        int r10 = r9.f99588c;
        if ((r7 - r6) == (r9.f99589d - r10)) goto L20;
        return false;
    L20:
        if (r6 >= r7) goto L25;
        if (this.f99587b.charAt(r6) != r9.f99587b.charAt(r10)) goto L23;
        r6 = r6 + 1;
        r10 = r10 + 1;
        goto L20
    L23:
        return false;
    L25:
        return true;
    }

    public int hashCode() {
        int r3 = this.f99586a;
        if (r3 != 12) goto L5;
        int r4 = 10;
    L6:
        int r5 = r4 * 13;
        if (r3 < 9) goto L11;
        int r6 = this.f99588c;
        int r7 = this.f99589d;
    L9:
        if (r6 >= r7) goto L11;
        r5 = (r5 + this.f99587b.charAt(r6)) * 17;
        r6 = r6 + 1;
    L11:
        return r5;
    L5:
        r4 = r3;
        goto L6
    }

    public String toString() {
        return a();
    }
}
