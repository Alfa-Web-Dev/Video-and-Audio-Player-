package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.Px;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a,\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a2\u0010\t\u001a\u00020\n*\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\u00042\b\b\u0003\u0010\f\u001a\u00020\u00042\b\b\u0003\u0010\r\u001a\u00020\u00042\b\b\u0003\u0010\u000e\u001a\u00020\u0004¨\u0006\u000f"}, d2 = {"toBitmap", "Landroid/graphics/Bitmap;", "Landroid/graphics/drawable/Drawable;", "width", "", "height", "config", "Landroid/graphics/Bitmap$Config;", "toBitmapOrNull", "updateBounds", "", "left", ViewHierarchyConstants.DIMENSION_TOP_KEY, "right", "bottom", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class DrawableKt {
    @NotNull
    public static final Bitmap toBitmap(@NotNull Drawable r5, @Px int r6, @Px int r7, @Nullable Bitmap.Config r8) {
        if ((r5 instanceof BitmapDrawable) == false) goto L19;
        BitmapDrawable r3 = (BitmapDrawable) r5;
        if (r3.getBitmap() == null) goto L18;
        if (r8 == null) goto L10;
        if (r3.getBitmap().getConfig() != r8) goto L19;
    L10:
        if (r6 != r3.getBitmap().getWidth()) goto L16;
        if (r7 != r3.getBitmap().getHeight()) goto L16;
        return r3.getBitmap();
    L16:
        return Bitmap.createScaledBitmap(r3.getBitmap(), r6, r7, true);
    L18:
        throw new IllegalArgumentException("bitmap is null");
    L19:
        Rect r4 = r5.getBounds();
        int r9 = r4.left;
        int r10 = r4.top;
        int r11 = r4.right;
        int r12 = r4.bottom;
        if (r8 != null) goto L22;
        r8 = Bitmap.Config.ARGB_8888;
    L22:
        Bitmap r13 = Bitmap.createBitmap(r6, r7, r8);
        r5.setBounds(0, 0, r6, r7);
        r5.draw(new Canvas(r13));
        r5.setBounds(r9, r10, r11, r12);
        return r13;
    }

    public static /* synthetic */ Bitmap toBitmap$default(Drawable r3, int r4, int r5, Bitmap.Config r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.getIntrinsicWidth();
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.getIntrinsicHeight();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = null;
    L12:
        return toBitmap(r3, r4, r5, r6);
    }

    @Nullable
    public static final Bitmap toBitmapOrNull(@NotNull Drawable r3, @Px int r4, @Px int r5, @Nullable Bitmap.Config r6) {
        if ((r3 instanceof BitmapDrawable) == false) goto L9;
        if (((BitmapDrawable) r3).getBitmap() != null) goto L9;
        return null;
    L9:
        return toBitmap(r3, r4, r5, r6);
    }

    public static /* synthetic */ Bitmap toBitmapOrNull$default(Drawable r3, int r4, int r5, Bitmap.Config r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.getIntrinsicWidth();
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.getIntrinsicHeight();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = null;
    L12:
        return toBitmapOrNull(r3, r4, r5, r6);
    }

    public static final void updateBounds(@NotNull Drawable r3, @Px int r4, @Px int r5, @Px int r6, @Px int r7) {
        r3.setBounds(r4, r5, r6, r7);
    }

    public static /* synthetic */ void updateBounds$default(Drawable r3, int r4, int r5, int r6, int r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.getBounds().left;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.getBounds().top;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.getBounds().right;
    L12:
        if ((r8 & 8) == 0) goto L14;
        r7 = r3.getBounds().bottom;
    L14:
        updateBounds(r3, r4, r5, r6, r7);
    }
}
