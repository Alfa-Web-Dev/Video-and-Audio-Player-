package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public class JvmClassName {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FqName f89766b;

    private JvmClassName(String r3) {
        if (r3 != null) goto L4;
        a(5);
    L4:
        this.f89765a = r3;
    }

    private static /* synthetic */ void a(int r10) {
        if (r10 == 3) goto L8;
        if (r10 == 6) goto L8;
        if (r10 == 7) goto L8;
        if (r10 == 8) goto L8;
        String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L10:
        if (r10 == 3) goto L15;
        if (r10 == 6) goto L15;
        if (r10 == 7) goto L15;
        if (r10 == 8) goto L15;
        int r6 = 3;
    L16:
        Object[] r7 = new Object[r6];
        switch(r10) {
            case 1: goto L21;
            case 2: goto L20;
            case 3: goto L19;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L19;
            case 7: goto L19;
            case 8: goto L19;
            default: goto L18;
        };
    L18:
        r7[0] = "internalName";
    L23:
        if (r10 == 3) goto L31;
        if (r10 == 6) goto L30;
        if (r10 == 7) goto L29;
        if (r10 == 8) goto L28;
        r7[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
    L32:
        switch(r10) {
            case 1: goto L36;
            case 2: goto L35;
            case 3: goto L37;
            case 4: goto L35;
            case 5: goto L34;
            case 6: goto L37;
            case 7: goto L37;
            case 8: goto L37;
            default: goto L33;
        };
    L33:
        r7[2] = "byInternalName";
        goto L37
    L34:
        r7[2] = "<init>";
        goto L37
    L35:
        r7[2] = "byFqNameWithoutInnerClasses";
        goto L37
    L36:
        r7[2] = "byClassId";
    L37:
        String r5 = String.format(r4, r7);
        if (r10 == 3) goto L44;
        if (r10 == 6) goto L44;
        if (r10 == 7) goto L44;
        if (r10 == 8) goto L44;
        throw new IllegalArgumentException(r5);
    L44:
        throw new IllegalStateException(r5);
    L28:
        r7[1] = "getInternalName";
        goto L32
    L29:
        r7[1] = "getPackageFqName";
        goto L32
    L30:
        r7[1] = "getFqNameForClassNameWithoutDollars";
        goto L32
    L31:
        r7[1] = "byFqNameWithoutInnerClasses";
        goto L32
    L19:
        r7[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
        goto L23
    L20:
        r7[0] = "fqName";
        goto L23
    L21:
        r7[0] = "classId";
    L15:
        r6 = 2;
    L8:
        r4 = "@NotNull method %s.%s must not return null";
        goto L10
    }

    public static JvmClassName b(ClassId r5) {
        if (r5 != null) goto L4;
        a(1);
    L4:
        FqName r3 = r5.h();
        String r6 = r5.i().b().replace('.', '$');
        if (r3.d() == false) goto L9;
        return new JvmClassName(r6);
    L9:
        return new JvmClassName(r3.b().replace('.', '/') + "/" + r6);
    }

    public static JvmClassName c(FqName r4) {
        if (r4 != null) goto L4;
        a(2);
    L4:
        JvmClassName r3 = new JvmClassName(r4.b().replace('.', '/'));
        r3.f89766b = r4;
        return r3;
    }

    public static JvmClassName d(String r3) {
        if (r3 != null) goto L5;
        a(0);
    L5:
        return new JvmClassName(r3);
    }

    public FqName e() {
        return new FqName(this.f89765a.replace('/', '.'));
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L10;
        return false;
    L10:
        return this.f89765a.equals(((JvmClassName) r3).f89765a);
    }

    public String f() {
        String r3 = this.f89765a;
        if (r3 != null) goto L5;
        a(8);
    L5:
        return r3;
    }

    public FqName g() {
        int r3 = this.f89765a.lastIndexOf("/");
        if (r3 != (-1)) goto L9;
        FqName r4 = FqName.f89294c;
        if (r4 != null) goto L7;
        a(7);
    L7:
        return r4;
    L9:
        return new FqName(this.f89765a.substring(0, r3).replace('/', '.'));
    }

    public int hashCode() {
        return this.f89765a.hashCode();
    }

    public String toString() {
        return this.f89765a;
    }
}
