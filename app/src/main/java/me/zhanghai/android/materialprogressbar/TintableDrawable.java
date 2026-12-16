package me.zhanghai.android.materialprogressbar;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface TintableDrawable {
    void setTint(@ColorInt int r3);

    void setTintList(@Nullable ColorStateList r3);

    void setTintMode(@NonNull PorterDuff.Mode r3);
}
