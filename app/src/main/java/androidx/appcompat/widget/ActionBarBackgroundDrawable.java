package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
class ActionBarBackgroundDrawable extends Drawable {
    final ActionBarContainer mContainer;

    @RequiresApi(21)
    private static class Api21Impl {
        private Api21Impl() {
        }

        public static void getOutline(Drawable r3, Outline r4) {
            r3.getOutline(r4);
        }
    }

    public ActionBarBackgroundDrawable(ActionBarContainer r3) {
        this.mContainer = r3;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r3) {
        ActionBarContainer r4 = this.mContainer;
        if (r4.mIsSplit == false) goto L8;
        Drawable r5 = r4.mSplitBackground;
        if (r5 == null) goto L17;
        r5.draw(r3);
        return;
    L17:
        return;
    L8:
        Drawable r6 = r4.mBackground;
        if (r6 == null) goto L11;
        r6.draw(r3);
    L11:
        ActionBarContainer r7 = this.mContainer;
        Drawable r8 = r7.mStackedBackground;
        if (r8 != null) goto L14;
        return;
    L14:
        if (r7.mIsStacked == false) goto L19;
        r8.draw(r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void getOutline(@NonNull Outline r3) {
        ActionBarContainer r4 = this.mContainer;
        if (r4.mIsSplit == true) goto L5;
        Drawable r5 = r4.mBackground;
        if (r5 == null) goto L13;
        Api21Impl.getOutline(r5, r3);
        return;
    L13:
        return;
    L5:
        if (r4.mSplitBackground == null) goto L12;
        Api21Impl.getOutline(r4.mBackground, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
    }
}
