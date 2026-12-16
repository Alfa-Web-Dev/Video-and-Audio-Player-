package com.example.common_player.pausead;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/example/common_player/pausead/PauseAdOverlayLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "ev", "", "a", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "J", "getBlockTouchesUntil", "()J", "setBlockTouchesUntil", "(J)V", "blockTouchesUntil", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "getGuardedView", "()Landroid/view/View;", "setGuardedView", "(Landroid/view/View;)V", "guardedView", "c", "Z", "swallowGesture", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PauseAdOverlayLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f29719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f29720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29721c;

    @JvmOverloads
    public PauseAdOverlayLayout(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.h(r3, "context");
        super(r3, r4);
    }

    private final boolean a(View r6, MotionEvent r7) {
        Rect r3 = new Rect();
        if (r6.getGlobalVisibleRect(r3) == true) goto L5;
        return false;
    L5:
        int[] r4 = new int[2];
        getLocationOnScreen(r4);
        int[] r8 = new int[2];
        getRootView().getLocationOnScreen(r8);
        return r3.contains((int) ((r7.getX() + r4[0]) - r8[0]), (int) ((r7.getY() + r4[1]) - r8[1]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r7) {
        Intrinsics.h(r7, "ev");
        if (r7.getActionMasked() != 0) goto L14;
        View r3 = this.f29720b;
        if (r3 != null) goto L7;
    L11:
        boolean r4 = false;
    L12:
        this.f29721c = r4;
        goto L14
    L7:
        if (SystemClock.uptimeMillis() >= this.f29719a) goto L11;
        if (a(r3, r7) == false) goto L11;
        r4 = true;
    L14:
        if (this.f29721c == false) goto L17;
        return true;
    L17:
        return super.dispatchTouchEvent(r7);
    }

    public final long getBlockTouchesUntil() {
        return this.f29719a;
    }

    @Nullable
    public final View getGuardedView() {
        return this.f29720b;
    }

    public final void setBlockTouchesUntil(long r3) {
        this.f29719a = r3;
    }

    public final void setGuardedView(@Nullable View r3) {
        this.f29720b = r3;
    }
}
