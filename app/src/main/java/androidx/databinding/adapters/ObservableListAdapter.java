package androidx.databinding.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.databinding.ObservableList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class ObservableListAdapter<T> extends BaseAdapter {
    private final Context mContext;
    private final int mDropDownResourceId;
    private final LayoutInflater mLayoutInflater;
    private List<T> mList;
    private ObservableList.OnListChangedCallback mListChangedCallback;
    private final int mResourceId;
    private final int mTextViewResourceId;

    public ObservableListAdapter(Context r3, List<T> r4, int r5, int r6, int r7) {
        this.mContext = r3;
        this.mResourceId = r5;
        this.mDropDownResourceId = r6;
        this.mTextViewResourceId = r7;
        if (r5 != 0) goto L5;
        LayoutInflater r8 = null;
    L6:
        this.mLayoutInflater = r8;
        setList(r4);
        return;
    L5:
        r8 = (LayoutInflater) r3.getSystemService("layout_inflater");
        goto L6
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mList.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int r3, View r4, ViewGroup r5) {
        return getViewForResource(this.mDropDownResourceId, r3, r4, r5);
    }

    @Override // android.widget.Adapter
    public Object getItem(int r3) {
        return this.mList.get(r3);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    public View getView(int r3, View r4, ViewGroup r5) {
        return getViewForResource(this.mResourceId, r3, r4, r5);
    }

    public View getViewForResource(int r3, int r4, View r5, ViewGroup r6) {
        if (r5 != null) goto L6;
        if (r3 != 0) goto L5;
        r5 = new TextView(this.mContext);
        goto L6
    L5:
        r5 = this.mLayoutInflater.inflate(r3, r6, false);
    L6:
        int r7 = this.mTextViewResourceId;
        if (r7 != 0) goto L9;
        View r8 = r5;
    L10:
        TextView r9 = (TextView) r8;
        T r10 = this.mList.get(r4);
        if ((r10 instanceof CharSequence) == false) goto L13;
        CharSequence r11 = (CharSequence) r10;
    L14:
        r9.setText(r11);
        return r5;
    L13:
        r11 = String.valueOf(r10);
        goto L14
    L9:
        r8 = r5.findViewById(r7);
        goto L10
    }

    public void setList(List<T> r3) {
        List<T> r4 = this.mList;
        if (r4 != r3) goto L6;
        return;
    L6:
        if ((r4 instanceof ObservableList) == false) goto L8;
        ((ObservableList) r4).removeOnListChangedCallback(this.mListChangedCallback);
    L8:
        this.mList = r3;
        if ((r3 instanceof ObservableList) == true) goto L11;
    L14:
        notifyDataSetChanged();
        return;
    L11:
        if (this.mListChangedCallback != null) goto L13;
        this.mListChangedCallback = new AnonymousClass1(this);
    L13:
        ((ObservableList) this.mList).addOnListChangedCallback(this.mListChangedCallback);
        goto L14
    }
}
