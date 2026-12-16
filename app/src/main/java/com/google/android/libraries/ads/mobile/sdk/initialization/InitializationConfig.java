package com.google.android.libraries.ads.mobile.sdk.initialization;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000  2\u00020\u0001:\u0002!\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\t\u0010\u001cR\u0017\u0010\u001f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001e\u0010\f¨\u0006#"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/initialization/InitializationConfig;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "applicationId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "f", "()Z", "nativeAdDebuggerDisabled", "e", "mediationAdapterInitializationDisabled", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration;", "d", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration;", "g", "()Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration;", "requestConfiguration", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "extras", "Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterInitializationConfig;", "Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterInitializationConfig;", "()Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterInitializationConfig;", "adapterInitializationConfig", CmcdData.STREAMING_FORMAT_HLS, "sdkCrashReportingDisabled", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Builder", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class InitializationConfig {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f33840i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f33842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RequestConfiguration f33844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bundle f33845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AdapterInitializationConfig f33846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f33847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f33848h;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/initialization/InitializationConfig$Builder;", "", "", "applicationId", "<init>", "(Ljava/lang/String;)V", "Lcom/google/android/libraries/ads/mobile/sdk/initialization/InitializationConfig;", "a", "()Lcom/google/android/libraries/ads/mobile/sdk/initialization/InitializationConfig;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f33849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bundle f33850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RequestConfiguration f33851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f33852d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f33853e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private AdapterInitializationConfig f33854f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f33855g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f33856h;

        public Builder(String r3) {
            Intrinsics.h(r3, "applicationId");
            this.f33849a = r3;
            this.f33850b = new Bundle();
            this.f33851c = new RequestConfiguration.Builder().a();
        }

        public final InitializationConfig a() {
            return new InitializationConfig(this.f33849a, this.f33852d, this.f33853e, this.f33851c, this.f33850b, this.f33854f, this.f33855g, this.f33856h, 0);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/initialization/InitializationConfig$Companion;", "", "()V", "FORCE_CRONET_FALLBACK_KEY", "", "FORCE_CRONET_KEY", "WEBVIEW_APIS_FOR_ADS_APPLICATION_ID", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f33840i = new Companion(0);
    }

    public /* synthetic */ InitializationConfig(String r3, boolean r4, boolean r5, RequestConfiguration r6, Bundle r7, AdapterInitializationConfig r8, String r9, boolean r10, int r11) {
        this(r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public final /* synthetic */ String a() {
        return this.f33847g;
    }

    public final AdapterInitializationConfig b() {
        return this.f33846f;
    }

    public final String c() {
        return this.f33841a;
    }

    public final Bundle d() {
        return this.f33845e;
    }

    public final boolean e() {
        return this.f33843c;
    }

    public final boolean f() {
        return this.f33842b;
    }

    public final RequestConfiguration g() {
        return this.f33844d;
    }

    public final boolean h() {
        return this.f33848h;
    }

    private InitializationConfig(String r3, boolean r4, boolean r5, RequestConfiguration r6, Bundle r7, AdapterInitializationConfig r8, String r9, boolean r10) {
        this.f33841a = r3;
        this.f33842b = r4;
        this.f33843c = r5;
        this.f33844d = r6;
        this.f33845e = r7;
        this.f33846f = r8;
        this.f33847g = r9;
        this.f33848h = r10;
    }
}
