package com.example.common_player.hdr;

import android.content.Context;
import android.content.SharedPreferences;
import com.malmstein.fenster.VideoFilter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/example/common_player/hdr/BatterySaverPref;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "", "enabled", "", "d", "(Landroid/content/Context;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Z", "Lcom/malmstein/fenster/VideoFilter;", "a", "(Landroid/content/Context;)Lcom/malmstein/fenster/VideoFilter;", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class BatterySaverPref {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BatterySaverPref f29642a = null;

    static {
        f29642a = new BatterySaverPref();
    }

    private BatterySaverPref() {
    }

    private final SharedPreferences c(Context r3) {
        return r3.getSharedPreferences("battery_saver_pref", 0);
    }

    public final VideoFilter a(Context r3) {
        Intrinsics.h(r3, "context");
        String r4 = c(r3).getString("battery_filter", "BATTERY_SAVER");
        Intrinsics.e(r4);
        return VideoFilter.valueOf(r4);
    }

    public final boolean b(Context r3) {
        Intrinsics.h(r3, "context");
        return c(r3).getBoolean("enabled", false);
    }

    public final void d(Context r3, boolean r4) {
        Intrinsics.h(r3, "context");
        SharedPreferences r5 = c(r3);
        Intrinsics.g(r5, "prefs(...)");
        SharedPreferences.Editor r6 = r5.edit();
        r6.putBoolean("enabled", r4);
        r6.apply();
    }
}
