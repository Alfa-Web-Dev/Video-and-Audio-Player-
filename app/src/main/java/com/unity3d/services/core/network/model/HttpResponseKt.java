package com.unity3d.services.core.network.model;

import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0004¨\u0006\u0005"}, d2 = {"isSuccessful", "", "Lcom/unity3d/services/core/network/model/HttpResponse;", "toHttpResponse", "Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpResponseKt {
    public static final boolean isSuccessful(@NotNull HttpResponse r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.getStatusCode();
        if (200 <= r4) goto L5;
    L8:
        return false;
    L5:
        if (r4 >= 300) goto L8;
        return true;
    }

    @NotNull
    public static final HttpResponse toHttpResponse(@NotNull UnityAdsNetworkException r12) {
        Intrinsics.h(r12, "<this>");
        Integer r3 = r12.getCode();
        if (r3 == null) goto L6;
        int r4 = r3.intValue();
    L5:
        int r5 = r4;
        Map r6 = MapsKt.j();
        String r7 = r12.getUrl();
        if (r7 != null) goto L10;
        String r8 = "";
    L11:
        String r9 = r12.getProtocol();
        if (r9 != null) goto L14;
        String r10 = "";
    L15:
        String r13 = r12.getClient();
        if (r13 != null) goto L19;
        r13 = "unknown";
    L19:
        return new HttpResponse("", r5, r6, r8, r10, r13, 0, 64, null);
    L14:
        r10 = r9;
        goto L15
    L10:
        r8 = r7;
        goto L11
    L6:
        r4 = 520;
        goto L5
    }
}
