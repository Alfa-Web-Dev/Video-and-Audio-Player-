package com.rareprob.core_pulgin.plugins.referral.utils;

import android.app.Activity;
import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.core.utils.AppUtils;
import com.rareprob.core_pulgin.plugins.referral.data.local.ReferralPreferenceManager;
import com.rareprob.core_pulgin.plugins.reward.utils.RewardUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/utils/ReferralUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)J", "validityInMillis", "", "g", "(Landroid/content/Context;J)V", "", "f", "(Landroid/content/Context;)Z", "", "d", "(Landroid/content/Context;)Ljava/lang/String;", "defaultFile", "a", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Landroid/app/Activity;", "activity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;)J", "c", "(Landroid/app/Activity;)Z", "ReferralConstant", "ReferralViewType", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReferralUtils f59283a = null;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/utils/ReferralUtils$ReferralConstant;", "", "<init>", "()V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ReferralConstant {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ReferralConstant f59284a = null;

        static {
            f59284a = new ReferralConstant();
        }

        private ReferralConstant() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/utils/ReferralUtils$ReferralViewType;", "", "<init>", "()V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ReferralViewType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ReferralViewType f59285a = null;

        static {
            f59285a = new ReferralViewType();
        }

        private ReferralViewType() {
        }
    }

    static {
        f59283a = new ReferralUtils();
    }

    private ReferralUtils() {
    }

    public final String a(Context r3, String r4) {
        Intrinsics.h(r4, "defaultFile");
        if (r3 != null) goto L7;
        return "";
    L7:
        return AppUtils.INSTANCE.loadJSONFromAsset(r3, r4);
    }

    public final long b(Activity r3) {
        Intrinsics.h(r3, "activity");
        FirebaseApp.q(r3.getApplicationContext());
        FirebaseRemoteConfig r4 = FirebaseRemoteConfig.n();
        Intrinsics.g(r4, "getInstance(...)");
        return r4.p("referral_default_premium_validity_key");
    }

    public final boolean c(Activity r3) {
        Intrinsics.h(r3, "activity");
        FirebaseApp.q(r3.getApplicationContext());
        FirebaseRemoteConfig r4 = FirebaseRemoteConfig.n();
        Intrinsics.g(r4, "getInstance(...)");
        return r4.l("referral_navigation_key");
    }

    public final String d(Context r4) {
        if (r4 != null) goto L5;
    L8:
        return "";
    L5:
        if (Intrinsics.c(r4.getApplicationContext().getPackageName(), RewardUtils.RareprobAppsInfo.f59722a.a()) == false) goto L8;
        return a(r4, "DefaultReferralVideoPlayerJsonData");
    }

    public final long e(Context r3) {
        Intrinsics.h(r3, "context");
        return new ReferralPreferenceManager(r3).a(r3);
    }

    public final boolean f(Context r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        long r3 = e(r6);
        if (r3 > 0) goto L8;
    L11:
        return false;
    L8:
        if (r3 <= System.currentTimeMillis()) goto L11;
        return true;
    }

    public final void g(Context r3, long r4) {
        Intrinsics.h(r3, "context");
        new ReferralPreferenceManager(r3).d(r3, r4);
    }
}
