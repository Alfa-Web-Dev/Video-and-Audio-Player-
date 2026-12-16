package com.rocks;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import androidx.media3.exoplayer.ExoPlayer;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.themelibrary.AppThemePrefrences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/rocks/SleepTimerUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)V", "d", "", "timeTowait", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "c", "Landroid/content/Context;", "mContext", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getMyRunnable", "()Ljava/lang/Runnable;", "setMyRunnable", "(Ljava/lang/Runnable;)V", "myRunnable", "Landroid/os/Handler;", "Landroid/os/Handler;", "getMyHandler", "()Landroid/os/Handler;", "setMyHandler", "(Landroid/os/Handler;)V", "myHandler", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SleepTimerUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SleepTimerUtils f60207a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f60208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Runnable f60209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Handler f60210d;

    static {
        f60207a = new SleepTimerUtils();
        f60209c = new SleepTimerUtils$myRunnable$1();
    }

    private SleepTimerUtils() {
    }

    public static final void a(Context r3) {
        Intrinsics.h(r3, "context");
        f60208b = r3;
        if (f60210d != null) goto L6;
        f60210d = new Handler();
        return;
    }

    public static final void b(int r4) {
        Handler r3 = f60210d;     // Catch: Exception -> L8
        Intrinsics.e(r3);     // Catch: Exception -> L8
        r3.removeCallbacks(f60209c);     // Catch: Exception -> L8
        if (r4 <= 2000) goto L6;
        AppThemePrefrences.u(f60208b, "SLEEP_TIME", r4 / ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS);     // Catch: Exception -> L8
        Handler r5 = f60210d;     // Catch: Exception -> L8
        Intrinsics.e(r5);     // Catch: Exception -> L8
        r5.postDelayed(f60209c, r4);     // Catch: Exception -> L8
        return;
    L6:
        d();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        Log.e("Error", e.toString());
    }

    public static final void d() {
        Handler r3 = f60210d;
        if (r3 == null) goto L6;
        Intrinsics.e(r3);
        r3.removeCallbacks(f60209c);
        return;
    }

    public final void c(int r5) {
        if (r5 <= 2000) goto L6;
        Handler r3 = f60210d;
        Intrinsics.e(r3);
        r3.postDelayed(f60209c, r5);
        return;
    }
}
