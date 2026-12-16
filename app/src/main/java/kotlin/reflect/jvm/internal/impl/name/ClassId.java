package kotlin.reflect.jvm.internal.impl.name;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes7.dex */
public final class ClassId {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FqName f89291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FqName f89292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f89293c;

    static {
    }

    public ClassId(FqName r3, FqName r4, boolean r5) {
        if (r3 != null) goto L4;
        a(1);
    L4:
        if (r4 != null) goto L6;
        a(2);
    L6:
        this.f89291a = r3;
        this.f89292b = r4;
        this.f89293c = r5;
    }

    private static /* synthetic */ void a(int r10) {
        if (r10 == 5) goto L9;
        if (r10 == 6) goto L9;
        if (r10 == 7) goto L9;
        if (r10 == 9) goto L9;
        switch(r10) {
            case 13: goto L9;
            case 14: goto L9;
            case 15: goto L9;
            case 16: goto L9;
            default: goto L8;
        };
    L8:
        String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L11:
        if (r10 == 5) goto L17;
        if (r10 == 6) goto L56;
        if (r10 == 7) goto L57;
        if (r10 == 9) goto L58;
        switch(r10) {
            case 13: goto L59;
            case 14: goto L59;
            case 15: goto L59;
            case 16: goto L59;
            default: goto L16;
        };
    L16:
        int r6 = 3;
    L18:
        Object[] r7 = new Object[r6];
        switch(r10) {
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L27;
            case 4: goto L25;
            case 5: goto L24;
            case 6: goto L24;
            case 7: goto L24;
            case 8: goto L23;
            case 9: goto L24;
            case 10: goto L22;
            case 11: goto L21;
            case 12: goto L21;
            case 13: goto L24;
            case 14: goto L24;
            case 15: goto L24;
            case 16: goto L24;
            default: goto L20;
        };
    L20:
        r7[0] = "topLevelFqName";
    L29:
        if (r10 == 5) goto L40;
        if (r10 == 6) goto L39;
        if (r10 == 7) goto L38;
        if (r10 == 9) goto L37;
        switch(r10) {
            case 13: goto L36;
            case 14: goto L36;
            case 15: goto L35;
            case 16: goto L35;
            default: goto L34;
        };
    L34:
        r7[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
    L41:
        switch(r10) {
            case 1: goto L46;
            case 2: goto L46;
            case 3: goto L46;
            case 4: goto L46;
            case 5: goto L47;
            case 6: goto L47;
            case 7: goto L47;
            case 8: goto L45;
            case 9: goto L47;
            case 10: goto L44;
            case 11: goto L43;
            case 12: goto L43;
            case 13: goto L47;
            case 14: goto L47;
            case 15: goto L47;
            case 16: goto L47;
            default: goto L42;
        };
    L42:
        r7[2] = "topLevel";
        goto L47
    L43:
        r7[2] = "fromString";
        goto L47
    L44:
        r7[2] = "startsWith";
        goto L47
    L45:
        r7[2] = "createNestedClassId";
        goto L47
    L46:
        r7[2] = "<init>";
    L47:
        String r5 = String.format(r4, r7);
        if (r10 == 5) goto L55;
        if (r10 == 6) goto L55;
        if (r10 == 7) goto L55;
        if (r10 == 9) goto L55;
        switch(r10) {
            case 13: goto L55;
            case 14: goto L55;
            case 15: goto L55;
            case 16: goto L55;
            default: goto L60;
        };
    L60:
        throw new IllegalArgumentException(r5);
    L55:
        throw new IllegalStateException(r5);
    L35:
        r7[1] = "asFqNameString";
        goto L41
    L36:
        r7[1] = "asString";
        goto L41
    L37:
        r7[1] = "asSingleFqName";
        goto L41
    L38:
        r7[1] = "getShortClassName";
        goto L41
    L39:
        r7[1] = "getRelativeClassName";
        goto L41
    L40:
        r7[1] = "getPackageFqName";
        goto L41
    L21:
        r7[0] = TypedValues.Custom.S_STRING;
        goto L29
    L22:
        r7[0] = "segment";
        goto L29
    L23:
        r7[0] = "name";
        goto L29
    L24:
        r7[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
        goto L29
    L25:
        r7[0] = "topLevelName";
        goto L29
    L26:
        r7[0] = "relativeClassName";
        goto L29
    L27:
        r7[0] = "packageFqName";
        goto L29
    L59:
        r6 = 2;
        goto L18
    L58:
        r6 = 2;
        goto L18
    L57:
        r6 = 2;
        goto L18
    L56:
        r6 = 2;
        goto L18
    L17:
        r6 = 2;
    L9:
        r4 = "@NotNull method %s.%s must not return null";
        goto L11
    }

    public static ClassId e(String r3) {
        if (r3 != null) goto L5;
        a(11);
    L5:
        return f(r3, false);
    }

    public static ClassId f(String r4, boolean r5) {
        if (r4 != null) goto L4;
        a(12);
    L4:
        int r3 = r4.lastIndexOf("/");
        if (r3 != (-1)) goto L7;
        String r6 = "";
    L9:
        return new ClassId(new FqName(r6), new FqName(r4), r5);
    L7:
        String r7 = r4.substring(0, r3).replace('/', '.');
        r4 = r4.substring(r3 + 1);
        r6 = r7;
        goto L9
    }

    public static ClassId m(FqName r3) {
        if (r3 != null) goto L5;
        a(0);
    L5:
        return new ClassId(r3.e(), r3.g());
    }

    public FqName b() {
        if (this.f89291a.d() == false) goto L9;
        FqName r3 = this.f89292b;
        if (r3 != null) goto L7;
        a(9);
    L7:
        return r3;
    L9:
        return new FqName(this.f89291a.b() + "." + this.f89292b.b());
    }

    public String c() {
        if (this.f89291a.d() == false) goto L8;
        String r3 = this.f89292b.b();
        if (r3 != null) goto L7;
        a(13);
    L7:
        return r3;
    L8:
        String r4 = this.f89291a.b().replace('.', '/') + "/" + this.f89292b.b();
        if (r4 != null) goto L11;
        a(14);
    L11:
        return r4;
    }

    public ClassId d(Name r4) {
        if (r4 != null) goto L5;
        a(8);
    L5:
        return new ClassId(h(), this.f89292b.c(r4), this.f89293c);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (ClassId.class != r5.getClass()) goto L17;
        ClassId r6 = (ClassId) r5;
        if (this.f89291a.equals(r6.f89291a) == false) goto L17;
        if (this.f89292b.equals(r6.f89292b) == false) goto L17;
        if (this.f89293c != r6.f89293c) goto L17;
        return true;
    }

    public ClassId g() {
        FqName r3 = this.f89292b.e();
        if (r3.d() == false) goto L7;
        return null;
    L7:
        return new ClassId(h(), r3, this.f89293c);
    }

    public FqName h() {
        FqName r3 = this.f89291a;
        if (r3 != null) goto L5;
        a(5);
    L5:
        return r3;
    }

    public int hashCode() {
        return (((this.f89291a.hashCode() * 31) + this.f89292b.hashCode()) * 31) + Boolean.valueOf(this.f89293c).hashCode();
    }

    public FqName i() {
        FqName r3 = this.f89292b;
        if (r3 != null) goto L5;
        a(6);
    L5:
        return r3;
    }

    public Name j() {
        Name r3 = this.f89292b.g();
        if (r3 != null) goto L5;
        a(7);
    L5:
        return r3;
    }

    public boolean k() {
        return this.f89293c;
    }

    public boolean l() {
        return !this.f89292b.e().d();
    }

    public String toString() {
        if (this.f89291a.d() == false) goto L7;
        return "/" + c();
    L7:
        return c();
    }

    public ClassId(FqName r3, Name r4) {
        if (r3 != null) goto L4;
        a(3);
    L4:
        if (r4 != null) goto L6;
        a(4);
    L6:
        this(r3, FqName.k(r4), false);
    }
}
