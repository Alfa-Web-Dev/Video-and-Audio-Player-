package com.google.android.libraries.ads.mobile.sdk.signal;

import ads_mobile_sdk.c41;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u0093\u0001\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalRequest;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequest;", "", "signalType", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "categoryExclusions", "contentUrl", "", "customTargeting", "Landroid/os/Bundle;", "googleExtrasBundle", "keywords", "neighboringContentUrls", "adSourceExtrasBundles", "publisherProvidedId", "requestAgent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Landroid/os/Bundle;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "F", "()Ljava/lang/String;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public abstract class SignalRequest extends BaseRequest {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f34000m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final c41 f34001n;

    protected SignalRequest(String r17, String r18, Set r19, String r20, Map r21, Bundle r22, Set r23, Set r24, Map r25, String r26, String r27) {
        Intrinsics.h(r17, "signalType");
        Intrinsics.h(r19, "categoryExclusions");
        Intrinsics.h(r21, "customTargeting");
        Intrinsics.h(r22, "googleExtrasBundle");
        Intrinsics.h(r23, "keywords");
        Intrinsics.h(r24, "neighboringContentUrls");
        Intrinsics.h(r25, "adSourceExtrasBundles");
        long r11 = 0;
        boolean r13 = false;
        super(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r11, r13, 2048, null);
        this.f34000m = r17;
        int r3 = r17.hashCode();
        if (r3 == (-376111084)) goto L39;
        switch(r3) {
            case 1743582862: goto L35;
            case 1743582863: goto L31;
            case 1743582864: goto L27;
            case 1743582865: goto L23;
            case 1743582866: goto L19;
            case 1743582867: goto L15;
            case 1743582868: goto L11;
            case 1743582869: goto L7;
            default: goto L40;
        };
    L40:
        c41 r4 = c41.f1727c;
    L42:
        this.f34001n = r4;
        return;
    L7:
        if (r17.equals("requester_type_7") == false) goto L40;
        r4 = c41.f1734j;
        goto L42
    L11:
        if (r17.equals("requester_type_6") == false) goto L40;
        r4 = c41.f1733i;
        goto L42
    L15:
        if (r17.equals("requester_type_5") == false) goto L40;
        r4 = c41.f1732h;
        goto L42
    L19:
        if (r17.equals("requester_type_4") == false) goto L40;
        r4 = c41.f1731g;
        goto L42
    L23:
        if (r17.equals("requester_type_3") == false) goto L40;
        r4 = c41.f1730f;
        goto L42
    L27:
        if (r17.equals("requester_type_2") == false) goto L40;
        r4 = c41.f1729e;
        goto L42
    L31:
        if (r17.equals("requester_type_1") == false) goto L40;
        r4 = c41.f1728d;
        goto L42
    L35:
        if (r17.equals("requester_type_0") == false) goto L40;
        r4 = c41.f1726b;
        goto L42
    L39:
        if (r17.equals("signal_type_ad_manager_s2s") == false) goto L40;
        r4 = c41.f1735k;
        goto L42
    }

    public final c41 E() {
        return this.f34001n;
    }

    public final String F() {
        return this.f34000m;
    }
}
