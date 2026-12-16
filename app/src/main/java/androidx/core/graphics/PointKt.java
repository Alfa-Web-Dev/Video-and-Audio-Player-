package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.PointF;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\n\u001a\r\u0010\u0000\u001a\u00020\u0003*\u00020\u0004H\u0086\n\u001a\r\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0086\n\u001a\r\u0010\u0005\u001a\u00020\u0003*\u00020\u0004H\u0086\n\u001a\u0015\u0010\u0006\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0086\n\u001a\u0015\u0010\b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086\n\u001a\u0015\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\n\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\u000b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0086\n\u001a\u0015\u0010\u000b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086\n\u001a\u0015\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\n\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\n\u001a\r\u0010\r\u001a\u00020\u0002*\u00020\u0004H\u0086\b\u001a\r\u0010\u000e\u001a\u00020\u0004*\u00020\u0002H\u0086\b\u001a\r\u0010\u000f\u001a\u00020\u0002*\u00020\u0002H\u0086\n\u001a\r\u0010\u000f\u001a\u00020\u0004*\u00020\u0004H\u0086\n¨\u0006\u0010"}, d2 = {"component1", "", "Landroid/graphics/Point;", "", "Landroid/graphics/PointF;", "component2", "div", "scalar", "minus", "p", "xy", "plus", "times", "toPoint", "toPointF", "unaryMinus", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class PointKt {
    public static final int component1(@NotNull Point r3) {
        return r3.x;
    }

    public static final int component2(@NotNull Point r3) {
        return r3.y;
    }

    @NotNull
    public static final Point div(@NotNull Point r3, float r4) {
        return new Point(Math.round(r3.x / r4), Math.round(r3.y / r4));
    }

    @NotNull
    public static final Point minus(@NotNull Point r3, @NotNull Point r4) {
        Point r5 = new Point(r3.x, r3.y);
        r5.offset(-r4.x, -r4.y);
        return r5;
    }

    @NotNull
    public static final Point plus(@NotNull Point r3, @NotNull Point r4) {
        Point r5 = new Point(r3.x, r3.y);
        r5.offset(r4.x, r4.y);
        return r5;
    }

    @NotNull
    public static final Point times(@NotNull Point r3, float r4) {
        return new Point(Math.round(r3.x * r4), Math.round(r3.y * r4));
    }

    @NotNull
    public static final Point toPoint(@NotNull PointF r3) {
        return new Point((int) r3.x, (int) r3.y);
    }

    @NotNull
    public static final PointF toPointF(@NotNull Point r3) {
        return new PointF(r3);
    }

    @NotNull
    public static final Point unaryMinus(@NotNull Point r3) {
        return new Point(-r3.x, -r3.y);
    }

    public static final float component1(@NotNull PointF r3) {
        return r3.x;
    }

    public static final float component2(@NotNull PointF r3) {
        return r3.y;
    }

    @NotNull
    public static final PointF div(@NotNull PointF r3, float r4) {
        return new PointF(r3.x / r4, r3.y / r4);
    }

    @NotNull
    public static final PointF minus(@NotNull PointF r3, @NotNull PointF r4) {
        PointF r5 = new PointF(r3.x, r3.y);
        r5.offset(-r4.x, -r4.y);
        return r5;
    }

    @NotNull
    public static final PointF plus(@NotNull PointF r3, @NotNull PointF r4) {
        PointF r5 = new PointF(r3.x, r3.y);
        r5.offset(r4.x, r4.y);
        return r5;
    }

    @NotNull
    public static final PointF times(@NotNull PointF r3, float r4) {
        return new PointF(r3.x * r4, r3.y * r4);
    }

    @NotNull
    public static final PointF unaryMinus(@NotNull PointF r3) {
        return new PointF(-r3.x, -r3.y);
    }

    @NotNull
    public static final Point minus(@NotNull Point r3, int r4) {
        Point r5 = new Point(r3.x, r3.y);
        int r6 = -r4;
        r5.offset(r6, r6);
        return r5;
    }

    @NotNull
    public static final Point plus(@NotNull Point r3, int r4) {
        Point r5 = new Point(r3.x, r3.y);
        r5.offset(r4, r4);
        return r5;
    }

    @NotNull
    public static final PointF minus(@NotNull PointF r3, float r4) {
        PointF r5 = new PointF(r3.x, r3.y);
        float r6 = -r4;
        r5.offset(r6, r6);
        return r5;
    }

    @NotNull
    public static final PointF plus(@NotNull PointF r3, float r4) {
        PointF r5 = new PointF(r3.x, r3.y);
        r5.offset(r4, r4);
        return r5;
    }
}
