package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class AbstractService implements Service {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ListenerCallQueue.Event f38047d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ListenerCallQueue.Event f38048e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ListenerCallQueue.Event f38049f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ListenerCallQueue.Event f38050g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ListenerCallQueue.Event f38051h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ListenerCallQueue.Event f38052i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ListenerCallQueue.Event f38053j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ListenerCallQueue.Event f38054k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Monitor f38055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ListenerCallQueue f38056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile StateSnapshot f38057c;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractService$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38062a = null;

        static {
            int[] r3 = new int[Service.State.values().length];
            f38062a = r3;
            r3[Service.State.f38298a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            f38062a[Service.State.f38299b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            f38062a[Service.State.f38300c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            f38062a[Service.State.f38301d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            f38062a[Service.State.f38302e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            f38062a[Service.State.f38303f.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    private final class HasReachedRunningGuard extends Monitor.Guard {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractService f38063c;

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean a() {
            if (this.f38063c.state().compareTo(Service.State.f38300c) < 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    private final class IsStartableGuard extends Monitor.Guard {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractService f38064c;

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean a() {
            if (this.f38064c.state() != Service.State.f38298a) goto L6;
            return true;
        L6:
            return false;
        }
    }

    private final class IsStoppableGuard extends Monitor.Guard {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractService f38065c;

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean a() {
            if (this.f38065c.state().compareTo(Service.State.f38300c) > 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    private final class IsStoppedGuard extends Monitor.Guard {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractService f38066c;

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean a() {
            if (this.f38066c.state().compareTo(Service.State.f38302e) < 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    private static final class StateSnapshot {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Service.State f38067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f38068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Throwable f38069c;

        StateSnapshot(Service.State r5, boolean r6, Throwable r7) {
            boolean r3 = true;
            if (r6 == true) goto L5;
        L8:
            boolean r4 = true;
        L9:
            Preconditions.l(r4, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", r5);
            if (r7 == null) goto L12;
            boolean r8 = true;
        L14:
            if (r5 != Service.State.f38303f) goto L16;
            boolean r9 = true;
        L17:
            if (r8 == r9) goto L20;
            r3 = false;
        L20:
            Preconditions.n(r3, "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", r5, r7);
            this.f38067a = r5;
            this.f38068b = r6;
            this.f38069c = r7;
            return;
        L16:
            r9 = false;
            goto L17
        L12:
            r8 = false;
            goto L14
        L5:
            if (r5 == Service.State.f38299b) goto L8;
            r4 = false;
            goto L9
        }

        Service.State a() {
            if (this.f38068b == false) goto L9;
            if (this.f38067a != Service.State.f38299b) goto L9;
            return Service.State.f38301d;
        L9:
            return this.f38067a;
        }
    }

    static {
        f38047d = new AnonymousClass1();
        f38048e = new AnonymousClass2();
        Service.State r3 = Service.State.f38299b;
        f38049f = d(r3);
        Service.State r4 = Service.State.f38300c;
        f38050g = d(r4);
        f38051h = e(Service.State.f38298a);
        f38052i = e(r3);
        f38053j = e(r4);
        f38054k = e(Service.State.f38301d);
    }

    private void a() {
        if (this.f38055a.b() == true) goto L6;
        this.f38056b.b();
        return;
    }

    private void b(final Service.State r3, final Throwable r4) {
        this.f38056b.c(new AnonymousClass5(this, r3, r4));
    }

    private static ListenerCallQueue.Event d(final Service.State r3) {
        return new AnonymousClass4(r3);
    }

    private static ListenerCallQueue.Event e(final Service.State r3) {
        return new AnonymousClass3(r3);
    }

    protected final void c(Throwable r5) {
        Preconditions.t(r5);
        this.f38055a.a();
        Service.State r3 = state();     // Catch: Throwable -> L17
        int r4 = AnonymousClass6.f38062a[r3.ordinal()];     // Catch: Throwable -> L17
        if (r4 == 1) goto L20;
        if (r4 != 2) goto L8;
    L14:
        this.f38057c = new StateSnapshot(Service.State.f38303f, false, r5);     // Catch: Throwable -> L17
        b(r3, r5);     // Catch: Throwable -> L17
    L15:
        this.f38055a.d();
        a();
        return;
    L8:
        if (r4 == 3) goto L14;
        if (r4 == 4) goto L14;
        if (r4 != 5) goto L15;
    L20:
        throw new IllegalStateException("Failed while in state:" + r3, r5);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        this.f38055a.d();
        a();
        throw th;
    }

    @Override // com.google.common.util.concurrent.Service
    public final Service.State state() {
        return this.f38057c.a();
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + state() + "]";
    }
}
