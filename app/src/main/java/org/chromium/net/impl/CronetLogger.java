package org.chromium.net.impl;

import androidx.annotation.RequiresApi;
import com.google.android.gms.cast.MediaError;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CronetLogger {

    public static final enum CronetAdaptiveTrafficRequestState extends Enum<CronetAdaptiveTrafficRequestState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final CronetAdaptiveTrafficRequestState f97771a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CronetAdaptiveTrafficRequestState f97772b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CronetAdaptiveTrafficRequestState f97773c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final CronetAdaptiveTrafficRequestState f97774d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final CronetAdaptiveTrafficRequestState f97775e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final CronetAdaptiveTrafficRequestState f97776f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ CronetAdaptiveTrafficRequestState[] f97777g = null;

        static {
            CronetAdaptiveTrafficRequestState r3 = new CronetAdaptiveTrafficRequestState("CRONET_ADAPTIVE_TRAFFIC_REQUEST_STATE_UNKNOWN", 0);
            f97771a = r3;
            CronetAdaptiveTrafficRequestState r4 = new CronetAdaptiveTrafficRequestState("CRONET_ADAPTIVE_TRAFFIC_REQUEST_STATE_NOT_STARTED", 1);
            f97772b = r4;
            CronetAdaptiveTrafficRequestState r5 = new CronetAdaptiveTrafficRequestState("CRONET_ADAPTIVE_TRAFFIC_REQUEST_STATE_STARTED", 2);
            f97773c = r5;
            CronetAdaptiveTrafficRequestState r6 = new CronetAdaptiveTrafficRequestState("CRONET_ADAPTIVE_TRAFFIC_REQUEST_STATE_SUCCEEDED", 3);
            f97774d = r6;
            CronetAdaptiveTrafficRequestState r7 = new CronetAdaptiveTrafficRequestState("CRONET_ADAPTIVE_TRAFFIC_REQUEST_STATE_FAILED", 4);
            f97775e = r7;
            CronetAdaptiveTrafficRequestState r8 = new CronetAdaptiveTrafficRequestState("CRONET_ADAPTIVE_TRAFFIC_REQUEST_STATE_CANCELLED", 5);
            f97776f = r8;
            f97777g = new CronetAdaptiveTrafficRequestState[]{r3, r4, r5, r6, r7, r8};
        }

        private CronetAdaptiveTrafficRequestState(String r3, int r4) {
            super(r3, r4);
        }

        public static CronetAdaptiveTrafficRequestState valueOf(String r3) {
            return (CronetAdaptiveTrafficRequestState) Enum.valueOf(CronetAdaptiveTrafficRequestState.class, r3);
        }

        public static CronetAdaptiveTrafficRequestState[] values() {
            return (CronetAdaptiveTrafficRequestState[]) f97777g.clone();
        }
    }

    public static final class CronetAdaptiveTrafficTerminatedInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference f97778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicReference f97779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicReference f97780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final CronetSource f97781d;

        public CronetAdaptiveTrafficTerminatedInfo(CronetSource r3) {
            CronetAdaptiveTrafficRequestState r4 = CronetAdaptiveTrafficRequestState.f97771a;
            this.f97778a = new AtomicReference(r4);
            this.f97779b = new AtomicReference(r4);
            this.f97780c = new AtomicReference(CronetAdaptiveTrafficWinner.f97782a);
            this.f97781d = r3;
        }

        public CronetSource a() {
            return this.f97781d;
        }

        public CronetAdaptiveTrafficRequestState b() {
            return (CronetAdaptiveTrafficRequestState) this.f97779b.get();
        }

        public CronetAdaptiveTrafficRequestState c() {
            return (CronetAdaptiveTrafficRequestState) this.f97778a.get();
        }

        public CronetAdaptiveTrafficWinner d() {
            return (CronetAdaptiveTrafficWinner) this.f97780c.get();
        }

        public void e(CronetAdaptiveTrafficRequestState r3) {
            this.f97779b.set(r3);
        }

        public void f(CronetAdaptiveTrafficRequestState r3) {
            this.f97778a.set(r3);
        }

        public void g(CronetAdaptiveTrafficWinner r3) {
            if (this.f97780c.getAndSet(r3) != CronetAdaptiveTrafficWinner.f97782a) goto L6;
            return;
        L6:
            throw new IllegalStateException("Winner is already set");
        }
    }

    public static final enum CronetAdaptiveTrafficWinner extends Enum<CronetAdaptiveTrafficWinner> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final CronetAdaptiveTrafficWinner f97782a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CronetAdaptiveTrafficWinner f97783b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CronetAdaptiveTrafficWinner f97784c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ CronetAdaptiveTrafficWinner[] f97785d = null;

        static {
            CronetAdaptiveTrafficWinner r3 = new CronetAdaptiveTrafficWinner("CRONET_ADAPTIVE_TRAFFIC_WINNER_UNKNOWN", 0);
            f97782a = r3;
            CronetAdaptiveTrafficWinner r4 = new CronetAdaptiveTrafficWinner("CRONET_ADAPTIVE_TRAFFIC_WINNER_MAIN", 1);
            f97783b = r4;
            CronetAdaptiveTrafficWinner r5 = new CronetAdaptiveTrafficWinner("CRONET_ADAPTIVE_TRAFFIC_WINNER_FALLBACK", 2);
            f97784c = r5;
            f97785d = new CronetAdaptiveTrafficWinner[]{r3, r4, r5};
        }

        private CronetAdaptiveTrafficWinner(String r3, int r4) {
            super(r3, r4);
        }

        public static CronetAdaptiveTrafficWinner valueOf(String r3) {
            return (CronetAdaptiveTrafficWinner) Enum.valueOf(CronetAdaptiveTrafficWinner.class, r3);
        }

        public static CronetAdaptiveTrafficWinner[] values() {
            return (CronetAdaptiveTrafficWinner[]) f97785d.clone();
        }
    }

    public static class CronetEngineBuilderInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f97786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f97787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f97788c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f97789d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f97790e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f97791f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f97792g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f97793h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f97794i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f97795j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f97796k;

        public CronetEngineBuilderInfo(boolean r3, String r4, String r5, boolean r6, boolean r7, boolean r8, int r9, String r10, boolean r11, int r12, long r13) {
            this.f97786a = r3;
            this.f97787b = r4;
            this.f97788c = r5;
            this.f97789d = r6;
            this.f97790e = r7;
            this.f97791f = r8;
            this.f97792g = r9;
            this.f97793h = r10;
            this.f97794i = r11;
            this.f97795j = r12;
            this.f97796k = r13;
        }

        public long a() {
            return this.f97796k;
        }

        public String b() {
            return this.f97793h;
        }

        public int c() {
            return this.f97792g;
        }

        public int d() {
            return this.f97795j;
        }

        public boolean e() {
            return this.f97791f;
        }

        public boolean f() {
            return this.f97790e;
        }

        public boolean g() {
            return this.f97794i;
        }

        public boolean h() {
            return this.f97786a;
        }

        public boolean i() {
            return this.f97789d;
        }
    }

    public static final class CronetEngineBuilderInitializedInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f97797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Author f97798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f97799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CronetSource f97800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Boolean f97801e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CronetVersion f97802f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CronetVersion f97803g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f97804h;

        public static final enum Author extends Enum<Author> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Author f97805a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final Author f97806b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final /* synthetic */ Author[] f97807c = null;

            static {
                Author r3 = new Author("API", 0);
                f97805a = r3;
                Author r4 = new Author("IMPL", 1);
                f97806b = r4;
                f97807c = new Author[]{r3, r4};
            }

            private Author(String r3, int r4) {
                super(r3, r4);
            }

            public static Author valueOf(String r3) {
                return (Author) Enum.valueOf(Author.class, r3);
            }

            public static Author[] values() {
                return (Author[]) f97807c.clone();
            }
        }

        public CronetEngineBuilderInitializedInfo() {
            this.f97799c = -1;
            this.f97800d = CronetSource.f97814b;
        }
    }

    public static final class CronetInitializedInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f97808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f97809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f97810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f97811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f97812e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CronetSource f97813f;

        public CronetInitializedInfo() {
            this.f97809b = -1;
            this.f97810c = -1;
            this.f97811d = -1;
            this.f97813f = CronetSource.f97814b;
        }
    }

    public static final enum CronetSource extends Enum<CronetSource> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CronetSource f97814b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CronetSource f97815c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final CronetSource f97816d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final CronetSource f97817e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final CronetSource f97818f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final CronetSource f97819g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ CronetSource[] f97820h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f97821a;

        static {
            CronetSource r3 = new CronetSource("CRONET_SOURCE_UNSPECIFIED", 0, "Unspecified");
            f97814b = r3;
            CronetSource r4 = new CronetSource("CRONET_SOURCE_STATICALLY_LINKED", 1, "Statically Linked");
            f97815c = r4;
            CronetSource r5 = new CronetSource("CRONET_SOURCE_PLAY_SERVICES", 2, "Play Services");
            f97816d = r5;
            CronetSource r6 = new CronetSource("CRONET_SOURCE_FALLBACK", 3, "Fallback");
            f97817e = r6;
            CronetSource r7 = new CronetSource("CRONET_SOURCE_PLATFORM", 4, "HttpEngine");
            f97818f = r7;
            CronetSource r8 = new CronetSource("CRONET_SOURCE_FAKE", 5, "Fake");
            f97819g = r8;
            f97820h = new CronetSource[]{r3, r4, r5, r6, r7, r8};
        }

        private CronetSource(String r3, int r4, String r5) {
            super(r3, r4);
            this.f97821a = r5;
        }

        public static CronetSource valueOf(String r3) {
            return (CronetSource) Enum.valueOf(CronetSource.class, r3);
        }

        public static CronetSource[] values() {
            return (CronetSource[]) f97820h.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f97821a;
        }
    }

    @RequiresApi(26)
    public static class CronetTrafficInfo {
        private final long A;
        private final long B;
        private final Boolean C;
        private final boolean D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f97822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f97823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f97824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f97825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f97826e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Duration f97827f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f97828g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f97829h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f97830i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final RequestTerminalState f97831j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f97832k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f97833l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f97834m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f97835n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final boolean f97836o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f97837p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f97838q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f97839r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f97840s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final RequestFailureReason f97841t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f97842u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final String f97843v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final CronetSource f97844w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final long f97845x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final long f97846y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final long f97847z;

        public static final enum RequestFailureReason extends Enum<RequestFailureReason> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final RequestFailureReason f97848a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final RequestFailureReason f97849b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final RequestFailureReason f97850c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private static final /* synthetic */ RequestFailureReason[] f97851d = null;

            static {
                RequestFailureReason r3 = new RequestFailureReason("UNKNOWN", 0);
                f97848a = r3;
                RequestFailureReason r4 = new RequestFailureReason("NETWORK", 1);
                f97849b = r4;
                RequestFailureReason r5 = new RequestFailureReason("OTHER", 2);
                f97850c = r5;
                f97851d = new RequestFailureReason[]{r3, r4, r5};
            }

            private RequestFailureReason(String r3, int r4) {
                super(r3, r4);
            }

            public static RequestFailureReason valueOf(String r3) {
                return (RequestFailureReason) Enum.valueOf(RequestFailureReason.class, r3);
            }

            public static RequestFailureReason[] values() {
                return (RequestFailureReason[]) f97851d.clone();
            }
        }

        public static final enum RequestTerminalState extends Enum<RequestTerminalState> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final RequestTerminalState f97852a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final RequestTerminalState f97853b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final RequestTerminalState f97854c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private static final /* synthetic */ RequestTerminalState[] f97855d = null;

            static {
                RequestTerminalState r3 = new RequestTerminalState("SUCCEEDED", 0);
                f97852a = r3;
                RequestTerminalState r4 = new RequestTerminalState(MediaError.ERROR_TYPE_ERROR, 1);
                f97853b = r4;
                RequestTerminalState r5 = new RequestTerminalState("CANCELLED", 2);
                f97854c = r5;
                f97855d = new RequestTerminalState[]{r3, r4, r5};
            }

            private RequestTerminalState(String r3, int r4) {
                super(r3, r4);
            }

            public static RequestTerminalState valueOf(String r3) {
                return (RequestTerminalState) Enum.valueOf(RequestTerminalState.class, r3);
            }

            public static RequestTerminalState[] values() {
                return (RequestTerminalState[]) f97855d.clone();
            }
        }

        public CronetTrafficInfo(long r3, long r4, long r5, long r7, int r9, Duration r10, String r11, boolean r12, boolean r13, RequestTerminalState r14, int r15, int r16, int r17, boolean r18, boolean r19, int r20, int r21, int r22, int r23, RequestFailureReason r24, boolean r25, String r26, CronetSource r27, long r28, long r30, long r32, long r34, long r36, Boolean r38, boolean r39) {
            this.f97822a = r3;
            this.f97823b = r4;
            this.f97824c = r5;
            this.f97825d = r7;
            this.f97826e = r9;
            this.f97827f = r10;
            this.f97828g = r11;
            this.f97829h = r12;
            this.f97830i = r13;
            this.f97831j = r14;
            this.f97832k = r15;
            this.f97833l = r16;
            this.f97834m = r17;
            this.f97835n = r18;
            this.f97836o = r19;
            this.f97837p = r20;
            this.f97838q = r21;
            this.f97839r = r22;
            this.f97840s = r23;
            this.f97841t = r24;
            this.f97842u = r25;
            this.f97843v = r26;
            this.f97844w = r27;
            this.f97845x = r28;
            this.f97846y = r30;
            this.f97847z = r32;
            this.A = r34;
            this.B = r36;
            this.C = r38;
            this.D = r39;
        }

        public int A() {
            return this.f97837p;
        }

        public boolean B() {
            return this.D;
        }

        public Boolean C() {
            return this.C;
        }

        public boolean D() {
            return this.f97829h;
        }

        public boolean a() {
            return this.f97830i;
        }

        public int b() {
            return this.f97840s;
        }

        public CronetSource c() {
            return this.f97844w;
        }

        public String d() {
            return this.f97843v;
        }

        public RequestFailureReason e() {
            return this.f97841t;
        }

        public boolean f() {
            return this.f97836o;
        }

        public boolean g() {
            return this.f97835n;
        }

        public boolean h() {
            return this.f97842u;
        }

        public String i() {
            return this.f97828g;
        }

        public int j() {
            return this.f97838q;
        }

        public int k() {
            return this.f97832k;
        }

        public int l() {
            return this.f97834m;
        }

        public int m() {
            return this.f97839r;
        }

        public int n() {
            return this.f97833l;
        }

        public long o() {
            return this.f97823b;
        }

        public long p() {
            return this.f97822a;
        }

        public long q() {
            return this.f97825d;
        }

        public long r() {
            return this.f97824c;
        }

        public int s() {
            return this.f97826e;
        }

        public RequestTerminalState t() {
            return this.f97831j;
        }

        public long u() {
            return this.f97847z;
        }

        public long v() {
            return this.f97845x;
        }

        public long w() {
            return this.f97846y;
        }

        public long x() {
            return this.B;
        }

        public long y() {
            return this.A;
        }

        public Duration z() {
            return this.f97827f;
        }
    }

    public static class CronetVersion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f97856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f97857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f97858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f97859d;

        public CronetVersion(String r3) {
            String[] r4 = r3.split("\\.");
            this.f97856a = Integer.parseInt(r4[0]);
            this.f97857b = Integer.parseInt(r4[1]);
            this.f97858c = Integer.parseInt(r4[2]);
            this.f97859d = Integer.parseInt(r4[3]);
        }

        public int a() {
            return this.f97858c;
        }

        public int b() {
            return this.f97856a;
        }

        public int c() {
            return this.f97857b;
        }

        public int d() {
            return this.f97859d;
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append(this.f97856a);
            r3.append('.');
            r3.append(this.f97857b);
            r3.append('.');
            r3.append(this.f97858c);
            r3.append('.');
            r3.append(this.f97859d);
            return r3.toString();
        }
    }

    public CronetLogger() {
    }

    public abstract long a();

    public abstract void b(CronetSource r3, long r4, boolean r5, boolean r6);

    public abstract void c(CronetAdaptiveTrafficTerminatedInfo r3);

    public abstract void d(CronetEngineBuilderInitializedInfo r3);

    public abstract void e(long r3, CronetEngineBuilderInfo r4, CronetVersion r5, CronetSource r6);

    public abstract void f(CronetInitializedInfo r3);

    public abstract void g(long r3, CronetTrafficInfo r4);
}
