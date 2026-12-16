package com.malmstein.fenster.hdr;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.malmstein.fenster.VideoFilter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.adsengine.ListAdTypeShortCode;
import com.rocks.themelibrary.AppThemePrefrences;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/malmstein/fenster/hdr/HDRSchedulerPref;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "e", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "", "enabled", "", "f", "(Landroid/content/Context;Z)V", "d", "(Landroid/content/Context;)Z", "Lcom/malmstein/fenster/hdr/HDRSchedulerMode;", "mode", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Lcom/malmstein/fenster/hdr/HDRSchedulerMode;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Lcom/malmstein/fenster/hdr/HDRSchedulerMode;", "Lcom/malmstein/fenster/VideoFilter;", "filter", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Lcom/malmstein/fenster/VideoFilter;)V", "c", "(Landroid/content/Context;)Lcom/malmstein/fenster/VideoFilter;", "g", "a", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HDRSchedulerPref {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HDRSchedulerPref f50593a = null;

    static {
        f50593a = new HDRSchedulerPref();
    }

    private HDRSchedulerPref() {
    }

    private final SharedPreferences e(Context r3) {
        SharedPreferences r4 = r3.getSharedPreferences("hdr_scheduler_pref", 0);
        Intrinsics.g(r4, "getSharedPreferences(...)");
        return r4;
    }

    public final VideoFilter a(Context r3) {
        Intrinsics.h(r3, "context");
        String r4 = e(r3).getString("last_used_filter", ListAdTypeShortCode.NONE);
        Intrinsics.e(r4);
        return VideoFilter.valueOf(r4);
    }

    public final HDRSchedulerMode b(Context r3) {
        Intrinsics.h(r3, "context");
        String r4 = e(r3).getString("mode", "LOW_BRIGHTNESS");
        Intrinsics.e(r4);
        return HDRSchedulerMode.valueOf(r4);
    }

    public final VideoFilter c(Context r3) {
        Intrinsics.h(r3, "context");
        String r4 = e(r3).getString("scheduler_filter", "HDR");
        Intrinsics.e(r4);
        return VideoFilter.valueOf(r4);
    }

    public final boolean d(Context r4) {
        Intrinsics.h(r4, "context");
        HashMap r3 = AppThemePrefrences.z();
        Intrinsics.g(r3, "getAppConfig(...)");
        if (r3.containsKey("enabled") == true) goto L5;
        boolean r5 = e(r4).getBoolean("enabled", false);
        HashMap r6 = AppThemePrefrences.z();
        Intrinsics.g(r6, "getAppConfig(...)");
        r6.put("enabled", Boolean.valueOf(r5));
        return r5;
    L5:
        return Boolean.parseBoolean(String.valueOf(AppThemePrefrences.z().get("enabled")));
    }

    public final void f(Context r4, boolean r5) {
        Intrinsics.h(r4, "context");
        HashMap r3 = AppThemePrefrences.z();
        Intrinsics.g(r3, "getAppConfig(...)");
        r3.put("enabled", Boolean.valueOf(r5));
        e(r4).edit().putBoolean("enabled", r5).apply();
    }

    public final void g(Context r3, VideoFilter r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "filter");
        e(r3).edit().putString("last_used_filter", r4.name()).apply();
    }

    public final void h(Context r3, HDRSchedulerMode r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "mode");
        e(r3).edit().putString("mode", r4.name()).apply();
    }

    public final void i(Context r3, VideoFilter r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "filter");
        e(r3).edit().putString("scheduler_filter", r4.name()).apply();
    }
}
