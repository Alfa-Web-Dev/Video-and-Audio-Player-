package com.rocks.music.widget;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.MediaStore;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import androidx.media3.common.util.m;
import androidx.media3.common.util.n;
import com.rocks.music.videoplayer.R;
import com.rocks.music.ytube.YTubeDataActivity;
import com.rocks.themelibrary.AppThemePrefrences;
import java.util.Objects;
import marabillas.loremar.lmvideodownloader.RocksDownloaderMainScreen;

/* JADX INFO: loaded from: classes6.dex */
public class MediaTrackerService extends Service {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CharSequence f71700e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    VideoMediaContentObserver f71701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ImageMediaContentObserver f71702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f71703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f71704d;

    public class ImageMediaContentObserver extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaTrackerService f71709a;

        ImageMediaContentObserver(MediaTrackerService r3, Context r4, Handler r5) {
            this.f71709a = r3;
            super(r5);
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return super.deliverSelfNotifications();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean r3) {
            super.onChange(r3);
            MediaTrackerService.a(this.f71709a);
        }
    }

    public class VideoMediaContentObserver extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaTrackerService f71710a;

        VideoMediaContentObserver(MediaTrackerService r3, Context r4, Handler r5) {
            this.f71710a = r3;
            super(r5);
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return super.deliverSelfNotifications();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean r3) {
            super.onChange(r3);
            MediaTrackerService.a(this.f71710a);
        }
    }

    static {
        f71700e = "Media Tracker Notification";
    }

    public MediaTrackerService() {
        this.f71704d = "action_close";
    }

    static /* bridge */ /* synthetic */ void a(MediaTrackerService r3) {
        r3.e();
    }

    private void b() {
        RemoteViews r3 = new RemoteViews(getPackageName(), R.layout.widget_notification);
        NotificationManager r4 = (NotificationManager) getSystemService("notification");
        int r5 = Build.VERSION.SDK_INT;
        if (r5 < 26) goto L5;
        n.a();
        NotificationChannel r6 = androidx.browser.trusted.f.a("108", getString(com.rocks.themelibrary.R.string.media_tracker_notification_channel), 3);
        m.a(r6, getString(com.rocks.themelibrary.R.string.widget_notifications_channel_desc));
        com.example.common_player.backgroundservice.a.a(r6, false);
        com.example.common_player.backgroundservice.c.a(r6, false);
        com.example.common_player.backgroundservice.b.a(r6, null, null);
        androidx.browser.trusted.d.a(r4, r6);
    L5:
        Notification r7 = new NotificationCompat.Builder(this, "108").setSmallIcon(com.rocks.themelibrary.R.drawable.notification_app_icon_3).setVisibility(1).setContent(r3).setContentTitle("").setContentText("").setAutoCancel(false).build();
        r7.bigContentView = r3;
        Intent r8 = new Intent("com.music.rocks.PLAYBACK_NOTIFICATION");     // Catch: Exception -> L24
        r8.putExtra("FROM_MUSIC", true);     // Catch: Exception -> L24
        r8.addFlags(268468224);     // Catch: Exception -> L24
        if (r5 < 31) goto L9;
        PendingIntent r9 = PendingIntent.getActivity(this, 0, r8, 201326592);     // Catch: Exception -> L24
    L10:
        r3.setOnClickPendingIntent(R.id.open_music, r9);     // Catch: Exception -> L24
        Intent r10 = new Intent(this, RocksDownloaderMainScreen.class);     // Catch: Exception -> L24
        r10.putExtra("COMING_FROM_NOTIFICATION", true);     // Catch: Exception -> L24
        r10.addFlags(268468224);     // Catch: Exception -> L24
        if (r5 < 31) goto L13;
        PendingIntent r11 = PendingIntent.getActivity(this, 0, r10, 201326592);     // Catch: Exception -> L24
    L14:
        Intent r12 = new Intent(this, YTubeDataActivity.class);     // Catch: Exception -> L24
        r12.putExtra("COMING_FROM_NOTIFICATION", true);     // Catch: Exception -> L24
        r12.addFlags(268468224);     // Catch: Exception -> L24
        if (r5 < 31) goto L17;
        PendingIntent r13 = PendingIntent.getActivity(this, 0, r12, 201326592);     // Catch: Exception -> L24
    L18:
        Intent r14 = new Intent("com.music.rocks.PLAYBACK_NOTIFICATION");     // Catch: Exception -> L24
        r14.addFlags(268468224);     // Catch: Exception -> L24
        if (r5 < 31) goto L21;
        PendingIntent r15 = PendingIntent.getActivity(this, 0, r14, 201326592);     // Catch: Exception -> L24
    L22:
        r3.setOnClickPendingIntent(R.id.open_site, r11);     // Catch: Exception -> L24
        r3.setOnClickPendingIntent(R.id.open_downloads, r13);     // Catch: Exception -> L24
        r3.setOnClickPendingIntent(R.id.open_home, r15);     // Catch: Exception -> L24
        r3.setOnClickPendingIntent(R.id.close, c(this.f71704d));     // Catch: Exception -> L24
        startForeground(100, r7);     // Catch: Exception -> L24
        return;
    L21:
        r15 = PendingIntent.getActivity(this, 0, r14, C.BUFFER_FLAG_FIRST_SAMPLE);     // Catch: Exception -> L24
        goto L22
    L17:
        r13 = PendingIntent.getActivity(this, 0, r12, C.BUFFER_FLAG_FIRST_SAMPLE);     // Catch: Exception -> L24
        goto L18
    L13:
        r11 = PendingIntent.getActivity(this, 0, r10, C.BUFFER_FLAG_FIRST_SAMPLE);     // Catch: Exception -> L24
        goto L14
    L9:
        r9 = PendingIntent.getActivity(this, 0, r8, C.BUFFER_FLAG_FIRST_SAMPLE);     // Catch: Exception -> L24
    }

    private PendingIntent c(String r4) {
        Intent r3 = new Intent(getApplicationContext(), MediaTrackerService.class);
        r3.setAction(r4);
        if (Build.VERSION.SDK_INT < 31) goto L7;
        return PendingIntent.getService(getApplicationContext(), 1, r3, 201326592);
    L7:
        return PendingIntent.getService(getApplicationContext(), 1, r3, C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    private void d(Intent r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getAction() != null) goto L7;
        return;
    L7:
        if (r3.getAction().equals(this.f71704d) == false) goto L11;
        AppThemePrefrences.v(getApplicationContext(), "WIDGET_NOTI_TIME", Long.valueOf(System.currentTimeMillis()));
        TypeAliasKt.c(getApplicationContext());
        return;
    }

    private void e() {
        new AnonymousClass1(this).execute();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r3) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f71703c = getApplicationContext();
        b();
        Context r3 = getApplicationContext();
        Looper r4 = Looper.myLooper();
        Objects.requireNonNull(r4);
        this.f71701a = new VideoMediaContentObserver(this, r3, new Handler(r4));
        Context r5 = getApplicationContext();
        Looper r6 = Looper.myLooper();
        Objects.requireNonNull(r6);
        this.f71702b = new ImageMediaContentObserver(this, r5, new Handler(r6));
        this.f71703c.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, this.f71701a);
        this.f71703c.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.f71702b);
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
        if (this.f71701a == null) goto L6;
        this.f71703c.getContentResolver().unregisterContentObserver(this.f71701a);
    L6:
        if (this.f71702b == null) goto L8;
        this.f71703c.getContentResolver().unregisterContentObserver(this.f71702b);
    L8:
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r3, int r4, int r5) {
        d(r3);
        return 1;
    }
}
