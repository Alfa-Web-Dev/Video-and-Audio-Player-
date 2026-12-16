package com.rocks.themelibrary.notification;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.themelibrary.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001e\u0010\u000bJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/rocks/themelibrary/notification/NotificationSoundSettings;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "f", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "", "d", "(Landroid/content/Context;)Z", "e", "Lcom/rocks/themelibrary/notification/NotificationTone;", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;)Lcom/rocks/themelibrary/notification/NotificationTone;", "Landroid/net/Uri;", "j", "(Landroid/content/Context;)Landroid/net/Uri;", "enabled", "", "g", "(Landroid/content/Context;Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "tone", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Lcom/rocks/themelibrary/notification/NotificationTone;)V", "", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;)Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)V", "Landroid/app/NotificationChannel;", "channel", "a", "(Landroid/content/Context;Landroid/app/NotificationChannel;)V", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationSoundSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NotificationSoundSettings f76371a = null;

    static {
        f76371a = new NotificationSoundSettings();
    }

    private NotificationSoundSettings() {
    }

    public static final boolean d(Context r3) {
        Intrinsics.h(r3, "context");
        return f76371a.f(r3).getBoolean("sound_enabled", true);
    }

    public static final boolean e(Context r3) {
        Intrinsics.h(r3, "context");
        return f76371a.f(r3).getBoolean("vibration_enabled", true);
    }

    private final SharedPreferences f(Context r3) {
        SharedPreferences r4 = r3.getApplicationContext().getSharedPreferences("notification_sound_settings", 0);
        Intrinsics.g(r4, "getSharedPreferences(...)");
        return r4;
    }

    public static final void g(Context r3, boolean r4) {
        Intrinsics.h(r3, "context");
        f76371a.f(r3).edit().putBoolean("sound_enabled", r4).apply();
    }

    public static final void h(Context r3, NotificationTone r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "tone");
        f76371a.f(r3).edit().putString("tone", r4.i()).apply();
    }

    public static final void i(Context r3, boolean r4) {
        Intrinsics.h(r3, "context");
        f76371a.f(r3).edit().putBoolean("vibration_enabled", r4).apply();
    }

    public static final Uri j(Context r3) {
        Intrinsics.h(r3, "context");
        if (d(r3) == true) goto L5;
        return null;
    L5:
        return l(r3).o(r3);
    }

    public static final String k(Context r3) {
        Intrinsics.h(r3, "context");
        if (d(r3) == false) goto L5;
        int r4 = l(r3).k();
    L6:
        String r5 = r3.getString(r4);
        Intrinsics.g(r5, "getString(...)");
        return r5;
    L5:
        r4 = R.string.sound_silent;
        goto L6
    }

    public static final NotificationTone l(Context r3) {
        Intrinsics.h(r3, "context");
        NotificationTone r4 = NotificationTone.f76372e.a(f76371a.f(r3).getString("tone", null));
        if (r4 == null) goto L5;
        return r4;
    L5:
        return NotificationTone.f76373f;
    }

    public final void a(Context r5, NotificationChannel r6) {
        Intrinsics.h(r5, "context");
        Intrinsics.h(r6, "channel");
        if (c(r5) == false) goto L5;
        return;
    L5:
        Uri r3 = a.a(r6);
        SharedPreferences.Editor r4 = f(r5).edit();
        if (r3 == null) goto L8;
        boolean r7 = true;
    L9:
        SharedPreferences.Editor r8 = r4.putBoolean("sound_enabled", r7);
        NotificationTone r9 = NotificationTone.f76372e.b(r5, r3);
        if (r9 != null) goto L12;
        r9 = NotificationTone.f76374g;
    L12:
        r8.putString("tone", r9.i()).putBoolean("vibration_enabled", b.a(r6)).apply();
        return;
    L8:
        r7 = false;
        goto L9
    }

    public final void b(Context r3) {
        Intrinsics.h(r3, "context");
        if (c(r3) == false) goto L5;
        return;
    L5:
        f(r3).edit().putBoolean("sound_enabled", true).putString("tone", NotificationTone.f76374g.i()).putBoolean("vibration_enabled", false).apply();
    }

    public final boolean c(Context r3) {
        Intrinsics.h(r3, "context");
        return f(r3).contains("tone");
    }
}
