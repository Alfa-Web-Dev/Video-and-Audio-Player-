package com.google.ads.mediation.facebook;

import com.facebook.ads.internal.settings.AdSdkVersion;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/ads/mediation/facebook/FacebookSdkWrapper;", "", "()V", "sdkVersion", "", "getSdkVersion$annotations", "getSdkVersion", "()Ljava/lang/String;", "meta_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FacebookSdkWrapper {

    @NotNull
    public static final FacebookSdkWrapper INSTANCE = null;

    static {
        INSTANCE = new FacebookSdkWrapper();
    }

    private FacebookSdkWrapper() {
    }

    @NotNull
    public static final String getSdkVersion() {
        return AdSdkVersion.BUILD;
    }

    @JvmStatic
    public static /* synthetic */ void getSdkVersion$annotations() {
    }
}
