package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JsonParser implements Closeable, Versioned {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f31797a;

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.JsonParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31798a = null;

        static {
            int[] r3 = new int[JsonToken.values().length];
            f31798a = r3;
            r3[JsonToken.f31829n.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f31798a[JsonToken.f31830o.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static final enum Feature extends Enum<Feature> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Feature f31799b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Feature f31800c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Feature f31801d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Feature f31802e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Feature f31803f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Feature f31804g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Feature f31805h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Feature f31806i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ Feature[] f31807j = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f31808a;

        static {
            Feature r3 = new Feature("AUTO_CLOSE_SOURCE", 0, true);
            f31799b = r3;
            Feature r4 = new Feature("ALLOW_COMMENTS", 1, false);
            f31800c = r4;
            Feature r5 = new Feature("ALLOW_UNQUOTED_FIELD_NAMES", 2, false);
            f31801d = r5;
            Feature r6 = new Feature("ALLOW_SINGLE_QUOTES", 3, false);
            f31802e = r6;
            Feature r7 = new Feature("ALLOW_UNQUOTED_CONTROL_CHARS", 4, false);
            f31803f = r7;
            Feature r8 = new Feature("ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER", 5, false);
            f31804g = r8;
            Feature r9 = new Feature("ALLOW_NUMERIC_LEADING_ZEROS", 6, false);
            f31805h = r9;
            Feature r10 = new Feature("ALLOW_NON_NUMERIC_NUMBERS", 7, false);
            f31806i = r10;
            f31807j = new Feature[]{r3, r4, r5, r6, r7, r8, r9, r10};
        }

        private Feature(String r3, int r4, boolean r5) {
            super(r3, r4);
            this.f31808a = r5;
        }

        public static int d() {
            Feature[] r3 = values();
            int r4 = r3.length;
            int r5 = 0;
            int r6 = 0;
        L3:
            if (r5 >= r4) goto L8;
            Feature r7 = r3[r5];
            if (r7.h() == false) goto L7;
            r6 = r6 | r7.i();
        L7:
            r5 = r5 + 1;
            goto L3
        L8:
            return r6;
        }

        public static Feature valueOf(String r3) {
            return (Feature) Enum.valueOf(Feature.class, r3);
        }

        public static Feature[] values() {
            return (Feature[]) f31807j.clone();
        }

        public boolean h() {
            return this.f31808a;
        }

        public int i() {
            return 1 << ordinal();
        }
    }

    public static final enum NumberType extends Enum<NumberType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NumberType f31809a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final NumberType f31810b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final NumberType f31811c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final NumberType f31812d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final NumberType f31813e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final NumberType f31814f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ NumberType[] f31815g = null;

        static {
            NumberType r3 = new NumberType("INT", 0);
            f31809a = r3;
            NumberType r4 = new NumberType("LONG", 1);
            f31810b = r4;
            NumberType r5 = new NumberType("BIG_INTEGER", 2);
            f31811c = r5;
            NumberType r6 = new NumberType("FLOAT", 3);
            f31812d = r6;
            NumberType r7 = new NumberType("DOUBLE", 4);
            f31813e = r7;
            NumberType r8 = new NumberType("BIG_DECIMAL", 5);
            f31814f = r8;
            f31815g = new NumberType[]{r3, r4, r5, r6, r7, r8};
        }

        private NumberType(String r3, int r4) {
            super(r3, r4);
        }

        public static NumberType valueOf(String r3) {
            return (NumberType) Enum.valueOf(NumberType.class, r3);
        }

        public static NumberType[] values() {
            return (NumberType[]) f31815g.clone();
        }
    }

    protected JsonParser() {
    }

    public abstract String B();

    public boolean D(Feature r3) {
        int r4 = this.f31797a;
        if ((r3.i() & r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public abstract JsonToken H();

    public abstract JsonParser I();

    protected JsonParseException b(String r3) {
        return new JsonParseException(r3, k());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract BigInteger d();

    public byte h() {
        int r3 = r();
        if (r3 < (-128)) goto L9;
        if (r3 > 255) goto L9;
        return (byte) r3;
    L9:
        throw b("Numeric value (" + B() + ") out of range of Java byte");
    }

    public abstract JsonLocation k();

    public abstract String l();

    public abstract JsonToken m();

    public abstract BigDecimal n();

    public abstract double p();

    public abstract float q();

    public abstract int r();

    public abstract long t();

    public short y() {
        int r3 = r();
        if (r3 < (-32768)) goto L9;
        if (r3 > 32767) goto L9;
        return (short) r3;
    L9:
        throw b("Numeric value (" + B() + ") out of range of Java short");
    }
}
