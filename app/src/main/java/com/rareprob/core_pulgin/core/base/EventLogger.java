package com.rareprob.core_pulgin.core.base;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/rareprob/core_pulgin/core/base/EventLogger;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", NotificationCompat.CATEGORY_EVENT, "parameterName", "parameterValue", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "activity", "a", "(Landroid/content/Context;Ljava/lang/String;)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EventLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EventLogger f58910a = null;

    static {
        f58910a = new EventLogger();
    }

    private EventLogger() {
    }

    public final void a(Context r3, String r4) {
        if (r3 == null) goto L12;
        FirebaseAnalytics r5 = FirebaseAnalytics.getInstance(r3);     // Catch: Throwable -> L8
        Intrinsics.g(r5, "getInstance(...)");     // Catch: Throwable -> L8
        if (TextUtils.isEmpty(r4) == true) goto L11;
        Intrinsics.e(r4);     // Catch: Throwable -> L8
        r5.a(r4, null);     // Catch: Throwable -> L8
        return;
    L11:
        return;
    L13:
        return;
    }

    public final void b(Context r3, String r4, String r5, String r6) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.h(r5, "parameterName");
        Intrinsics.h(r6, "parameterValue");
        FirebaseAnalytics r7 = FirebaseAnalytics.getInstance(r3);
        Intrinsics.g(r7, "getInstance(...)");
        Bundle r8 = new Bundle();
        r8.putString(r5, r6);
        r7.a(r4, r8);
    }
}
