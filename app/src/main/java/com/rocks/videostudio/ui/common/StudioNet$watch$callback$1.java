package com.rocks.videostudio.ui.common;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/rocks/videostudio/ui/common/StudioNet$watch$callback$1", "Landroid/net/ConnectivityManager$NetworkCallback;", "onAvailable", "", "network", "Landroid/net/Network;", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudioNet$watch$callback$1 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Handler f77444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Ref.BooleanRef f77445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Function0 f77446c;

    StudioNet$watch$callback$1(Handler r3, Ref.BooleanRef r4, Function0 r5) {
        this.f77444a = r3;
        this.f77445b = r4;
        this.f77446c = r5;
    }

    public static /* synthetic */ void a(Ref.BooleanRef r3, Function0 r4) {
        b(r3, r4);
    }

    private static final void b(Ref.BooleanRef r3, Function0 r4) {
        if (r3.f86623a == true) goto L5;
        return;
    L5:
        if (StudioNet.f77443a.b() == false) goto L9;
        r4.invoke();
        return;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network r4) {
        Intrinsics.h(r4, "network");
        Handler r5 = this.f77444a;
        final Ref.BooleanRef r3 = this.f77445b;
        final Function0 r6 = this.f77446c;
        r5.postDelayed(new o(r3, r6), 1000);
    }
}
