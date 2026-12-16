package kotlin.reflect.jvm.internal.impl.name;

/* JADX INFO: loaded from: classes7.dex */
public final class Name implements Comparable<Name> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f89306b;

    private Name(String r3, boolean r4) {
        if (r3 != null) goto L4;
        a(0);
    L4:
        this.f89305a = r3;
        this.f89306b = r4;
    }

    private static /* synthetic */ void a(int r9) {
        if (r9 == 1) goto L8;
        if (r9 == 2) goto L8;
        if (r9 == 3) goto L8;
        if (r9 == 4) goto L8;
        String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L9:
        if (r9 == 1) goto L14;
        if (r9 == 2) goto L14;
        if (r9 == 3) goto L14;
        if (r9 == 4) goto L14;
        int r5 = 3;
    L15:
        Object[] r6 = new Object[r5];
        if (r9 == 1) goto L21;
        if (r9 == 2) goto L21;
        if (r9 == 3) goto L21;
        if (r9 == 4) goto L21;
        r6[0] = "name";
    L22:
        if (r9 == 1) goto L29;
        if (r9 == 2) goto L28;
        if (r9 == 3) goto L27;
        if (r9 == 4) goto L27;
        r6[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
    L30:
        switch(r9) {
            case 1: goto L36;
            case 2: goto L36;
            case 3: goto L36;
            case 4: goto L36;
            case 5: goto L35;
            case 6: goto L34;
            case 7: goto L33;
            case 8: goto L32;
            default: goto L31;
        };
    L31:
        r6[2] = "<init>";
        goto L36
    L32:
        r6[2] = "guessByFirstCharacter";
        goto L36
    L33:
        r6[2] = "special";
        goto L36
    L34:
        r6[2] = "isValidIdentifier";
        goto L36
    L35:
        r6[2] = "identifier";
    L36:
        String r7 = String.format(r4, r6);
        if (r9 == 1) goto L43;
        if (r9 == 2) goto L43;
        if (r9 == 3) goto L43;
        if (r9 == 4) goto L43;
        throw new IllegalArgumentException(r7);
    L43:
        throw new IllegalStateException(r7);
    L27:
        r6[1] = "asStringStripSpecialMarkers";
        goto L30
    L28:
        r6[1] = "getIdentifier";
        goto L30
    L29:
        r6[1] = "asString";
    L21:
        r6[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
    L14:
        r5 = 2;
    L8:
        r4 = "@NotNull method %s.%s must not return null";
        goto L9
    }

    public static Name h(String r3) {
        if (r3 != null) goto L5;
        a(8);
    L5:
        if (r3.startsWith("<") == false) goto L9;
        return o(r3);
    L9:
        return i(r3);
    }

    public static Name i(String r3) {
        if (r3 != null) goto L5;
        a(5);
    L5:
        return new Name(r3, false);
    }

    public static boolean l(String r4) {
        if (r4 != null) goto L5;
        a(6);
    L5:
        if (r4.isEmpty() == false) goto L7;
    L23:
        return false;
    L7:
        if (r4.startsWith("<") == true) goto L23;
        int r3 = 0;
    L11:
        if (r3 >= r4.length()) goto L21;
        char r5 = r4.charAt(r3);
        if (r5 == '.') goto L20;
        if (r5 == '/') goto L20;
        if (r5 == '\\') goto L20;
        r3 = r3 + 1;
    L20:
        return false;
    L21:
        return true;
    }

    public static Name o(String r3) {
        if (r3 != null) goto L5;
        a(7);
    L5:
        if (r3.startsWith("<") == false) goto L9;
        return new Name(r3, true);
    L9:
        throw new IllegalArgumentException("special name must start with '<': " + r3);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Name r3) {
        return e(r3);
    }

    public String d() {
        String r3 = this.f89305a;
        if (r3 != null) goto L5;
        a(1);
    L5:
        return r3;
    }

    public int e(Name r3) {
        return this.f89305a.compareTo(r3.f89305a);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Name) == true) goto L8;
        return false;
    L8:
        Name r6 = (Name) r5;
        if (this.f89306b == r6.f89306b) goto L12;
        return false;
    L12:
        if (this.f89305a.equals(r6.f89305a) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public String f() {
        if (this.f89306b == true) goto L9;
        String r3 = d();
        if (r3 != null) goto L7;
        a(2);
    L7:
        return r3;
    L9:
        throw new IllegalStateException("not identifier: " + this);
    }

    public int hashCode() {
        return (this.f89305a.hashCode() * 31) + (this.f89306b ? 1 : 0);
    }

    public boolean k() {
        return this.f89306b;
    }

    public String toString() {
        return this.f89305a;
    }
}
