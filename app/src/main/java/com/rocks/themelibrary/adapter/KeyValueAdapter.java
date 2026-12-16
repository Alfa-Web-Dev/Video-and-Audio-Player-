package com.rocks.themelibrary.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.rocks.themelibrary.KeyValueModel;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.ui.AppProgressWheel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class KeyValueAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f75286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f75287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f75288c;

    static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f75289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f75290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AppProgressWheel f75291d;

        ViewHolder(View r3, Boolean r4) {
            super(r3);
            this.f75289b = (TextView) r3.findViewById(R.id.keytextid);
            this.f75290c = (TextView) r3.findViewById(R.id.valuetextid);
            this.f75291d = (AppProgressWheel) r3.findViewById(R.id.loader);
            if (r4.booleanValue() == false) goto L6;
            this.f75289b.setTextColor(r3.getContext().getResources().getColor(R.color.white));
            this.f75290c.setTextColor(r3.getContext().getResources().getColor(R.color.white));
            return;
        }
    }

    public KeyValueAdapter(ArrayList r3, Boolean r4, Boolean r5) {
        this.f75286a = r3;
        this.f75287b = r4;
        this.f75288c = r5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f75286a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int r3) {
        return 0;
    }

    public void o(ViewHolder r4, int r5) {
        r4.f75289b.setText(((KeyValueModel) this.f75286a.get(r5)).d());
        r4.f75290c.setText(((KeyValueModel) this.f75286a.get(r5)).g());
        if (this.f75288c.booleanValue() == true) goto L5;
    L10:
        r4.f75291d.setVisibility(8);
        r4.f75290c.setVisibility(0);
        return;
    L5:
        if (r5 != 1) goto L10;
        if (((KeyValueModel) this.f75286a.get(r5)).g().equals("0") == false) goto L10;
        r4.f75291d.f();
        r4.f75291d.setVisibility(0);
        r4.f75290c.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder r3, int r4) {
        o((ViewHolder) r3, r4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup r3, int r4) {
        return p(r3, r4);
    }

    public ViewHolder p(ViewGroup r3, int r4) {
        return new ViewHolder(LayoutInflater.from(r3.getContext()).inflate(R.layout.key_value_list_item, r3, false), this.f75287b);
    }
}
