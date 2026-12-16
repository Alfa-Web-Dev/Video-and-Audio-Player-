package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public abstract class sd4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f14380a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f14381b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f14382c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f14383d = 0;

    public static enum a extends Enum<a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f14384c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f14385d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f14386e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f14387f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f14388g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f14389h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f14390i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f14391j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f14392k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f14393l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f14394m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f14395n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f14396o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f14397p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f14398q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f14399r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f14400s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f14401t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ a[] f14402u = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f14403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14404b;

        /* JADX INFO: renamed from: ads_mobile_sdk.sd4$a$a, reason: collision with other inner class name */
        public final enum C0000a extends a {
            /* synthetic */ C0000a(String r3, int r4, b r5, int r6, rl4 r7) {
                this(r3, r4, r5, r6);
            }

            private C0000a(String r7, int r8, b r9, int r10) {
                super(r7, r8, r9, r10, null);
            }
        }

        public final enum b extends a {
            /* synthetic */ b(String r3, int r4, b r5, int r6, rl4 r7) {
                this(r3, r4, r5, r6);
            }

            private b(String r7, int r8, b r9, int r10) {
                super(r7, r8, r9, r10, null);
            }
        }

        public final enum c extends a {
            /* synthetic */ c(String r3, int r4, b r5, int r6, rl4 r7) {
                this(r3, r4, r5, r6);
            }

            private c(String r7, int r8, b r9, int r10) {
                super(r7, r8, r9, r10, null);
            }
        }

        public final enum d extends a {
            /* synthetic */ d(String r3, int r4, b r5, int r6, rl4 r7) {
                this(r3, r4, r5, r6);
            }

            private d(String r7, int r8, b r9, int r10) {
                super(r7, r8, r9, r10, null);
            }
        }

        static {
            f14384c = new a("DOUBLE", 0, b.f14408e, 1);
            f14385d = new a("FLOAT", 1, b.f14407d, 5);
            b r3 = b.f14406c;
            f14386e = new a("INT64", 2, r3, 0);
            f14387f = new a("UINT64", 3, r3, 0);
            b r4 = b.f14405b;
            f14388g = new a("INT32", 4, r4, 0);
            f14389h = new a("FIXED64", 5, r3, 1);
            f14390i = new a("FIXED32", 6, r4, 5);
            f14391j = new a("BOOL", 7, b.f14409f, 0);
            String r10 = "STRING";
            int r11 = 8;
            f14392k = new C0000a(r10, r11, b.f14410g, 2, null);
            b r13 = b.f14413j;
            String r12 = "GROUP";
            int r14 = 9;
            f14393l = new b(r12, r14, r13, 3, null);
            String r15 = "MESSAGE";
            int r16 = 10;
            f14394m = new c(r15, r16, r13, 2, null);
            String r17 = "BYTES";
            int r18 = 11;
            f14395n = new d(r17, r18, b.f14411h, 2, null);
            f14396o = new a("UINT32", 12, r4, 0);
            f14397p = new a("ENUM", 13, b.f14412i, 0);
            f14398q = new a("SFIXED32", 14, r4, 5);
            f14399r = new a("SFIXED64", 15, r3, 1);
            f14400s = new a("SINT32", 16, r4, 0);
            f14401t = new a("SINT64", 17, r3, 0);
            f14402u = d();
        }

        /* synthetic */ a(String r3, int r4, b r5, int r6, rl4 r7) {
            this(r3, r4, r5, r6);
        }

        private static /* synthetic */ a[] d() {
            return new a[]{f14384c, f14385d, f14386e, f14387f, f14388g, f14389h, f14390i, f14391j, f14392k, f14393l, f14394m, f14395n, f14396o, f14397p, f14398q, f14399r, f14400s, f14401t};
        }

        public static a[] values() {
            return (a[]) f14402u.clone();
        }

        public b e() {
            return this.f14403a;
        }

        public int f() {
            return this.f14404b;
        }

        private a(String r3, int r4, b r5, int r6) {
            super(r3, r4);
            this.f14403a = r5;
            this.f14404b = r6;
        }
    }

    public static final enum b extends Enum<b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f14405b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f14406c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f14407d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f14408e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f14409f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f14410g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f14411h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f14412i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f14413j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ b[] f14414k = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f14415a;

        static {
            f14405b = new b("INT", 0, 0);
            f14406c = new b("LONG", 1, 0L);
            f14407d = new b("FLOAT", 2, Float.valueOf(0.0f));
            f14408e = new b("DOUBLE", 3, Double.valueOf(0.0d));
            f14409f = new b("BOOLEAN", 4, Boolean.FALSE);
            f14410g = new b("STRING", 5, "");
            f14411h = new b("BYTE_STRING", 6, ev.f4099b);
            f14412i = new b("ENUM", 7, null);
            f14413j = new b("MESSAGE", 8, null);
            f14414k = d();
        }

        private b(String r3, int r4, Object r5) {
            super(r3, r4);
            this.f14415a = r5;
        }

        private static /* synthetic */ b[] d() {
            return new b[]{f14405b, f14406c, f14407d, f14408e, f14409f, f14410g, f14411h, f14412i, f14413j};
        }

        public static b[] values() {
            return (b[]) f14414k.clone();
        }
    }

    static {
        f14380a = a(1, 3);
        f14381b = a(1, 4);
        f14382c = a(2, 0);
        f14383d = a(3, 2);
    }

    public static int a(int r3) {
        return r3 >>> 3;
    }

    public static int b(int r3) {
        return r3 & 7;
    }

    public static int a(int r3, int r4) {
        return (r3 << 3) | r4;
    }
}
