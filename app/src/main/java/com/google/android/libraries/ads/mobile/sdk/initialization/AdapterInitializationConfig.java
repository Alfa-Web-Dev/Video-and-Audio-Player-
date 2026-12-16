package com.google.android.libraries.ads.mobile.sdk.initialization;

import com.google.android.libraries.ads.mobile.sdk.common.ExperimentalApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@ExperimentalApi
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\t\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\u000b\u0010\u0006R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\r\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterInitializationConfig;", "", "", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdFormat;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "()Ljava/util/Set;", "allowedAdFormats", "", "c", "allowedAdUnitIds", "d", "allowedAdapterClasses", "e", "excludedAdapterClasses", "", "f", "J", "()J", "initializationTimeoutMs", "Builder", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AdapterInitializationConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f33828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f33829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f33830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f33831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f33832f;

    @ExperimentalApi
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterInitializationConfig$Builder;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Builder {
    }

    public final long a() {
        return this.f33827a;
    }

    public final Set b() {
        return this.f33828b;
    }

    public final Set c() {
        return this.f33829c;
    }

    public final Set d() {
        return this.f33830d;
    }

    public final Set e() {
        return this.f33831e;
    }

    public final long f() {
        return this.f33832f;
    }
}
