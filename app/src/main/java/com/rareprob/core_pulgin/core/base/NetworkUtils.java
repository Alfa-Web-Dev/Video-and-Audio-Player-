package com.rareprob.core_pulgin.core.base;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/rareprob/core_pulgin/core/base/NetworkUtils;", "", "a", "Companion", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f58914a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f58915b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/rareprob/core_pulgin/core/base/NetworkUtils$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Z", "", "NO_NETWORK_MESSAGE", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final String a() {
            return NetworkUtils.a();
        }

        public final boolean b(Context r3) {
            Intrinsics.h(r3, "context");
            c(r3.getString(R.string.no_internet_access_please));
            Object r4 = r3.getSystemService("connectivity");
            Intrinsics.f(r4, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo r5 = ((ConnectivityManager) r4).getActiveNetworkInfo();
            if (r5 != null) goto L5;
            return false;
        L5:
            if (r5.isConnected() == false) goto L10;
            return true;
        L10:
            return false;
        }

        public final void c(String r3) {
            Intrinsics.h(r3, "<set-?>");
            NetworkUtils.b(r3);
        }

        private Companion() {
        }
    }

    static {
        f58914a = new Companion(null);
        f58915b = "No Internet Access! Please check your network settings and try again.";
    }

    public static final /* synthetic */ String a() {
        return f58915b;
    }

    public static final /* synthetic */ void b(String r3) {
        f58915b = r3;
    }
}
