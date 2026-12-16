package com.mbridge.msdk.foundation.same.task;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements Runnable {
    public static long id;
    public InterfaceC0261a mListener;
    public b mState;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.task.a$a, reason: collision with other inner class name */
    public interface InterfaceC0261a {
        void a(b r3);
    }

    public static final enum b extends Enum<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f54057a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f54058b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f54059c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f54060d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f54061e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ b[] f54062f = null;

        static {
            f54057a = new b("READY", 0);
            f54058b = new b("RUNNING", 1);
            f54059c = new b("PAUSE", 2);
            f54060d = new b("CANCEL", 3);
            f54061e = new b("FINISH", 4);
            f54062f = d();
        }

        private b(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ b[] d() {
            return new b[]{f54057a, f54058b, f54059c, f54060d, f54061e};
        }

        public static b valueOf(String r3) {
            return (b) Enum.valueOf(b.class, r3);
        }

        public static b[] values() {
            return (b[]) f54062f.clone();
        }
    }

    public a() {
        this.mState = b.f54057a;
        id++;
    }

    private void setState(b r3) {
        this.mState = r3;
        InterfaceC0261a r4 = this.mListener;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    public final void cancel() {
        b r3 = this.mState;
        b r4 = b.f54060d;
        if (r3 == r4) goto L6;
        setState(r4);
        cancelTask();
        return;
    }

    public abstract void cancelTask();

    public final long getId() {
        return id;
    }

    public b getState() {
        return this.mState;
    }

    public abstract void pauseTask(boolean r3);

    @Override // java.lang.Runnable
    public final void run() {
    L6:
        th = move-exception;
        th.printStackTrace();
        return;
    L3:
        if (this.mState != b.f54057a) goto L8;
        setState(b.f54058b);     // Catch: Throwable -> L6
        runTask();     // Catch: Throwable -> L6
        setState(b.f54061e);     // Catch: Throwable -> L6
        return;
    }

    public abstract void runTask();

    public void setOnStateChangeListener(InterfaceC0261a r3) {
        this.mListener = r3;
    }

    public final void setPause(boolean r4) {
        b r3 = this.mState;
        b r5 = b.f54059c;
        if (r3 != r5) goto L5;
        return;
    L5:
        if (r3 != b.f54060d) goto L7;
        return;
    L7:
        if (r3 == b.f54061e) goto L16;
        if (r4 == false) goto L11;
        setState(r5);
    L12:
        pauseTask(r4);
        return;
    L11:
        setState(b.f54058b);
        goto L12
    }
}
