package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.LogLevel;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/unity3d/ads/core/data/model/InitializationConfigurationInternal;", "", AndroidGetAdPlayerContext.KEY_GAME_ID, "", "isTestModeEnabled", "", "logLevel", "Lcom/unity3d/ads/LogLevel;", "extras", "", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", "<init>", "(Ljava/lang/String;ZLcom/unity3d/ads/LogLevel;Ljava/util/Map;Lcom/unity3d/ads/MediationInfo;)V", "getGameId", "()Ljava/lang/String;", "()Z", "getLogLevel", "()Lcom/unity3d/ads/LogLevel;", "getExtras", "()Ljava/util/Map;", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitializationConfigurationInternal {

    @NotNull
    private final Map<String, String> extras;

    @NotNull
    private final String gameId;
    private final boolean isTestModeEnabled;

    @NotNull
    private final LogLevel logLevel;

    @Nullable
    private final MediationInfo mediationInfo;

    public InitializationConfigurationInternal(@NotNull String r3, boolean r4, @NotNull LogLevel r5, @NotNull Map<String, String> r6, @Nullable MediationInfo r7) {
        Intrinsics.h(r3, AndroidGetAdPlayerContext.KEY_GAME_ID);
        Intrinsics.h(r5, "logLevel");
        Intrinsics.h(r6, "extras");
        this.gameId = r3;
        this.isTestModeEnabled = r4;
        this.logLevel = r5;
        this.extras = r6;
        this.mediationInfo = r7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InitializationConfigurationInternal copy$default(InitializationConfigurationInternal r3, String r4, boolean r5, LogLevel r6, Map r7, MediationInfo r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.gameId;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r5 = r3.isTestModeEnabled;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r6 = r3.logLevel;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r7 = r3.extras;
    L15:
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.mediationInfo;
    L17:
        Map r11 = r7;
        MediationInfo r12 = r8;
        LogLevel r13 = r6;
        String r14 = r4;
        return r3.copy(r14, r5, r13, r11, r12);
    }

    @NotNull
    public final String component1() {
        return this.gameId;
    }

    public final boolean component2() {
        return this.isTestModeEnabled;
    }

    @NotNull
    public final LogLevel component3() {
        return this.logLevel;
    }

    @NotNull
    public final Map<String, String> component4() {
        return this.extras;
    }

    @Nullable
    public final MediationInfo component5() {
        return this.mediationInfo;
    }

    @NotNull
    public final InitializationConfigurationInternal copy(@NotNull String r8, boolean r9, @NotNull LogLevel r10, @NotNull Map<String, String> r11, @Nullable MediationInfo r12) {
        Intrinsics.h(r8, AndroidGetAdPlayerContext.KEY_GAME_ID);
        Intrinsics.h(r10, "logLevel");
        Intrinsics.h(r11, "extras");
        return new InitializationConfigurationInternal(r8, r9, r10, r11, r12);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InitializationConfigurationInternal) == true) goto L8;
        return false;
    L8:
        InitializationConfigurationInternal r6 = (InitializationConfigurationInternal) r5;
        if (Intrinsics.c(this.gameId, r6.gameId) == true) goto L12;
        return false;
    L12:
        if (this.isTestModeEnabled == r6.isTestModeEnabled) goto L15;
        return false;
    L15:
        if (this.logLevel == r6.logLevel) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.extras, r6.extras) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.mediationInfo, r6.mediationInfo) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final Map<String, String> getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final LogLevel getLogLevel() {
        return this.logLevel;
    }

    @Nullable
    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    public int hashCode() {
        int r3 = ((((((this.gameId.hashCode() * 31) + Boolean.hashCode(this.isTestModeEnabled)) * 31) + this.logLevel.hashCode()) * 31) + this.extras.hashCode()) * 31;
        MediationInfo r4 = this.mediationInfo;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final boolean isTestModeEnabled() {
        return this.isTestModeEnabled;
    }

    @NotNull
    public String toString() {
        return "InitializationConfigurationInternal(gameId=" + this.gameId + ", isTestModeEnabled=" + this.isTestModeEnabled + ", logLevel=" + this.logLevel + ", extras=" + this.extras + ", mediationInfo=" + this.mediationInfo + ')';
    }

    public /* synthetic */ InitializationConfigurationInternal(String r7, boolean r8, LogLevel r9, Map r10, MediationInfo r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = LogLevel.INFO;
    L5:
        LogLevel r3 = r9;
        if ((r12 & 8) == 0) goto L8;
        r10 = MapsKt.j();
    L8:
        Map r4 = r10;
        if ((r12 & 16) == 0) goto L11;
        r11 = null;
    L11:
        this(r7, r8, r3, r4, r11);
    }
}
