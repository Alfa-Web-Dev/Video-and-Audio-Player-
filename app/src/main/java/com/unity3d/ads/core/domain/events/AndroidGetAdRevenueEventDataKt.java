package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.model.AdRevenueAdFormat;
import gatewayprotocol.v1.AdFormatOuterClass;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toProto", "Lgatewayprotocol/v1/AdFormatOuterClass$AdFormat;", "Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidGetAdRevenueEventDataKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[AdRevenueAdFormat.values().length];
            r3[AdRevenueAdFormat.BANNER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r3[AdRevenueAdFormat.MREC.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r3[AdRevenueAdFormat.INTERSTITIAL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r3[AdRevenueAdFormat.REWARDED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r3[AdRevenueAdFormat.NATIVE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            $EnumSwitchMapping$0 = r3;
        }
    }

    public static final /* synthetic */ AdFormatOuterClass.AdFormat access$toProto(AdRevenueAdFormat r3) {
        return toProto(r3);
    }

    private static final AdFormatOuterClass.AdFormat toProto(AdRevenueAdFormat r3) {
        int r4 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
        if (r4 == 1) goto L23;
        if (r4 == 2) goto L21;
        if (r4 == 3) goto L19;
        if (r4 == 4) goto L17;
        if (r4 != 5) goto L15;
        return AdFormatOuterClass.AdFormat.AD_FORMAT_NATIVE;
    L15:
        throw new NoWhenBranchMatchedException();
    L17:
        return AdFormatOuterClass.AdFormat.AD_FORMAT_REWARDED;
    L19:
        return AdFormatOuterClass.AdFormat.AD_FORMAT_INTERSTITIAL;
    L21:
        return AdFormatOuterClass.AdFormat.AD_FORMAT_MREC;
    L23:
        return AdFormatOuterClass.AdFormat.AD_FORMAT_BANNER;
    }
}
