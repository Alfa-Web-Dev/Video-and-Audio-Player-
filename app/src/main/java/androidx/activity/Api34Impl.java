package androidx.activity;

import android.window.BackEvent;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(34)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Landroidx/activity/Api34Impl;", "", "()V", "createOnBackEvent", "Landroid/window/BackEvent;", "touchX", "", "touchY", "progress", "swipeEdge", "", "backEvent", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Api34Impl {

    @NotNull
    public static final Api34Impl INSTANCE = null;

    static {
        INSTANCE = new Api34Impl();
    }

    private Api34Impl() {
    }

    @NotNull
    public final BackEvent createOnBackEvent(float r3, float r4, float r5, int r6) {
        return new BackEvent(r3, r4, r5, r6);
    }

    public final float progress(@NotNull BackEvent r3) {
        Intrinsics.h(r3, "backEvent");
        return r3.getProgress();
    }

    public final int swipeEdge(@NotNull BackEvent r3) {
        Intrinsics.h(r3, "backEvent");
        return r3.getSwipeEdge();
    }

    public final float touchX(@NotNull BackEvent r3) {
        Intrinsics.h(r3, "backEvent");
        return r3.getTouchX();
    }

    public final float touchY(@NotNull BackEvent r3) {
        Intrinsics.h(r3, "backEvent");
        return r3.getTouchY();
    }
}
