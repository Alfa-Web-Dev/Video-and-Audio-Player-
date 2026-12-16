package com.unity3d.ads.core.extensions;

import com.unity3d.ads.AdFormat;
import gatewayprotocol.v1.AdFormatOuterClass;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toProtoAdFormat", "Lgatewayprotocol/v1/AdFormatOuterClass$AdFormat;", "Lcom/unity3d/ads/AdFormat;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
public final class AdFormatExtensions {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[AdFormat.values().length];
            r3[AdFormat.UNSPECIFIED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r3[AdFormat.BANNER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r3[AdFormat.INTERSTITIAL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r3[AdFormat.REWARDED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            $EnumSwitchMapping$0 = r3;
        }
    }

    @NotNull
    public static final AdFormatOuterClass.AdFormat toProtoAdFormat(@NotNull AdFormat r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
        if (r4 == 1) goto L19;
        if (r4 == 2) goto L17;
        if (r4 == 3) goto L15;
        if (r4 != 4) goto L13;
        return AdFormatOuterClass.AdFormat.AD_FORMAT_REWARDED;
    L13:
        throw new NoWhenBranchMatchedException();
    L15:
        return AdFormatOuterClass.AdFormat.AD_FORMAT_INTERSTITIAL;
    L17:
        return AdFormatOuterClass.AdFormat.AD_FORMAT_BANNER;
    L19:
        return AdFormatOuterClass.AdFormat.AD_FORMAT_UNSPECIFIED;
    }
}
