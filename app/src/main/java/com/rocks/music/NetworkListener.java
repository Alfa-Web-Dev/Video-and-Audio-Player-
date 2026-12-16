package com.rocks.music;

import android.content.Context;
import android.net.ConnectivityManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0002\u0014\u0017\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/rocks/music/NetworkListener;", "", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "", "", "onNetworkChange", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "c", "()V", "d", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager;", "connectivityManager", "com/rocks/music/NetworkListener$networkCallback$1", "Lcom/rocks/music/NetworkListener$networkCallback$1;", "networkCallback", "com/rocks/music/NetworkListener$receiver$1", "e", "Lcom/rocks/music/NetworkListener$receiver$1;", "receiver", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f61818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f61819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConnectivityManager f61820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NetworkListener$networkCallback$1 f61821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final NetworkListener$receiver$1 f61822e;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.rocks.music.NetworkListener$networkCallback$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.rocks.music.NetworkListener$receiver$1] */
    public NetworkListener(Context r3, Function1 r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "onNetworkChange");
        this.f61818a = r3;
        this.f61819b = r4;
        Object r5 = r3.getSystemService("connectivity");
        Intrinsics.f(r5, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f61820c = (ConnectivityManager) r5;
        this.f61821d = new NetworkListener$networkCallback$1(this);
        this.f61822e = new NetworkListener$receiver$1(this);
    }

    public static final /* synthetic */ ConnectivityManager a(NetworkListener r3) {
        return r3.f61820c;
    }

    public static final /* synthetic */ Function1 b(NetworkListener r3) {
        return r3.f61819b;
    }

    public final void c() {
        ConnectivityManager r3 = this.f61820c;
        NetworkListener$networkCallback$1 r4 = this.f61821d;
        Intrinsics.e(r4);
        r3.registerDefaultNetworkCallback(r4);
    }

    public final void d() {
        ConnectivityManager r3 = this.f61820c;
        NetworkListener$networkCallback$1 r4 = this.f61821d;
        Intrinsics.e(r4);
        r3.unregisterNetworkCallback(r4);
    }
}
