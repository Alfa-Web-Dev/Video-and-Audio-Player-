package com.rocks.music.notification.inbox;

import android.content.Context;
import android.content.Intent;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.music.hamburger.RecentAddActivity;
import com.rocks.music.notification.GenericNotificationManager;
import com.rocks.music.notification.NotificationModel;
import com.rocks.music.notification.NotificationUtils;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import com.rocks.themelibrary.GamePullNotificationModel;
import com.rocks.themelibrary.MyLogsKt;
import com.rocks.themelibrary.notification.NotificationInboxBridge;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import marabillas.loremar.lmvideodownloader.RocksDownloaderMainScreen;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\bH\u0007¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b&\u0010%J#\u0010)\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010(\u001a\u0004\u0018\u00010'H\u0007¢\u0006\u0004\b)\u0010*J?\u0010.\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u00182\b\u0010,\u001a\u0004\u0018\u00010\u00182\b\u0010-\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0007¢\u0006\u0004\b0\u0010\u0003J\u001f\u00101\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b1\u0010\u0012J%\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u0002072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b:\u00109J#\u0010<\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010;\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b<\u0010=J!\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b?\u0010@J\u0013\u0010A\u001a\u00020\"*\u00020\u000fH\u0002¢\u0006\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010J\u001a\n G*\u0004\u0018\u00010F0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u0002070K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR \u0010S\u001a\b\u0012\u0004\u0012\u0002070O8FX\u0087\u0004¢\u0006\f\u0012\u0004\bR\u0010\u0003\u001a\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lcom/rocks/music/notification/inbox/NotificationInbox;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "", "read", "", "D", "(Landroid/content/Context;JZ)V", "j", "(Landroid/content/Context;J)V", "Lcom/rocks/music/notification/inbox/InboxNotification;", "item", "v", "(Landroid/content/Context;Lcom/rocks/music/notification/inbox/InboxNotification;)V", "Lcom/rocks/music/notification/inbox/InboxDao;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;)Lcom/rocks/music/notification/inbox/InboxDao;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;)V", "", "landingType", "landingValue", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Ljava/lang/String;", "isVideo", "r", "(Z)Ljava/lang/String;", "Lcom/rocks/music/notification/NotificationModel;", "model", "y", "(Landroid/content/Context;Lcom/rocks/music/notification/NotificationModel;)V", "z", "Lcom/rocks/themelibrary/GamePullNotificationModel;", "game", "w", "(Landroid/content/Context;Lcom/rocks/themelibrary/GamePullNotificationModel;)V", "title", "body", "thumbnailPath", "B", "(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_SS, "H", "Lcom/rocks/music/notification/inbox/InboxFilter;", "filter", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Lcom/rocks/music/notification/inbox/InboxFilter;)Ljava/util/List;", "", "F", "(Landroid/content/Context;)I", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "key", "n", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/content/Intent;", "p", "(Landroid/content/Context;Lcom/rocks/music/notification/inbox/InboxNotification;)Landroid/content/Intent;", ExifInterface.LONGITUDE_EAST, "(Lcom/rocks/music/notification/inbox/InboxNotification;)Lcom/rocks/music/notification/NotificationModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "MAX_AGE_MS", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "c", "Ljava/util/concurrent/ExecutorService;", "executor", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "unreadLive", "Landroidx/lifecycle/LiveData;", CmcdData.STREAM_TYPE_LIVE, "()Landroidx/lifecycle/LiveData;", "getUnreadChanges$annotations", "unreadChanges", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationInbox {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NotificationInbox f67072a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f67073b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ExecutorService f67074c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final MutableLiveData f67075d = null;

    static {
        f67072a = new NotificationInbox();
        f67073b = TimeUnit.DAYS.toMillis(60);
        f67074c = Executors.newSingleThreadExecutor();
        f67075d = new MutableLiveData();
    }

    private NotificationInbox() {
    }

    private static final void A(Context r3, NotificationModel r4) {
        y(r3, r4);
    }

    public static final void B(Context r7, boolean r8, final String r9, final String r10, final String r11) {
        if (r7 == null) goto L12;
        final Context r3 = r7.getApplicationContext();
        if (r3 == null) goto L13;
        if (r8 == false) goto L9;
        String r12 = SmartPlaylistEntity.FIXED_TYPE_VIDEO;
    L8:
        final String r5 = r12;
        final String r6 = r(r8);
        f67074c.execute(new y(r3, r9, r10, r11, r5, r6));
        return;
    L9:
        r12 = "PHOTO";
        goto L8
    L13:
        return;
    }

    private static final void C(Context r21, String r22, String r23, String r24, String r25, String r26) {
        f67072a.H(r21, new InboxNotification(0, r22, r23, r24, null, NotificationUtils.f66918a, r25, null, null, null, "OTHER", "local", false, 0, r26, 13201, null));
    }

    private final NotificationModel E(InboxNotification r4) {
        NotificationModel r3 = new NotificationModel();
        String r5 = r4.m();
        String r6 = "";
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        r3.title = r5;
        String r7 = r4.b();
        if (r7 != null) goto L8;
        r7 = "";
    L8:
        r3.body = r7;
        String r8 = r4.i();
        if (r8 != null) goto L11;
        r8 = "";
    L11:
        r3.big_image = r8;
        String r9 = r4.g();
        if (r9 != null) goto L14;
        r9 = "";
    L14:
        r3.large_icon = r9;
        String r10 = r4.j();
        if (r10 != null) goto L17;
        r10 = "";
    L17:
        r3.landing_type = r10;
        String r11 = r4.k();
        if (r11 != null) goto L20;
        r11 = "";
    L20:
        r3.landing_value = r11;
        String r12 = r4.n();
        if (r12 != null) goto L23;
        r12 = "";
    L23:
        r3.toolbar_title = r12;
        String r13 = r4.a();
        if (r13 != null) goto L26;
        r13 = "";
    L26:
        r3.app_version = r13;
        String r14 = r4.f();
        if (r14 == null) goto L30;
        r6 = r14;
    L30:
        r3.gradientColors = r6;
        return r3;
    }

    public static final int F(Context r3) {
        Intrinsics.h(r3, "context");
        return f67072a.i(r3).i();
    L5:
        return 0;
    }

    public static final int G(Context r3) {
        Intrinsics.h(r3, "context");
        return f67072a.i(r3).f();
    L5:
        return 0;
    }

    private final void H(Context r3, final InboxNotification r4) {
        final InboxDatabase r5 = InboxDatabase.f67040a.a(r3);     // Catch: Throwable -> L4
        r5.runInTransaction(new t(r5, r4));     // Catch: Throwable -> L4
        h(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        MyLogsKt.a(new Throwable("Notification inbox write failed", th));
    }

    private static final void I(InboxDatabase r4, InboxNotification r5) {
        InboxDao r6 = r4.f();
        InboxNotification r3 = r6.d(r5.e());
        if (r3 == null) goto L5;
        r5.r(r3.h());
    L5:
        r5.s(false);
        r5.q(System.currentTimeMillis());
        r6.j(r5);
        r6.a(System.currentTimeMillis() - f67073b);
        r6.b(200);
    }

    public static /* synthetic */ void a(Context r3, String r4, String r5, String r6, String r7) {
        u(r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ void b(Context r3, String r4, String r5, String r6, String r7, String r8) {
        C(r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void c(Context r3, String r4) {
        o(r3, r4);
    }

    public static /* synthetic */ void d(Context r3, GamePullNotificationModel r4) {
        x(r3, r4);
    }

    public static /* synthetic */ void e(Context r3, NotificationModel r4) {
        A(r3, r4);
    }

    public static /* synthetic */ void f(InboxDatabase r3, InboxNotification r4) {
        I(r3, r4);
    }

    public static /* synthetic */ void g(Context r3, String r4, String r5, String r6, String r7) {
        t(r3, r4, r5, r6, r7);
    }

    private final void h(Context r3) {
        f67075d.postValue(Integer.valueOf(G(r3)));
    }

    private final InboxDao i(Context r3) {
        return InboxDatabase.f67040a.a(r3).f();
    }

    public static final String k(String r3) {
        return "gpn|" + r3;
    }

    public static final LiveData l() {
        return f67075d;
    }

    public static final List m(Context r3, InboxFilter r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "filter");
        if (r4 != InboxFilter.f67051j) goto L8;
        return f67072a.i(r3).e();
    L8:
        if (r4.h() == null) goto L12;
        return f67072a.i(r3).g(r4.h().name());
    L12:
        return f67072a.i(r3).getAll();
    L14:
        return CollectionsKt.n();
    }

    public static final void n(Context r3, final String r4) {
        if (r3 == null) goto L12;
        final Context r5 = r3.getApplicationContext();
        if (r5 == null) goto L14;
        if (r4 != null) goto L8;
        return;
    L8:
        if (StringsKt.w0(r4) == true) goto L15;
        f67074c.execute(new s(r5, r4));
        return;
    L15:
        return;
    L14:
        return;
    }

    private static final void o(Context r3, String r4) {
        NotificationInbox r5 = f67072a;     // Catch: Throwable -> L6
        if (r5.i(r3).h(r4) <= 0) goto L9;
        r5.h(r3);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static final Intent p(Context r3, InboxNotification r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "item");
        String r5 = r4.j();
        if (Intrinsics.c(r5, NotificationUtils.f66918a) == false) goto L11;
        if (Intrinsics.c(r4.k(), "PHOTO") == false) goto L9;
        return null;
    L9:
        return new Intent(r3, RecentAddActivity.class).putExtra("COMING_FROM", "INBOX");
    L11:
        if (Intrinsics.c(r5, "DOWNLOAD_COMPLETE") == false) goto L15;
        return new Intent(r3, RocksDownloaderMainScreen.class).putExtra("TAB", "STORAGE");
    L15:
        return GenericNotificationManager.r(r3, f67072a.E(r4));
    }

    public static final String q(String r3, String r4) {
        return "push|" + r3 + "|" + r4;
    }

    public static final String r(boolean r3) {
        String r4 = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
        if (r3 == false) goto L5;
        String r5 = SmartPlaylistEntity.FIXED_TYPE_VIDEO;
    L7:
        return "recent|" + r5 + "|" + r4;
    L5:
        r5 = "PHOTO";
        goto L7
    }

    public static final void s() {
        NotificationInboxBridge.b(new u());
    }

    private static final void t(final Context r7, final String r8, final String r9, final String r10, final String r11) {
        Intrinsics.h(r7, "context");
        Intrinsics.h(r8, "landingType");
        f67074c.execute(new x(r7, r9, r10, r8, r11));
    }

    private static final void u(Context r21, String r22, String r23, String r24, String r25) {
        f67072a.H(r21, new InboxNotification(0, r22, r23, null, null, r24, r25, null, null, null, InboxCategory.f67029a.a(r24).name(), "local", false, 0, "local|" + r24 + "|" + r25 + "|" + System.currentTimeMillis(), 13209, null));
    }

    public static final void w(Context r3, final GamePullNotificationModel r4) {
        if (r3 == null) goto L10;
        final Context r5 = r3.getApplicationContext();
        if (r5 == null) goto L11;
        if (r4 == null) goto L12;
        f67074c.execute(new w(r5, r4));
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void x(Context r21, GamePullNotificationModel r22) {
        f67072a.H(r21, new InboxNotification(0, r22.m(), r22.h(), r22.g(), r22.k(), NotificationUtils.f66933p, r22.j(), r22.n(), r22.d(), r22.i(), "GAME", "local", false, 0, k(r22.j()), 12289, null));
    }

    public static final void y(Context r23, NotificationModel r24) {
        if (r23 == null) goto L8;
        if (r24 == null) goto L9;
        NotificationInbox r3 = f67072a;
        String r6 = r24.title;
        String r7 = r24.body;
        String r8 = r24.big_image;
        String r9 = r24.large_icon;
        String r10 = r24.landing_type;
        r3.H(r23, new InboxNotification(0, r6, r7, r8, r9, r10, r24.landing_value, r24.toolbar_title, r24.app_version, r24.gradientColors, InboxCategory.f67029a.a(r10).name(), "push", false, 0, q(r24.landing_type, r24.landing_value), 12289, null));
        return;
    L9:
        return;
    }

    public static final void z(Context r3, final NotificationModel r4) {
        if (r3 == null) goto L8;
        final Context r5 = r3.getApplicationContext();
        if (r5 == null) goto L9;
        f67074c.execute(new v(r5, r4));
        return;
    L9:
        return;
    }

    public final void D(Context r3, long r4, boolean r5) {
        Intrinsics.h(r3, "context");
        i(r3).c(r4, r5);     // Catch: Throwable -> L5
        h(r3);     // Catch: Throwable -> L5
        return;
    }

    public final void j(Context r3, long r4) {
        Intrinsics.h(r3, "context");
        i(r3).delete(r4);     // Catch: Throwable -> L5
        h(r3);     // Catch: Throwable -> L5
        return;
    }

    public final void v(Context r3, InboxNotification r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "item");
        i(r3).j(r4);     // Catch: Throwable -> L5
        h(r3);     // Catch: Throwable -> L5
        return;
    }
}
