package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;

/* JADX INFO: loaded from: classes7.dex */
public class Flags {
    public static final BooleanFlagField A = null;
    public static final BooleanFlagField B = null;
    public static final BooleanFlagField C = null;
    public static final BooleanFlagField D = null;
    public static final BooleanFlagField E = null;
    public static final BooleanFlagField F = null;
    public static final BooleanFlagField G = null;
    public static final BooleanFlagField H = null;
    public static final BooleanFlagField I = null;
    public static final BooleanFlagField J = null;
    public static final BooleanFlagField K = null;
    public static final BooleanFlagField L = null;
    public static final BooleanFlagField M = null;
    public static final BooleanFlagField N = null;
    public static final BooleanFlagField O = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BooleanFlagField f89129a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BooleanFlagField f89130b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BooleanFlagField f89131c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FlagField f89132d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FlagField f89133e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FlagField f89134f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BooleanFlagField f89135g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BooleanFlagField f89136h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BooleanFlagField f89137i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BooleanFlagField f89138j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BooleanFlagField f89139k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final BooleanFlagField f89140l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final BooleanFlagField f89141m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final BooleanFlagField f89142n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final FlagField f89143o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final BooleanFlagField f89144p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BooleanFlagField f89145q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final BooleanFlagField f89146r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final BooleanFlagField f89147s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final BooleanFlagField f89148t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final BooleanFlagField f89149u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final BooleanFlagField f89150v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final BooleanFlagField f89151w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final BooleanFlagField f89152x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final BooleanFlagField f89153y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final BooleanFlagField f89154z = null;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class BooleanFlagField extends FlagField<Boolean> {
        public BooleanFlagField(int r3) {
            super(r3, 1, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        public /* bridge */ /* synthetic */ Object d(int r3) {
            return f(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        public /* bridge */ /* synthetic */ int e(Object r3) {
            return g((Boolean) r3);
        }

        public Boolean f(int r3) {
            boolean r4 = true;
            if ((r3 & (1 << this.f89156a)) != 0) goto L7;
            r4 = false;
        L7:
            return Boolean.valueOf(r4);
        }

        public int g(Boolean r3) {
            if (r3.booleanValue() == true) goto L5;
            return 0;
        L5:
            return 1 << this.f89156a;
        }
    }

    private static class EnumLiteFlagField<E extends Internal.EnumLite> extends FlagField<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Internal.EnumLite[] f89155c;

        public EnumLiteFlagField(int r3, Internal.EnumLite[] r4) {
            super(r3, g(r4), null);
            this.f89155c = r4;
        }

        private static /* synthetic */ void f(int r3) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"}));
        }

        private static int g(Object[] r4) {
            if (r4 != null) goto L4;
            f(0);
        L4:
            int r3 = r4.length - 1;
            if (r3 != 0) goto L7;
            return 1;
        L7:
            int r5 = 31;
        L8:
            if (r5 < 0) goto L15;
            if (((1 << r5) & r3) != 0) goto L12;
            r5 = r5 - 1;
            goto L8
        L12:
            return r5 + 1;
        L15:
            throw new IllegalStateException("Empty enum: " + r4.getClass());
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        public /* bridge */ /* synthetic */ Object d(int r3) {
            return h(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        public /* bridge */ /* synthetic */ int e(Object r3) {
            return i((Internal.EnumLite) r3);
        }

        public Internal.EnumLite h(int r6) {
            int r3 = (1 << this.f89157b) - 1;
            int r4 = this.f89156a;
            int r7 = (r6 & (r3 << r4)) >> r4;
            Internal.EnumLite[] r5 = this.f89155c;
            int r8 = r5.length;
            int r9 = 0;
        L3:
            if (r9 >= r8) goto L8;
            Internal.EnumLite r10 = r5[r9];
            if (r10.getNumber() == r7) goto L6;
            r9 = r9 + 1;
            goto L3
        L6:
            return r10;
        L8:
            return null;
        }

        public int i(Internal.EnumLite r3) {
            return r3.getNumber() << this.f89156a;
        }
    }

    public static abstract class FlagField<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f89156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f89157b;

        /* synthetic */ FlagField(int r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        public static FlagField a(FlagField r3, Internal.EnumLite[] r4) {
            return new EnumLiteFlagField(r3.f89156a + r3.f89157b, r4);
        }

        public static BooleanFlagField b(FlagField r3) {
            return new BooleanFlagField(r3.f89156a + r3.f89157b);
        }

        public static BooleanFlagField c() {
            return new BooleanFlagField(0);
        }

        public abstract Object d(int r3);

        public abstract int e(Object r3);

        private FlagField(int r3, int r4) {
            this.f89156a = r3;
            this.f89157b = r4;
        }
    }

    static {
        BooleanFlagField r3 = FlagField.c();
        f89129a = r3;
        f89130b = FlagField.b(r3);
        BooleanFlagField r4 = FlagField.c();
        f89131c = r4;
        FlagField r5 = FlagField.a(r4, ProtoBuf.Visibility.values());
        f89132d = r5;
        FlagField r6 = FlagField.a(r5, ProtoBuf.Modality.values());
        f89133e = r6;
        FlagField r7 = FlagField.a(r6, ProtoBuf.Class.Kind.values());
        f89134f = r7;
        BooleanFlagField r8 = FlagField.b(r7);
        f89135g = r8;
        BooleanFlagField r9 = FlagField.b(r8);
        f89136h = r9;
        BooleanFlagField r10 = FlagField.b(r9);
        f89137i = r10;
        BooleanFlagField r11 = FlagField.b(r10);
        f89138j = r11;
        BooleanFlagField r12 = FlagField.b(r11);
        f89139k = r12;
        f89140l = FlagField.b(r12);
        BooleanFlagField r13 = FlagField.b(r5);
        f89141m = r13;
        f89142n = FlagField.b(r13);
        FlagField r14 = FlagField.a(r6, ProtoBuf.MemberKind.values());
        f89143o = r14;
        BooleanFlagField r15 = FlagField.b(r14);
        f89144p = r15;
        BooleanFlagField r16 = FlagField.b(r15);
        f89145q = r16;
        BooleanFlagField r17 = FlagField.b(r16);
        f89146r = r17;
        BooleanFlagField r18 = FlagField.b(r17);
        f89147s = r18;
        BooleanFlagField r19 = FlagField.b(r18);
        f89148t = r19;
        BooleanFlagField r20 = FlagField.b(r19);
        f89149u = r20;
        BooleanFlagField r21 = FlagField.b(r20);
        f89150v = r21;
        f89151w = FlagField.b(r21);
        BooleanFlagField r22 = FlagField.b(r14);
        f89152x = r22;
        BooleanFlagField r23 = FlagField.b(r22);
        f89153y = r23;
        BooleanFlagField r24 = FlagField.b(r23);
        f89154z = r24;
        BooleanFlagField r25 = FlagField.b(r24);
        A = r25;
        BooleanFlagField r26 = FlagField.b(r25);
        B = r26;
        BooleanFlagField r27 = FlagField.b(r26);
        C = r27;
        BooleanFlagField r28 = FlagField.b(r27);
        D = r28;
        BooleanFlagField r29 = FlagField.b(r28);
        E = r29;
        F = FlagField.b(r29);
        BooleanFlagField r30 = FlagField.b(r4);
        G = r30;
        BooleanFlagField r31 = FlagField.b(r30);
        H = r31;
        I = FlagField.b(r31);
        BooleanFlagField r32 = FlagField.b(r6);
        J = r32;
        BooleanFlagField r33 = FlagField.b(r32);
        K = r33;
        L = FlagField.b(r33);
        BooleanFlagField r34 = FlagField.c();
        M = r34;
        N = FlagField.b(r34);
        O = FlagField.c();
    }

    private static /* synthetic */ void a(int r5) {
        Object[] r3 = new Object[3];
        if (r5 == 1) goto L18;
        if (r5 != 2) goto L6;
        r3[0] = "kind";
    L19:
        r3[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch(r5) {
            case 3: goto L25;
            case 4: goto L24;
            case 5: goto L24;
            case 6: goto L24;
            case 7: goto L23;
            case 8: goto L23;
            case 9: goto L23;
            case 10: goto L22;
            case 11: goto L22;
            default: goto L21;
        };
    L21:
        r3[2] = "getClassFlags";
    L27:
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", r3));
    L22:
        r3[2] = "getAccessorFlags";
        goto L27
    L23:
        r3[2] = "getPropertyFlags";
        goto L27
    L24:
        r3[2] = "getFunctionFlags";
        goto L27
    L25:
        r3[2] = "getConstructorFlags";
        goto L27
    L6:
        if (r5 == 5) goto L18;
        if (r5 != 6) goto L10;
    L16:
        r3[0] = "memberKind";
        goto L19
    L10:
        if (r5 == 8) goto L18;
        if (r5 == 9) goto L16;
        if (r5 == 11) goto L18;
        r3[0] = "visibility";
    L18:
        r3[0] = "modality";
        goto L19
    }

    public static int b(boolean r3, ProtoBuf.Visibility r4, ProtoBuf.Modality r5, boolean r6, boolean r7, boolean r8) {
        if (r4 != null) goto L4;
        a(10);
    L4:
        if (r5 != null) goto L7;
        a(11);
    L7:
        return ((((f89131c.g(Boolean.valueOf(r3)) | f89133e.e(r5)) | f89132d.e(r4)) | J.g(Boolean.valueOf(r6))) | K.g(Boolean.valueOf(r7))) | L.g(Boolean.valueOf(r8));
    }
}
