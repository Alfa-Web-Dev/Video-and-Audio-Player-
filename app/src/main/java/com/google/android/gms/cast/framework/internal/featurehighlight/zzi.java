package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.cast.framework.R;

/* JADX INFO: loaded from: classes3.dex */
final class zzi {
    private final Rect zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final int zze;
    private final zzh zzf;

    zzi(zzh r3) {
        this.zza = new Rect();
        this.zzf = r3;
        Resources r4 = r3.getResources();
        this.zzb = r4.getDimensionPixelSize(R.dimen.cast_libraries_material_featurehighlight_inner_radius);
        this.zzc = r4.getDimensionPixelOffset(R.dimen.cast_libraries_material_featurehighlight_inner_margin);
        this.zzd = r4.getDimensionPixelSize(R.dimen.cast_libraries_material_featurehighlight_text_max_width);
        this.zze = r4.getDimensionPixelSize(R.dimen.cast_libraries_material_featurehighlight_text_horizontal_offset);
    }

    private final int zzb(View r4, int r5, int r6, int r7, int r8) {
        ViewGroup.MarginLayoutParams r9 = (ViewGroup.MarginLayoutParams) r4.getLayoutParams();
        int r3 = r7 / 2;
        if ((r8 - r5) > (r6 - r8)) goto L5;
        int r10 = (r8 - r3) + this.zze;
    L6:
        int r11 = r9.leftMargin;
        if ((r10 - r11) < r5) goto L9;
        int r12 = r9.rightMargin;
        if (((r10 + r7) + r12) > r6) goto L13;
        return r10;
    L13:
        return (r6 - r7) - r12;
    L9:
        return r5 + r11;
    L5:
        r10 = (r8 - r3) - this.zze;
        goto L6
    }

    private final void zzc(View r3, int r4, int r5) {
        ViewGroup.MarginLayoutParams r6 = (ViewGroup.MarginLayoutParams) r3.getLayoutParams();
        r3.measure(View.MeasureSpec.makeMeasureSpec(Math.min((r4 - r6.leftMargin) - r6.rightMargin, this.zzd), 1073741824), View.MeasureSpec.makeMeasureSpec(r5, Integer.MIN_VALUE));
    }

    final void zza(Rect r9, Rect r10) {
        View r3 = this.zzf.zzb();
        if (r9.isEmpty() == false) goto L5;
    L6:
        zzi r4 = this;
        r3.layout(0, 0, 0, 0);
    L12:
        r4.zza.set(r3.getLeft(), r3.getTop(), r3.getRight(), r3.getBottom());
        r4.zzf.zzf().zzf(r9, r4.zza);
        r4.zzf.zzd().zzb(r9);
        return;
    L5:
        if (r10.isEmpty() == true) goto L6;
        int r5 = r9.centerY();
        int r6 = r9.centerX();
        int r7 = r10.centerY();
        int r8 = r9.height();
        int r11 = this.zzb;
        int r12 = Math.max(r11 + r11, r8) / 2;
        int r13 = this.zzc;
        int r14 = (r5 + r12) + r13;
        if (r5 >= r7) goto L10;
        int r15 = r10.bottom - r14;
        zzc(r3, r10.width(), r15);
        r4 = this;
        int r16 = r4.zzb(r3, r10.left, r10.right, r3.getMeasuredWidth(), r6);
        r3.layout(r16, r14, r3.getMeasuredWidth() + r16, r3.getMeasuredHeight() + r14);
        goto L12
    L10:
        r4 = this;
        int r17 = (r5 - r12) - r13;
        int r18 = r17 - r10.top;
        zzc(r3, r10.width(), r18);
        int r19 = r4.zzb(r3, r10.left, r10.right, r3.getMeasuredWidth(), r6);
        r3.layout(r19, r17 - r3.getMeasuredHeight(), r3.getMeasuredWidth() + r19, r17);
        goto L12
    }
}
