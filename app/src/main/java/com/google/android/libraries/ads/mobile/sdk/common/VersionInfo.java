package com.google.android.libraries.ads.mobile.sdk.common;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\f\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/VersionInfo;", "", "", "majorVersion", "minorVersion", "microVersion", "<init>", "(III)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class VersionInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33783c;

    public VersionInfo(int r3, int r4, int r5) {
        this.f33781a = r3;
        this.f33782b = r4;
        this.f33783c = r5;
    }

    public final int a() {
        return this.f33781a;
    }

    public final int b() {
        return this.f33783c;
    }

    public final int c() {
        return this.f33782b;
    }

    public String toString() {
        return this.f33781a + "." + this.f33782b + "." + this.f33783c;
    }
}
