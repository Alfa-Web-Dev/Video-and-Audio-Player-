package androidx.databinding.adapters;

import android.widget.CalendarView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;

/* JADX INFO: loaded from: classes.dex */
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:date", type = CalendarView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class CalendarViewBindingAdapter {
    public CalendarViewBindingAdapter() {
    }

    @BindingAdapter({"android:date"})
    public static void setDate(CalendarView r3, long r4) {
        if (r3.getDate() == r4) goto L6;
        r3.setDate(r4);
        return;
    }

    @BindingAdapter(requireAll = false, value = {"android:onSelectedDayChange", "android:dateAttrChanged"})
    public static void setListeners(CalendarView r3, final CalendarView.OnDateChangeListener r4, final InverseBindingListener r5) {
        if (r5 != null) goto L5;
        r3.setOnDateChangeListener(r4);
        return;
    L5:
        r3.setOnDateChangeListener(new AnonymousClass1(r4, r5));
    }
}
