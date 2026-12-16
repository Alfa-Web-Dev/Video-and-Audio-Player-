package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.InputDecorator;
import com.fasterxml.jackson.core.io.OutputDecorator;
import com.fasterxml.jackson.core.io.UTF8Writer;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.core.json.ReaderBasedJsonParser;
import com.fasterxml.jackson.core.json.UTF8JsonGenerator;
import com.fasterxml.jackson.core.json.WriterBasedJsonGenerator;
import com.fasterxml.jackson.core.sym.BytesToNameCanonicalizer;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.fasterxml.jackson.core.util.BufferRecycler;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes3.dex */
public class JsonFactory implements Versioned, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final int f31761k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final int f31762l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final int f31763m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final SerializableString f31764n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static final ThreadLocal f31765o = null;
    private static final long serialVersionUID = 8726401676402117450L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final transient CharsToNameCanonicalizer f31766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final transient BytesToNameCanonicalizer f31767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ObjectCodec f31768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f31769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f31770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f31771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected CharacterEscapes f31772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected InputDecorator f31773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected OutputDecorator f31774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected SerializableString f31775j;

    public static final enum Feature extends Enum<Feature> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Feature f31776b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Feature f31777c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Feature[] f31778d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f31779a;

        static {
            Feature r3 = new Feature("INTERN_FIELD_NAMES", 0, true);
            f31776b = r3;
            Feature r4 = new Feature("CANONICALIZE_FIELD_NAMES", 1, true);
            f31777c = r4;
            f31778d = new Feature[]{r3, r4};
        }

        private Feature(String r3, int r4, boolean r5) {
            super(r3, r4);
            this.f31779a = r5;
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
            return (Feature[]) f31778d.clone();
        }

        public boolean h() {
            return this.f31779a;
        }

        public int i() {
            return 1 << ordinal();
        }
    }

    static {
        f31761k = Feature.d();
        f31762l = JsonParser.Feature.d();
        f31763m = JsonGenerator.Feature.d();
        f31764n = DefaultPrettyPrinter.f32067f;
        f31765o = new ThreadLocal();
    }

    public JsonFactory() {
        this(null);
    }

    protected IOContext a(Object r3, boolean r4) {
        return new IOContext(k(), r3, r4);
    }

    protected JsonGenerator b(Writer r3, IOContext r4) {
        return c(r3, r4);
    }

    protected JsonGenerator c(Writer r4, IOContext r5) {
        WriterBasedJsonGenerator r3 = new WriterBasedJsonGenerator(r5, this.f31771f, this.f31768c, r4);
        CharacterEscapes r6 = this.f31772g;
        if (r6 == null) goto L5;
        r3.h0(r6);
    L5:
        SerializableString r7 = this.f31775j;
        if (r7 == f31764n) goto L8;
        r3.s0(r7);
    L8:
        return r3;
    }

    protected JsonParser d(InputStream r8, IOContext r9) {
        return new ByteSourceJsonBootstrapper(r9, r8).c(this.f31770e, this.f31768c, this.f31767b, this.f31766a, u(Feature.f31777c), u(Feature.f31776b));
    }

    protected JsonParser f(Reader r7, IOContext r8) {
        return new ReaderBasedJsonParser(r8, this.f31770e, r7, this.f31768c, this.f31766a.k(u(Feature.f31777c), u(Feature.f31776b)));
    }

    protected JsonParser g(InputStream r3, IOContext r4) {
        return d(r3, r4);
    }

    protected JsonParser h(Reader r3, IOContext r4) {
        return f(r3, r4);
    }

    protected JsonGenerator i(OutputStream r4, IOContext r5) {
        UTF8JsonGenerator r3 = new UTF8JsonGenerator(r5, this.f31771f, this.f31768c, r4);
        CharacterEscapes r6 = this.f31772g;
        if (r6 == null) goto L5;
        r3.h0(r6);
    L5:
        SerializableString r7 = this.f31775j;
        if (r7 == f31764n) goto L8;
        r3.s0(r7);
    L8:
        return r3;
    }

    protected Writer j(OutputStream r3, JsonEncoding r4, IOContext r5) {
        if (r4 != JsonEncoding.f31753c) goto L7;
        return new UTF8Writer(r5, r3);
    L7:
        return new OutputStreamWriter(r3, r4.d());
    }

    public BufferRecycler k() {
        ThreadLocal r3 = f31765o;
        SoftReference r4 = (SoftReference) r3.get();
        if (r4 != null) goto L5;
        BufferRecycler r5 = null;
    L6:
        if (r5 != null) goto L9;
        BufferRecycler r6 = new BufferRecycler();
        r3.set(new SoftReference(r6));
        return r6;
    L9:
        return r5;
    L5:
        r5 = (BufferRecycler) r4.get();
        goto L6
    }

    public final JsonFactory m(JsonGenerator.Feature r3, boolean r4) {
        if (r4 == false) goto L6;
        return s(r3);
    L6:
        return r(r3);
    }

    public JsonGenerator n(OutputStream r3, JsonEncoding r4) {
        IOContext r5 = a(r3, false);
        r5.n(r4);
        if (r4 != JsonEncoding.f31753c) goto L9;
        OutputDecorator r6 = this.f31774i;
        if (r6 == null) goto L8;
        r3 = r6.a(r5, r3);
    L8:
        return i(r3, r5);
    L9:
        Writer r7 = j(r3, r4, r5);
        OutputDecorator r8 = this.f31774i;
        if (r8 == null) goto L13;
        r7 = r8.b(r5, r7);
    L13:
        return b(r7, r5);
    }

    public JsonParser o(InputStream r3) {
        IOContext r4 = a(r3, false);
        InputDecorator r5 = this.f31773h;
        if (r5 == null) goto L6;
        r3 = r5.a(r4, r3);
    L6:
        return g(r3, r4);
    }

    public JsonParser p(Reader r3) {
        IOContext r4 = a(r3, false);
        InputDecorator r5 = this.f31773h;
        if (r5 == null) goto L6;
        r3 = r5.b(r4, r3);
    L6:
        return h(r3, r4);
    }

    public JsonParser q(String r3) {
        Reader r4 = new StringReader(r3);
        IOContext r5 = a(r4, true);
        InputDecorator r6 = this.f31773h;
        if (r6 == null) goto L6;
        r4 = r6.b(r5, r4);
    L6:
        return h(r4, r5);
    }

    public JsonFactory r(JsonGenerator.Feature r3) {
        int r4 = this.f31771f;
        this.f31771f = (~r3.i()) & r4;
        return this;
    }

    protected Object readResolve() {
        return new JsonFactory(this.f31768c);
    }

    public JsonFactory s(JsonGenerator.Feature r3) {
        int r4 = this.f31771f;
        this.f31771f = r3.i() | r4;
        return this;
    }

    public String t() {
        if (getClass() != JsonFactory.class) goto L6;
        return "JSON";
    L6:
        return null;
    }

    public final boolean u(Feature r3) {
        int r4 = this.f31769d;
        if ((r3.i() & r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public JsonFactory(ObjectCodec r3) {
        this.f31766a = CharsToNameCanonicalizer.f();
        this.f31767b = BytesToNameCanonicalizer.g();
        this.f31769d = f31761k;
        this.f31770e = f31762l;
        this.f31771f = f31763m;
        this.f31775j = f31764n;
        this.f31768c = r3;
    }
}
