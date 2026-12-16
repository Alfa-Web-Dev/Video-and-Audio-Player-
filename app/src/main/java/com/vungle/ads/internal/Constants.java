package com.vungle.ads.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/vungle/ads/internal/Constants;", "", "", "DEFAULT_ADS_ENDPOINT", "Ljava/lang/String;", "<init>", "()V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class Constants {

    @JvmField
    @NotNull
    public static final String DEFAULT_ADS_ENDPOINT = null;

    @NotNull
    public static final Constants INSTANCE = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f80386a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f80387b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f80388c = null;

    static {
        INSTANCE = new Constants();
        DEFAULT_ADS_ENDPOINT = "https://adx.ads.vungle.com/api/v7/ads";
        f80386a = "https://adx.ads.vungle.com/api/v7/csb";
        f80387b = "https://logs.ads.vungle.com/sdk/error_logs";
        f80388c = "https://logs.ads.vungle.com/sdk/metrics";
    }

    private Constants() {
    }
}
