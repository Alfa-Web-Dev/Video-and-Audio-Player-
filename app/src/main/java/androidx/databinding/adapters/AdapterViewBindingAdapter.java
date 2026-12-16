package androidx.databinding.adapters;

import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods({@BindingMethod(attribute = "android:onItemClick", method = "setOnItemClickListener", type = AdapterView.class), @BindingMethod(attribute = "android:onItemLongClick", method = "setOnItemLongClickListener", type = AdapterView.class)})
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:selectedItemPosition", type = AdapterView.class), @InverseBindingMethod(attribute = "android:selection", event = "android:selectedItemPositionAttrChanged", method = "getSelectedItemPosition", type = AdapterView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AdapterViewBindingAdapter {

    public interface OnItemSelected {
        void onItemSelected(AdapterView<?> r3, View r4, int r5, long r6);
    }

    public static class OnItemSelectedComponentListener implements AdapterView.OnItemSelectedListener {
        private final InverseBindingListener mAttrChanged;
        private final OnNothingSelected mNothingSelected;
        private final OnItemSelected mSelected;

        public OnItemSelectedComponentListener(OnItemSelected r3, OnNothingSelected r4, InverseBindingListener r5) {
            this.mSelected = r3;
            this.mNothingSelected = r4;
            this.mAttrChanged = r5;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> r7, View r8, int r9, long r10) {
            OnItemSelected r3 = this.mSelected;
            if (r3 == null) goto L5;
            r3.onItemSelected(r7, r8, r9, r10);
        L5:
            InverseBindingListener r11 = this.mAttrChanged;
            if (r11 == null) goto L9;
            r11.onChange();
            return;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> r3) {
            OnNothingSelected r4 = this.mNothingSelected;
            if (r4 == null) goto L5;
            r4.onNothingSelected(r3);
        L5:
            InverseBindingListener r5 = this.mAttrChanged;
            if (r5 == null) goto L9;
            r5.onChange();
            return;
        }
    }

    public interface OnNothingSelected {
        void onNothingSelected(AdapterView<?> r3);
    }

    public AdapterViewBindingAdapter() {
    }

    @BindingAdapter(requireAll = false, value = {"android:onItemSelected", "android:onNothingSelected", "android:selectedItemPositionAttrChanged"})
    public static void setOnItemSelectedListener(AdapterView r3, OnItemSelected r4, OnNothingSelected r5, InverseBindingListener r6) {
        if (r4 != null) goto L7;
        if (r5 != null) goto L7;
        if (r6 != null) goto L7;
        r3.setOnItemSelectedListener(null);
        return;
    L7:
        r3.setOnItemSelectedListener(new OnItemSelectedComponentListener(r4, r5, r6));
    }

    @BindingAdapter({"android:selectedItemPosition"})
    public static void setSelectedItemPosition(AdapterView r3, int r4) {
        if (r3.getSelectedItemPosition() == r4) goto L6;
        r3.setSelection(r4);
        return;
    }

    @BindingAdapter({"android:selection"})
    public static void setSelection(AdapterView r3, int r4) {
        setSelectedItemPosition(r3, r4);
    }

    @BindingAdapter({"android:selection", "android:adapter"})
    public static void setSelection(AdapterView r3, int r4, Adapter r5) {
        setSelectedItemPosition(r3, r4, r5);
    }

    @BindingAdapter({"android:selectedItemPosition", "android:adapter"})
    public static void setSelectedItemPosition(AdapterView r3, int r4, Adapter r5) {
        if (r5 == r3.getAdapter()) goto L7;
        r3.setAdapter(r5);
        r3.setSelection(r4);
        return;
    L7:
        if (r3.getSelectedItemPosition() == r4) goto L10;
        r3.setSelection(r4);
        return;
    }
}
