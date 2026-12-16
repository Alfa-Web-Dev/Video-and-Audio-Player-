package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes2.dex */
public final class ErrorRequestCoordinator implements RequestCoordinator, Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f25422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RequestCoordinator f25423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Request f25424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Request f25425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f25426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f25427f;

    public ErrorRequestCoordinator(Object r3, RequestCoordinator r4) {
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25430d;
        this.f25426e = r5;
        this.f25427f = r5;
        this.f25422a = r3;
        this.f25423b = r4;
    }

    private boolean j(Request r3) {
        RequestCoordinator.RequestState r4 = this.f25426e;
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25432f;
        if (r4 == r5) goto L7;
        return r3.equals(this.f25424c);
    L7:
        if (r3.equals(this.f25425d) == false) goto L13;
        RequestCoordinator.RequestState r6 = this.f25427f;
        if (r6 == RequestCoordinator.RequestState.f25431e) goto L11;
        if (r6 != r5) goto L16;
        return true;
    L16:
        return false;
    L11:
        return true;
    L13:
        return false;
    }

    private boolean k() {
        RequestCoordinator r3 = this.f25423b;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.i(this) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean l() {
        RequestCoordinator r3 = this.f25423b;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.c(this) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean m() {
        RequestCoordinator r3 = this.f25423b;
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
        Object r3 = this.f25422a;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.f25424c.a() == false) goto L7;
    L12:
        boolean r4 = true;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        if (this.f25425d.a() == true) goto L12;
        r4 = false;
        goto L13
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void b(Request r3) {
        Object r4 = this.f25422a;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.f25424c) == false) goto L10;
        this.f25426e = RequestCoordinator.RequestState.f25431e;     // Catch: Throwable -> L7
    L12:
        RequestCoordinator r5 = this.f25423b;     // Catch: Throwable -> L7
        if (r5 == null) goto L15;
        r5.b(this);     // Catch: Throwable -> L7
    L15:
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L10:
        if (r3.equals(this.f25425d) == false) goto L12;
        this.f25427f = RequestCoordinator.RequestState.f25431e;     // Catch: Throwable -> L7
        goto L12
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean c(Request r3) {
        Object r4 = this.f25422a;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (l() == true) goto L7;
    L11:
        boolean r5 = false;
    L12:
        monitor-exit(r4);     // Catch: Throwable -> L9
        return r5;
    L7:
        if (j(r3) == false) goto L11;
        r5 = true;
        goto L12
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        Object r3 = this.f25422a;
        monitor-enter(r3);
        RequestCoordinator.RequestState r4 = RequestCoordinator.RequestState.f25430d;     // Catch: Throwable -> L7
        this.f25426e = r4;     // Catch: Throwable -> L7
        this.f25424c.clear();     // Catch: Throwable -> L7
        if (this.f25427f == r4) goto L9;
        this.f25427f = r4;     // Catch: Throwable -> L7
        this.f25425d.clear();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(Request r3) {
        Object r4 = this.f25422a;
        monitor-enter(r4);
        boolean r5 = m();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean e() {
        Object r3 = this.f25422a;
        monitor-enter(r3);
        RequestCoordinator.RequestState r4 = this.f25426e;     // Catch: Throwable -> L9
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25430d;     // Catch: Throwable -> L9
        if (r4 == r5) goto L7;
    L11:
        boolean r6 = false;
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r6;
    L7:
        if (this.f25427f != r5) goto L11;
        r6 = true;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean f(Request r4) {
        if ((r4 instanceof ErrorRequestCoordinator) == false) goto L10;
        ErrorRequestCoordinator r5 = (ErrorRequestCoordinator) r4;
        if (this.f25424c.f(r5.f25424c) == false) goto L10;
        if (this.f25425d.f(r5.f25425d) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void g(Request r3) {
        Object r4 = this.f25422a;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.f25425d) == true) goto L13;
        this.f25426e = RequestCoordinator.RequestState.f25432f;     // Catch: Throwable -> L9
        RequestCoordinator.RequestState r5 = this.f25427f;     // Catch: Throwable -> L9
        RequestCoordinator.RequestState r6 = RequestCoordinator.RequestState.f25428b;     // Catch: Throwable -> L9
        if (r5 == r6) goto L11;
        this.f25427f = r6;     // Catch: Throwable -> L9
        this.f25425d.h();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L13:
        this.f25427f = RequestCoordinator.RequestState.f25432f;     // Catch: Throwable -> L9
        RequestCoordinator r7 = this.f25423b;     // Catch: Throwable -> L9
        if (r7 == null) goto L16;
        r7.g(this);     // Catch: Throwable -> L9
    L16:
        monitor-exit(r4);     // Catch: Throwable -> L9
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        Object r3 = this.f25422a;
        monitor-enter(r3);
        RequestCoordinator r4 = this.f25423b;     // Catch: Throwable -> L7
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
        Object r3 = this.f25422a;
        monitor-enter(r3);
        RequestCoordinator.RequestState r4 = this.f25426e;     // Catch: Throwable -> L7
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25428b;     // Catch: Throwable -> L7
        if (r4 == r5) goto L9;
        this.f25426e = r5;     // Catch: Throwable -> L7
        this.f25424c.h();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean i(Request r3) {
        Object r4 = this.f25422a;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (k() == true) goto L7;
    L11:
        boolean r5 = false;
    L12:
        monitor-exit(r4);     // Catch: Throwable -> L9
        return r5;
    L7:
        if (r3.equals(this.f25424c) == false) goto L11;
        r5 = true;
        goto L12
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isComplete() {
        Object r3 = this.f25422a;
        monitor-enter(r3);
        RequestCoordinator.RequestState r4 = this.f25426e;     // Catch: Throwable -> L10
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25431e;     // Catch: Throwable -> L10
        if (r4 != r5) goto L7;
    L12:
        boolean r6 = true;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r6;
    L7:
        if (this.f25427f == r5) goto L12;
        r6 = false;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        Object r3 = this.f25422a;
        monitor-enter(r3);
        RequestCoordinator.RequestState r4 = this.f25426e;     // Catch: Throwable -> L10
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25428b;     // Catch: Throwable -> L10
        if (r4 != r5) goto L7;
    L12:
        boolean r6 = true;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r6;
    L7:
        if (this.f25427f == r5) goto L12;
        r6 = false;
    L10:
        th = move-exception;
        throw th;
    }

    public void n(Request r3, Request r4) {
        this.f25424c = r3;
        this.f25425d = r4;
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        Object r3 = this.f25422a;
        monitor-enter(r3);
        RequestCoordinator.RequestState r4 = this.f25426e;     // Catch: Throwable -> L7
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.f25428b;     // Catch: Throwable -> L7
        if (r4 != r5) goto L10;
        this.f25426e = RequestCoordinator.RequestState.f25429c;     // Catch: Throwable -> L7
        this.f25424c.pause();     // Catch: Throwable -> L7
    L10:
        if (this.f25427f != r5) goto L12;
        this.f25427f = RequestCoordinator.RequestState.f25429c;     // Catch: Throwable -> L7
        this.f25425d.pause();     // Catch: Throwable -> L7
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
