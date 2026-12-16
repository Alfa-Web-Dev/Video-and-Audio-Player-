package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
final class FieldInfo implements Comparable<FieldInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final java.lang.reflect.Field f45237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FieldType f45238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f45239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final java.lang.reflect.Field f45241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f45242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f45243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f45244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final OneofInfo f45245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final java.lang.reflect.Field f45246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class f45247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f45248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Internal.EnumVerifier f45249m;

    /* JADX INFO: renamed from: com.google.protobuf.FieldInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45250a = null;

        static {
            int[] r3 = new int[FieldType.values().length];
            f45250a = r3;
            r3[FieldType.MESSAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f45250a[FieldType.GROUP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f45250a[FieldType.MESSAGE_LIST.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f45250a[FieldType.GROUP_LIST.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final class Builder {
        private java.lang.reflect.Field cachedSizeField;
        private boolean enforceUtf8;
        private Internal.EnumVerifier enumVerifier;
        private java.lang.reflect.Field field;
        private int fieldNumber;
        private Object mapDefaultEntry;
        private OneofInfo oneof;
        private Class<?> oneofStoredType;
        private java.lang.reflect.Field presenceField;
        private int presenceMask;
        private boolean required;
        private FieldType type;

        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        public FieldInfo build() {
            OneofInfo r3 = this.oneof;
            if (r3 != null) goto L5;
            Object r4 = this.mapDefaultEntry;
            if (r4 != null) goto L9;
            java.lang.reflect.Field r5 = this.presenceField;
            if (r5 != null) goto L13;
            Internal.EnumVerifier r6 = this.enumVerifier;
            if (r6 == null) goto L26;
            java.lang.reflect.Field r7 = this.cachedSizeField;
            if (r7 != null) goto L25;
            return FieldInfo.f(this.field, this.fieldNumber, this.type, r6);
        L25:
            return FieldInfo.o(this.field, this.fieldNumber, this.type, r6, r7);
        L26:
            java.lang.reflect.Field r8 = this.cachedSizeField;
            if (r8 != null) goto L31;
            return FieldInfo.e(this.field, this.fieldNumber, this.type, this.enforceUtf8);
        L31:
            return FieldInfo.l(this.field, this.fieldNumber, this.type, r8);
        L13:
            if (this.required == false) goto L17;
            return FieldInfo.h(this.field, this.fieldNumber, this.type, r5, this.presenceMask, this.enforceUtf8, this.enumVerifier);
        L17:
            return FieldInfo.d(this.field, this.fieldNumber, this.type, r5, this.presenceMask, this.enforceUtf8, this.enumVerifier);
        L9:
            return FieldInfo.i(this.field, this.fieldNumber, r4, this.enumVerifier);
        L5:
            return FieldInfo.k(this.fieldNumber, this.type, r3, this.oneofStoredType, this.enforceUtf8, this.enumVerifier);
        }

        public Builder withCachedSizeField(java.lang.reflect.Field r3) {
            this.cachedSizeField = r3;
            return this;
        }

        public Builder withEnforceUtf8(boolean r3) {
            this.enforceUtf8 = r3;
            return this;
        }

        public Builder withEnumVerifier(Internal.EnumVerifier r3) {
            this.enumVerifier = r3;
            return this;
        }

        public Builder withField(java.lang.reflect.Field r3) {
            if (this.oneof != null) goto L7;
            this.field = r3;
            return this;
        L7:
            throw new IllegalStateException("Cannot set field when building a oneof.");
        }

        public Builder withFieldNumber(int r3) {
            this.fieldNumber = r3;
            return this;
        }

        public Builder withMapDefaultEntry(Object r3) {
            this.mapDefaultEntry = r3;
            return this;
        }

        public Builder withOneof(OneofInfo r3, Class<?> r4) {
            if (this.field != null) goto L9;
            if (this.presenceField != null) goto L9;
            this.oneof = r3;
            this.oneofStoredType = r4;
            return this;
        L9:
            throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
        }

        public Builder withPresence(java.lang.reflect.Field r3, int r4) {
            this.presenceField = (java.lang.reflect.Field) Internal.checkNotNull(r3, "presenceField");
            this.presenceMask = r4;
            return this;
        }

        public Builder withRequired(boolean r3) {
            this.required = r3;
            return this;
        }

        public Builder withType(FieldType r3) {
            this.type = r3;
            return this;
        }

        private Builder() {
        }
    }

    private FieldInfo(java.lang.reflect.Field r3, int r4, FieldType r5, Class r6, java.lang.reflect.Field r7, int r8, boolean r9, boolean r10, OneofInfo r11, Class r12, Object r13, Internal.EnumVerifier r14, java.lang.reflect.Field r15) {
        this.f45237a = r3;
        this.f45238b = r5;
        this.f45239c = r6;
        this.f45240d = r4;
        this.f45241e = r7;
        this.f45242f = r8;
        this.f45243g = r9;
        this.f45244h = r10;
        this.f45245i = r11;
        this.f45247k = r12;
        this.f45248l = r13;
        this.f45249m = r14;
        this.f45246j = r15;
    }

    private static boolean E(int r3) {
        if (r3 != 0) goto L4;
        return false;
    L4:
        if ((r3 & (r3 - 1)) != 0) goto L9;
        return true;
    L9:
        return false;
    }

    private static void a(int r3) {
        if (r3 <= 0) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("fieldNumber must be positive: " + r3);
    }

    public static FieldInfo d(java.lang.reflect.Field r14, int r15, FieldType r16, java.lang.reflect.Field r17, int r18, boolean r19, Internal.EnumVerifier r20) {
        a(r15);
        Internal.checkNotNull(r14, "field");
        Internal.checkNotNull(r16, "fieldType");
        Internal.checkNotNull(r17, "presenceField");
        if (r17 == null) goto L10;
        if (E(r18) == true) goto L10;
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + r18);
    L10:
        return new FieldInfo(r14, r15, r16, null, r17, r18, false, r19, null, null, null, r20, null);
    }

    public static FieldInfo e(java.lang.reflect.Field r14, int r15, FieldType r16, boolean r17) {
        a(r15);
        Internal.checkNotNull(r14, "field");
        Internal.checkNotNull(r16, "fieldType");
        if (r16 == FieldType.MESSAGE_LIST) goto L9;
        if (r16 == FieldType.GROUP_LIST) goto L9;
        return new FieldInfo(r14, r15, r16, null, null, 0, false, r17, null, null, null, null, null);
    L9:
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static FieldInfo f(java.lang.reflect.Field r15, int r16, FieldType r17, Internal.EnumVerifier r18) {
        a(r16);
        Internal.checkNotNull(r15, "field");
        return new FieldInfo(r15, r16, r17, null, null, 0, false, false, null, null, null, r18, null);
    }

    public static FieldInfo h(java.lang.reflect.Field r14, int r15, FieldType r16, java.lang.reflect.Field r17, int r18, boolean r19, Internal.EnumVerifier r20) {
        a(r15);
        Internal.checkNotNull(r14, "field");
        Internal.checkNotNull(r16, "fieldType");
        Internal.checkNotNull(r17, "presenceField");
        if (r17 == null) goto L10;
        if (E(r18) == true) goto L10;
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + r18);
    L10:
        return new FieldInfo(r14, r15, r16, null, r17, r18, true, r19, null, null, null, r20, null);
    }

    public static FieldInfo i(java.lang.reflect.Field r15, int r16, Object r17, Internal.EnumVerifier r18) {
        Internal.checkNotNull(r17, "mapDefaultEntry");
        a(r16);
        Internal.checkNotNull(r15, "field");
        return new FieldInfo(r15, r16, FieldType.MAP, null, null, 0, false, true, null, null, r17, r18, null);
    }

    public static FieldInfo k(int r14, FieldType r15, OneofInfo r16, Class r17, boolean r18, Internal.EnumVerifier r19) {
        a(r14);
        Internal.checkNotNull(r15, "fieldType");
        Internal.checkNotNull(r16, "oneof");
        Internal.checkNotNull(r17, "oneofStoredType");
        if (r15.isScalar() == false) goto L7;
        return new FieldInfo(null, r14, r15, null, null, 0, false, r18, r16, r17, null, r19, null);
    L7:
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + r14 + " is of type " + r15);
    }

    public static FieldInfo l(java.lang.reflect.Field r14, int r15, FieldType r16, java.lang.reflect.Field r17) {
        a(r15);
        Internal.checkNotNull(r14, "field");
        Internal.checkNotNull(r16, "fieldType");
        if (r16 == FieldType.MESSAGE_LIST) goto L9;
        if (r16 == FieldType.GROUP_LIST) goto L9;
        return new FieldInfo(r14, r15, r16, null, null, 0, false, false, null, null, null, null, r17);
    L9:
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static FieldInfo o(java.lang.reflect.Field r15, int r16, FieldType r17, Internal.EnumVerifier r18, java.lang.reflect.Field r19) {
        a(r16);
        Internal.checkNotNull(r15, "field");
        return new FieldInfo(r15, r16, r17, null, null, 0, false, false, null, null, null, r18, r19);
    }

    public int A() {
        return this.f45242f;
    }

    public FieldType B() {
        return this.f45238b;
    }

    public boolean C() {
        return this.f45244h;
    }

    public boolean F() {
        return this.f45243g;
    }

    public int b(FieldInfo r3) {
        return this.f45240d - r3.f45240d;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(FieldInfo r3) {
        return b(r3);
    }

    public java.lang.reflect.Field p() {
        return this.f45246j;
    }

    public Internal.EnumVerifier s() {
        return this.f45249m;
    }

    public java.lang.reflect.Field t() {
        return this.f45237a;
    }

    public int u() {
        return this.f45240d;
    }

    public Object v() {
        return this.f45248l;
    }

    public Class w() {
        int r3 = AnonymousClass1.f45250a[this.f45238b.ordinal()];
        if (r3 != 1) goto L5;
    L14:
        java.lang.reflect.Field r4 = this.f45237a;
        if (r4 == null) goto L19;
        return r4.getType();
    L19:
        return this.f45247k;
    L5:
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L13;
        if (r3 == 4) goto L13;
        return null;
    L13:
        return this.f45239c;
    }

    public OneofInfo x() {
        return this.f45245i;
    }

    public java.lang.reflect.Field z() {
        return this.f45241e;
    }
}
