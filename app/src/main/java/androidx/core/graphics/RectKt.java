package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\f\u001a\u0015\u0010\u0000\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0087\f\u001a\r\u0010\u0004\u001a\u00020\u0005*\u00020\u0001H\u0086\n\u001a\r\u0010\u0004\u001a\u00020\u0006*\u00020\u0003H\u0086\n\u001a\r\u0010\u0007\u001a\u00020\u0005*\u00020\u0001H\u0086\n\u001a\r\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0086\n\u001a\r\u0010\b\u001a\u00020\u0005*\u00020\u0001H\u0086\n\u001a\r\u0010\b\u001a\u00020\u0006*\u00020\u0003H\u0086\n\u001a\r\u0010\t\u001a\u00020\u0005*\u00020\u0001H\u0086\n\u001a\r\u0010\t\u001a\u00020\u0006*\u00020\u0003H\u0086\n\u001a\u0015\u0010\n\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0086\n\u001a\u0015\u0010\n\u001a\u00020\u000b*\u00020\u00032\u0006\u0010\f\u001a\u00020\u000eH\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\rH\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000eH\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\u000f\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\n\u001a\u0015\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\f\u001a\u0015\u0010\u0012\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\f\u001a\u0015\u0010\u0013\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\rH\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000eH\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\n\u001a\u0015\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\n\u001a\u0015\u0010\u0014\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0005H\u0086\n\u001a\u0015\u0010\u0014\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0006H\u0086\n\u001a\u0015\u0010\u0014\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H\u0086\n\u001a\r\u0010\u0016\u001a\u00020\u0001*\u00020\u0003H\u0086\b\u001a\r\u0010\u0017\u001a\u00020\u0003*\u00020\u0001H\u0086\b\u001a\r\u0010\u0018\u001a\u00020\u0011*\u00020\u0001H\u0086\b\u001a\r\u0010\u0018\u001a\u00020\u0011*\u00020\u0003H\u0086\b\u001a\u0015\u0010\u0019\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0086\b\u001a\u0015\u0010\u001c\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\f\u001a\u0015\u0010\u001c\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\f¨\u0006\u001d"}, d2 = {"and", "Landroid/graphics/Rect;", "r", "Landroid/graphics/RectF;", "component1", "", "", "component2", "component3", "component4", "contains", "", "p", "Landroid/graphics/Point;", "Landroid/graphics/PointF;", "minus", "xy", "Landroid/graphics/Region;", "or", "plus", "times", "factor", "toRect", "toRectF", "toRegion", "transform", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/graphics/Matrix;", "xor", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class RectKt {
    @SuppressLint({"CheckResult"})
    @NotNull
    public static final Rect and(@NotNull Rect r3, @NotNull Rect r4) {
        Rect r5 = new Rect(r3);
        r5.intersect(r4);
        return r5;
    }

    public static final int component1(@NotNull Rect r3) {
        return r3.left;
    }

    public static final int component2(@NotNull Rect r3) {
        return r3.top;
    }

    public static final int component3(@NotNull Rect r3) {
        return r3.right;
    }

    public static final int component4(@NotNull Rect r3) {
        return r3.bottom;
    }

    public static final boolean contains(@NotNull Rect r3, @NotNull Point r4) {
        return r3.contains(r4.x, r4.y);
    }

    @NotNull
    public static final Region minus(@NotNull Rect r3, @NotNull Rect r4) {
        Region r5 = new Region(r3);
        r5.op(r4, Region.Op.DIFFERENCE);
        return r5;
    }

    @NotNull
    public static final Rect or(@NotNull Rect r3, @NotNull Rect r4) {
        Rect r5 = new Rect(r3);
        r5.union(r4);
        return r5;
    }

    @NotNull
    public static final Rect plus(@NotNull Rect r3, @NotNull Rect r4) {
        Rect r5 = new Rect(r3);
        r5.union(r4);
        return r5;
    }

    @NotNull
    public static final Rect times(@NotNull Rect r3, int r4) {
        Rect r5 = new Rect(r3);
        r5.top *= r4;
        r5.left *= r4;
        r5.right *= r4;
        r5.bottom *= r4;
        return r5;
    }

    @NotNull
    public static final Rect toRect(@NotNull RectF r3) {
        Rect r4 = new Rect();
        r3.roundOut(r4);
        return r4;
    }

    @NotNull
    public static final RectF toRectF(@NotNull Rect r3) {
        return new RectF(r3);
    }

    @NotNull
    public static final Region toRegion(@NotNull Rect r3) {
        return new Region(r3);
    }

    @NotNull
    public static final RectF transform(@NotNull RectF r3, @NotNull Matrix r4) {
        r4.mapRect(r3);
        return r3;
    }

    @NotNull
    public static final Region xor(@NotNull Rect r3, @NotNull Rect r4) {
        Region r5 = new Region(r3);
        r5.op(r4, Region.Op.XOR);
        return r5;
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public static final RectF and(@NotNull RectF r3, @NotNull RectF r4) {
        RectF r5 = new RectF(r3);
        r5.intersect(r4);
        return r5;
    }

    public static final float component1(@NotNull RectF r3) {
        return r3.left;
    }

    public static final float component2(@NotNull RectF r3) {
        return r3.top;
    }

    public static final float component3(@NotNull RectF r3) {
        return r3.right;
    }

    public static final float component4(@NotNull RectF r3) {
        return r3.bottom;
    }

    public static final boolean contains(@NotNull RectF r3, @NotNull PointF r4) {
        return r3.contains(r4.x, r4.y);
    }

    @NotNull
    public static final Region minus(@NotNull RectF r3, @NotNull RectF r4) {
        Rect r5 = new Rect();
        r3.roundOut(r5);
        Region r6 = new Region(r5);
        Rect r7 = new Rect();
        r4.roundOut(r7);
        r6.op(r7, Region.Op.DIFFERENCE);
        return r6;
    }

    @NotNull
    public static final RectF or(@NotNull RectF r3, @NotNull RectF r4) {
        RectF r5 = new RectF(r3);
        r5.union(r4);
        return r5;
    }

    @NotNull
    public static final RectF plus(@NotNull RectF r3, @NotNull RectF r4) {
        RectF r5 = new RectF(r3);
        r5.union(r4);
        return r5;
    }

    @NotNull
    public static final Region toRegion(@NotNull RectF r3) {
        Rect r4 = new Rect();
        r3.roundOut(r4);
        return new Region(r4);
    }

    @NotNull
    public static final Region xor(@NotNull RectF r3, @NotNull RectF r4) {
        Rect r5 = new Rect();
        r3.roundOut(r5);
        Region r6 = new Region(r5);
        Rect r7 = new Rect();
        r4.roundOut(r7);
        r6.op(r7, Region.Op.XOR);
        return r6;
    }

    @NotNull
    public static final Rect plus(@NotNull Rect r3, int r4) {
        Rect r5 = new Rect(r3);
        r5.offset(r4, r4);
        return r5;
    }

    @NotNull
    public static final RectF plus(@NotNull RectF r3, float r4) {
        RectF r5 = new RectF(r3);
        r5.offset(r4, r4);
        return r5;
    }

    @NotNull
    public static final Rect plus(@NotNull Rect r3, @NotNull Point r4) {
        Rect r5 = new Rect(r3);
        r5.offset(r4.x, r4.y);
        return r5;
    }

    @NotNull
    public static final RectF plus(@NotNull RectF r3, @NotNull PointF r4) {
        RectF r5 = new RectF(r3);
        r5.offset(r4.x, r4.y);
        return r5;
    }

    @NotNull
    public static final RectF times(@NotNull RectF r3, float r4) {
        RectF r5 = new RectF(r3);
        r5.top *= r4;
        r5.left *= r4;
        r5.right *= r4;
        r5.bottom *= r4;
        return r5;
    }

    @NotNull
    public static final Rect minus(@NotNull Rect r3, int r4) {
        Rect r5 = new Rect(r3);
        int r6 = -r4;
        r5.offset(r6, r6);
        return r5;
    }

    @NotNull
    public static final RectF minus(@NotNull RectF r3, float r4) {
        RectF r5 = new RectF(r3);
        float r6 = -r4;
        r5.offset(r6, r6);
        return r5;
    }

    @NotNull
    public static final Rect minus(@NotNull Rect r3, @NotNull Point r4) {
        Rect r5 = new Rect(r3);
        r5.offset(-r4.x, -r4.y);
        return r5;
    }

    @NotNull
    public static final RectF times(@NotNull RectF r3, int r4) {
        float r5 = r4;
        RectF r6 = new RectF(r3);
        r6.top *= r5;
        r6.left *= r5;
        r6.right *= r5;
        r6.bottom *= r5;
        return r6;
    }

    @NotNull
    public static final RectF minus(@NotNull RectF r3, @NotNull PointF r4) {
        RectF r5 = new RectF(r3);
        r5.offset(-r4.x, -r4.y);
        return r5;
    }
}
