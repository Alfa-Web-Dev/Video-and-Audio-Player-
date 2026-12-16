package androidx.databinding.adapters;

import android.widget.NumberPicker;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:format", method = "setFormatter", type = NumberPicker.class), @BindingMethod(attribute = "android:onScrollStateChange", method = "setOnScrollListener", type = NumberPicker.class)})
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:value", type = NumberPicker.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NumberPickerBindingAdapter {
    public NumberPickerBindingAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"android:onValueChange", "android:valueAttrChanged"})
    public static void setListeners(NumberPicker r3, final NumberPicker.OnValueChangeListener r4, final InverseBindingListener r5) {
        if (r5 != null) goto L5;
        r3.setOnValueChangedListener(r4);
        return;
    L5:
        r3.setOnValueChangedListener(new AnonymousClass1(r4, r5));
    }

    @BindingAdapter({"android:value"})
    public static void setValue(NumberPicker r3, int r4) {
        if (r3.getValue() == r4) goto L6;
        r3.setValue(r4);
        return;
    }
}
