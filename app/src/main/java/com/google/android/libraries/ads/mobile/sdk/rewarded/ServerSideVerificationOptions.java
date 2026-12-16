package com.google.android.libraries.ads.mobile.sdk.rewarded;

import com.google.ads.mediation.vungle.VungleConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/rewarded/ServerSideVerificationOptions;", "", "", VungleConstants.KEY_USER_ID, "customData", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class ServerSideVerificationOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33987b;

    public ServerSideVerificationOptions(String r3, String r4) {
        Intrinsics.h(r3, VungleConstants.KEY_USER_ID);
        Intrinsics.h(r4, "customData");
        this.f33986a = r3;
        this.f33987b = r4;
    }

    public final String a() {
        return this.f33987b;
    }

    public final String b() {
        return this.f33986a;
    }
}
