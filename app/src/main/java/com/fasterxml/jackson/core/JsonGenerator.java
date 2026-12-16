package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.io.Flushable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JsonGenerator implements Closeable, Flushable, Versioned {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PrettyPrinter f31780a;

    public static final enum Feature extends Enum<Feature> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Feature f31781c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Feature f31782d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Feature f31783e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Feature f31784f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Feature f31785g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Feature f31786h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Feature f31787i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ Feature[] f31788j = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f31789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f31790b;

        static {
            Feature r3 = new Feature("AUTO_CLOSE_TARGET", 0, true);
            f31781c = r3;
            Feature r4 = new Feature("AUTO_CLOSE_JSON_CONTENT", 1, true);
            f31782d = r4;
            Feature r5 = new Feature("QUOTE_FIELD_NAMES", 2, true);
            f31783e = r5;
            Feature r6 = new Feature("QUOTE_NON_NUMERIC_NUMBERS", 3, true);
            f31784f = r6;
            Feature r7 = new Feature("WRITE_NUMBERS_AS_STRINGS", 4, false);
            f31785g = r7;
            Feature r8 = new Feature("FLUSH_PASSED_TO_STREAM", 5, true);
            f31786h = r8;
            Feature r9 = new Feature("ESCAPE_NON_ASCII", 6, false);
            f31787i = r9;
            f31788j = new Feature[]{r3, r4, r5, r6, r7, r8, r9};
        }

        private Feature(String r3, int r4, boolean r5) {
            super(r3, r4);
            this.f31790b = 1 << ordinal();
            this.f31789a = r5;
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
            return (Feature[]) f31788j.clone();
        }

        public boolean h() {
            return this.f31789a;
        }

        public int i() {
            return this.f31790b;
        }
    }

    protected JsonGenerator() {
    }

    public abstract void B(BigInteger r3);

    public abstract void D(char r3);

    public void H(SerializableString r3) {
        I(r3.getValue());
    }

    public abstract void I(String r3);

    public abstract void J(char[] r3, int r4, int r5);

    public abstract void K();

    public abstract void M();

    public abstract void O(String r3);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public PrettyPrinter d() {
        return this.f31780a;
    }

    public JsonGenerator e(PrettyPrinter r3) {
        this.f31780a = r3;
        return this;
    }

    @Override // java.io.Flushable
    public abstract void flush();

    public abstract JsonGenerator h();

    public abstract void j(boolean r3);

    public abstract void k();

    public abstract void l();

    public abstract void m(String r3);

    public abstract void n();

    public abstract void p(double r3);

    public abstract void q(float r3);

    public abstract void r(int r3);

    public abstract void t(long r3);

    public abstract void y(BigDecimal r3);
}
