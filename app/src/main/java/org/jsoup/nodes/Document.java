package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Tag;

/* JADX INFO: loaded from: classes6.dex */
public class Document extends Element {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private OutputSettings f99008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private QuirksMode f99009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f99010l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f99011m;

    public static class OutputSettings implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Entities.EscapeMode f99012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Charset f99013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ThreadLocal f99014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Entities.CoreCharset f99015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f99016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f99017f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f99018g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Syntax f99019h;

        public static final enum Syntax extends Enum<Syntax> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Syntax f99020a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final Syntax f99021b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final /* synthetic */ Syntax[] f99022c = null;

            static {
                Syntax r3 = new Syntax("html", 0);
                f99020a = r3;
                Syntax r4 = new Syntax("xml", 1);
                f99021b = r4;
                f99022c = new Syntax[]{r3, r4};
            }

            private Syntax(String r3, int r4) {
                super(r3, r4);
            }

            public static Syntax valueOf(String r3) {
                return (Syntax) Enum.valueOf(Syntax.class, r3);
            }

            public static Syntax[] values() {
                return (Syntax[]) f99022c.clone();
            }
        }

        public OutputSettings() {
            this.f99012a = Entities.EscapeMode.f99047f;
            this.f99014c = new ThreadLocal();
            this.f99016e = true;
            this.f99017f = false;
            this.f99018g = 1;
            this.f99019h = Syntax.f99020a;
            c(Charset.forName("UTF8"));
        }

        public OutputSettings b(String r3) {
            c(Charset.forName(r3));
            return this;
        }

        public OutputSettings c(Charset r3) {
            this.f99013b = r3;
            return this;
        }

        public /* bridge */ /* synthetic */ Object clone() {
            return e();
        }

        public OutputSettings e() {
            OutputSettings r3 = (OutputSettings) super.clone();     // Catch: CloneNotSupportedException -> L5
            r3.b(this.f99013b.name());
            r3.f99012a = Entities.EscapeMode.valueOf(this.f99012a.name());
            return r3;
        L5:
            e = move-exception;
            throw new RuntimeException(e);
        }

        CharsetEncoder f() {
            CharsetEncoder r3 = (CharsetEncoder) this.f99014c.get();
            if (r3 == null) goto L6;
            return r3;
        L6:
            return l();
        }

        public Entities.EscapeMode g() {
            return this.f99012a;
        }

        public int i() {
            return this.f99018g;
        }

        public boolean j() {
            return this.f99017f;
        }

        CharsetEncoder l() {
            CharsetEncoder r3 = this.f99013b.newEncoder();
            this.f99014c.set(r3);
            this.f99015d = Entities.CoreCharset.a(r3.charset().name());
            return r3;
        }

        public boolean m() {
            return this.f99016e;
        }

        public Syntax n() {
            return this.f99019h;
        }
    }

    public static final enum QuirksMode extends Enum<QuirksMode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final QuirksMode f99023a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final QuirksMode f99024b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final QuirksMode f99025c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ QuirksMode[] f99026d = null;

        static {
            QuirksMode r3 = new QuirksMode("noQuirks", 0);
            f99023a = r3;
            QuirksMode r4 = new QuirksMode("quirks", 1);
            f99024b = r4;
            QuirksMode r5 = new QuirksMode("limitedQuirks", 2);
            f99025c = r5;
            f99026d = new QuirksMode[]{r3, r4, r5};
        }

        private QuirksMode(String r3, int r4) {
            super(r3, r4);
        }

        public static QuirksMode valueOf(String r3) {
            return (QuirksMode) Enum.valueOf(QuirksMode.class, r3);
        }

        public static QuirksMode[] values() {
            return (QuirksMode[]) f99026d.clone();
        }
    }

    public Document(String r3) {
        super(Tag.i("#root", ParseSettings.f99124c), r3);
        this.f99008j = new OutputSettings();
        this.f99009k = QuirksMode.f99023a;
        this.f99011m = false;
        this.f99010l = r3;
    }

    @Override // org.jsoup.nodes.Element
    public /* bridge */ /* synthetic */ Element Z() {
        return v0();
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Object clone() {
        return v0();
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node l() {
        return v0();
    }

    public Document v0() {
        Document r3 = (Document) super.Z();
        r3.f99008j = this.f99008j.e();
        return r3;
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    public String w() {
        return "#document";
    }

    public OutputSettings w0() {
        return this.f99008j;
    }

    @Override // org.jsoup.nodes.Node
    public String y() {
        return super.f0();
    }
}
