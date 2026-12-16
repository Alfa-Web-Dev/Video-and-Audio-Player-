package com.google.android.gms.ads;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB+\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001b\u0010\u001cB!\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001dJ\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\bR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006 "}, d2 = {"Lcom/google/android/gms/ads/AdError;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "a", "I", "getCode", "()I", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getMessage", PglCryptUtils.KEY_MESSAGE, "c", "getDomain", "domain", "d", "Lcom/google/android/gms/ads/AdError;", "getCause", "()Lcom/google/android/gms/ads/AdError;", "cause", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/google/android/gms/ads/AdError;)V", "(ILjava/lang/String;Ljava/lang/String;)V", "Companion", "ads_mobile_sdk/t2", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AdError {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    public static final String GOOGLE_MOBILE_ADS_DOMAIN = "com.google.android.libraries.ads.mobile.sdk";

    @NotNull
    public static final String UNDEFINED_DOMAIN = "undefined";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AdError f33384d;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/google/android/gms/ads/AdError$Companion;", "", "()V", "GOOGLE_MOBILE_ADS_DOMAIN", "", "MAX_CAUSE_DEPTH", "", "MAX_STRING_LENGTH", "UNDEFINED_DOMAIN", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(0);
    }

    public AdError(int r3, @NotNull String r4, @NotNull String r5, @Nullable AdError r6) {
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r5, "domain");
        this.f33381a = r3;
        this.f33382b = r4;
        this.f33383c = r5;
        this.f33384d = r6;
    }

    private final JSONObject a(int r5) {
        JSONObject r3 = new JSONObject();
        r3.put("Code", this.f33381a);
        r3.put("Message", StringsKt.L1(this.f33382b, 1000));
        r3.put("Domain", StringsKt.L1(this.f33383c, 1000));
        AdError r4 = this.f33384d;
        if (r4 != null) goto L5;
    L9:
        r3.put("Cause", "null");
        return r3;
    L5:
        if (r5 >= 5) goto L9;
        r3.put("Cause", r4.a(r5 + 1));
        return r3;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof AdError) == false) goto L14;
        AdError r4 = (AdError) r3;
        if (this.f33381a == r4.f33381a) goto L7;
        return false;
    L7:
        if (Intrinsics.c(this.f33382b, r4.f33382b) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f33383c, r4.f33383c) == true) goto L11;
        return false;
    L11:
        if (Intrinsics.c(this.f33384d, r4.f33384d) == false) goto L19;
        return true;
    L19:
        return false;
    L14:
        return false;
    }

    @Nullable
    public final AdError getCause() {
        return this.f33384d;
    }

    public final int getCode() {
        return this.f33381a;
    }

    @NotNull
    public final String getDomain() {
        return this.f33383c;
    }

    @NotNull
    public final String getMessage() {
        return this.f33382b;
    }

    @NotNull
    public String toString() {
        String r3 = a(0).toString(2);     // Catch: JSONException -> L5
        Intrinsics.e(r3);     // Catch: JSONException -> L5
        return r3;
    L5:
        return "Error forming toString output.";
    }

    public AdError(int r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r5, "domain");
        this(r3, r4, r5, null);
    }
}
