package kotlin.reflect.jvm.internal.impl.name;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class FqName {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FqName f89294c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FqNameUnsafe f89295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient FqName f89296b;

    static {
        f89294c = new FqName("");
    }

    public FqName(String r3) {
        if (r3 != null) goto L4;
        a(1);
    L4:
        this.f89295a = new FqNameUnsafe(r3, this);
    }

    private static /* synthetic */ void a(int r7) {
        switch(r7) {
            case 4: goto L4;
            case 5: goto L4;
            case 6: goto L4;
            case 7: goto L4;
            case 8: goto L3;
            case 9: goto L4;
            case 10: goto L4;
            case 11: goto L4;
            default: goto L3;
        };
    L3:
        String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L6:
        switch(r7) {
            case 4: goto L8;
            case 5: goto L8;
            case 6: goto L8;
            case 7: goto L8;
            case 8: goto L7;
            case 9: goto L8;
            case 10: goto L8;
            case 11: goto L8;
            default: goto L7;
        };
    L7:
        int r4 = 3;
    L9:
        Object[] r5 = new Object[r4];
        switch(r7) {
            case 1: goto L16;
            case 2: goto L16;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L15;
            case 6: goto L15;
            case 7: goto L15;
            case 8: goto L14;
            case 9: goto L15;
            case 10: goto L15;
            case 11: goto L15;
            case 12: goto L13;
            case 13: goto L12;
            default: goto L11;
        };
    L11:
        r5[0] = "names";
    L18:
        switch(r7) {
            case 4: goto L25;
            case 5: goto L24;
            case 6: goto L23;
            case 7: goto L23;
            case 8: goto L19;
            case 9: goto L22;
            case 10: goto L21;
            case 11: goto L20;
            default: goto L19;
        };
    L19:
        r5[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
    L26:
        switch(r7) {
            case 1: goto L31;
            case 2: goto L31;
            case 3: goto L31;
            case 4: goto L32;
            case 5: goto L32;
            case 6: goto L32;
            case 7: goto L32;
            case 8: goto L30;
            case 9: goto L32;
            case 10: goto L32;
            case 11: goto L32;
            case 12: goto L29;
            case 13: goto L28;
            default: goto L27;
        };
    L27:
        r5[2] = "fromSegments";
        goto L32
    L28:
        r5[2] = "topLevel";
        goto L32
    L29:
        r5[2] = "startsWith";
        goto L32
    L30:
        r5[2] = "child";
        goto L32
    L31:
        r5[2] = "<init>";
    L32:
        String r6 = String.format(r3, r5);
        switch(r7) {
            case 4: goto L36;
            case 5: goto L36;
            case 6: goto L36;
            case 7: goto L36;
            case 8: goto L37;
            case 9: goto L36;
            case 10: goto L36;
            case 11: goto L36;
            default: goto L37;
        };
    L37:
        throw new IllegalArgumentException(r6);
    L36:
        throw new IllegalStateException(r6);
    L20:
        r5[1] = "pathSegments";
        goto L26
    L21:
        r5[1] = "shortNameOrSpecial";
        goto L26
    L22:
        r5[1] = "shortName";
        goto L26
    L23:
        r5[1] = "parent";
        goto L26
    L24:
        r5[1] = "toUnsafe";
        goto L26
    L25:
        r5[1] = "asString";
        goto L26
    L12:
        r5[0] = "shortName";
        goto L18
    L13:
        r5[0] = "segment";
        goto L18
    L14:
        r5[0] = "name";
        goto L18
    L15:
        r5[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
        goto L18
    L16:
        r5[0] = "fqName";
        goto L18
    L8:
        r4 = 2;
        goto L9
    L4:
        r3 = "@NotNull method %s.%s must not return null";
        goto L6
    }

    public static FqName k(Name r3) {
        if (r3 != null) goto L5;
        a(13);
    L5:
        return new FqName(FqNameUnsafe.m(r3));
    }

    public String b() {
        String r3 = this.f89295a.b();
        if (r3 != null) goto L5;
        a(4);
    L5:
        return r3;
    }

    public FqName c(Name r3) {
        if (r3 != null) goto L5;
        a(8);
    L5:
        return new FqName(this.f89295a.c(r3), this);
    }

    public boolean d() {
        return this.f89295a.e();
    }

    public FqName e() {
        FqName r3 = this.f89296b;
        if (r3 == null) goto L8;
        if (r3 != null) goto L6;
        a(6);
    L6:
        return r3;
    L8:
        if (d() == true) goto L12;
        FqName r4 = new FqName(this.f89295a.g());
        this.f89296b = r4;
        return r4;
    L12:
        throw new IllegalStateException("root");
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof FqName) == true) goto L9;
        return false;
    L9:
        if (this.f89295a.equals(((FqName) r4).f89295a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public List f() {
        List r3 = this.f89295a.h();
        if (r3 != null) goto L5;
        a(11);
    L5:
        return r3;
    }

    public Name g() {
        Name r3 = this.f89295a.i();
        if (r3 != null) goto L5;
        a(9);
    L5:
        return r3;
    }

    public Name h() {
        Name r3 = this.f89295a.j();
        if (r3 != null) goto L5;
        a(10);
    L5:
        return r3;
    }

    public int hashCode() {
        return this.f89295a.hashCode();
    }

    public boolean i(Name r3) {
        if (r3 != null) goto L5;
        a(12);
    L5:
        return this.f89295a.k(r3);
    }

    public FqNameUnsafe j() {
        FqNameUnsafe r3 = this.f89295a;
        if (r3 != null) goto L5;
        a(5);
    L5:
        return r3;
    }

    public String toString() {
        return this.f89295a.toString();
    }

    public FqName(FqNameUnsafe r3) {
        if (r3 != null) goto L4;
        a(2);
    L4:
        this.f89295a = r3;
    }

    private FqName(FqNameUnsafe r3, FqName r4) {
        if (r3 != null) goto L4;
        a(3);
    L4:
        this.f89295a = r3;
        this.f89296b = r4;
    }
}
