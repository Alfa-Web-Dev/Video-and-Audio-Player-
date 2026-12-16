package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes2.dex */
public interface RequestCoordinator {

    public static final enum RequestState extends Enum<RequestState> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final RequestState f25428b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final RequestState f25429c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final RequestState f25430d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final RequestState f25431e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final RequestState f25432f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ RequestState[] f25433g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f25434a;

        static {
            f25428b = new RequestState("RUNNING", 0, false);
            f25429c = new RequestState("PAUSED", 1, false);
            f25430d = new RequestState("CLEARED", 2, false);
            f25431e = new RequestState("SUCCESS", 3, true);
            f25432f = new RequestState("FAILED", 4, true);
            f25433g = d();
        }

        private RequestState(String r3, int r4, boolean r5) {
            super(r3, r4);
            this.f25434a = r5;
        }

        private static /* synthetic */ RequestState[] d() {
            return new RequestState[]{f25428b, f25429c, f25430d, f25431e, f25432f};
        }

        public static RequestState valueOf(String r3) {
            return (RequestState) Enum.valueOf(RequestState.class, r3);
        }

        public static RequestState[] values() {
            return (RequestState[]) f25433g.clone();
        }

        boolean h() {
            return this.f25434a;
        }
    }

    boolean a();

    void b(Request r3);

    boolean c(Request r3);

    boolean d(Request r3);

    void g(Request r3);

    RequestCoordinator getRoot();

    boolean i(Request r3);
}
