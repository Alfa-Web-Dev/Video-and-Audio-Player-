package com.isseiaoki.simplecropview.animation;

import android.os.SystemClock;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0001(J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0006R\"\u0010\u001b\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0006R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/isseiaoki/simplecropview/animation/ValueAnimatorV8;", "Lcom/isseiaoki/simplecropview/animation/SimpleValueAnimator;", "", TypedValues.TransitionType.S_DURATION, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)V", "a", "()V", "Lcom/isseiaoki/simplecropview/animation/SimpleValueAnimatorListener;", "animatorListener", "c", "(Lcom/isseiaoki/simplecropview/animation/SimpleValueAnimatorListener;)V", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "getService", "()Ljava/util/concurrent/ScheduledExecutorService;", "setService", "(Ljava/util/concurrent/ScheduledExecutorService;)V", NotificationCompat.CATEGORY_SERVICE, "J", "getStart", "()J", "setStart", "start", "", "Z", "isAnimationStarted", "()Z", "d", "(Z)V", "getDuration", "setDuration", "e", "Lcom/isseiaoki/simplecropview/animation/SimpleValueAnimatorListener;", "Ljava/lang/Runnable;", "f", "Ljava/lang/Runnable;", "runnable", "g", "Companion", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ValueAnimatorV8 implements SimpleValueAnimator {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f49992g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f49993h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduledExecutorService f49994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f49995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f49996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f49997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SimpleValueAnimatorListener f49998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f49999f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/isseiaoki/simplecropview/animation/ValueAnimatorV8$Companion;", "", "<init>", "()V", "FRAME_RATE", "", "UPDATE_SPAN", "DEFAULT_ANIMATION_DURATION", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f49992g = new Companion(null);
        f49993h = Math.round(33.333332f);
    }

    @Override // com.isseiaoki.simplecropview.animation.SimpleValueAnimator
    public void a() {
        d(false);
        ScheduledExecutorService r3 = this.f49994a;
        Intrinsics.e(r3);
        r3.shutdown();
        this.f49998e.c();
    }

    @Override // com.isseiaoki.simplecropview.animation.SimpleValueAnimator
    public void b(long r8) {
        if (r8 < 0) goto L5;
        this.f49997d = r8;
    L6:
        d(true);
        this.f49998e.a();
        this.f49995b = SystemClock.uptimeMillis();
        ScheduledExecutorService r3 = Executors.newSingleThreadScheduledExecutor();
        this.f49994a = r3;
        if (r3 == null) goto L10;
        r3.scheduleAtFixedRate(this.f49999f, 0, f49993h, TimeUnit.MILLISECONDS);
        return;
    L10:
        return;
    L5:
        this.f49997d = 150;
        goto L6
    }

    @Override // com.isseiaoki.simplecropview.animation.SimpleValueAnimator
    public void c(SimpleValueAnimatorListener r3) {
        if (r3 == null) goto L5;
        this.f49998e = r3;
        return;
    }

    public void d(boolean r3) {
        this.f49996c = r3;
    }
}
