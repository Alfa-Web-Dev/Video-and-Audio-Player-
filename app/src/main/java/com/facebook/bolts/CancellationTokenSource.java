package com.facebook.bolts;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0016J\u0016\u0010\u001e\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001fH\u0002J\u0017\u0010 \u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0000¢\u0006\u0002\b#J\r\u0010$\u001a\u00020\u0016H\u0000¢\u0006\u0002\b%J\b\u0010&\u001a\u00020\u0016H\u0002J\b\u0010'\u001a\u00020(H\u0016J\u0015\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u000eH\u0000¢\u0006\u0002\b+R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006,"}, d2 = {"Lcom/facebook/bolts/CancellationTokenSource;", "Ljava/io/Closeable;", "()V", "cancellationRequested", "", "closed", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "isCancellationRequested", "()Z", "lock", "", "registrations", "", "Lcom/facebook/bolts/CancellationTokenRegistration;", "scheduledCancellation", "Ljava/util/concurrent/ScheduledFuture;", BidResponsed.KEY_TOKEN, "Lcom/facebook/bolts/CancellationToken;", "getToken", "()Lcom/facebook/bolts/CancellationToken;", "cancel", "", "cancelAfter", "delay", "", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "cancelScheduledCancellation", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "notifyListeners", "", "register", "action", "Ljava/lang/Runnable;", "register$facebook_bolts_release", "throwIfCancellationRequested", "throwIfCancellationRequested$facebook_bolts_release", "throwIfClosed", InAppPurchaseConstants.METHOD_TO_STRING, "", "unregister", "registration", "unregister$facebook_bolts_release", "facebook-bolts_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class CancellationTokenSource implements Closeable {
    private boolean cancellationRequested;
    private boolean closed;

    @NotNull
    private final ScheduledExecutorService executor;

    @NotNull
    private final Object lock;

    @NotNull
    private final List<CancellationTokenRegistration> registrations;

    @Nullable
    private ScheduledFuture<?> scheduledCancellation;

    public CancellationTokenSource() {
        this.lock = new Object();
        this.registrations = new ArrayList();
        this.executor = BoltsExecutors.Companion.scheduled$facebook_bolts_release();
    }

    public static /* synthetic */ void a(CancellationTokenSource r3) {
        cancelAfter$lambda$6$lambda$5(r3);
    }

    private static final void cancelAfter$lambda$6$lambda$5(CancellationTokenSource r3) {
        Intrinsics.h(r3, "this$0");
        Object r4 = r3.lock;
        monitor-enter(r4);
        r3.scheduledCancellation = null;     // Catch: Throwable -> L9
        Unit r5 = Unit.f86163a;     // Catch: Throwable -> L9
        monitor-exit(r4);
        r3.cancel();
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private final void cancelScheduledCancellation() {
        ScheduledFuture<?> r3 = this.scheduledCancellation;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.cancel(true);
        this.scheduledCancellation = null;
    }

    private final void notifyListeners(List<CancellationTokenRegistration> r3) {
        Iterator<CancellationTokenRegistration> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().runAction$facebook_bolts_release();
        goto L4
    }

    private final void throwIfClosed() {
        if (this.closed == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Object already closed");
    }

    public final void cancel() {
        Object r3 = this.lock;
        monitor-enter(r3);
        throwIfClosed();     // Catch: Throwable -> L12
        if (this.cancellationRequested == false) goto L8;
        monitor-exit(r3);
        return;
    L8:
        cancelScheduledCancellation();     // Catch: Throwable -> L12
        this.cancellationRequested = true;     // Catch: Throwable -> L12
        ArrayList r4 = new ArrayList(this.registrations);     // Catch: Throwable -> L12
        Unit r5 = Unit.f86163a;     // Catch: Throwable -> L12
        monitor-exit(r3);
        notifyListeners(r4);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public final void cancelAfter(long r3) {
        cancelAfter(r3, TimeUnit.MILLISECONDS);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Object r3 = this.lock;
        monitor-enter(r3);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.closed == false) goto L8;
        monitor-exit(r3);
        return;
    L8:
        cancelScheduledCancellation();     // Catch: Throwable -> L12
        Iterator<CancellationTokenRegistration> r4 = this.registrations.iterator();     // Catch: Throwable -> L12
    L10:
        if (r4.hasNext() == false) goto L14;
        r4.next().close();     // Catch: Throwable -> L12
        goto L10
    L14:
        this.registrations.clear();     // Catch: Throwable -> L12
        this.closed = true;     // Catch: Throwable -> L12
        Unit r5 = Unit.f86163a;     // Catch: Throwable -> L12
        monitor-exit(r3);
    }

    @NotNull
    public final CancellationToken getToken() {
        Object r3 = this.lock;
        monitor-enter(r3);
        throwIfClosed();     // Catch: Throwable -> L7
        CancellationToken r4 = new CancellationToken(this);     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean isCancellationRequested() {
        Object r3 = this.lock;
        monitor-enter(r3);
        throwIfClosed();     // Catch: Throwable -> L7
        boolean r4 = this.cancellationRequested;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final CancellationTokenRegistration register$facebook_bolts_release(@Nullable Runnable r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        throwIfClosed();     // Catch: Throwable -> L7
        CancellationTokenRegistration r5 = new CancellationTokenRegistration(this, r3);     // Catch: Throwable -> L7
        if (this.cancellationRequested == false) goto L9;
        r5.runAction$facebook_bolts_release();     // Catch: Throwable -> L7
        Unit r6 = Unit.f86163a;     // Catch: Throwable -> L7
    L10:
        monitor-exit(r4);
        return r5;
    L9:
        this.registrations.add(r5);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    public final void throwIfCancellationRequested$facebook_bolts_release() throws CancellationException {
        Object r3 = this.lock;
        monitor-enter(r3);
        throwIfClosed();     // Catch: Throwable -> L9
        if (this.cancellationRequested == true) goto L12;
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L9
        monitor-exit(r3);
        return;
    L12:
        throw new CancellationException();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @NotNull
    public String toString() {
        StringCompanionObject r3 = StringCompanionObject.f86636a;
        String r4 = String.format(Locale.US, "%s@%s[cancellationRequested=%s]", Arrays.copyOf(new Object[]{CancellationTokenSource.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(isCancellationRequested())}, 3));
        Intrinsics.g(r4, "format(locale, format, *args)");
        return r4;
    }

    public final void unregister$facebook_bolts_release(@NotNull CancellationTokenRegistration r3) {
        Intrinsics.h(r3, "registration");
        Object r4 = this.lock;
        monitor-enter(r4);
        throwIfClosed();     // Catch: Throwable -> L7
        this.registrations.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private final void cancelAfter(long r4, TimeUnit r6) {
        if (r4 < (-1)) goto L25;
        if (r4 != 0) goto L8;
        cancel();
        return;
    L8:
        Object r3 = this.lock;
        monitor-enter(r3);
    L17:
        th = move-exception;
        throw th;
    L11:
        if (this.cancellationRequested == false) goto L14;
        monitor-exit(r3);
        return;
    L14:
        cancelScheduledCancellation();     // Catch: Throwable -> L17
        if (r4 == (-1)) goto L19;
        this.scheduledCancellation = this.executor.schedule(new a(this), r4, r6);     // Catch: Throwable -> L17
    L19:
        Unit r5 = Unit.f86163a;     // Catch: Throwable -> L17
        monitor-exit(r3);
        return;
    L25:
        throw new IllegalArgumentException("Delay must be >= -1");
    }
}
