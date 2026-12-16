package com.malmstein.fenster.subtitle;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.malmstein.fenster.R;

/* JADX INFO: loaded from: classes5.dex */
public class SubtitleLanguageAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String[] f51046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f51047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f51048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51049d;

    public class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f51050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RadioButton f51051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RelativeLayout f51052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SubtitleLanguageAdapter f51053e;

        ViewHolder(final SubtitleLanguageAdapter r3, View r4) {
            this.f51053e = r3;
            super(r4);
            this.f51050b = r4;
            this.f51051c = (RadioButton) r4.findViewById(R.id.cb_language);
            this.f51052d = (RelativeLayout) r4.findViewById(R.id.rl_languagesubtitle);
            this.f51051c.setOnClickListener(new AnonymousClass1(this, r3));
            this.f51052d.setOnClickListener(new AnonymousClass2(this, r3));
        }
    }

    public SubtitleLanguageAdapter(String[] r3, Context r4, TextView r5, String r6) {
        this.f51049d = -1;
        this.f51046a = r3;
        this.f51047b = r4;
        this.f51048c = r5;
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.isEmpty() == true) goto L17;
        int r7 = 0;
    L8:
        if (r7 >= r3.length) goto L18;
        if (r3[r7].equals(r6) == true) goto L11;
        r7 = r7 + 1;
        goto L8
    L11:
        this.f51049d = r7;
        return;
    L18:
        return;
    }

    static /* bridge */ /* synthetic */ void o(SubtitleLanguageAdapter r3, int r4) {
        r3.f51049d = r4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f51046a.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder r3, int r4) {
        p((ViewHolder) r3, r4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup r3, int r4) {
        return q(r3, r4);
    }

    public void p(ViewHolder r3, int r4) {
        r3.f51051c.setText(this.f51046a[r4]);
        RadioButton r5 = r3.f51051c;
        if (this.f51049d != r4) goto L5;
        boolean r6 = true;
    L6:
        r5.setChecked(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public ViewHolder q(ViewGroup r3, int r4) {
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.subtitle_itemview, r3, false);
        this.f51047b = r3.getContext();
        return new ViewHolder(this, r5);
    }
}
