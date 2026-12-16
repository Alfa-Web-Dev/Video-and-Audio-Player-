package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class CompoundButtonCompat {
    private static final String TAG = "CompoundButtonCompat";
    private static Field sButtonDrawableField;
    private static boolean sButtonDrawableFieldFetched;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static ColorStateList getButtonTintList(CompoundButton r3) {
            return r3.getButtonTintList();
        }

        static PorterDuff.Mode getButtonTintMode(CompoundButton r3) {
            return r3.getButtonTintMode();
        }

        static void setButtonTintList(CompoundButton r3, ColorStateList r4) {
            r3.setButtonTintList(r4);
        }

        static void setButtonTintMode(CompoundButton r3, PorterDuff.Mode r4) {
            r3.setButtonTintMode(r4);
        }
    }

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static Drawable getButtonDrawable(CompoundButton r3) {
            return r3.getButtonDrawable();
        }
    }

    private CompoundButtonCompat() {
    }

    @Nullable
    public static Drawable getButtonDrawable(@NonNull CompoundButton r3) {
        return Api23Impl.getButtonDrawable(r3);
    }

    @Nullable
    public static ColorStateList getButtonTintList(@NonNull CompoundButton r3) {
        return Api21Impl.getButtonTintList(r3);
    }

    @Nullable
    public static PorterDuff.Mode getButtonTintMode(@NonNull CompoundButton r3) {
        return Api21Impl.getButtonTintMode(r3);
    }

    public static void setButtonTintList(@NonNull CompoundButton r3, @Nullable ColorStateList r4) {
        Api21Impl.setButtonTintList(r3, r4);
    }

    public static void setButtonTintMode(@NonNull CompoundButton r3, @Nullable PorterDuff.Mode r4) {
        Api21Impl.setButtonTintMode(r3, r4);
    }
}
