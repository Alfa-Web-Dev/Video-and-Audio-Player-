package com.rocks.photosgallery.photo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/rocks/photosgallery/photo/GalleryChipScrollView;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "disallow", "", "a", "(Z)V", "Landroid/view/MotionEvent;", "e", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "I", "touchSlop", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "downX", "c", "downY", "d", "Z", "decided", "photosgallery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GalleryChipScrollView extends HorizontalScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f72819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f72820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f72821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f72822d;

    @JvmOverloads
    public GalleryChipScrollView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.h(r8, "context");
        int r4 = 0;
        this(r8, r9, r4, 4, null);
    }

    private final void a(boolean r3) {
        ViewParent r4 = getParent();
    L4:
        if ((r4 instanceof ViewGroup) == false) goto L6;
        ViewGroup r5 = (ViewGroup) r4;
        r5.requestDisallowInterceptTouchEvent(r3);
        r4 = r5.getParent();
        goto L4
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r8) {
        Intrinsics.h(r8, "e");
        int r3 = r8.getActionMasked();
        int r4 = -1;
        boolean r5 = false;
        if (r3 == 0) goto L24;
        if (r3 != 1) goto L6;
    L23:
        a(false);
    L31:
        return super.dispatchTouchEvent(r8);
    L6:
        if (r3 == 2) goto L11;
        if (r3 == 3) goto L23;
    L11:
        if (this.f72822d == true) goto L31;
        float r6 = r8.getX() - this.f72820b;
        float r7 = r8.getY() - this.f72821c;
        if (Math.abs(r6) <= this.f72819a) goto L15;
    L16:
        this.f72822d = true;
        if (Math.abs(r6) > Math.abs(r7)) goto L19;
        a(false);
        goto L31
    L19:
        if (r6 >= 0.0f) goto L21;
        r4 = 1;
    L21:
        a(canScrollHorizontally(r4));
        goto L31
    L15:
        if (Math.abs(r7) <= this.f72819a) goto L31;
    L24:
        this.f72820b = r8.getX();
        this.f72821c = r8.getY();
        this.f72822d = false;
        if (canScrollHorizontally(1) == false) goto L27;
    L28:
        r5 = true;
    L29:
        a(r5);
        goto L31
    L27:
        if (canScrollHorizontally(-1) == false) goto L29;
        goto L28
    }

    public /* synthetic */ GalleryChipScrollView(Context r3, AttributeSet r4, int r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = 0;
    L8:
        this(r3, r4, r5);
    }

    public GalleryChipScrollView(Context r3, AttributeSet r4, int r5) {
        Intrinsics.h(r3, "context");
        super(r3, r4, r5);
        this.f72819a = ViewConfiguration.get(r3).getScaledTouchSlop();
    }
}
