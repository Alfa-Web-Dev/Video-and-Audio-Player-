package com.unity3d.ads.core.data.model.exception;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsErrorKt;
import gatewayprotocol.v1.ErrorOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 '2\u00060\u0001j\u0002`\u0002:\u0001'BI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003JM\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", PglCryptUtils.KEY_MESSAGE, "", "throwable", "", "reason", "reasonDebug", "errorCode", "Lgatewayprotocol/v1/ErrorOuterClass$PublicErrorCode;", "errorToken", "Lcom/google/protobuf/ByteString;", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;Lgatewayprotocol/v1/ErrorOuterClass$PublicErrorCode;Lcom/google/protobuf/ByteString;)V", "getMessage", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "getReason", "getReasonDebug", "getErrorCode", "()Lgatewayprotocol/v1/ErrorOuterClass$PublicErrorCode;", "getErrorToken", "()Lcom/google/protobuf/ByteString;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitializationException extends Exception {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private final ErrorOuterClass.PublicErrorCode errorCode;

    @Nullable
    private final ByteString errorToken;

    @NotNull
    private final String message;

    @NotNull
    private final String reason;

    @Nullable
    private final String reasonDebug;

    @Nullable
    private final Throwable throwable;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b¨\u0006\t"}, d2 = {"Lcom/unity3d/ads/core/data/model/exception/InitializationException$Companion;", "", "<init>", "()V", "parseFrom", "Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @NotNull
        public final InitializationException parseFrom(@NotNull Exception r12) {
            Intrinsics.h(r12, "e");
            if ((r12 instanceof TimeoutCancellationException) == true) goto L27;
            if ((r12 instanceof NetworkTimeoutException) == true) goto L27;
            if ((r12 instanceof GatewayException) == false) goto L12;
            GatewayException r13 = (GatewayException) r12;
            return new InitializationException(r13.getMessage(), r13.getThrowable(), r13.getReason(), r13.getReasonDebug(), r13.getErrorCode(), r13.getErrorToken());
        L12:
            if ((r12 instanceof UnityAdsNetworkException) == false) goto L21;
            UnityAdsNetworkException r3 = (UnityAdsNetworkException) r12;
            if (r3.getCode() != null) goto L17;
            String r4 = "network";
        L16:
            String r5 = r4;
            return new InitializationException(UnityAdsErrorKt.MSG_INIT_FAIL_NETWORK_ERROR, r12, r5, r3.getMessage(), ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_NETWORK, null, 32, null);
        L17:
            r4 = "network." + r3.getCode();
            goto L16
        L21:
            if ((r12 instanceof InitializationException) == false) goto L25;
            return (InitializationException) r12;
        L25:
            return new InitializationException(UnityAdsErrorKt.MSG_INIT_FAIL_UNKNOWN_ERROR, r12, "unknown", r12.getMessage(), ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_UNKNOWN, null, 32, null);
        L27:
            return new InitializationException(UnityAdsErrorKt.MSG_INIT_FAIL_TIMEOUT, r12, "timeout", r12.getMessage(), ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT, null, 32, null);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ InitializationException(String r3, Throwable r4, String r5, String r6, ErrorOuterClass.PublicErrorCode r7, ByteString r8, int r9, DefaultConstructorMarker r10) {
        if ((r9 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r9 & 4) == 0) goto L9;
        r5 = "gateway";
    L9:
        if ((r9 & 8) == 0) goto L12;
        r6 = null;
    L12:
        if ((r9 & 16) == 0) goto L15;
        r7 = null;
    L15:
        if ((r9 & 32) == 0) goto L18;
        ByteString r11 = null;
    L17:
        ErrorOuterClass.PublicErrorCode r12 = r7;
        String r13 = r6;
        this(r3, r4, r5, r13, r12, r11);
        return;
    L18:
        r11 = r8;
        goto L17
    }

    public static /* synthetic */ InitializationException copy$default(InitializationException r3, String r4, Throwable r5, String r6, String r7, ErrorOuterClass.PublicErrorCode r8, ByteString r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = r3.message;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = r3.throwable;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = r3.reason;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = r3.reasonDebug;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = r3.errorCode;
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = r3.errorToken;
    L20:
        ErrorOuterClass.PublicErrorCode r12 = r8;
        ByteString r13 = r9;
        String r14 = r6;
        String r15 = r7;
        return r3.copy(r4, r5, r14, r15, r12, r13);
    }

    @NotNull
    public final String component1() {
        return this.message;
    }

    @Nullable
    public final Throwable component2() {
        return this.throwable;
    }

    @NotNull
    public final String component3() {
        return this.reason;
    }

    @Nullable
    public final String component4() {
        return this.reasonDebug;
    }

    @Nullable
    public final ErrorOuterClass.PublicErrorCode component5() {
        return this.errorCode;
    }

    @Nullable
    public final ByteString component6() {
        return this.errorToken;
    }

    @NotNull
    public final InitializationException copy(@NotNull String r9, @Nullable Throwable r10, @NotNull String r11, @Nullable String r12, @Nullable ErrorOuterClass.PublicErrorCode r13, @Nullable ByteString r14) {
        Intrinsics.h(r9, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r11, "reason");
        return new InitializationException(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InitializationException) == true) goto L8;
        return false;
    L8:
        InitializationException r6 = (InitializationException) r5;
        if (Intrinsics.c(this.message, r6.message) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.throwable, r6.throwable) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.reason, r6.reason) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.reasonDebug, r6.reasonDebug) == true) goto L21;
        return false;
    L21:
        if (this.errorCode == r6.errorCode) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.errorToken, r6.errorToken) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Nullable
    public final ErrorOuterClass.PublicErrorCode getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final ByteString getErrorToken() {
        return this.errorToken;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    @Nullable
    public final String getReasonDebug() {
        return this.reasonDebug;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        int r3 = this.message.hashCode() * 31;
        Throwable r4 = this.throwable;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((r3 + r6) * 31) + this.reason.hashCode()) * 31;
        String r8 = this.reasonDebug;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        ErrorOuterClass.PublicErrorCode r11 = this.errorCode;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        ByteString r14 = this.errorToken;
        if (r14 == null) goto L19;
        r5 = r14.hashCode();
    L19:
        return r13 + r5;
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "InitializationException(message=" + this.message + ", throwable=" + this.throwable + ", reason=" + this.reason + ", reasonDebug=" + this.reasonDebug + ", errorCode=" + this.errorCode + ", errorToken=" + this.errorToken + ')';
    }

    public InitializationException(@NotNull String r3, @Nullable Throwable r4, @NotNull String r5, @Nullable String r6, @Nullable ErrorOuterClass.PublicErrorCode r7, @Nullable ByteString r8) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r5, "reason");
        super(r3);
        this.message = r3;
        this.throwable = r4;
        this.reason = r5;
        this.reasonDebug = r6;
        this.errorCode = r7;
        this.errorToken = r8;
    }
}
