package com.example.common_player;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\b\u0007*\u0001$\u0018\u0000 '2\u00020\u0001:\u0001)B9\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010 \u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010\"\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0011\u0010(\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b'\u0010\u0013¨\u0006*"}, d2 = {"Lcom/example/common_player/AbRepeatController;", "", "Lkotlin/Function0;", "", "positionProvider", "Lkotlin/Function1;", "", "seekTo", CampaignEx.JSON_NATIVE_VIDEO_RESUME, "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "j", "(JJ)V", CampaignEx.JSON_KEY_AD_K, "()V", "", CmcdData.STREAMING_FORMAT_HLS, "()Z", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "c", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "handler", "value", "e", "J", "g", "()J", "startMs", "f", "endMs", "lastSeekAt", "com/example/common_player/AbRepeatController$tick$1", "Lcom/example/common_player/AbRepeatController$tick$1;", "tick", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isActive", "Companion", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AbRepeatController {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f27835i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function0 f27836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f27837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function0 f27838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f27839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f27840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f27841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f27842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AbRepeatController$tick$1 f27843h;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/example/common_player/AbRepeatController$Companion;", "", "<init>", "()V", "UNSET", "", "POLL_MS", "SEEK_SETTLE_MS", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f27835i = new Companion(null);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.example.common_player.AbRepeatController$tick$1] */
    public AbRepeatController(Function0 r3, Function1 r4, Function0 r5) {
        Intrinsics.h(r3, "positionProvider");
        Intrinsics.h(r4, "seekTo");
        Intrinsics.h(r5, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        this.f27836a = r3;
        this.f27837b = r4;
        this.f27838c = r5;
        this.f27839d = new Handler(Looper.getMainLooper());
        this.f27840e = -1;
        this.f27841f = -1;
        this.f27843h = new AbRepeatController$tick$1(this);
    }

    public static final /* synthetic */ Handler a(AbRepeatController r3) {
        return r3.f27839d;
    }

    public static final /* synthetic */ long b(AbRepeatController r3) {
        return r3.f27842g;
    }

    public static final /* synthetic */ Function0 c(AbRepeatController r3) {
        return r3.f27836a;
    }

    public static final /* synthetic */ Function1 d(AbRepeatController r3) {
        return r3.f27837b;
    }

    public static final /* synthetic */ void e(AbRepeatController r3, long r4) {
        r3.f27842g = r4;
    }

    public final long f() {
        return this.f27841f;
    }

    public final long g() {
        return this.f27840e;
    }

    public final boolean h() {
        if (i() == true) goto L9;
        return false;
    L9:
        this.f27842g = SystemClock.uptimeMillis();     // Catch: Throwable -> L8
        this.f27837b.invoke(Long.valueOf(this.f27840e));     // Catch: Throwable -> L8
        this.f27838c.invoke();     // Catch: Throwable -> L8
        return true;
    L8:
        return false;
    }

    public final boolean i() {
        long r3 = this.f27840e;
        if (r3 >= 0) goto L5;
        return false;
    L5:
        if (this.f27841f <= r3) goto L10;
        return true;
    L10:
        return false;
    }

    public final void j(long r4, long r6) {
        k();
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r6 <= r4) goto L10;
        this.f27840e = r4;
        this.f27841f = r6;
        this.f27842g = 0;
        this.f27839d.postDelayed(this.f27843h, 100);
        return;
    }

    public final void k() {
        this.f27839d.removeCallbacks(this.f27843h);
        this.f27840e = -1;
        this.f27841f = -1;
    }
}
