package com.andrognito.pinlockview;

import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class PinLockAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CustomizationOptionsBundle f23365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OnNumberClickListener f23366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OnDeleteClickListener f23367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f23369e;

    public class DeleteViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LinearLayout f23370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f23371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PinLockAdapter f23372d;

        public DeleteViewHolder(final PinLockAdapter r3, View r4) {
            this.f23372d = r3;
            super(r4);
            this.f23370b = (LinearLayout) r4.findViewById(R.id.button);
            this.f23371c = (ImageView) r4.findViewById(R.id.buttonImage);
            if (PinLockAdapter.p(r3).h() == true) goto L5;
            return;
        L5:
            if (PinLockAdapter.q(r3) <= 0) goto L9;
            this.f23370b.setOnClickListener(new AnonymousClass1(this, r3));
            this.f23370b.setOnLongClickListener(new AnonymousClass2(this, r3));
            this.f23370b.setOnTouchListener(new AnonymousClass3(this, r3));
            return;
        }
    }

    public class NumberViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Button f23380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PinLockAdapter f23381c;

        public NumberViewHolder(final PinLockAdapter r3, View r4) {
            this.f23381c = r3;
            super(r4);
            Button r5 = (Button) r4.findViewById(R.id.button);
            this.f23380b = r5;
            r5.setOnClickListener(new AnonymousClass1(this, r3));
        }
    }

    public interface OnDeleteClickListener {
        void a();

        void b();
    }

    public interface OnNumberClickListener {
        void a(int r3);
    }

    static /* synthetic */ OnNumberClickListener o(PinLockAdapter r3) {
        return r3.f23366b;
    }

    static /* synthetic */ CustomizationOptionsBundle p(PinLockAdapter r3) {
        return r3.f23365a;
    }

    static /* synthetic */ int q(PinLockAdapter r3) {
        return r3.f23368d;
    }

    static /* synthetic */ OnDeleteClickListener r(PinLockAdapter r3) {
        return r3.f23367c;
    }

    private void s(DeleteViewHolder r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.f23365a.h() == true) goto L6;
    L12:
        r4.f23371c.setVisibility(8);
        return;
    L6:
        if (this.f23368d <= 0) goto L12;
        r4.f23371c.setVisibility(0);
        if (this.f23365a.c() == null) goto L10;
        r4.f23371c.setImageDrawable(this.f23365a.c());
    L10:
        r4.f23371c.setColorFilter(this.f23365a.f(), PorterDuff.Mode.SRC_ATOP);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(this.f23365a.e(), this.f23365a.e());
        r4.f23371c.setLayoutParams(r3);
    }

    private void t(NumberViewHolder r4, int r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r5 != 9) goto L6;
        r4.f23380b.setVisibility(8);
    L7:
        CustomizationOptionsBundle r6 = this.f23365a;
        if (r6 == null) goto L15;
        r4.f23380b.setTextColor(r6.f());
        if (this.f23365a.a() == null) goto L12;
        r4.f23380b.setBackground(this.f23365a.a());
    L12:
        r4.f23380b.setTextSize(0, this.f23365a.g());
        r4.f23380b.setLayoutParams(new LinearLayout.LayoutParams(this.f23365a.b(), this.f23365a.b()));
        return;
    L15:
        return;
    L6:
        r4.f23380b.setText(String.valueOf(this.f23369e[r5]));
        r4.f23380b.setVisibility(0);
        r4.f23380b.setTag(Integer.valueOf(this.f23369e[r5]));
        goto L7
    }

    private int[] u(int[] r5) {
        int[] r3 = new int[r5.length + 1];
        int r4 = 0;
    L4:
        if (r4 >= r5.length) goto L10;
        if (r4 >= 9) goto L8;
        r3[r4] = r5[r4];
    L9:
        r4 = r4 + 1;
        goto L4
    L8:
        r3[r4] = -1;
        r3[r4 + 1] = r5[r4];
        goto L9
    L10:
        return r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r3) {
        if (r3 != (getItemCount() - 1)) goto L5;
        return 1;
    L5:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder r3, int r4) {
        if (r3.getItemViewType() != 0) goto L7;
        t((NumberViewHolder) r3, r4);
        return;
    L7:
        if (r3.getItemViewType() != 1) goto L10;
        s((DeleteViewHolder) r3);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup r3, int r4) {
        LayoutInflater r5 = LayoutInflater.from(r3.getContext());
        if (r4 != 0) goto L7;
        return new NumberViewHolder(this, r5.inflate(R.layout.layout_number_item, r3, false));
    L7:
        return new DeleteViewHolder(this, r5.inflate(R.layout.layout_delete_item, r3, false));
    }

    public void v(int[] r3) {
        this.f23369e = u(r3);
        notifyDataSetChanged();
    }

    public void w(int r3) {
        this.f23368d = r3;
    }
}
