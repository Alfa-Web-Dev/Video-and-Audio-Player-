package com.inmobi.ads;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.media.C3207r9;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/inmobi/ads/InMobiMovableRelativeLayout;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/ViewGroup;", "parentView", "", "setParentView", "(Landroid/view/ViewGroup;)V", "", "isMovable", "setIsMovable", "(Z)V", "resetPosition", "()V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "Companion", "com/inmobi/media/r9", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiMovableRelativeLayout extends RelativeLayout {

    @NotNull
    public static final C3207r9 Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f46213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup.LayoutParams f46214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f46215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f46216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f46217e;

    static {
        Companion = new C3207r9();
    }

    public InMobiMovableRelativeLayout(@Nullable Context r3) {
        super(r3);
        this.f46213a = new WeakReference(null);
        this.f46215c = true;
        setBackgroundColor(Color.parseColor("#00000000"));
    }

    private final void setParentView(ViewGroup r3) {
        this.f46213a = new WeakReference(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent r3 = getParent();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");
        setParentView((ViewGroup) r3);
        if (this.f46214b != null) goto L6;
        this.f46214b = getLayoutParams();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setParentView(null);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent r10) {
        Intrinsics.h(r10, "ev");
        if (this.f46215c == false) goto L15;
        float r3 = r10.getRawX();
        float r4 = r10.getRawY();
        int r5 = r10.getAction();
        if (r5 != 0) goto L7;
        this.f46216d = r3;
        this.f46217e = r4;
        goto L15
    L7:
        if (r5 != 2) goto L15;
        ViewGroup r6 = (ViewGroup) this.f46213a.get();
        if (r6 == null) goto L15;
        float r7 = r3 - this.f46216d;
        float r8 = r4 - this.f46217e;
        int r9 = (int) (getLeft() + r7);
        int r11 = (int) (getTop() + r8);
        int r12 = r6.getPaddingLeft();
        int r13 = r6.getPaddingTop();
        int r14 = r6.getWidth() - r6.getPaddingRight();
        int r15 = r6.getHeight() - r6.getPaddingBottom();
        int r16 = Math.max(r12, Math.min(r9, r14 - getWidth()));
        int r17 = Math.max(r13, Math.min(r11, r15 - getHeight()));
        layout(r16, r17, getWidth() + r16, getHeight() + r17);
        this.f46216d = r3;
        this.f46217e = r4;
    L15:
        return super.onInterceptTouchEvent(r10);
    }

    public final void resetPosition() {
        setLayoutParams(this.f46214b);
    }

    public final void setIsMovable(boolean r3) {
        this.f46215c = r3;
    }

    public InMobiMovableRelativeLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.f46213a = new WeakReference(null);
        this.f46215c = true;
        setBackgroundColor(Color.parseColor("#00000000"));
    }

    public InMobiMovableRelativeLayout(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f46213a = new WeakReference(null);
        this.f46215c = true;
        setBackgroundColor(Color.parseColor("#00000000"));
    }
}
