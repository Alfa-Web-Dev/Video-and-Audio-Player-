package com.simplemobiletools.commons.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\fR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/simplemobiletools/commons/views/MyScrollView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "a", "Z", "isScrollable", "()Z", "setScrollable", "(Z)V", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyScrollView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f78869a;

    public MyScrollView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "attrs");
        super(r3, r4);
        this.f78869a = true;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        if (this.f78869a == true) goto L7;
        return false;
    L7:
        return super.onInterceptTouchEvent(r3);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        Intrinsics.h(r3, "ev");
        if (r3.getAction() != 0) goto L10;
        boolean r4 = this.f78869a;
        if (r4 == true) goto L7;
        return r4;
    L7:
        return super.onTouchEvent(r3);
    L10:
        return super.onTouchEvent(r3);
    }

    public final void setScrollable(boolean r3) {
        this.f78869a = r3;
    }
}
