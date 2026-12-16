package androidx.databinding.adapters;

import android.widget.TimePicker;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.InverseBindingListener;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class TimePickerBindingAdapter {
    public TimePickerBindingAdapter() {
    }

    @InverseBindingAdapter(attribute = "android:hour")
    public static int getHour(TimePicker r3) {
        return r3.getHour();
    }

    @InverseBindingAdapter(attribute = "android:minute")
    public static int getMinute(TimePicker r3) {
        return r3.getMinute();
    }

    @BindingAdapter({"android:hour"})
    public static void setHour(TimePicker r3, int r4) {
        if (r3.getHour() == r4) goto L6;
        r3.setHour(r4);
        return;
    }

    @BindingAdapter(requireAll = false, value = {"android:onTimeChanged", "android:hourAttrChanged", "android:minuteAttrChanged"})
    public static void setListeners(TimePicker r3, final TimePicker.OnTimeChangedListener r4, final InverseBindingListener r5, final InverseBindingListener r6) {
        if (r5 != null) goto L6;
        if (r6 != null) goto L6;
        r3.setOnTimeChangedListener(r4);
        return;
    L6:
        r3.setOnTimeChangedListener(new AnonymousClass1(r4, r5, r6));
    }

    @BindingAdapter({"android:minute"})
    public static void setMinute(TimePicker r3, int r4) {
        if (r3.getMinute() == r4) goto L6;
        r3.setMinute(r4);
        return;
    }
}
