package com.rocks.smartplaylist.ads;

import android.util.Log;
import com.example.game_lib.InterstitialAdDisplayUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\tR\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/rocks/smartplaylist/ads/SmartPlaylistAds;", "", "<init>", "()V", "", "e", "d", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "a", "c", "Z", "pendingPlayerReturn", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartPlaylistAds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SmartPlaylistAds f73252a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f73253b;

    static {
        f73252a = new SmartPlaylistAds();
    }

    private SmartPlaylistAds() {
    }

    public static final boolean a() {
        boolean r3 = f73253b;
        f73253b = false;
        return r3;
    }

    public static final boolean b() {
        return f73253b;
    }

    public static final boolean c() {
        InterstitialAdDisplayUtils r3 = InterstitialAdDisplayUtils.f31143a;
        if (r3.b() > 0) goto L5;
        return false;
    L5:
        if (r3.c() != 0) goto L10;
        return true;
    L10:
        return false;
    }

    public static final void d() {
        f73253b = true;
    }

    public static final void e() {
        InterstitialAdDisplayUtils r3 = InterstitialAdDisplayUtils.f31143a;
        r3.h(r3.c() + 1);
        Log.d("sp_ads", "screenCount: " + r3.c());
    }
}
