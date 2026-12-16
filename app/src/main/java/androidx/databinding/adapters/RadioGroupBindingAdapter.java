package androidx.databinding.adapters;

import android.widget.RadioGroup;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;

/* JADX INFO: loaded from: classes.dex */
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:checkedButton", method = "getCheckedRadioButtonId", type = RadioGroup.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RadioGroupBindingAdapter {
    public RadioGroupBindingAdapter() {
    }

    @BindingAdapter({"android:checkedButton"})
    public static void setCheckedButton(RadioGroup r3, int r4) {
        if (r4 == r3.getCheckedRadioButtonId()) goto L6;
        r3.check(r4);
        return;
    }

    @BindingAdapter(requireAll = false, value = {"android:onCheckedChanged", "android:checkedButtonAttrChanged"})
    public static void setListeners(RadioGroup r3, final RadioGroup.OnCheckedChangeListener r4, final InverseBindingListener r5) {
        if (r5 != null) goto L5;
        r3.setOnCheckedChangeListener(r4);
        return;
    L5:
        r3.setOnCheckedChangeListener(new AnonymousClass1(r4, r5));
    }
}
