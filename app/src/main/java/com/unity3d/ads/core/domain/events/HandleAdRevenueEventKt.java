package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.model.AdRevenueOrigin;
import gatewayprotocol.v1.AdRevenueEventRequestOuterClass;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toProto", "Lgatewayprotocol/v1/AdRevenueEventRequestOuterClass$AdRevenueOrigin;", "Lcom/unity3d/ads/core/data/model/AdRevenueOrigin;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HandleAdRevenueEventKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[AdRevenueOrigin.values().length];
            r3[AdRevenueOrigin.AUTOMATIC_COLLECTION.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            $EnumSwitchMapping$0 = r3;
        }
    }

    public static final /* synthetic */ AdRevenueEventRequestOuterClass.AdRevenueOrigin access$toProto(AdRevenueOrigin r3) {
        return toProto(r3);
    }

    private static final AdRevenueEventRequestOuterClass.AdRevenueOrigin toProto(AdRevenueOrigin r3) {
        if (WhenMappings.$EnumSwitchMapping$0[r3.ordinal()] != 1) goto L7;
        return AdRevenueEventRequestOuterClass.AdRevenueOrigin.AD_REVENUE_ORIGIN_AUTOMATIC_COLLECTION;
    L7:
        throw new NoWhenBranchMatchedException();
    }
}
