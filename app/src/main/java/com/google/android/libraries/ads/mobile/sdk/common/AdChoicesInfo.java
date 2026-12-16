package com.google.android.libraries.ads.mobile.sdk.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesInfo;", "", "", "text", "", "Lcom/google/android/libraries/ads/mobile/sdk/common/Image;", "images", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getImages", "()Ljava/util/List;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AdChoicesInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f33623b;

    public AdChoicesInfo(String r3, List r4) {
        Intrinsics.h(r3, "text");
        Intrinsics.h(r4, "images");
        this.f33622a = r3;
        this.f33623b = r4;
    }
}
