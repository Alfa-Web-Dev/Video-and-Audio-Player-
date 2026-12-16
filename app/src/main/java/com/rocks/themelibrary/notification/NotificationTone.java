package com.rocks.themelibrary.notification;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.themelibrary.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB/\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016j\u0002\b\u001dj\u0002\b\u001aj\u0002\b\u0011j\u0002\b\u001ej\u0002\b\u0018j\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lcom/rocks/themelibrary/notification/NotificationTone;", "", "", "key", "", "rawRes", "title", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;III)V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "o", "(Landroid/content/Context;)Landroid/net/Uri;", "a", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getRawRes", "()I", "c", CampaignEx.JSON_KEY_AD_K, "d", CmcdData.STREAMING_FORMAT_HLS, "e", "Companion", "g", "j", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum NotificationTone extends Enum<NotificationTone> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f76372e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final NotificationTone f76373f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final NotificationTone f76374g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final NotificationTone f76375h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final NotificationTone f76376i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final NotificationTone f76377j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final NotificationTone f76378k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final NotificationTone f76379l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final NotificationTone f76380m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ NotificationTone[] f76381n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f76382o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f76383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f76385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f76386d;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/rocks/themelibrary/notification/NotificationTone$Companion;", "", "<init>", "()V", "", "key", "Lcom/rocks/themelibrary/notification/NotificationTone;", "a", "(Ljava/lang/String;)Lcom/rocks/themelibrary/notification/NotificationTone;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Landroid/net/Uri;)Lcom/rocks/themelibrary/notification/NotificationTone;", "APP_DEFAULT", "Lcom/rocks/themelibrary/notification/NotificationTone;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final NotificationTone a(String r6) {
            NotificationTone[] r3 = NotificationTone.values();
            int r4 = r3.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L8;
            NotificationTone r7 = r3[r5];
            if (Intrinsics.c(r7.i(), r6) == true) goto L6;
            r5 = r5 + 1;
            goto L3
        L6:
            return r7;
        L8:
            return null;
        }

        public final NotificationTone b(Context r7, Uri r8) {
            Intrinsics.h(r7, "context");
            if (r8 != null) goto L5;
            return null;
        L5:
            NotificationTone[] r3 = NotificationTone.values();
            int r4 = r3.length;
            int r5 = 0;
        L6:
            if (r5 >= r4) goto L11;
            NotificationTone r6 = r3[r5];
            if (Intrinsics.c(r6.o(r7), r8) == true) goto L9;
            r5 = r5 + 1;
            goto L6
        L9:
            return r6;
        L11:
            return null;
        }

        private Companion() {
        }
    }

    static {
        f76374g = new NotificationTone("PHONE_DEFAULT", 0, "phone_default", 0, R.string.tone_phone_default, R.string.tone_phone_default_desc);
        NotificationTone r3 = new NotificationTone("SMART_ALERT", 1, "smart_alert", R.raw.notif_smart_alert, R.string.tone_smart_alert, R.string.tone_app_default_desc);
        f76375h = r3;
        f76376i = new NotificationTone("BATTERY_ALERT", 2, "battery_alert", R.raw.notif_battery_alert, R.string.tone_battery_alert, 0);
        f76377j = new NotificationTone("CRYSTAL_TONE", 3, "crystal_tone", R.raw.notif_crystal_tone, R.string.tone_crystal_tone, 0);
        f76378k = new NotificationTone("DIGITAL_PING", 4, "digital_ping", R.raw.notif_digital_ping, R.string.tone_digital_ping, 0);
        f76379l = new NotificationTone("POP_DELIGHT", 5, "pop_delight", R.raw.notif_pop_delight, R.string.tone_pop_delight, 0);
        f76380m = new NotificationTone("SOFT_MELODY", 6, "soft_melody", R.raw.notif_soft_melody, R.string.tone_soft_melody, 0);
        NotificationTone[] r4 = d();
        f76381n = r4;
        f76382o = EnumEntriesKt.a(r4);
        f76372e = new Companion(null);
        f76373f = r3;
    }

    private NotificationTone(String r3, int r4, String r5, int r6, int r7, int r8) {
        super(r3, r4);
        this.f76383a = r5;
        this.f76384b = r6;
        this.f76385c = r7;
        this.f76386d = r8;
    }

    private static final /* synthetic */ NotificationTone[] d() {
        return new NotificationTone[]{f76374g, f76375h, f76376i, f76377j, f76378k, f76379l, f76380m};
    }

    public static NotificationTone valueOf(String r3) {
        return (NotificationTone) Enum.valueOf(NotificationTone.class, r3);
    }

    public static NotificationTone[] values() {
        return (NotificationTone[]) f76381n.clone();
    }

    public final int h() {
        return this.f76386d;
    }

    public final String i() {
        return this.f76383a;
    }

    public final int k() {
        return this.f76385c;
    }

    public final Uri o(Context r4) {
        Intrinsics.h(r4, "context");
        if (this.f76384b != 0) goto L10;
        Uri r5 = Settings.System.DEFAULT_NOTIFICATION_URI;
        Intrinsics.g(r5, "DEFAULT_NOTIFICATION_URI");
        return r5;
    L10:
        String r3 = r4.getResources().getResourceEntryName(this.f76384b);     // Catch: Throwable -> L8
        Uri r6 = Uri.parse("android.resource://" + r4.getPackageName() + "/raw/" + r3);     // Catch: Throwable -> L8
        Intrinsics.e(r6);     // Catch: Throwable -> L8
        return r6;
    L8:
        Uri r7 = Settings.System.DEFAULT_NOTIFICATION_URI;
        Intrinsics.e(r7);
        return r7;
    }
}
