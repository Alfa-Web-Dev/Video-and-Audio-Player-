package com.google.android.gms.ads;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/google/android/gms/ads/VersionInfo;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "a", "I", "getMajorVersion", "()I", "majorVersion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMinorVersion", "minorVersion", "c", "getMicroVersion", "microVersion", "<init>", "(III)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public class VersionInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33402c;

    public VersionInfo(int r3, int r4, int r5) {
        this.f33400a = r3;
        this.f33401b = r4;
        this.f33402c = r5;
    }

    public final int getMajorVersion() {
        return this.f33400a;
    }

    public final int getMicroVersion() {
        return this.f33402c;
    }

    public final int getMinorVersion() {
        return this.f33401b;
    }

    @NotNull
    public String toString() {
        return this.f33400a + "." + this.f33401b + "." + this.f33402c;
    }
}
