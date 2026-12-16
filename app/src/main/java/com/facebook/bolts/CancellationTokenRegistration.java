package com.facebook.bolts;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\r\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0002\b\fJ\b\u0010\r\u001a\u00020\nH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/facebook/bolts/CancellationTokenRegistration;", "Ljava/io/Closeable;", "tokenSource", "Lcom/facebook/bolts/CancellationTokenSource;", "action", "Ljava/lang/Runnable;", "(Lcom/facebook/bolts/CancellationTokenSource;Ljava/lang/Runnable;)V", "closed", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "runAction", "runAction$facebook_bolts_release", "throwIfClosed", "facebook-bolts_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class CancellationTokenRegistration implements Closeable {

    @Nullable
    private Runnable action;
    private boolean closed;

    @Nullable
    private CancellationTokenSource tokenSource;

    public CancellationTokenRegistration(@NotNull CancellationTokenSource r3, @Nullable Runnable r4) {
        Intrinsics.h(r3, "tokenSource");
        this.action = r4;
        this.tokenSource = r3;
    }

    private final void throwIfClosed() {
        if (this.closed == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Object already closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.closed == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.closed = true;     // Catch: Throwable -> L11
        CancellationTokenSource r3 = this.tokenSource;     // Catch: Throwable -> L11
        if (r3 == null) goto L13;
        r3.unregister$facebook_bolts_release(this);     // Catch: Throwable -> L11
    L13:
        this.tokenSource = null;     // Catch: Throwable -> L11
        this.action = null;     // Catch: Throwable -> L11
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    public final void runAction$facebook_bolts_release() {
        monitor-enter(this);
        throwIfClosed();     // Catch: Throwable -> L6
        Runnable r3 = this.action;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.run();     // Catch: Throwable -> L6
    L8:
        close();     // Catch: Throwable -> L6
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
