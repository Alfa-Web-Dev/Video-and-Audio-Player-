package com.google.android.gms.ads.mediation.admob;

import a0.a;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.mediation.MediationExtrasReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/google/android/gms/ads/mediation/admob/AdMobAdapter;", "Lcom/google/android/gms/ads/mediation/MediationExtrasReceiver;", "()V", "buildExtrasBundle", "Landroid/os/Bundle;", "extras", "serverParameters", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdMobAdapter implements MediationExtrasReceiver {

    @NotNull
    public static final String AD_JSON_PARAMETER = "adJson";

    @NotNull
    public static final String AD_PARAMETER = "_ad";

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    public static final String EXTRA_PARAMETER_DISABLE_REFRESH = "_noRefresh";

    @NotNull
    public static final String GWHIRL_REQUEST_PARAMETER = "gw";
    public static final int GWHIRL_REQUEST_PARAMETER_VALUE = 1;

    @NotNull
    public static final String HOUSE_ADS_PARAMETER = "mad_hac";

    @NotNull
    public static final String NEW_BUNDLE = "_newBundle";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/google/android/gms/ads/mediation/admob/AdMobAdapter$Companion;", "", "()V", "AD_JSON_PARAMETER", "", "AD_PARAMETER", "EXTRA_PARAMETER_DISABLE_REFRESH", "GWHIRL_REQUEST_PARAMETER", "GWHIRL_REQUEST_PARAMETER_VALUE", "", "HOUSE_ADS_PARAMETER", "NEW_BUNDLE", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public AdMobAdapter() {
    }

    @NotNull
    public final Bundle buildExtrasBundle(@Nullable Bundle r4, @NotNull Bundle r5) {
        Intrinsics.h(r5, "serverParameters");
        if (Build.VERSION.SDK_INT < 26) goto L9;
        if (r4 == null) goto L6;
        Bundle r6 = a.a(r4);
    L7:
        if (r6 != null) goto L11;
        r6 = new Bundle();
    L11:
        if (r6.getBoolean(NEW_BUNDLE) == false) goto L13;
        r6 = new Bundle(r6);
    L13:
        r6.putInt(GWHIRL_REQUEST_PARAMETER, 1);
        r6.putString(HOUSE_ADS_PARAMETER, r5.getString(HOUSE_ADS_PARAMETER));
        if (TextUtils.isEmpty(r5.getString(AD_JSON_PARAMETER)) == true) goto L16;
        r6.putString(AD_PARAMETER, r5.getString(AD_JSON_PARAMETER));
    L16:
        r6.putBoolean(EXTRA_PARAMETER_DISABLE_REFRESH, true);
        return r6;
    L6:
        r6 = null;
        goto L7
    L9:
        r6 = new Bundle(r4);
        goto L11
    }
}
