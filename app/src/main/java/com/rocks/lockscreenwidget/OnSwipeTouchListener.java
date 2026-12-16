package com.rocks.lockscreenwidget;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/rocks/lockscreenwidget/OnSwipeTouchListener;", "Landroid/view/View$OnTouchListener;", "Landroid/content/Context;", "c", "<init>", "(Landroid/content/Context;)V", "", CmcdData.STREAM_TYPE_LIVE, "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", "g", CmcdData.STREAMING_FORMAT_HLS, "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "motionEvent", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", CampaignEx.JSON_KEY_AD_K, "j", "Landroid/view/GestureDetector;", "a", "Landroid/view/GestureDetector;", "gestureDetector", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "GestureListener", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class OnSwipeTouchListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f61096b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GestureDetector f61097a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/rocks/lockscreenwidget/OnSwipeTouchListener$Companion;", "", "<init>", "()V", "SWIPE_THRESHOLD", "", "SWIPE_VELOCITY_THRESHOLD", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J*\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¨\u0006\u0012"}, d2 = {"Lcom/rocks/lockscreenwidget/OnSwipeTouchListener$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(Lcom/rocks/lockscreenwidget/OnSwipeTouchListener;)V", "onDown", "", "e", "Landroid/view/MotionEvent;", "onSingleTapUp", "onDoubleTap", "onLongPress", "", "onFling", "e1", "e2", "velocityX", "", "velocityY", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class GestureListener extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ OnSwipeTouchListener f61098a;

        public GestureListener(OnSwipeTouchListener r3) {
            this.f61098a = r3;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent r3) {
            Intrinsics.h(r3, "e");
            OnSwipeTouchListener.b(this.f61098a);
            return super.onDoubleTap(r3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent r3) {
            Intrinsics.h(r3, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent r5, MotionEvent r6, float r7, float r8) {
            Intrinsics.h(r6, "e2");
            if (r5 != null) goto L29;
            return false;
        L29:
            float r3 = r6.getY() - r5.getY();     // Catch: Exception -> L14
            float r9 = r6.getX() - r5.getX();     // Catch: Exception -> L14
            if (Math.abs(r9) <= Math.abs(r3)) goto L18;
            if (Math.abs(r9) > 100.0f) goto L10;
        L28:
        L27:
            return false;
        L10:
            if (Math.abs(r7) <= 100.0f) goto L28;
            if (r9 <= 0.0f) goto L16;
            this.f61098a.k();     // Catch: Exception -> L14
            goto L28
        L16:
            this.f61098a.j();     // Catch: Exception -> L14
            goto L28
        L18:
            if (Math.abs(r3) <= 100.0f) goto L28;
            if (Math.abs(r8) <= 100.0f) goto L28;
            if (r3 <= 0.0f) goto L24;
            OnSwipeTouchListener.d(this.f61098a);     // Catch: Exception -> L14
            goto L28
        L24:
            OnSwipeTouchListener.e(this.f61098a);     // Catch: Exception -> L14
        L14:
            e = move-exception;
            e.printStackTrace();
            goto L27
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent r3) {
            Intrinsics.h(r3, "e");
            OnSwipeTouchListener.c(this.f61098a);
            super.onLongPress(r3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent r3) {
            Intrinsics.h(r3, "e");
            OnSwipeTouchListener.a(this.f61098a);
            return super.onSingleTapUp(r3);
        }
    }

    static {
        f61096b = new Companion(null);
    }

    public OnSwipeTouchListener(Context r3) {
        this.f61097a = new GestureDetector(r3, new GestureListener(this));
    }

    public static final /* synthetic */ void a(OnSwipeTouchListener r3) {
        r3.f();
    }

    public static final /* synthetic */ void b(OnSwipeTouchListener r3) {
        r3.g();
    }

    public static final /* synthetic */ void c(OnSwipeTouchListener r3) {
        r3.h();
    }

    public static final /* synthetic */ void d(OnSwipeTouchListener r3) {
        r3.i();
    }

    public static final /* synthetic */ void e(OnSwipeTouchListener r3) {
        r3.l();
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void l() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        Intrinsics.h(r4, "motionEvent");
        return this.f61097a.onTouchEvent(r4);
    }
}
