package com.unity3d.ads.core.data.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"REUSE_RELOADED_INVALIDATION_REASON", "", "REUSE_NO_FILL_INVALIDATION_REASON", "REUSE_ERROR_INVALIDATION_REASON", "REUSE_DURING_RELOAD_INVALIDATION_REASON", "getInvalidationReason", "Lcom/unity3d/ads/core/data/model/AdRefreshState;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AdRefreshStateKt {

    @NotNull
    private static final String REUSE_DURING_RELOAD_INVALIDATION_REASON = "reuse_during_reload";

    @NotNull
    private static final String REUSE_ERROR_INVALIDATION_REASON = "reuse_error";

    @NotNull
    private static final String REUSE_NO_FILL_INVALIDATION_REASON = "reuse_no_fill";

    @NotNull
    private static final String REUSE_RELOADED_INVALIDATION_REASON = "reuse_reloaded";

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[AdRefreshState.values().length];
            r3[AdRefreshState.REUSE_RELOADED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r3[AdRefreshState.REUSE_NO_FILL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r3[AdRefreshState.REUSE_ERROR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r3[AdRefreshState.REUSE_DURING_RELOAD.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            $EnumSwitchMapping$0 = r3;
        }
    }

    @NotNull
    public static final String getInvalidationReason(@NotNull AdRefreshState r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
        if (r4 != 1) goto L5;
        return REUSE_RELOADED_INVALIDATION_REASON;
    L5:
        if (r4 != 2) goto L7;
        return REUSE_NO_FILL_INVALIDATION_REASON;
    L7:
        if (r4 != 3) goto L9;
        return REUSE_ERROR_INVALIDATION_REASON;
    L9:
        if (r4 != 4) goto L13;
        return REUSE_DURING_RELOAD_INVALIDATION_REASON;
    L13:
        throw new NoWhenBranchMatchedException();
    }
}
