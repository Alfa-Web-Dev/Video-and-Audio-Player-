package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class EdgeEffectCompat {
    private final EdgeEffect mEdgeEffect;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static void onPull(EdgeEffect r3, float r4, float r5) {
            r3.onPull(r4, r5);
        }
    }

    @RequiresApi(31)
    private static class Api31Impl {
        private Api31Impl() {
        }

        public static EdgeEffect create(Context r3, AttributeSet r4) {
            return new EdgeEffect(r3, r4);
        L5:
            return new EdgeEffect(r3);
        }

        public static float getDistance(EdgeEffect r3) {
            return r3.getDistance();
        L4:
            return 0.0f;
        }

        public static float onPullDistance(EdgeEffect r3, float r4, float r5) {
            return r3.onPullDistance(r4, r5);
        L4:
            r3.onPull(r4, r5);
            return 0.0f;
        }
    }

    @Deprecated
    public EdgeEffectCompat(Context r3) {
        this.mEdgeEffect = new EdgeEffect(r3);
    }

    @NonNull
    public static EdgeEffect create(@NonNull Context r3, @Nullable AttributeSet r4) {
        if (Build.VERSION.SDK_INT < 31) goto L7;
        return Api31Impl.create(r3, r4);
    L7:
        return new EdgeEffect(r3);
    }

    public static float getDistance(@NonNull EdgeEffect r3) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        return 0.0f;
    L5:
        return Api31Impl.getDistance(r3);
    }

    public static float onPullDistance(@NonNull EdgeEffect r3, float r4, float r5) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        onPull(r3, r4, r5);
        return r4;
    L5:
        return Api31Impl.onPullDistance(r3, r4, r5);
    }

    @Deprecated
    public boolean draw(Canvas r3) {
        return this.mEdgeEffect.draw(r3);
    }

    @Deprecated
    public void finish() {
        this.mEdgeEffect.finish();
    }

    @Deprecated
    public boolean isFinished() {
        return this.mEdgeEffect.isFinished();
    }

    @Deprecated
    public boolean onAbsorb(int r3) {
        this.mEdgeEffect.onAbsorb(r3);
        return true;
    }

    @Deprecated
    public boolean onPull(float r3) {
        this.mEdgeEffect.onPull(r3);
        return true;
    }

    @Deprecated
    public boolean onRelease() {
        this.mEdgeEffect.onRelease();
        return this.mEdgeEffect.isFinished();
    }

    @Deprecated
    public void setSize(int r3, int r4) {
        this.mEdgeEffect.setSize(r3, r4);
    }

    @Deprecated
    public boolean onPull(float r3, float r4) {
        onPull(this.mEdgeEffect, r3, r4);
        return true;
    }

    public static void onPull(@NonNull EdgeEffect r3, float r4, float r5) {
        Api21Impl.onPull(r3, r4, r5);
    }
}
