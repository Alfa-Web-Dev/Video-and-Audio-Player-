package com.rocks.videostudio.ui.common;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.ThemeUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/rocks/videostudio/ui/common/StudioNet;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Landroid/app/Activity;", "activity", "dark", "", "c", "(Landroid/app/Activity;Z)V", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lkotlin/Function0;", "onBack", "f", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;)V", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudioNet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StudioNet f77443a = null;

    static {
        f77443a = new StudioNet();
    }

    private StudioNet() {
    }

    public static /* synthetic */ void a(Ref.BooleanRef r3, Handler r4, ConnectivityManager r5, StudioNet$watch$callback$1 r6, LifecycleOwner r7, Lifecycle.Event r8) {
        g(r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void d(StudioNet r3, Activity r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L5;
        r5 = false;
    L5:
        r3.c(r4, r5);
    }

    private static final void g(Ref.BooleanRef r3, Handler r4, ConnectivityManager r5, StudioNet$watch$callback$1 r6, LifecycleOwner r7, Lifecycle.Event r8) {
        Intrinsics.h(r7, "<unused var>");
        Intrinsics.h(r8, NotificationCompat.CATEGORY_EVENT);
        if (r8 != Lifecycle.Event.ON_DESTROY) goto L11;
        r3.f86623a = false;
        r4.removeCallbacksAndMessages(null);
        r5.unregisterNetworkCallback(r6);     // Catch: Exception -> L8
        return;
    L12:
        return;
    }

    public final boolean b() {
        return ThemeUtils.I0();
    L4:
        return true;
    }

    public final void c(Activity r3, boolean r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (StudioThemeKt.a(r3) == false) goto L15;
        if (r4 == false) goto L9;
        ThemeUtils.G1(r3);     // Catch: Throwable -> L11
        return;
    L9:
        ThemeUtils.F1(r3);     // Catch: Throwable -> L11
        return;
    L11:
        e(r3);
        return;
    }

    public final void e(Context r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Toast.makeText(r3, R.string.no_internet, 0).show();
    }

    public final void f(Context r4, LifecycleOwner r5, Function0 r6) {
        Intrinsics.h(r4, "context");
        Intrinsics.h(r5, "owner");
        Intrinsics.h(r6, "onBack");
        Object r7 = r4.getApplicationContext().getSystemService("connectivity");
        if ((r7 instanceof ConnectivityManager) == false) goto L5;
        final ConnectivityManager r8 = (ConnectivityManager) r7;
    L6:
        if (r8 == null) goto L15;
        final Handler r3 = new Handler(Looper.getMainLooper());
        final Ref.BooleanRef r9 = new Ref.BooleanRef();
        r9.f86623a = true;
        final StudioNet$watch$callback$1 r10 = new StudioNet$watch$callback$1(r3, r9, r6);
        r8.registerDefaultNetworkCallback(r10);     // Catch: Exception -> L12
        r5.getLifecycle().addObserver(new n(r9, r3, r8, r10));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r8 = null;
        goto L6
    }
}
