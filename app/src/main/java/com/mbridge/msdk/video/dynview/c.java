package com.mbridge.msdk.video.dynview;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f57428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f57431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f57432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f57434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f57435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<CampaignEx> f57436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f57437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f57438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<String> f57439l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f57440m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f57441n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f57442o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57443p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f57444q;

    static /* synthetic */ class a {
    }

    public static class b implements InterfaceC0325c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f57445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f57446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f57447c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f57448d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f57449e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57450f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57451g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private View f57452h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<CampaignEx> f57453i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f57454j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f57455k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List<String> f57456l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f57457m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f57458n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f57459o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f57460p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f57461q;

        public b() {
            this.f57460p = 1;
        }

        static /* synthetic */ float a(b r3) {
            return r3.f57449e;
        }

        static /* synthetic */ float b(b r3) {
            return r3.f57448d;
        }

        static /* synthetic */ boolean c(b r3) {
            return r3.f57455k;
        }

        static /* synthetic */ List d(b r3) {
            return r3.f57456l;
        }

        static /* synthetic */ int e(b r3) {
            return r3.f57457m;
        }

        static /* synthetic */ String f(b r3) {
            return r3.f57458n;
        }

        static /* synthetic */ int g(b r3) {
            return r3.f57459o;
        }

        static /* synthetic */ int h(b r3) {
            return r3.f57460p;
        }

        static /* synthetic */ String i(b r3) {
            return r3.f57461q;
        }

        static /* synthetic */ int j(b r3) {
            return r3.f57450f;
        }

        static /* synthetic */ int k(b r3) {
            return r3.f57451g;
        }

        static /* synthetic */ Context l(b r3) {
            return r3.f57445a;
        }

        static /* synthetic */ String m(b r3) {
            return r3.f57446b;
        }

        static /* synthetic */ int n(b r3) {
            return r3.f57447c;
        }

        static /* synthetic */ View o(b r3) {
            return r3.f57452h;
        }

        static /* synthetic */ List p(b r3) {
            return r3.f57453i;
        }

        static /* synthetic */ int q(b r3) {
            return r3.f57454j;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public c build() {
            return new c(this, null);
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c fileDirs(List<String> r3) {
            this.f57456l = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c orientation(int r3) {
            this.f57450f = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c a(Context r3) {
            this.f57445a = r3.getApplicationContext();
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c b(int r3) {
            this.f57447c = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c c(String r3) {
            this.f57446b = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c d(int r3) {
            this.f57457m = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c e(int r3) {
            this.f57460p = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c f(int r3) {
            this.f57459o = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c a(float r3) {
            this.f57449e = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c b(float r3) {
            this.f57448d = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c c(int r3) {
            this.f57451g = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c a(View r3) {
            this.f57452h = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c b(String r3) {
            this.f57461q = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c a(List<CampaignEx> r3) {
            this.f57453i = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c a(int r3) {
            this.f57454j = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c a(boolean r3) {
            this.f57455k = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0325c
        public InterfaceC0325c a(String r3) {
            this.f57458n = r3;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.c$c, reason: collision with other inner class name */
    public interface InterfaceC0325c {
        InterfaceC0325c a(float r3);

        InterfaceC0325c a(int r3);

        InterfaceC0325c a(Context r3);

        InterfaceC0325c a(View r3);

        InterfaceC0325c a(String r3);

        InterfaceC0325c a(List<CampaignEx> r3);

        InterfaceC0325c a(boolean r3);

        InterfaceC0325c b(float r3);

        InterfaceC0325c b(int r3);

        InterfaceC0325c b(String r3);

        c build();

        InterfaceC0325c c(int r3);

        InterfaceC0325c c(String r3);

        InterfaceC0325c d(int r3);

        InterfaceC0325c e(int r3);

        InterfaceC0325c f(int r3);

        InterfaceC0325c fileDirs(List<String> r3);

        InterfaceC0325c orientation(int r3);
    }

    /* synthetic */ c(b r3, a r4) {
        this(r3);
    }

    public static b a() {
        return new b();
    }

    public List<CampaignEx> b() {
        return this.f57436i;
    }

    public Context c() {
        return this.f57428a;
    }

    public List<String> d() {
        return this.f57439l;
    }

    public int e() {
        return this.f57442o;
    }

    public String f() {
        return this.f57429b;
    }

    public int g() {
        return this.f57430c;
    }

    public int h() {
        return this.f57433f;
    }

    public View i() {
        return this.f57435h;
    }

    public int j() {
        return this.f57434g;
    }

    public float k() {
        return this.f57431d;
    }

    public int l() {
        return this.f57437j;
    }

    public float m() {
        return this.f57432e;
    }

    public String n() {
        return this.f57444q;
    }

    public int o() {
        return this.f57443p;
    }

    public boolean p() {
        return this.f57438k;
    }

    private c(b r3) {
        this.f57432e = b.a(r3);
        this.f57431d = b.b(r3);
        this.f57433f = b.j(r3);
        this.f57434g = b.k(r3);
        this.f57428a = b.l(r3);
        this.f57429b = b.m(r3);
        this.f57430c = b.n(r3);
        this.f57435h = b.o(r3);
        this.f57436i = b.p(r3);
        this.f57437j = b.q(r3);
        this.f57438k = b.c(r3);
        this.f57439l = b.d(r3);
        this.f57440m = b.e(r3);
        this.f57441n = b.f(r3);
        this.f57442o = b.g(r3);
        this.f57443p = b.h(r3);
        this.f57444q = b.i(r3);
    }
}
