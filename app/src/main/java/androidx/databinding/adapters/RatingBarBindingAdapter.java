package androidx.databinding.adapters;

import android.widget.RatingBar;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;

/* JADX INFO: loaded from: classes.dex */
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:rating", type = RatingBar.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RatingBarBindingAdapter {
    public RatingBarBindingAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"android:onRatingChanged", "android:ratingAttrChanged"})
    public static void setListeners(RatingBar r3, final RatingBar.OnRatingBarChangeListener r4, final InverseBindingListener r5) {
        if (r5 != null) goto L5;
        r3.setOnRatingBarChangeListener(r4);
        return;
    L5:
        r3.setOnRatingBarChangeListener(new AnonymousClass1(r4, r5));
    }

    @BindingAdapter({"android:rating"})
    public static void setRating(RatingBar r3, float r4) {
        if (r3.getRating() == r4) goto L6;
        r3.setRating(r4);
        return;
    }
}
