package com.google.android.gms.internal.cast;

import android.app.Activity;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.framework.IntroductoryOverlay;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.cast.framework.internal.featurehighlight.HelpTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class zzar extends RelativeLayout implements IntroductoryOverlay {
    private final boolean zza;

    @Nullable
    private Activity zzb;

    @Nullable
    private IntroductoryOverlay.OnOverlayDismissedListener zzc;

    @Nullable
    private View zzd;

    @Nullable
    private String zze;
    private boolean zzf;
    private int zzg;

    public zzar(IntroductoryOverlay.Builder r3) {
        super(r3.zzb());
        this.zzb = r3.zzb();
        this.zza = r3.zzf();
        this.zzc = r3.zzd();
        this.zzd = r3.zzc();
        this.zze = r3.zze();
        this.zzg = r3.zza();
    }

    static /* bridge */ /* synthetic */ IntroductoryOverlay.OnOverlayDismissedListener zza(zzar r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ void zzb(zzar r3) {
        r3.zzd();
    }

    static /* bridge */ /* synthetic */ boolean zzc(zzar r3) {
        return r3.zzf;
    }

    private final void zzd() {
        removeAllViews();
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = null;
        this.zzg = 0;
        this.zzf = false;
    }

    @Override // com.google.android.gms.cast.framework.IntroductoryOverlay
    public final void remove() {
        if (this.zzf == false) goto L8;
        Activity r3 = this.zzb;
        if (r3 == null) goto L9;
        ((ViewGroup) r3.getWindow().getDecorView()).removeView(this);
        zzd();
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.cast.framework.IntroductoryOverlay
    public final void show() {
        Activity r3 = this.zzb;
        if (r3 == null) goto L27;
        View r4 = this.zzd;
        if (r4 != null) goto L7;
        return;
    L7:
        if (this.zzf == true) goto L30;
        AccessibilityManager r5 = (AccessibilityManager) r3.getSystemService("accessibility");
        if (r5 == null) goto L16;
        if (r5.isEnabled() == false) goto L16;
        if (r5.isTouchExplorationEnabled() == false) goto L16;
        return;
    L16:
        if (this.zza == true) goto L18;
    L22:
        com.google.android.gms.cast.framework.internal.featurehighlight.zzh r6 = new com.google.android.gms.cast.framework.internal.featurehighlight.zzh(r3);
        int r7 = this.zzg;
        if (r7 == 0) goto L25;
        r6.zzj(r7);
    L25:
        addView(r6);
        HelpTextView r8 = (HelpTextView) r3.getLayoutInflater().inflate(R.layout.cast_help_text, r6, false);
        r8.setText(this.zze, null);
        r6.zzn(r8);
        r6.zzi(r4, null, true, new zzaq(this, r3, r6));
        this.zzf = true;
        ((ViewGroup) r3.getWindow().getDecorView()).addView(this);
        r6.zzl(null);
        return;
    L18:
        if (PreferenceManager.getDefaultSharedPreferences(r3).getBoolean("googlecast-introOverlayShown", false) == false) goto L22;
        zzd();
        return;
    L30:
        return;
    }
}
