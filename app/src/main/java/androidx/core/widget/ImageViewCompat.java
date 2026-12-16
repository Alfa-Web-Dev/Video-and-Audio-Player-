package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class ImageViewCompat {

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static ColorStateList getImageTintList(ImageView r3) {
            return r3.getImageTintList();
        }

        static PorterDuff.Mode getImageTintMode(ImageView r3) {
            return r3.getImageTintMode();
        }

        static void setImageTintList(ImageView r3, ColorStateList r4) {
            r3.setImageTintList(r4);
        }

        static void setImageTintMode(ImageView r3, PorterDuff.Mode r4) {
            r3.setImageTintMode(r4);
        }
    }

    private ImageViewCompat() {
    }

    @Nullable
    public static ColorStateList getImageTintList(@NonNull ImageView r3) {
        return Api21Impl.getImageTintList(r3);
    }

    @Nullable
    public static PorterDuff.Mode getImageTintMode(@NonNull ImageView r3) {
        return Api21Impl.getImageTintMode(r3);
    }

    public static void setImageTintList(@NonNull ImageView r3, @Nullable ColorStateList r4) {
        Api21Impl.setImageTintList(r3, r4);
    }

    public static void setImageTintMode(@NonNull ImageView r3, @Nullable PorterDuff.Mode r4) {
        Api21Impl.setImageTintMode(r3, r4);
    }
}
