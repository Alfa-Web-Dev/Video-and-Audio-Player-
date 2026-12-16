package androidx.databinding.adapters;

import androidx.annotation.RestrictTo;
import androidx.cardview.widget.CardView;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "cardCornerRadius", method = "setRadius", type = CardView.class), @BindingMethod(attribute = "cardMaxElevation", method = "setMaxCardElevation", type = CardView.class), @BindingMethod(attribute = "cardPreventCornerOverlap", method = "setPreventCornerOverlap", type = CardView.class), @BindingMethod(attribute = "cardUseCompatPadding", method = "setUseCompatPadding", type = CardView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class CardViewBindingAdapter {
    public CardViewBindingAdapter() {
    }

    @BindingAdapter({"contentPadding"})
    public static void setContentPadding(CardView r3, int r4) {
        r3.setContentPadding(r4, r4, r4, r4);
    }

    @BindingAdapter({"contentPaddingBottom"})
    public static void setContentPaddingBottom(CardView r3, int r4) {
        r3.setContentPadding(r3.getContentPaddingLeft(), r3.getContentPaddingTop(), r3.getContentPaddingRight(), r4);
    }

    @BindingAdapter({"contentPaddingLeft"})
    public static void setContentPaddingLeft(CardView r3, int r4) {
        r3.setContentPadding(r4, r3.getContentPaddingTop(), r3.getContentPaddingRight(), r3.getContentPaddingBottom());
    }

    @BindingAdapter({"contentPaddingRight"})
    public static void setContentPaddingRight(CardView r3, int r4) {
        r3.setContentPadding(r3.getContentPaddingLeft(), r3.getContentPaddingTop(), r4, r3.getContentPaddingBottom());
    }

    @BindingAdapter({"contentPaddingTop"})
    public static void setContentPaddingTop(CardView r3, int r4) {
        r3.setContentPadding(r3.getContentPaddingLeft(), r4, r3.getContentPaddingRight(), r3.getContentPaddingBottom());
    }
}
