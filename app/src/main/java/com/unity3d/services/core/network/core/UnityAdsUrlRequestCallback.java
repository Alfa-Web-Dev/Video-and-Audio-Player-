package com.unity3d.services.core.network.core;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b \u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0016\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ \u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ \u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/unity3d/services/core/network/core/UnityAdsUrlRequestCallback;", "Lorg/chromium/net/UrlRequest$Callback;", "<init>", "()V", "bytesReceived", "Ljava/io/ByteArrayOutputStream;", "receiveChannel", "Ljava/nio/channels/WritableByteChannel;", "kotlin.jvm.PlatformType", "onRedirectReceived", "", "request", "Lorg/chromium/net/UrlRequest;", "info", "Lorg/chromium/net/UrlResponseInfo;", "newLocationUrl", "", "onResponseStarted", "onReadCompleted", "byteBuffer", "Ljava/nio/ByteBuffer;", "onSucceeded", "bodyBytes", "", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class UnityAdsUrlRequestCallback extends UrlRequest.Callback {
    private static final int BYTE_BUFFER_CAPACITY_BYTES = 16384;

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final ByteArrayOutputStream bytesReceived;
    private final WritableByteChannel receiveChannel;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/unity3d/services/core/network/core/UnityAdsUrlRequestCallback$Companion;", "", "<init>", "()V", "BYTE_BUFFER_CAPACITY_BYTES", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public UnityAdsUrlRequestCallback() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        this.bytesReceived = r3;
        this.receiveChannel = Channels.newChannel(r3);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onReadCompleted(@NotNull UrlRequest r3, @NotNull UrlResponseInfo r4, @NotNull ByteBuffer r5) {
        Intrinsics.h(r3, "request");
        Intrinsics.h(r4, "info");
        Intrinsics.h(r5, "byteBuffer");
        r5.flip();
        Result.Companion r6 = Result.f86128b;     // Catch: Throwable -> L5
        this.receiveChannel.write(r5);     // Catch: Throwable -> L5
        r5.clear();     // Catch: Throwable -> L5
        r3.read(r5);     // Catch: Throwable -> L5
        Object r7 = Result.b(Unit.f86163a);     // Catch: Throwable -> L5
    L8:
        if (Result.f(r7) == null) goto L13;
        r3.cancel();
        onFailed(r3, r4, null);
        return;
    L13:
        return;
    L5:
        th = move-exception;
        Result.Companion r8 = Result.f86128b;
        r7 = Result.b(ResultKt.a(th));
        goto L8
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onRedirectReceived(@NotNull UrlRequest r3, @Nullable UrlResponseInfo r4, @Nullable String r5) {
        Intrinsics.h(r3, "request");
        r3.followRedirect();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(@NotNull UrlRequest r3, @NotNull UrlResponseInfo r4) {
        Intrinsics.h(r3, "request");
        Intrinsics.h(r4, "info");
        r3.read(ByteBuffer.allocateDirect(16384));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(@NotNull UrlRequest r3, @NotNull UrlResponseInfo r4) {
        Intrinsics.h(r3, "request");
        Intrinsics.h(r4, "info");
        Result.Companion r5 = Result.f86128b;     // Catch: Throwable -> L5
        Object r6 = Result.b(this.bytesReceived.toByteArray());     // Catch: Throwable -> L5
    L8:
        if (Result.i(r6) == false) goto L11;
        byte[] r7 = (byte[]) r6;
        Intrinsics.e(r7);
        onSucceeded(r3, r4, r7);
    L11:
        if (Result.f(r6) == null) goto L16;
        onFailed(r3, r4, null);
        return;
    L16:
        return;
    L5:
        th = move-exception;
        Result.Companion r8 = Result.f86128b;
        r6 = Result.b(ResultKt.a(th));
        goto L8
    }

    public abstract void onSucceeded(@NotNull UrlRequest r3, @NotNull UrlResponseInfo r4, @NotNull byte[] r5);
}
