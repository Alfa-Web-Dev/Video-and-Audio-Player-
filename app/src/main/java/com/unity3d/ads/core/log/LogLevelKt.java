package com.unity3d.ads.core.log;

import com.unity3d.ads.LogLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toLogLevelInternal", "Lcom/unity3d/ads/core/log/LogLevelInternal;", "Lcom/unity3d/ads/LogLevel;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LogLevelKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[LogLevel.values().length];
            r3[LogLevel.DISABLED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r3[LogLevel.ERROR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r3[LogLevel.INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r3[LogLevel.DEBUG.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r3[LogLevel.TRACE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            $EnumSwitchMapping$0 = r3;
        }
    }

    @NotNull
    public static final LogLevelInternal toLogLevelInternal(@NotNull LogLevel r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
        if (r4 == 1) goto L23;
        if (r4 == 2) goto L21;
        if (r4 == 3) goto L19;
        if (r4 == 4) goto L17;
        if (r4 != 5) goto L15;
        return LogLevelInternal.TRACE;
    L15:
        throw new NoWhenBranchMatchedException();
    L17:
        return LogLevelInternal.DEBUG;
    L19:
        return LogLevelInternal.INFO;
    L21:
        return LogLevelInternal.ERROR;
    L23:
        return LogLevelInternal.DISABLED;
    }
}
