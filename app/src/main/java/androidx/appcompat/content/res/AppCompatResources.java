package androidx.appcompat.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public final class AppCompatResources {
    private AppCompatResources() {
    }

    public static ColorStateList getColorStateList(@NonNull Context r3, @ColorRes int r4) {
        return ContextCompat.getColorStateList(r3, r4);
    }

    @Nullable
    public static Drawable getDrawable(@NonNull Context r3, @DrawableRes int r4) {
        return ResourceManagerInternal.get().getDrawable(r3, r4);
    }
}
