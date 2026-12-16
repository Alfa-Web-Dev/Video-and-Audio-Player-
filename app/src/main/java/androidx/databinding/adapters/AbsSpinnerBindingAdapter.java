package androidx.databinding.adapters;

import android.R;
import android.widget.AbsSpinner;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AbsSpinnerBindingAdapter {
    public AbsSpinnerBindingAdapter() {
    }

    @BindingAdapter({"android:entries"})
    public static <T extends CharSequence> void setEntries(AbsSpinner r4, T[] r5) {
        if (r5 == null) goto L17;
        SpinnerAdapter r3 = r4.getAdapter();
        if (r3 != null) goto L6;
    L15:
        ArrayAdapter r6 = new ArrayAdapter(r4.getContext(), R.layout.simple_spinner_item, r5);
        r6.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        r4.setAdapter(r6);
        return;
    L6:
        if (r3.getCount() != r5.length) goto L15;
        int r7 = 0;
    L9:
        if (r7 >= r5.length) goto L14;
        if (r5[r7].equals(r3.getItem(r7)) == false) goto L15;
        r7 = r7 + 1;
        goto L9
    L14:
        return;
    L17:
        r4.setAdapter(null);
    }

    @BindingAdapter({"android:entries"})
    public static <T> void setEntries(AbsSpinner r7, List<T> r8) {
        if (r8 == null) goto L9;
        SpinnerAdapter r3 = r7.getAdapter();
        if ((r3 instanceof ObservableListAdapter) == false) goto L7;
        ((ObservableListAdapter) r3).setList(r8);
        return;
    L7:
        r7.setAdapter(new ObservableListAdapter(r7.getContext(), r8, R.layout.simple_spinner_item, R.layout.simple_spinner_dropdown_item, 0));
        return;
    L9:
        r7.setAdapter(null);
    }
}
