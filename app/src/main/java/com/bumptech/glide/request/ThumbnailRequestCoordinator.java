package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes2.dex */
public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RequestCoordinator f25479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f25480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Request f25481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Request f25482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f25483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f25484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25485g;

    public ThumbnailRequestCoordinator(Object r3, RequestCoordinator r4) {
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25430d;
        this.f25483e = r5;
        this.f25484f = r5;
        this.f25480b = r3;
        this.f25479a = r4;
    }

    private boolean j() {
        RequestCoordinator r3 = this.f25479a;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.i(this) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean k() {
        RequestCoordinator r3 = this.f25479a;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.c(this) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean l() {
        RequestCoordinator r3 = this.f25479a;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.d(this) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    public boolean a() {
        Object r3 = this.f25480b;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.f25482d.a() == false) goto L7;
    L12:
        boolean r4 = true;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        if (this.f25481c.a() == true) goto L12;
        r4 = false;
        goto L13
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void b(Request r3) {
        Object r4 = this.f25480b;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.f25482d) == false) goto L11;
        this.f25484f = RequestCoordinator.RequestState.f25431e;     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L11:
        this.f25483e = RequestCoordinator.RequestState.f25431e;     // Catch: Throwable -> L9
        RequestCoordinator r5 = this.f25479a;     // Catch: Throwable -> L9
        if (r5 == null) goto L15;
        r5.b(this);     // Catch: Throwable -> L9
    L15:
        if (this.f25484f.h() == true) goto L17;
        this.f25482d.clear();     // Catch: Throwable -> L9
    L17:
        monitor-exit(r4);     // Catch: Throwable -> L9
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean c(Request r3) {
        Object r4 = this.f25480b;
        monitor-enter(r4);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (k() == true) goto L7;
    L13:
        boolean r5 = false;
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L11
        return r5;
    L7:
        if (r3.equals(this.f25481c) == false) goto L13;
        if (a() == true) goto L13;
        r5 = true;
        goto L14
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        Object r3 = this.f25480b;
        monitor-enter(r3);
        this.f25485g = false;     // Catch: Throwable -> L8
        RequestCoordinator.RequestState r4 = RequestCoordinator.RequestState.f25430d;     // Catch: Throwable -> L8
        this.f25483e = r4;     // Catch: Throwable -> L8
        this.f25484f = r4;     // Catch: Throwable -> L8
        this.f25482d.clear();     // Catch: Throwable -> L8
        this.f25481c.clear();     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(Request r3) {
        Object r4 = this.f25480b;
        monitor-enter(r4);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (l() == true) goto L7;
    L14:
        boolean r5 = false;
    L15:
        monitor-exit(r4);     // Catch: Throwable -> L11
        return r5;
    L7:
        if (r3.equals(this.f25481c) == false) goto L9;
    L13:
        r5 = true;
        goto L15
    L9:
        if (this.f25483e == RequestCoordinator.RequestState.f25431e) goto L14;
        goto L14
    }

    @Override // com.bumptech.glide.request.Request
    public boolean e() {
        Object r3 = this.f25480b;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.f25483e != RequestCoordinator.RequestState.f25430d) goto L7;
        boolean r4 = true;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        r4 = false;
        goto L8
    }

    @Override // com.bumptech.glide.request.Request
    public boolean f(Request r4) {
        if ((r4 instanceof ThumbnailRequestCoordinator) == false) goto L20;
        ThumbnailRequestCoordinator r5 = (ThumbnailRequestCoordinator) r4;
        if (this.f25481c != null) goto L10;
        if (r5.f25481c != null) goto L20;
    L12:
        if (this.f25482d != null) goto L17;
        if (r5.f25482d != null) goto L20;
        return true;
    L17:
        if (this.f25482d.f(r5.f25482d) == false) goto L20;
        return true;
    L10:
        if (this.f25481c.f(r5.f25481c) == true) goto L12;
    L20:
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void g(Request r3) {
        Object r4 = this.f25480b;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.f25481c) == true) goto L11;
        this.f25484f = RequestCoordinator.RequestState.f25432f;     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L11:
        this.f25483e = RequestCoordinator.RequestState.f25432f;     // Catch: Throwable -> L9
        RequestCoordinator r5 = this.f25479a;     // Catch: Throwable -> L9
        if (r5 == null) goto L14;
        r5.g(this);     // Catch: Throwable -> L9
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L9
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        Object r3 = this.f25480b;
        monitor-enter(r3);
        RequestCoordinator r4 = this.f25479a;     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        RequestCoordinator r5 = r4.getRoot();     // Catch: Throwable -> L7
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r5;
    L9:
        r5 = this;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.Request
    public void h() {
        Object r3 = this.f25480b;
        monitor-enter(r3);
        this.f25485g = true;     // Catch: Throwable -> L22
    L12:
        th = move-exception;
        this.f25485g = false;     // Catch: Throwable -> L22
        throw th;     // Catch: Throwable -> L22
    L8:
        if (this.f25483e == RequestCoordinator.RequestState.f25431e) goto L15;
        RequestCoordinator.RequestState r4 = this.f25484f;     // Catch: Throwable -> L12
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25428b;     // Catch: Throwable -> L12
        if (r4 == r5) goto L15;
        this.f25484f = r5;     // Catch: Throwable -> L12
        this.f25482d.h();     // Catch: Throwable -> L12
    L15:
        if (this.f25485g == false) goto L19;
        RequestCoordinator.RequestState r6 = this.f25483e;     // Catch: Throwable -> L12
        RequestCoordinator.RequestState r7 = RequestCoordinator.RequestState.f25428b;     // Catch: Throwable -> L12
        if (r6 == r7) goto L19;
        this.f25483e = r7;     // Catch: Throwable -> L12
        this.f25481c.h();     // Catch: Throwable -> L12
    L19:
        this.f25485g = false;     // Catch: Throwable -> L22
        monitor-exit(r3);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean i(Request r3) {
        Object r4 = this.f25480b;
        monitor-enter(r4);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (j() == true) goto L7;
    L13:
        boolean r5 = false;
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L11
        return r5;
    L7:
        if (r3.equals(this.f25481c) == false) goto L13;
        if (this.f25483e == RequestCoordinator.RequestState.f25429c) goto L13;
        r5 = true;
        goto L14
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isComplete() {
        Object r3 = this.f25480b;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.f25483e != RequestCoordinator.RequestState.f25431e) goto L7;
        boolean r4 = true;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        r4 = false;
        goto L8
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        Object r3 = this.f25480b;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.f25483e != RequestCoordinator.RequestState.f25428b) goto L7;
        boolean r4 = true;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        r4 = false;
        goto L8
    }

    public void m(Request r3, Request r4) {
        this.f25481c = r3;
        this.f25482d = r4;
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        Object r3 = this.f25480b;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f25484f.h() == true) goto L10;
        this.f25484f = RequestCoordinator.RequestState.f25429c;     // Catch: Throwable -> L7
        this.f25482d.pause();     // Catch: Throwable -> L7
    L10:
        if (this.f25483e.h() == true) goto L12;
        this.f25483e = RequestCoordinator.RequestState.f25429c;     // Catch: Throwable -> L7
        this.f25481c.pause();     // Catch: Throwable -> L7
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L7
    }
}
