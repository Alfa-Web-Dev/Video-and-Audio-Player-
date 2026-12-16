package androidx.databinding.adapters;

import android.widget.DatePicker;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;
import androidx.databinding.library.baseAdapters.R;

/* JADX INFO: loaded from: classes.dex */
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:year", type = DatePicker.class), @InverseBindingMethod(attribute = "android:month", type = DatePicker.class), @InverseBindingMethod(attribute = "android:day", method = "getDayOfMonth", type = DatePicker.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DatePickerBindingAdapter {

    /* JADX INFO: renamed from: androidx.databinding.adapters.DatePickerBindingAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DateChangedListener implements DatePicker.OnDateChangedListener {
        InverseBindingListener mDayChanged;
        DatePicker.OnDateChangedListener mListener;
        InverseBindingListener mMonthChanged;
        InverseBindingListener mYearChanged;

        private DateChangedListener() {
        }

        @Override // android.widget.DatePicker.OnDateChangedListener
        public void onDateChanged(DatePicker r3, int r4, int r5, int r6) {
            DatePicker.OnDateChangedListener r7 = this.mListener;
            if (r7 == null) goto L5;
            r7.onDateChanged(r3, r4, r5, r6);
        L5:
            InverseBindingListener r8 = this.mYearChanged;
            if (r8 == null) goto L8;
            r8.onChange();
        L8:
            InverseBindingListener r9 = this.mMonthChanged;
            if (r9 == null) goto L11;
            r9.onChange();
        L11:
            InverseBindingListener r10 = this.mDayChanged;
            if (r10 == null) goto L15;
            r10.onChange();
            return;
        }

        public void setListeners(DatePicker.OnDateChangedListener r3, InverseBindingListener r4, InverseBindingListener r5, InverseBindingListener r6) {
            this.mListener = r3;
            this.mYearChanged = r4;
            this.mMonthChanged = r5;
            this.mDayChanged = r6;
        }

        /* synthetic */ DateChangedListener(AnonymousClass1 r3) {
            this();
        }
    }

    public DatePickerBindingAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"android:year", "android:month", "android:day", "android:onDateChanged", "android:yearAttrChanged", "android:monthAttrChanged", "android:dayAttrChanged"})
    public static void setListeners(DatePicker r3, int r4, int r5, int r6, DatePicker.OnDateChangedListener r7, InverseBindingListener r8, InverseBindingListener r9, InverseBindingListener r10) {
        if (r4 != 0) goto L4;
        r4 = r3.getYear();
    L4:
        if (r6 != 0) goto L6;
        r6 = r3.getDayOfMonth();
    L6:
        if (r8 != null) goto L11;
        if (r9 != null) goto L11;
        if (r10 != null) goto L11;
        r3.init(r4, r5, r6, r7);
        return;
    L11:
        DateChangedListener r11 = (DateChangedListener) ListenerUtil.getListener(r3, R.id.onDateChanged);
        if (r11 != null) goto L14;
        r11 = new DateChangedListener(null);
        ListenerUtil.trackListener(r3, r11, R.id.onDateChanged);
    L14:
        r11.setListeners(r7, r8, r9, r10);
        r3.init(r4, r5, r6, r11);
    }
}
