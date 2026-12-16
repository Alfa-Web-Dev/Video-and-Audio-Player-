package androidx.databinding.adapters;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import androidx.databinding.BindingConversion;

/* JADX INFO: loaded from: classes.dex */
public class Converters {
    public Converters() {
    }

    @BindingConversion
    public static ColorStateList convertColorToColorStateList(int r3) {
        return ColorStateList.valueOf(r3);
    }

    @BindingConversion
    public static ColorDrawable convertColorToDrawable(int r3) {
        return new ColorDrawable(r3);
    }
}
