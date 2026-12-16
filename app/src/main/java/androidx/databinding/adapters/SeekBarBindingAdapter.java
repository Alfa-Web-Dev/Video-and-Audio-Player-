package androidx.databinding.adapters;

import android.widget.SeekBar;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;

/* JADX INFO: loaded from: classes.dex */
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:progress", type = SeekBar.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class SeekBarBindingAdapter {

    public interface OnProgressChanged {
        void onProgressChanged(SeekBar r3, int r4, boolean r5);
    }

    public interface OnStartTrackingTouch {
        void onStartTrackingTouch(SeekBar r3);
    }

    public interface OnStopTrackingTouch {
        void onStopTrackingTouch(SeekBar r3);
    }

    public SeekBarBindingAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"android:onStartTrackingTouch", "android:onStopTrackingTouch", "android:onProgressChanged", "android:progressAttrChanged"})
    public static void setOnSeekBarChangeListener(SeekBar r3, final OnStartTrackingTouch r4, final OnStopTrackingTouch r5, final OnProgressChanged r6, final InverseBindingListener r7) {
        if (r4 != null) goto L8;
        if (r5 != null) goto L8;
        if (r6 != null) goto L8;
        if (r7 != null) goto L8;
        r3.setOnSeekBarChangeListener(null);
        return;
    L8:
        r3.setOnSeekBarChangeListener(new AnonymousClass1(r6, r7, r4, r5));
    }

    @BindingAdapter({"android:progress"})
    public static void setProgress(SeekBar r3, int r4) {
        if (r4 == r3.getProgress()) goto L6;
        r3.setProgress(r4);
        return;
    }
}
