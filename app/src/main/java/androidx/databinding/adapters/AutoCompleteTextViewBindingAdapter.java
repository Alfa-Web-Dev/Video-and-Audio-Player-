package androidx.databinding.adapters;

import android.widget.AutoCompleteTextView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:completionThreshold", method = "setThreshold", type = AutoCompleteTextView.class), @BindingMethod(attribute = "android:popupBackground", method = "setDropDownBackgroundDrawable", type = AutoCompleteTextView.class), @BindingMethod(attribute = "android:onDismiss", method = "setOnDismissListener", type = AutoCompleteTextView.class), @BindingMethod(attribute = "android:onItemClick", method = "setOnItemClickListener", type = AutoCompleteTextView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AutoCompleteTextViewBindingAdapter {

    public interface FixText {
        CharSequence fixText(CharSequence r3);
    }

    public interface IsValid {
        boolean isValid(CharSequence r3);
    }

    public AutoCompleteTextViewBindingAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"android:onItemSelected", "android:onNothingSelected"})
    public static void setOnItemSelectedListener(AutoCompleteTextView r3, AdapterViewBindingAdapter.OnItemSelected r4, AdapterViewBindingAdapter.OnNothingSelected r5) {
        if (r4 != null) goto L7;
        if (r5 != null) goto L7;
        r3.setOnItemSelectedListener(null);
        return;
    L7:
        r3.setOnItemSelectedListener(new AdapterViewBindingAdapter.OnItemSelectedComponentListener(r4, r5, null));
    }

    @BindingAdapter(requireAll = false, value = {"android:fixText", "android:isValid"})
    public static void setValidator(AutoCompleteTextView r3, final FixText r4, final IsValid r5) {
        if (r4 != null) goto L6;
        if (r5 != null) goto L6;
        r3.setValidator(null);
        return;
    L6:
        r3.setValidator(new AnonymousClass1(r5, r4));
    }
}
