package com.rareprob.core_pulgin.plugins.referral.data.local;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.core.utils.AppPreferencesUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/data/local/ReferralPreferenceManager;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "a", "(Landroid/content/Context;)J", "validityInMillis", "", "d", "(Landroid/content/Context;J)V", "", "validityInDays", "c", "(Landroid/content/Context;I)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Z", "isTwoWayReferralReward", "e", "(Landroid/content/Context;Z)Z", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralPreferenceManager {
    public ReferralPreferenceManager(Context r3) {
        Intrinsics.h(r3, "context");
    }

    public final long a(Context r3) {
        Intrinsics.h(r3, "context");
        return AppPreferencesUtils.f58929a.g("RemainingTime", r3);
    }

    public final boolean b(Context r3) {
        Intrinsics.h(r3, "context");
        return AppPreferencesUtils.f58929a.b("IsUserReferredToWayReferral", r3);
    }

    public final void c(Context r3, int r4) {
        Intrinsics.h(r3, "context");
        AppPreferencesUtils.f58929a.l("DaysValidity", r4, r3);
    }

    public final void d(Context r3, long r4) {
        Intrinsics.h(r3, "context");
        AppPreferencesUtils.f58929a.m("RemainingTime", r4, r3);
    }

    public final boolean e(Context r3, boolean r4) {
        Intrinsics.h(r3, "context");
        return AppPreferencesUtils.f58929a.k("IsUserReferredToWayReferral", r4, r3);
    }
}
