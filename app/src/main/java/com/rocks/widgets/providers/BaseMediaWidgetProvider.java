package com.rocks.widgets.providers;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.music.MediaPlaybackService;
import com.rocks.music.MusicUtils;
import com.rocks.music.R;
import com.rocks.widgets.helper.BitmapKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r1.a;
import r1.b;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00152\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010 \u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b\"\u0010!J)\u0010#\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0004¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0017¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b,\u0010\u0012J1\u0010/\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00042\b\b\u0002\u0010.\u001a\u00020\u0004H\u0014¢\u0006\u0004\b/\u00100J)\u00105\u001a\u0002012\u0006\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u00020\u00142\b\b\u0002\u00104\u001a\u00020\u0014¢\u0006\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010A¨\u0006D"}, d2 = {"Lcom/rocks/widgets/providers/BaseMediaWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "Landroid/widget/RemoteViews;", "views", "Lcom/rocks/music/MediaPlaybackService;", NotificationCompat.CATEGORY_SERVICE, "", "w", "(Landroid/widget/RemoteViews;Lcom/rocks/music/MediaPlaybackService;)V", "j", "r", "(Lcom/rocks/music/MediaPlaybackService;)V", CmcdData.STREAMING_FORMAT_SS, "(Lcom/rocks/music/MediaPlaybackService;Landroid/widget/RemoteViews;)V", "u", "", "d", "()I", "", "e", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "c", "p", "(Landroid/content/Context;[ILandroid/widget/RemoteViews;)V", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;)Z", "what", "n", "(Lcom/rocks/music/MediaPlaybackService;Ljava/lang/String;)V", "o", "(Lcom/rocks/music/MediaPlaybackService;[I)V", "v", "playerActive", "allViewClickEnable", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;Landroid/widget/RemoteViews;ZZ)V", "Landroid/graphics/Bitmap;", "bitmap", "maxWidth", "maxHeight", "f", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "a", "Z", "readyToUpdateSeek", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/RemoteViews;", "getViews", "()Landroid/widget/RemoteViews;", "setViews", "(Landroid/widget/RemoteViews;)V", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
public abstract class BaseMediaWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f78496d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Context f78497e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f78498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RemoteViews f78499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f78500c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/rocks/widgets/providers/BaseMediaWidgetProvider$Companion;", "", "<init>", "()V", "", "CMDAPPWIDGETUPDATE", "Ljava/lang/String;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f78496d = new Companion(null);
    }

    public BaseMediaWidgetProvider() {
    }

    public static /* synthetic */ boolean a(BaseMediaWidgetProvider r3, MediaPlaybackService r4, Message r5) {
        return t(r3, r4, r5);
    }

    public static /* synthetic */ void b(Context r3, int[] r4, RemoteViews r5, BaseMediaWidgetProvider r6) {
        q(r3, r4, r5, r6);
    }

    public static /* synthetic */ Bitmap g(BaseMediaWidgetProvider r3, Bitmap r4, int r5, int r6, int r7, Object r8) {
        if (r8 != null) goto L12;
        if ((r7 & 2) == 0) goto L7;
        r5 = 200;
    L7:
        if ((r7 & 4) == 0) goto L10;
        r6 = 200;
    L10:
        return r3.f(r4, r5, r6);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSafeBitmap");
    }

    private final boolean i() {
        if (StringsKt.g0(e(), "MediaAppWidgetProvider4", false, 2, null) == false) goto L5;
        return true;
    L5:
        if (StringsKt.g0(e(), "MediaAppWidgetProvider6", false, 2, null) == false) goto L7;
        return true;
    L7:
        if (StringsKt.g0(e(), "MediaAppWidgetProvider7", false, 2, null) == true) goto L13;
        return false;
    L13:
        return true;
    }

    private final boolean j() {
        if (StringsKt.g0(e(), "MediaAppWidgetProvider1", false, 2, null) == false) goto L5;
        return true;
    L5:
        if (StringsKt.g0(e(), "MediaAppWidgetProvider2", false, 2, null) == false) goto L7;
        return true;
    L7:
        if (StringsKt.g0(e(), "MediaAppWidgetProvider4", false, 2, null) == false) goto L9;
        return true;
    L9:
        if (StringsKt.g0(e(), "MediaAppWidgetProvider6", false, 2, null) == false) goto L11;
        return true;
    L11:
        if (StringsKt.g0(e(), "MediaAppWidgetProvider7", false, 2, null) == false) goto L13;
        return true;
    L13:
        if (StringsKt.g0(e(), "MediaAppWidgetProvider8", false, 2, null) == true) goto L22;
        return false;
    L22:
        return true;
    }

    private static final PendingIntent l(Context r3, ComponentName r4, String r5) {
        Intent r6 = new Intent(r5);
        r6.setComponent(r4);
        if (Build.VERSION.SDK_INT < 31) goto L5;
        int r7 = 201326592;
    L6:
        PendingIntent r8 = PendingIntent.getService(r3, 0, r6, r7);
        Intrinsics.g(r8, "getService(...)");
        return r8;
    L5:
        r7 = C.BUFFER_FLAG_FIRST_SAMPLE;
        goto L6
    }

    public static /* synthetic */ void m(BaseMediaWidgetProvider r3, Context r4, RemoteViews r5, boolean r6, boolean r7, int r8, Object r9) {
        if (r9 != null) goto L9;
        if ((r8 & 8) == 0) goto L6;
        r7 = false;
    L6:
        r3.k(r4, r5, r6, r7);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: linkButtons");
    }

    private static final void q(Context r3, int[] r4, RemoteViews r5, BaseMediaWidgetProvider r6) {
        AppWidgetManager r7 = AppWidgetManager.getInstance(r3);
        if (r4 == null) goto L6;
        r7.updateAppWidget(r4, r5);     // Catch: Exception -> L8
        return;
    L6:
        r7.updateAppWidget(new ComponentName(r3, r6.getClass()), r5);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private final void r(MediaPlaybackService r11) {
        if (i() == false) goto L8;
        int r3 = (int) r11.D();
        int r4 = (int) r11.w0();
        Log.d("widget_default_have", "errorState: " + r3 + " " + r4 + " " + MusicUtils.f61769b);
        if (r3 == (-1)) goto L9;
        RemoteViews r5 = new RemoteViews(r11.getPackageName(), d());
        r5.setProgressBar(R.id.control_progress, r3, r4, false);
        v(r11, r5);
        m(this, r11, r5, r11.i0(), false, 8, null);
        AppWidgetManager r12 = AppWidgetManager.getInstance(r11);
        r12.updateAppWidget(r12.getAppWidgetIds(new ComponentName(r11, getClass())), r5);
        return;
    L9:
        return;
    }

    private final void s(final MediaPlaybackService r3, RemoteViews r4) {
        if (this.f78500c != null) goto L6;
        Handler r5 = new Handler(Looper.getMainLooper(), new b(this, r3));
        this.f78500c = r5;
        r5.sendEmptyMessage(1);
        return;
    }

    private static final boolean t(BaseMediaWidgetProvider r3, MediaPlaybackService r4, Message r5) {
        Intrinsics.h(r5, "it");
        if (r5.what == 1) goto L5;
    L11:
        return true;
    L5:
        if (r3.f78498a == false) goto L7;
        r3.r(r4);
    L8:
        Handler r6 = r3.f78500c;
        if (r6 == null) goto L11;
        r6.sendEmptyMessageDelayed(1, 1000);
        goto L11
    L7:
        r3.f78498a = true;
        goto L8
    }

    private final void u() {
        Handler r3 = this.f78500c;
        if (r3 == null) goto L5;
        r3.removeCallbacksAndMessages(null);
    L5:
        this.f78500c = null;
    }

    private final void w(RemoteViews r3, MediaPlaybackService r4) {
        if (j() == false) goto L12;
        int r5 = R.id.control_fav;
        if (r4 != null) goto L7;
    L9:
        int r6 = com.rocks.themelibrary.R.drawable.shuffle_black_widget;
    L10:
        r3.setImageViewResource(r5, r6);
        return;
    L7:
        if (r4.k0() == false) goto L9;
        r6 = com.rocks.themelibrary.R.drawable.shuffle_red_widget;
        goto L10
    }

    protected final void c(Context r3, AppWidgetManager r4, int[] r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "appWidgetManager");
        Intrinsics.h(r5, "appWidgetIds");
        RemoteViews r6 = new RemoteViews(r3.getPackageName(), d());
        this.f78499b = r6;
        r6.setTextViewText(R.id.artist, r3.getText(R.string.widget_initial_text));
        RemoteViews r7 = this.f78499b;
        Intrinsics.e(r7);
        k(r3, r7, false, true);
        RemoteViews r8 = this.f78499b;
        Intrinsics.e(r8);
        p(r3, r5, r8);
    }

    public abstract int d();

    public abstract String e();

    public final Bitmap f(Bitmap r3, int r4, int r5) {
        Intrinsics.h(r3, "bitmap");
        int r6 = r3.getWidth();     // Catch: Exception -> L9
        int r7 = r3.getHeight();     // Catch: Exception -> L9
        if (r6 > r4) goto L7;
        if (r7 > r5) goto L7;
        return r3;
    L7:
        float r8 = r6;
        float r9 = r7;
        float r10 = Math.min(r4 / r8, r5 / r9);     // Catch: Exception -> L9
        Bitmap r11 = Bitmap.createScaledBitmap(r3, (int) (r8 * r10), (int) (r9 * r10), true);     // Catch: Exception -> L9
        Intrinsics.g(r11, "createScaledBitmap(...)");     // Catch: Exception -> L9
        return r11;
    L9:
        return r3;
    }

    protected final boolean h(Context r4) {
        Intrinsics.h(r4, "context");
        int[] r5 = AppWidgetManager.getInstance(r4).getAppWidgetIds(new ComponentName(r4, getClass()));
        Intrinsics.e(r5);
        if (r5.length != 0) goto L5;
        boolean r6 = true;
    L7:
        return !r6;
    L5:
        r6 = false;
        goto L7
    }

    protected void k(Context r12, RemoteViews r13, boolean r14, boolean r15) {
        Intrinsics.h(r12, "context");
        Intrinsics.h(r13, "views");
        ComponentName r3 = new ComponentName(r12, MediaPlaybackService.class);
        int r4 = C.BUFFER_FLAG_FIRST_SAMPLE;
        Intent r9 = new Intent("com.rocks.music.videoplayer.SSSplash");     // Catch: ClassNotFoundException -> L11
        r9.putExtra("FROM_MUSIC", true);     // Catch: ClassNotFoundException -> L11
        r9.putExtra("IS_SLIDING_OPEN", true);     // Catch: ClassNotFoundException -> L11
        r9.addFlags(268435456);     // Catch: ClassNotFoundException -> L11
        r9.addFlags(32768);     // Catch: ClassNotFoundException -> L11
        if (Build.VERSION.SDK_INT < 31) goto L6;
        int r10 = 201326592;
    L7:
        PendingIntent r11 = PendingIntent.getActivity(r12, 0, r9, r10);     // Catch: ClassNotFoundException -> L11
        r13.setOnClickPendingIntent(R.id.default_layout, r11);     // Catch: ClassNotFoundException -> L11
        r13.setOnClickPendingIntent(R.id.albumArt, r11);     // Catch: ClassNotFoundException -> L11
        r13.setOnClickPendingIntent(R.id.album_appwidget, r11);     // Catch: ClassNotFoundException -> L11
        r13.setOnClickPendingIntent(R.id.artist, r11);     // Catch: ClassNotFoundException -> L11
        r13.setOnClickPendingIntent(R.id.title, r11);     // Catch: ClassNotFoundException -> L11
        if (i() == false) goto L13;
        r13.setOnClickPendingIntent(R.id.control_progress, r11);     // Catch: ClassNotFoundException -> L11
    L13:
        r13.setOnClickPendingIntent(R.id.control_play, l(r12, r3, "com.android.music.musicservicecommand.togglepause"));
        r13.setOnClickPendingIntent(R.id.control_next, l(r12, r3, "com.android.music.musicservicecommand.next"));
        r13.setOnClickPendingIntent(R.id.control_priv, l(r12, r3, "com.android.music.musicservicecommand.previous"));
        if (j() == false) goto L22;
        r13.setOnClickPendingIntent(R.id.control_fav, l(r12, r3, "shuffleID"));
        Intent r5 = new Intent("com.rocks.music.videoplayer.SSSplash");
        r5.putExtra("FROM_MUSIC", true);
        r5.putExtra("IS_SLIDING_OPEN", false);
        r5.putExtra("OPEN_PLAYLIST_BOTTOM_SHEET", true);
        r5.addFlags(268435456);
        r5.addFlags(32768);
        if (Build.VERSION.SDK_INT < 31) goto L18;
        r4 = 201326592;
    L18:
        r13.setOnClickPendingIntent(R.id.control_playlist, PendingIntent.getActivity(r12, 10, r5, r4));
        return;
    L22:
        return;
    L6:
        r10 = 134217728;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }

    public final void n(MediaPlaybackService r4, String r5) {
        Intrinsics.h(r4, NotificationCompat.CATEGORY_SERVICE);
        Intrinsics.h(r5, "what");
        Log.d("widget_default", "hasInstances(service) " + h(r4));
        if (h(r4) == false) goto L10;
        Log.d("widget_default", "what " + r5);
        if (Intrinsics.c(r5, "com.android.music.metachanged") == false) goto L7;
    L8:
        Log.d("widget_default", "what " + r5);
        o(r4, null);
        return;
    L7:
        if (Intrinsics.c(r5, "com.android.music.playstatechanged") == true) goto L8;
        return;
    }

    public void o(MediaPlaybackService r10, int[] r11) {
        Intrinsics.h(r10, NotificationCompat.CATEGORY_SERVICE);
        Log.d("widget_default", "performUpdate");
        RemoteViews r4 = new RemoteViews(r10.getPackageName(), d());
        m(this, r10, r4, r10.i0(), false, 8, null);
        v(r10, r4);
        p(r10, r11, r4);
        if (i() == true) goto L5;
        return;
    L5:
        if (r10.i0() == true) goto L9;
        u();
        return;
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context r5, AppWidgetManager r6, int[] r7) {
        Intrinsics.h(r5, "context");
        Intrinsics.h(r6, "appWidgetManager");
        Intrinsics.h(r7, "appWidgetIds");
        f78497e = r5;
        c(r5, r6, r7);
        Intent r3 = new Intent("com.android.music.musicservicecommand");
        r3.putExtra("command", "appwidgetupdate");
        r3.putExtra("appWidgetIds", r7);
        r3.addFlags(1073741824);
        r5.sendBroadcast(r3);
        Intent r4 = new Intent("com.rocks.music.videoplayer.SSSplash");     // Catch: ClassNotFoundException -> L9
        r4.putExtra("FROM_MUSIC", true);     // Catch: ClassNotFoundException -> L9
        r4.putExtra("IS_SLIDING_OPEN", true);     // Catch: ClassNotFoundException -> L9
        r4.addFlags(268435456);     // Catch: ClassNotFoundException -> L9
        r4.addFlags(32768);     // Catch: ClassNotFoundException -> L9
        if (Build.VERSION.SDK_INT < 31) goto L6;
        int r8 = 201326592;
    L7:
        PendingIntent r9 = PendingIntent.getActivity(r5, 0, r4, r8);     // Catch: ClassNotFoundException -> L9
        RemoteViews r10 = new RemoteViews(r5.getPackageName(), d());     // Catch: ClassNotFoundException -> L9
        this.f78499b = r10;     // Catch: ClassNotFoundException -> L9
        r10.setOnClickPendingIntent(R.id.control_play, r9);     // Catch: ClassNotFoundException -> L9
        r6.updateAppWidget(r7, this.f78499b);     // Catch: ClassNotFoundException -> L9
        return;
    L6:
        r8 = C.BUFFER_FLAG_FIRST_SAMPLE;
    L9:
        e = move-exception;
        e.printStackTrace();
    }

    protected final void p(final Context r3, final int[] r4, final RemoteViews r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r5, "views");
        new Handler(Looper.getMainLooper()).post(new a(r3, r4, r5, this));
    }

    protected final void v(MediaPlaybackService r19, RemoteViews r20) {
        Intrinsics.h(r19, NotificationCompat.CATEGORY_SERVICE);
        Intrinsics.h(r20, "views");
        Resources r3 = r19.getResources();
        String r4 = r19.d0();
        String r5 = r19.I();
        long[] r6 = r19.Q();
        Bitmap r7 = r19.g0();
        String r8 = Environment.getExternalStorageState();
        Resources r9 = null;
        if (Intrinsics.c(r8, "shared") == true) goto L17;
        if (Intrinsics.c(r8, "unmounted") == true) goto L17;
        if (Intrinsics.c(Environment.getExternalStorageState(), "removed") == true) goto L10;
        if (r4 != null) goto L15;
        CharSequence r10 = r3.getText(R.string.emptyplaylist);
    L21:
        if (r10 != null) goto L26;
        if (r4 == null) goto L26;
        if (r6 == null) goto L26;
        boolean r11 = false;
    L27:
        int r12 = R.id.default_layout;
        if (r11 == false) goto L30;
        int r13 = 0;
    L31:
        r20.setViewVisibility(r12, r13);
        int r14 = R.id.album_appwidget;
        if (r11 == false) goto L34;
        int r15 = 4;
    L35:
        r20.setViewVisibility(r14, r15);
        Log.d("widget_default", "errorState: " + r10);
        if (r10 == null) goto L38;
        r20.setViewVisibility(R.id.title, 4);
        r20.setTextViewText(R.id.artist, r10);
    L58:
        int r16 = R.id.control_play;
        if (r19.i0() == false) goto L61;
        int r17 = R.drawable.ic_pause_white_48dp;
    L62:
        r20.setImageViewResource(r16, r17);
        w(r20, r19);
        if (i() == false) goto L68;
        Log.d("widget_default", "errorState: " + ((int) r19.D()) + " " + ((int) r19.w0()));
        r20.setProgressBar(R.id.control_progress, (int) r19.D(), (int) r19.w0(), false);
        s(r19, r20);
        return;
    L68:
        return;
    L61:
        r17 = R.drawable.ic_play_arrow_white_48dp;
        goto L62
    L38:
        r20.setViewVisibility(R.id.title, 0);
        r20.setTextViewText(R.id.title, r4);
        r20.setTextViewText(R.id.artist, r5);
        if (r7 != null) goto L66;
    L51:
        Context r18 = f78497e;     // Catch: Exception -> L47
        if (r18 == null) goto L54;
        r9 = r18.getResources();     // Catch: Exception -> L47
    L54:
        Bitmap r21 = BitmapFactory.decodeResource(r9, com.example.common_player.R.drawable.widget_thumbnail);     // Catch: Exception -> L47
    L50:
        Bitmap r110 = r21;
        Intrinsics.e(r110);     // Catch: Exception -> L47
        r20.setImageViewBitmap(R.id.albumArt, g(this, r110, 0, 0, 6, null));     // Catch: Exception -> L47
    L47:
        e = move-exception;
        e.printStackTrace();
        goto L58
    L66:
        if (r7.getByteCount() <= 100) goto L51;
        r21 = BitmapKt.a(r7, 120.0f, 120.0f, 120.0f, 120.0f);     // Catch: Exception -> L47
        if (r21 != null) goto L50;
        Context r22 = f78497e;     // Catch: Exception -> L47
        if (r22 == null) goto L49;
        r9 = r22.getResources();     // Catch: Exception -> L47
    L49:
        r21 = BitmapFactory.decodeResource(r9, com.example.common_player.R.drawable.widget_thumbnail);     // Catch: Exception -> L47
        goto L50
    L34:
        r15 = 0;
        goto L35
    L30:
        r13 = 8;
    L26:
        r11 = true;
        goto L27
    L15:
        r10 = null;
        goto L21
    L10:
        if (Environment.isExternalStorageRemovable() == false) goto L12;
        r10 = r3.getText(R.string.sdcard_missing_title);
        goto L21
    L12:
        r10 = r3.getText(R.string.sdcard_missing_title_nosdcard);
    L17:
        if (Environment.isExternalStorageRemovable() == false) goto L19;
        r10 = r3.getText(R.string.sdcard_busy_title);
        goto L21
    L19:
        r10 = r3.getText(R.string.sdcard_busy_title_nosdcard);
        goto L21
    }
}
