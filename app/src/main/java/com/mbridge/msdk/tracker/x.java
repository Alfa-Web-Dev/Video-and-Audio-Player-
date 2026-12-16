package com.mbridge.msdk.tracker;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f57204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f57205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f57206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f57207j;

    static /* synthetic */ class a {
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f57209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f57210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p f57211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f57212e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57213f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57214g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f57215h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private w f57216i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f57217j;

        public b() {
            this.f57208a = 50;
            this.f57209b = 15000;
            this.f57210c = 1;
            this.f57212e = 2;
            this.f57213f = 50;
            this.f57214g = 604800000;
        }

        static /* synthetic */ int a(b r3) {
            return r3.f57208a;
        }

        static /* synthetic */ int b(b r3) {
            return r3.f57209b;
        }

        static /* synthetic */ int c(b r3) {
            return r3.f57210c;
        }

        static /* synthetic */ int d(b r3) {
            return r3.f57212e;
        }

        static /* synthetic */ int e(b r3) {
            return r3.f57213f;
        }

        static /* synthetic */ int f(b r3) {
            return r3.f57214g;
        }

        static /* synthetic */ p g(b r3) {
            return r3.f57211d;
        }

        static /* synthetic */ d h(b r3) {
            return r3.f57215h;
        }

        static /* synthetic */ w i(b r3) {
            return r3.f57216i;
        }

        static /* synthetic */ f j(b r3) {
            return r3.f57217j;
        }

        public b a(int r3, p r4) {
            this.f57210c = r3;
            this.f57211d = r4;
            return this;
        }

        public b b(int r3) {
            if (r3 > 0) goto L5;
            this.f57208a = 50;
            return this;
        L5:
            this.f57208a = r3;
            return this;
        }

        public b c(int r3) {
            if (r3 >= 0) goto L5;
            this.f57209b = 15000;
            return this;
        L5:
            this.f57209b = r3;
            return this;
        }

        public b d(int r3) {
            if (r3 >= 0) goto L5;
            this.f57213f = 50;
            return this;
        L5:
            this.f57213f = r3;
            return this;
        }

        public b e(int r3) {
            if (r3 > 0) goto L5;
            this.f57212e = 2;
            return this;
        L5:
            this.f57212e = r3;
            return this;
        }

        public b a(int r3) {
            if (r3 >= 0) goto L5;
            this.f57214g = 604800000;
            return this;
        L5:
            this.f57214g = r3;
            return this;
        }

        public b a(d r3) {
            this.f57215h = r3;
            return this;
        }

        public b a(w r3) {
            this.f57216i = r3;
            return this;
        }

        public b a(f r3) {
            this.f57217j = r3;
            return this;
        }

        public x a() {
            if (y.b(this.f57215h) == false) goto L8;
            if (com.mbridge.msdk.tracker.a.f56954a == false) goto L8;
            Log.e("TrackManager", "decorate can not be null");
        L8:
            if (y.b(this.f57216i) == false) goto L13;
            if (com.mbridge.msdk.tracker.a.f56954a == false) goto L13;
            Log.e("TrackManager", "responseHandler can not be null");
        L13:
            if (y.b(this.f57211d) == true) goto L17;
            if (y.b(this.f57211d.b()) == true) goto L17;
        L20:
            return new x(this, null);
        L17:
            if (com.mbridge.msdk.tracker.a.f56954a == false) goto L20;
            Log.e("TrackManager", "networkStackConfig or stack can not be null");
            goto L20
        }
    }

    /* synthetic */ x(b r3, a r4) {
        this(r3);
    }

    private x(b r3) {
        this.f57198a = b.a(r3);
        this.f57199b = b.b(r3);
        this.f57200c = b.c(r3);
        this.f57201d = b.d(r3);
        this.f57202e = b.e(r3);
        this.f57203f = b.f(r3);
        this.f57204g = b.g(r3);
        this.f57205h = b.h(r3);
        this.f57206i = b.i(r3);
        this.f57207j = b.j(r3);
    }
}
