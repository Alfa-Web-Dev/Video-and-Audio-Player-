package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.io.SerializedString;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultPrettyPrinter implements PrettyPrinter, Instantiatable<DefaultPrettyPrinter>, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SerializedString f32067f = null;
    private static final long serialVersionUID = -5512586643324525213L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Indenter f32068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Indenter f32069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final SerializableString f32070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f32071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f32072e;

    public static class FixedSpaceIndenter implements Indenter, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static FixedSpaceIndenter f32073a = null;
        private static final long serialVersionUID = 1;

        static {
            f32073a = new FixedSpaceIndenter();
        }

        public FixedSpaceIndenter() {
        }

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        public void a(JsonGenerator r3, int r4) {
            r3.D(TokenParser.SP);
        }

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        public boolean isInline() {
            return true;
        }
    }

    public interface Indenter {
        void a(JsonGenerator r3, int r4);

        boolean isInline();
    }

    public static class Lf2SpacesIndenter implements Indenter, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static Lf2SpacesIndenter f32074a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final String f32075b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final char[] f32076c = null;
        private static final long serialVersionUID = 1;

        static {
            f32074a = new Lf2SpacesIndenter();
            String r3 = System.getProperty("line.separator");     // Catch: Throwable -> L5
        L6:
            if (r3 != null) goto L8;
            r3 = "\n";
        L8:
            f32075b = r3;
            char[] r4 = new char[64];
            f32076c = r4;
            Arrays.fill(r4, TokenParser.SP);
            return;
        L5:
            r3 = null;
            goto L6
        }

        public Lf2SpacesIndenter() {
        }

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        public void a(JsonGenerator r4, int r5) {
            r4.I(f32075b);
            if (r5 <= 0) goto L11;
            int r6 = r5 + r5;
        L6:
            if (r6 <= 64) goto L8;
            char[] r3 = f32076c;
            r4.J(r3, 0, 64);
            r6 = r6 - r3.length;
            goto L6
        L8:
            r4.J(f32076c, 0, r6);
            return;
        }

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        public boolean isInline() {
            return false;
        }
    }

    public static class NopIndenter implements Indenter, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static NopIndenter f32077a = null;
        private static final long serialVersionUID = 1;

        static {
            f32077a = new NopIndenter();
        }

        public NopIndenter() {
        }

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        public void a(JsonGenerator r3, int r4) {
        }

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        public boolean isInline() {
            return true;
        }
    }

    static {
        f32067f = new SerializedString(" ");
    }

    public DefaultPrettyPrinter() {
        this(f32067f);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void a(JsonGenerator r3) {
        SerializableString r4 = this.f32070c;
        if (r4 == null) goto L6;
        r3.H(r4);
        return;
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void b(JsonGenerator r3) {
        r3.D(',');
        this.f32068a.a(r3, this.f32072e);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void c(JsonGenerator r3) {
        this.f32069b.a(r3, this.f32072e);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void d(JsonGenerator r3, int r4) {
        if (this.f32068a.isInline() == true) goto L5;
        this.f32072e--;
    L5:
        if (r4 <= 0) goto L7;
        this.f32068a.a(r3, this.f32072e);
    L8:
        r3.D(']');
        return;
    L7:
        r3.D(TokenParser.SP);
        goto L8
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void f(JsonGenerator r3) {
        if (this.f32071d == false) goto L6;
        r3.I(" : ");
        return;
    L6:
        r3.D(':');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void g(JsonGenerator r3) {
        if (this.f32068a.isInline() == true) goto L5;
        this.f32072e++;
    L5:
        r3.D('[');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void h(JsonGenerator r3) {
        r3.D('{');
        if (this.f32069b.isInline() == true) goto L6;
        this.f32072e++;
        return;
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void i(JsonGenerator r3) {
        this.f32068a.a(r3, this.f32072e);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void j(JsonGenerator r3) {
        r3.D(',');
        this.f32069b.a(r3, this.f32072e);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void k(JsonGenerator r3, int r4) {
        if (this.f32069b.isInline() == true) goto L5;
        this.f32072e--;
    L5:
        if (r4 <= 0) goto L7;
        this.f32069b.a(r3, this.f32072e);
    L8:
        r3.D('}');
        return;
    L7:
        r3.D(TokenParser.SP);
        goto L8
    }

    public DefaultPrettyPrinter(SerializableString r3) {
        this.f32068a = FixedSpaceIndenter.f32073a;
        this.f32069b = Lf2SpacesIndenter.f32074a;
        this.f32071d = true;
        this.f32072e = 0;
        this.f32070c = r3;
    }
}
