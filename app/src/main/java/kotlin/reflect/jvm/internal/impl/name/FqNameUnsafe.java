package kotlin.reflect.jvm.internal.impl.name;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final class FqNameUnsafe {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Name f89297e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f89298f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Function1 f89299g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient FqName f89301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient FqNameUnsafe f89302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Name f89303d;

    static {
        f89297e = Name.o("<root>");
        f89298f = Pattern.compile("\\.");
        f89299g = new AnonymousClass1();
    }

    FqNameUnsafe(String r3, FqName r4) {
        if (r3 != null) goto L4;
        a(0);
    L4:
        if (r4 != null) goto L6;
        a(1);
    L6:
        this.f89300a = r3;
        this.f89301b = r4;
    }

    private static /* synthetic */ void a(int r8) {
        switch(r8) {
            case 4: goto L4;
            case 5: goto L4;
            case 6: goto L4;
            case 7: goto L4;
            case 8: goto L4;
            case 9: goto L3;
            case 10: goto L4;
            case 11: goto L4;
            case 12: goto L4;
            case 13: goto L4;
            case 14: goto L4;
            case 15: goto L3;
            case 16: goto L3;
            case 17: goto L4;
            default: goto L3;
        };
    L3:
        String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L6:
        switch(r8) {
            case 4: goto L8;
            case 5: goto L8;
            case 6: goto L8;
            case 7: goto L8;
            case 8: goto L8;
            case 9: goto L7;
            case 10: goto L8;
            case 11: goto L8;
            case 12: goto L8;
            case 13: goto L8;
            case 14: goto L8;
            case 15: goto L7;
            case 16: goto L7;
            case 17: goto L8;
            default: goto L7;
        };
    L7:
        int r4 = 3;
    L9:
        Object[] r5 = new Object[r4];
        if (r8 == 1) goto L17;
        switch(r8) {
            case 4: goto L16;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L16;
            case 8: goto L16;
            case 9: goto L15;
            case 10: goto L16;
            case 11: goto L16;
            case 12: goto L16;
            case 13: goto L16;
            case 14: goto L16;
            case 15: goto L14;
            case 16: goto L13;
            case 17: goto L16;
            default: goto L12;
        };
    L12:
        r5[0] = "fqName";
    L18:
        switch(r8) {
            case 4: goto L26;
            case 5: goto L25;
            case 6: goto L25;
            case 7: goto L24;
            case 8: goto L24;
            case 9: goto L19;
            case 10: goto L23;
            case 11: goto L23;
            case 12: goto L22;
            case 13: goto L22;
            case 14: goto L21;
            case 15: goto L19;
            case 16: goto L19;
            case 17: goto L20;
            default: goto L19;
        };
    L19:
        r5[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
    L27:
        switch(r8) {
            case 4: goto L32;
            case 5: goto L32;
            case 6: goto L32;
            case 7: goto L32;
            case 8: goto L32;
            case 9: goto L31;
            case 10: goto L32;
            case 11: goto L32;
            case 12: goto L32;
            case 13: goto L32;
            case 14: goto L32;
            case 15: goto L30;
            case 16: goto L29;
            case 17: goto L32;
            default: goto L28;
        };
    L28:
        r5[2] = "<init>";
        goto L32
    L29:
        r5[2] = "topLevel";
        goto L32
    L30:
        r5[2] = "startsWith";
        goto L32
    L31:
        r5[2] = "child";
    L32:
        String r6 = String.format(r3, r5);
        switch(r8) {
            case 4: goto L36;
            case 5: goto L36;
            case 6: goto L36;
            case 7: goto L36;
            case 8: goto L36;
            case 9: goto L37;
            case 10: goto L36;
            case 11: goto L36;
            case 12: goto L36;
            case 13: goto L36;
            case 14: goto L36;
            case 15: goto L37;
            case 16: goto L37;
            case 17: goto L36;
            default: goto L37;
        };
    L37:
        throw new IllegalArgumentException(r6);
    L36:
        throw new IllegalStateException(r6);
    L20:
        r5[1] = InAppPurchaseConstants.METHOD_TO_STRING;
        goto L27
    L21:
        r5[1] = "pathSegments";
        goto L27
    L22:
        r5[1] = "shortNameOrSpecial";
        goto L27
    L23:
        r5[1] = "shortName";
        goto L27
    L24:
        r5[1] = "parent";
        goto L27
    L25:
        r5[1] = "toSafe";
        goto L27
    L26:
        r5[1] = "asString";
        goto L27
    L13:
        r5[0] = "shortName";
        goto L18
    L14:
        r5[0] = "segment";
        goto L18
    L15:
        r5[0] = "name";
        goto L18
    L16:
        r5[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
        goto L18
    L17:
        r5[0] = "safe";
        goto L18
    L8:
        r4 = 2;
        goto L9
    L4:
        r3 = "@NotNull method %s.%s must not return null";
        goto L6
    }

    private void d() {
        int r3 = this.f89300a.lastIndexOf(46);
        if (r3 < 0) goto L6;
        this.f89303d = Name.h(this.f89300a.substring(r3 + 1));
        this.f89302c = new FqNameUnsafe(this.f89300a.substring(0, r3));
        return;
    L6:
        this.f89303d = Name.h(this.f89300a);
        this.f89302c = FqName.f89294c.j();
    }

    public static FqNameUnsafe m(Name r3) {
        if (r3 != null) goto L5;
        a(16);
    L5:
        return new FqNameUnsafe(r3.d(), FqName.f89294c.j(), r3);
    }

    public String b() {
        String r3 = this.f89300a;
        if (r3 != null) goto L5;
        a(4);
    L5:
        return r3;
    }

    public FqNameUnsafe c(Name r3) {
        if (r3 != null) goto L5;
        a(9);
    L5:
        if (e() == false) goto L7;
        String r4 = r3.d();
    L9:
        return new FqNameUnsafe(r4, this, r3);
    L7:
        r4 = this.f89300a + "." + r3.d();
        goto L9
    }

    public boolean e() {
        return this.f89300a.isEmpty();
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof FqNameUnsafe) == true) goto L9;
        return false;
    L9:
        if (this.f89300a.equals(((FqNameUnsafe) r4).f89300a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean f() {
        if (this.f89301b == null) goto L5;
        return true;
    L5:
        if (b().indexOf(60) < 0) goto L11;
        return false;
    L11:
        return true;
    }

    public FqNameUnsafe g() {
        FqNameUnsafe r3 = this.f89302c;
        if (r3 == null) goto L8;
        if (r3 != null) goto L6;
        a(7);
    L6:
        return r3;
    L8:
        if (e() == true) goto L14;
        d();
        FqNameUnsafe r4 = this.f89302c;
        if (r4 != null) goto L12;
        a(8);
    L12:
        return r4;
    L14:
        throw new IllegalStateException("root");
    }

    public List h() {
        if (e() == false) goto L5;
        List r3 = Collections.EMPTY_LIST;
    L6:
        if (r3 != null) goto L8;
        a(14);
    L8:
        return r3;
    L5:
        r3 = ArraysKt.M0(f89298f.split(this.f89300a), f89299g);
        goto L6
    }

    public int hashCode() {
        return this.f89300a.hashCode();
    }

    public Name i() {
        Name r3 = this.f89303d;
        if (r3 == null) goto L8;
        if (r3 != null) goto L6;
        a(10);
    L6:
        return r3;
    L8:
        if (e() == true) goto L14;
        d();
        Name r4 = this.f89303d;
        if (r4 != null) goto L12;
        a(11);
    L12:
        return r4;
    L14:
        throw new IllegalStateException("root");
    }

    public Name j() {
        if (e() == false) goto L8;
        Name r3 = f89297e;
        if (r3 != null) goto L7;
        a(12);
    L7:
        return r3;
    L8:
        Name r4 = i();
        if (r4 != null) goto L11;
        a(13);
    L11:
        return r4;
    }

    public boolean k(Name r5) {
        if (r5 != null) goto L5;
        a(15);
    L5:
        if (e() == false) goto L7;
        return false;
    L7:
        int r3 = this.f89300a.indexOf(46);
        String r6 = r5.d();
        String r4 = this.f89300a;
        if (r3 != (-1)) goto L11;
        r3 = Math.max(r4.length(), r6.length());
    L11:
        return r4.regionMatches(0, r6, 0, r3);
    }

    public FqName l() {
        FqName r3 = this.f89301b;
        if (r3 == null) goto L7;
        if (r3 != null) goto L6;
        a(5);
    L6:
        return r3;
    L7:
        FqName r4 = new FqName(this);
        this.f89301b = r4;
        return r4;
    }

    public String toString() {
        if (e() == false) goto L5;
        String r3 = f89297e.d();
    L6:
        if (r3 != null) goto L8;
        a(17);
    L8:
        return r3;
    L5:
        r3 = this.f89300a;
        goto L6
    }

    public FqNameUnsafe(String r3) {
        if (r3 != null) goto L4;
        a(2);
    L4:
        this.f89300a = r3;
    }

    private FqNameUnsafe(String r3, FqNameUnsafe r4, Name r5) {
        if (r3 != null) goto L4;
        a(3);
    L4:
        this.f89300a = r3;
        this.f89302c = r4;
        this.f89303d = r5;
    }
}
