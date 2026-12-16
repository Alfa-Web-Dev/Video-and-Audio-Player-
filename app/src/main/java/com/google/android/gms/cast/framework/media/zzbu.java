package com.google.android.gms.cast.framework.media;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbu extends ArrayAdapter implements View.OnClickListener {
    private final Context zza;
    private int zzb;

    public zzbu(Context r3, List r4, int r5) {
        int r6 = R.layout.cast_tracks_chooser_dialog_row_layout;
        if (r4 != null) goto L5;
        r4 = new ArrayList();
    L5:
        super(r3, r6, r4);
        this.zza = r3;
        this.zzb = r5;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int r6, @Nullable View r7, ViewGroup r8) {
        boolean r3 = false;
        if (r7 != null) goto L5;
        r7 = ((LayoutInflater) Preconditions.checkNotNull((LayoutInflater) this.zza.getSystemService("layout_inflater"))).inflate(R.layout.cast_tracks_chooser_dialog_row_layout, r8, false);
        zzbt r9 = new zzbt(this, (TextView) r7.findViewById(R.id.text), (RadioButton) r7.findViewById(R.id.radio), null);
        r7.setTag(r9);
    L6:
        r9.zzb.setTag(Integer.valueOf(r6));
        RadioButton r4 = r9.zzb;
        if (this.zzb != r6) goto L9;
        r3 = true;
    L9:
        r4.setChecked(r3);
        r7.setOnClickListener(this);
        MediaTrack r5 = (MediaTrack) Preconditions.checkNotNull((MediaTrack) getItem(r6));
        String r10 = r5.getName();
        Locale r11 = r5.getLanguageLocale();
        if (TextUtils.isEmpty(r10) == true) goto L12;
    L19:
        r9.zza.setText(r10);
        return r7;
    L12:
        if (r5.getSubtype() != 2) goto L14;
        r10 = this.zza.getString(R.string.cast_tracks_chooser_dialog_closed_captions);
        goto L19
    L14:
        if (r11 == null) goto L18;
        r10 = r11.getDisplayLanguage();
        if (TextUtils.isEmpty(r10) == false) goto L19;
    L18:
        r10 = this.zza.getString(R.string.cast_tracks_chooser_dialog_default_track_name, new Object[]{Integer.valueOf(r6 + 1)});
        goto L19
    L5:
        r9 = (zzbt) Preconditions.checkNotNull((zzbt) r7.getTag());
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        this.zzb = ((Integer) Preconditions.checkNotNull(((zzbt) Preconditions.checkNotNull((zzbt) r3.getTag())).zzb.getTag())).intValue();
        notifyDataSetChanged();
    }

    @Nullable
    public final MediaTrack zza() {
        int r3 = this.zzb;
        if (r3 >= 0) goto L5;
        return null;
    L5:
        if (r3 < getCount()) goto L7;
        return null;
    L7:
        return (MediaTrack) getItem(this.zzb);
    }
}
