package com.rocks.themelibrary;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class CustomSpinnerAdapter extends ArrayAdapter<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f74359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LayoutInflater f74360b;

    public View a(int r3, View r4, ViewGroup r5) {
        View r6 = this.f74360b.inflate(R.layout.spinner_row, r5, false);
        ((TextView) r6.findViewById(R.id.tvCategory)).setText(((String) this.f74359a.get(r3)).toString());
        return r6;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int r3, View r4, ViewGroup r5) {
        return a(r3, r4, r5);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int r3, View r4, ViewGroup r5) {
        return a(r3, r4, r5);
    }
}
