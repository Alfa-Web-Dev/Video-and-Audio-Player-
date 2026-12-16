package androidx.databinding.adapters;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:tint", method = "setImageTintList", type = ImageView.class), @BindingMethod(attribute = "android:tintMode", method = "setImageTintMode", type = ImageView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ImageViewBindingAdapter {
    public ImageViewBindingAdapter() {
    }

    @BindingAdapter({"android:src"})
    public static void setImageDrawable(ImageView r3, Drawable r4) {
        r3.setImageDrawable(r4);
    }

    @BindingAdapter({"android:src"})
    public static void setImageUri(ImageView r3, String r4) {
        if (r4 != null) goto L5;
        r3.setImageURI(null);
        return;
    L5:
        r3.setImageURI(Uri.parse(r4));
    }

    @BindingAdapter({"android:src"})
    public static void setImageUri(ImageView r3, Uri r4) {
        r3.setImageURI(r4);
    }
}
