package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\n2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001aF\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001aF\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001a0\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001aD\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001a&\u0010\u0018\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001aN\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001a:\u0010\u001c\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b\u001a:\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0007H\u0086\b¨\u0006\u001e"}, d2 = {"withClip", "", "Landroid/graphics/Canvas;", "clipPath", "Landroid/graphics/Path;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "clipRect", "Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "left", "", ViewHierarchyConstants.DIMENSION_TOP_KEY, "right", "bottom", "", "withMatrix", "matrix", "Landroid/graphics/Matrix;", "withRotation", "degrees", "pivotX", "pivotY", "withSave", "withScale", "x", "y", "withSkew", "withTranslation", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CanvasKt {
    public static final void withClip(@NotNull Canvas r3, @NotNull Rect r4, @NotNull Function1<? super Canvas, Unit> r5) {
        int r6 = r3.save();
        r3.clipRect(r4);
        r5.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r6);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r6);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withMatrix(@NotNull Canvas r3, @NotNull Matrix r4, @NotNull Function1<? super Canvas, Unit> r5) {
        int r6 = r3.save();
        r3.concat(r4);
        r5.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r6);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r6);
        InlineMarker.a(1);
        throw th;
    }

    public static /* synthetic */ void withMatrix$default(Canvas r3, Matrix r4, Function1 r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L5;
        r4 = new Matrix();
    L5:
        int r8 = r3.save();
        r3.concat(r4);
        r5.invoke(r3);     // Catch: Throwable -> L9
        InlineMarker.b(1);
        r3.restoreToCount(r8);
        InlineMarker.a(1);
        return;
    L9:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r8);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withRotation(@NotNull Canvas r3, float r4, float r5, float r6, @NotNull Function1<? super Canvas, Unit> r7) {
        int r8 = r3.save();
        r3.rotate(r4, r5, r6);
        r7.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r8);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r8);
        InlineMarker.a(1);
        throw th;
    }

    public static /* synthetic */ void withRotation$default(Canvas r3, float r4, float r5, float r6, Function1 r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = 0.0f;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = 0.0f;
    L9:
        if ((r8 & 4) == 0) goto L11;
        r6 = 0.0f;
    L11:
        int r10 = r3.save();
        r3.rotate(r4, r5, r6);
        r7.invoke(r3);     // Catch: Throwable -> L15
        InlineMarker.b(1);
        r3.restoreToCount(r10);
        InlineMarker.a(1);
        return;
    L15:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r10);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withSave(@NotNull Canvas r3, @NotNull Function1<? super Canvas, Unit> r4) {
        int r5 = r3.save();
        r4.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r5);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r5);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withScale(@NotNull Canvas r3, float r4, float r5, float r6, float r7, @NotNull Function1<? super Canvas, Unit> r8) {
        int r9 = r3.save();
        r3.scale(r4, r5, r6, r7);
        r8.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        throw th;
    }

    public static /* synthetic */ void withScale$default(Canvas r3, float r4, float r5, float r6, float r7, Function1 r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = 1.0f;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r5 = 1.0f;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r6 = 0.0f;
    L12:
        if ((r9 & 8) == 0) goto L14;
        r7 = 0.0f;
    L14:
        int r11 = r3.save();
        r3.scale(r4, r5, r6, r7);
        r8.invoke(r3);     // Catch: Throwable -> L18
        InlineMarker.b(1);
        r3.restoreToCount(r11);
        InlineMarker.a(1);
        return;
    L18:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r11);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withSkew(@NotNull Canvas r3, float r4, float r5, @NotNull Function1<? super Canvas, Unit> r6) {
        int r7 = r3.save();
        r3.skew(r4, r5);
        r6.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r7);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r7);
        InlineMarker.a(1);
        throw th;
    }

    public static /* synthetic */ void withSkew$default(Canvas r3, float r4, float r5, Function1 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = 0.0f;
    L6:
        if ((r7 & 2) == 0) goto L8;
        r5 = 0.0f;
    L8:
        int r9 = r3.save();
        r3.skew(r4, r5);
        r6.invoke(r3);     // Catch: Throwable -> L12
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        return;
    L12:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withTranslation(@NotNull Canvas r3, float r4, float r5, @NotNull Function1<? super Canvas, Unit> r6) {
        int r7 = r3.save();
        r3.translate(r4, r5);
        r6.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r7);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r7);
        InlineMarker.a(1);
        throw th;
    }

    public static /* synthetic */ void withTranslation$default(Canvas r3, float r4, float r5, Function1 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = 0.0f;
    L6:
        if ((r7 & 2) == 0) goto L8;
        r5 = 0.0f;
    L8:
        int r9 = r3.save();
        r3.translate(r4, r5);
        r6.invoke(r3);     // Catch: Throwable -> L12
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        return;
    L12:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withClip(@NotNull Canvas r3, @NotNull RectF r4, @NotNull Function1<? super Canvas, Unit> r5) {
        int r6 = r3.save();
        r3.clipRect(r4);
        r5.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r6);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r6);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withClip(@NotNull Canvas r3, int r4, int r5, int r6, int r7, @NotNull Function1<? super Canvas, Unit> r8) {
        int r9 = r3.save();
        r3.clipRect(r4, r5, r6, r7);
        r8.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withClip(@NotNull Canvas r3, float r4, float r5, float r6, float r7, @NotNull Function1<? super Canvas, Unit> r8) {
        int r9 = r3.save();
        r3.clipRect(r4, r5, r6, r7);
        r8.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r9);
        InlineMarker.a(1);
        throw th;
    }

    public static final void withClip(@NotNull Canvas r3, @NotNull Path r4, @NotNull Function1<? super Canvas, Unit> r5) {
        int r6 = r3.save();
        r3.clipPath(r4);
        r5.invoke(r3);     // Catch: Throwable -> L6
        InlineMarker.b(1);
        r3.restoreToCount(r6);
        InlineMarker.a(1);
        return;
    L6:
        th = move-exception;
        InlineMarker.b(1);
        r3.restoreToCount(r6);
        InlineMarker.a(1);
        throw th;
    }
}
