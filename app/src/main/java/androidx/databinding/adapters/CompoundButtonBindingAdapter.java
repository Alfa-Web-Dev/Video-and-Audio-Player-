package androidx.databinding.adapters;

import android.widget.CompoundButton;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:buttonTint", method = "setButtonTintList", type = CompoundButton.class), @BindingMethod(attribute = "android:onCheckedChanged", method = "setOnCheckedChangeListener", type = CompoundButton.class)})
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:checked", type = CompoundButton.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class CompoundButtonBindingAdapter {
    public CompoundButtonBindingAdapter() {
    }

    @BindingAdapter({"android:checked"})
    public static void setChecked(CompoundButton r3, boolean r4) {
        if (r3.isChecked() == r4) goto L6;
        r3.setChecked(r4);
        return;
    }

    @BindingAdapter(requireAll = false, value = {"android:onCheckedChanged", "android:checkedAttrChanged"})
    public static void setListeners(CompoundButton r3, final CompoundButton.OnCheckedChangeListener r4, final InverseBindingListener r5) {
        if (r5 != null) goto L5;
        r3.setOnCheckedChangeListener(r4);
        return;
    L5:
        r3.setOnCheckedChangeListener(new AnonymousClass1(r4, r5));
    }
}
