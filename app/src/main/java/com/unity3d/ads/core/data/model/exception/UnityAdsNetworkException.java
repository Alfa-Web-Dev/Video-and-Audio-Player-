package com.unity3d.ads.core.data.model.exception;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.core.data.model.OperationType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002BU\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", PglCryptUtils.KEY_MESSAGE, "", "type", "Lcom/unity3d/ads/core/data/model/OperationType;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "url", "protocol", "cronetCode", "client", "<init>", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/OperationType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getType", "()Lcom/unity3d/ads/core/data/model/OperationType;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUrl", "getProtocol", "getCronetCode", "getClient", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UnityAdsNetworkException extends Exception {

    @Nullable
    private final String client;

    @Nullable
    private final Integer code;

    @Nullable
    private final Integer cronetCode;

    @NotNull
    private final String message;

    @Nullable
    private final String protocol;

    @NotNull
    private final OperationType type;

    @Nullable
    private final String url;

    public /* synthetic */ UnityAdsNetworkException(String r8, OperationType r9, Integer r10, String r11, String r12, Integer r13, String r14, int r15, DefaultConstructorMarker r16) {
        if ((r15 & 2) == 0) goto L5;
        OperationType r3 = OperationType.UNKNOWN;
    L7:
        if ((r15 & 4) == 0) goto L9;
        Integer r4 = null;
    L11:
        if ((r15 & 8) == 0) goto L13;
        String r5 = null;
    L15:
        if ((r15 & 16) == 0) goto L17;
        String r6 = null;
    L19:
        if ((r15 & 32) == 0) goto L21;
        Integer r7 = null;
    L23:
        if ((r15 & 64) == 0) goto L26;
        String r17 = null;
    L27:
        this(r8, r3, r4, r5, r6, r7, r17);
        return;
    L26:
        r17 = r14;
        goto L27
    L21:
        r7 = r13;
        goto L23
    L17:
        r6 = r12;
        goto L19
    L13:
        r5 = r11;
        goto L15
    L9:
        r4 = r10;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    @Nullable
    public final String getClient() {
        return this.client;
    }

    @Nullable
    public final Integer getCode() {
        return this.code;
    }

    @Nullable
    public final Integer getCronetCode() {
        return this.cronetCode;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getProtocol() {
        return this.protocol;
    }

    @NotNull
    public final OperationType getType() {
        return this.type;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public UnityAdsNetworkException(@NotNull String r3, @NotNull OperationType r4, @Nullable Integer r5, @Nullable String r6, @Nullable String r7, @Nullable Integer r8, @Nullable String r9) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r4, "type");
        super(r3);
        this.message = r3;
        this.type = r4;
        this.code = r5;
        this.url = r6;
        this.protocol = r7;
        this.cronetCode = r8;
        this.client = r9;
    }
}
