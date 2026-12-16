package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public final enum JvmPrimitiveType extends Enum<JvmPrimitiveType> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JvmPrimitiveType f89767e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JvmPrimitiveType f89768f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JvmPrimitiveType f89769g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final JvmPrimitiveType f89770h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JvmPrimitiveType f89771i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JvmPrimitiveType f89772j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JvmPrimitiveType f89773k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final JvmPrimitiveType f89774l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set f89775m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f89776n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f89777o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map f89778p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JvmPrimitiveType[] f89779q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PrimitiveType f89780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FqName f89783d;

    static {
        JvmPrimitiveType r3 = new JvmPrimitiveType("BOOLEAN", 0, PrimitiveType.f87101g, TypedValues.Custom.S_BOOLEAN, "Z", "java.lang.Boolean");
        f89767e = r3;
        JvmPrimitiveType r4 = new JvmPrimitiveType("CHAR", 1, PrimitiveType.f87102h, "char", "C", "java.lang.Character");
        f89768f = r4;
        JvmPrimitiveType r5 = new JvmPrimitiveType("BYTE", 2, PrimitiveType.f87103i, "byte", "B", "java.lang.Byte");
        f89769g = r5;
        JvmPrimitiveType r6 = new JvmPrimitiveType("SHORT", 3, PrimitiveType.f87104j, "short", ExifInterface.LATITUDE_SOUTH, "java.lang.Short");
        f89770h = r6;
        JvmPrimitiveType r7 = new JvmPrimitiveType("INT", 4, PrimitiveType.f87105k, "int", "I", "java.lang.Integer");
        f89771i = r7;
        JvmPrimitiveType r8 = new JvmPrimitiveType("FLOAT", 5, PrimitiveType.f87106l, TypedValues.Custom.S_FLOAT, "F", "java.lang.Float");
        f89772j = r8;
        JvmPrimitiveType r9 = new JvmPrimitiveType("LONG", 6, PrimitiveType.f87107m, "long", "J", "java.lang.Long");
        f89773k = r9;
        JvmPrimitiveType r10 = new JvmPrimitiveType("DOUBLE", 7, PrimitiveType.f87108n, "double", "D", "java.lang.Double");
        f89774l = r10;
        f89779q = new JvmPrimitiveType[]{r3, r4, r5, r6, r7, r8, r9, r10};
        f89775m = new HashSet();
        f89776n = new HashMap();
        f89777o = new EnumMap(PrimitiveType.class);
        f89778p = new HashMap();
        JvmPrimitiveType[] r11 = values();
        int r12 = r11.length;
        int r13 = 0;
    L3:
        if (r13 >= r12) goto L5;
        JvmPrimitiveType r14 = r11[r13];
        f89775m.add(r14.o());
        f89776n.put(r14.i(), r14);
        f89777o.put(r14.k(), r14);
        f89778p.put(r14.h(), r14);
        r13 = r13 + 1;
        goto L3
    }

    private JvmPrimitiveType(String r3, int r4, PrimitiveType r5, String r6, String r7, String r8) {
        if (r5 != null) goto L4;
        a(6);
    L4:
        if (r6 != null) goto L6;
        a(7);
    L6:
        if (r7 != null) goto L8;
        a(8);
    L8:
        if (r8 != null) goto L10;
        a(9);
    L10:
        super(r3, r4);
        this.f89780a = r5;
        this.f89781b = r6;
        this.f89782c = r7;
        this.f89783d = new FqName(r8);
    }

    private static /* synthetic */ void a(int r7) {
        if (r7 == 2) goto L7;
        if (r7 == 4) goto L7;
        switch(r7) {
            case 10: goto L7;
            case 11: goto L7;
            case 12: goto L7;
            case 13: goto L7;
            default: goto L6;
        };
    L6:
        String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L8:
        if (r7 == 2) goto L12;
        if (r7 == 4) goto L44;
        switch(r7) {
            case 10: goto L45;
            case 11: goto L45;
            case 12: goto L45;
            case 13: goto L45;
            default: goto L11;
        };
    L11:
        int r4 = 3;
    L13:
        Object[] r5 = new Object[r4];
        switch(r7) {
            case 1: goto L21;
            case 2: goto L20;
            case 3: goto L19;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L21;
            case 8: goto L18;
            case 9: goto L16;
            case 10: goto L20;
            case 11: goto L20;
            case 12: goto L20;
            case 13: goto L20;
            default: goto L15;
        };
    L15:
        r5[0] = "className";
    L23:
        if (r7 == 2) goto L31;
        if (r7 == 4) goto L31;
        switch(r7) {
            case 10: goto L30;
            case 11: goto L29;
            case 12: goto L28;
            case 13: goto L27;
            default: goto L26;
        };
    L26:
        r5[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
    L32:
        switch(r7) {
            case 1: goto L36;
            case 2: goto L37;
            case 3: goto L36;
            case 4: goto L37;
            case 5: goto L35;
            case 6: goto L34;
            case 7: goto L34;
            case 8: goto L34;
            case 9: goto L34;
            case 10: goto L37;
            case 11: goto L37;
            case 12: goto L37;
            case 13: goto L37;
            default: goto L33;
        };
    L33:
        r5[2] = "isWrapperClassName";
        goto L37
    L34:
        r5[2] = "<init>";
        goto L37
    L35:
        r5[2] = "getByDesc";
        goto L37
    L36:
        r5[2] = "get";
    L37:
        String r6 = String.format(r3, r5);
        if (r7 == 2) goto L43;
        if (r7 == 4) goto L43;
        switch(r7) {
            case 10: goto L43;
            case 11: goto L43;
            case 12: goto L43;
            case 13: goto L43;
            default: goto L46;
        };
    L46:
        throw new IllegalArgumentException(r6);
    L43:
        throw new IllegalStateException(r6);
    L27:
        r5[1] = "getWrapperFqName";
        goto L32
    L28:
        r5[1] = "getDesc";
        goto L32
    L29:
        r5[1] = "getJavaKeywordName";
        goto L32
    L30:
        r5[1] = "getPrimitiveType";
    L31:
        r5[1] = "get";
        goto L32
    L16:
        r5[0] = "wrapperClassName";
        goto L23
    L17:
        r5[0] = "primitiveType";
        goto L23
    L18:
        r5[0] = CampaignEx.JSON_KEY_DESC;
        goto L23
    L19:
        r5[0] = "type";
        goto L23
    L20:
        r5[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
        goto L23
    L21:
        r5[0] = "name";
        goto L23
    L45:
        r4 = 2;
        goto L13
    L44:
        r4 = 2;
        goto L13
    L12:
        r4 = 2;
    L7:
        r3 = "@NotNull method %s.%s must not return null";
        goto L8
    }

    public static JvmPrimitiveType b(String r3) {
        if (r3 != null) goto L4;
        a(1);
    L4:
        JvmPrimitiveType r4 = (JvmPrimitiveType) f89776n.get(r3);
        if (r4 == null) goto L8;
        return r4;
    L8:
        throw new AssertionError("Non-primitive type name passed: " + r3);
    }

    public static JvmPrimitiveType d(PrimitiveType r3) {
        if (r3 != null) goto L4;
        a(3);
    L4:
        JvmPrimitiveType r4 = (JvmPrimitiveType) f89777o.get(r3);
        if (r4 != null) goto L7;
        a(4);
    L7:
        return r4;
    }

    public static JvmPrimitiveType valueOf(String r3) {
        return (JvmPrimitiveType) Enum.valueOf(JvmPrimitiveType.class, r3);
    }

    public static JvmPrimitiveType[] values() {
        return (JvmPrimitiveType[]) f89779q.clone();
    }

    public String h() {
        String r3 = this.f89782c;
        if (r3 != null) goto L5;
        a(12);
    L5:
        return r3;
    }

    public String i() {
        String r3 = this.f89781b;
        if (r3 != null) goto L5;
        a(11);
    L5:
        return r3;
    }

    public PrimitiveType k() {
        PrimitiveType r3 = this.f89780a;
        if (r3 != null) goto L5;
        a(10);
    L5:
        return r3;
    }

    public FqName o() {
        FqName r3 = this.f89783d;
        if (r3 != null) goto L5;
        a(13);
    L5:
        return r3;
    }
}
