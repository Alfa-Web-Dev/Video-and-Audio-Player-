package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class CheckedTextViewCompat {

    @RequiresApi(21)
    private static class Api21Impl {
        private Api21Impl() {
        }

        @Nullable
        static ColorStateList getCheckMarkTintList(@NonNull CheckedTextView r3) {
            return r3.getCheckMarkTintList();
        }

        @Nullable
        static PorterDuff.Mode getCheckMarkTintMode(@NonNull CheckedTextView r3) {
            return r3.getCheckMarkTintMode();
        }

        static void setCheckMarkTintList(@NonNull CheckedTextView r3, @Nullable ColorStateList r4) {
            r3.setCheckMarkTintList(r4);
        }

        static void setCheckMarkTintMode(@NonNull CheckedTextView r3, @Nullable PorterDuff.Mode r4) {
            r3.setCheckMarkTintMode(r4);
        }
    }

    private CheckedTextViewCompat() {
    }

    @Nullable
    @ReplaceWith(expression = "textView.getCheckMarkDrawable()")
    @Deprecated
    public static Drawable getCheckMarkDrawable(@NonNull CheckedTextView r3) {
        return r3.getCheckMarkDrawable();
    }

    @Nullable
    public static ColorStateList getCheckMarkTintList(@NonNull CheckedTextView r3) {
        return Api21Impl.getCheckMarkTintList(r3);
    }

    @Nullable
    public static PorterDuff.Mode getCheckMarkTintMode(@NonNull CheckedTextView r3) {
        return Api21Impl.getCheckMarkTintMode(r3);
    }

    public static void setCheckMarkTintList(@NonNull CheckedTextView r3, @Nullable ColorStateList r4) {
        Api21Impl.setCheckMarkTintList(r3, r4);
    }

    public static void setCheckMarkTintMode(@NonNull CheckedTextView r3, @Nullable PorterDuff.Mode r4) {
        Api21Impl.setCheckMarkTintMode(r3, r4);
    }
}
