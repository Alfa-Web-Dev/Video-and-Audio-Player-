package com.google.android.gms.cast.framework.media.widget;

import android.annotation.TargetApi;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: loaded from: classes3.dex */
final class zzg extends View.AccessibilityDelegate {
    final /* synthetic */ CastSeekBar zza;

    /* synthetic */ zzg(CastSeekBar r3, zzf r4) {
        this.zza = r3;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(View r3, AccessibilityEvent r4) {
        super.onInitializeAccessibilityEvent(r3, r4);
        r4.setClassName(SeekBar.class.getName());
        r4.setItemCount(this.zza.zza.zzb);
        r4.setCurrentItemIndex(this.zza.getProgress());
    }

    @Override // android.view.View.AccessibilityDelegate
    @TargetApi(16)
    public final void onInitializeAccessibilityNodeInfo(View r3, AccessibilityNodeInfo r4) {
        super.onInitializeAccessibilityNodeInfo(r3, r4);
        r4.setClassName(SeekBar.class.getName());
        if (PlatformVersion.isAtLeastJellyBean() == true) goto L5;
        return;
    L5:
        if (r3.isEnabled() == false) goto L9;
        r4.addAction(4096);
        r4.addAction(8192);
        return;
    }

    @Override // android.view.View.AccessibilityDelegate
    @TargetApi(16)
    public final boolean performAccessibilityAction(View r3, int r4, Bundle r5) {
        if (r3.isEnabled() == true) goto L6;
        return false;
    L6:
        if (super.performAccessibilityAction(r3, r4, r5) == false) goto L10;
        return true;
    L10:
        if (PlatformVersion.isAtLeastJellyBean() == true) goto L12;
    L19:
        return false;
    L12:
        if (r4 == 4096) goto L15;
        if (r4 != 8192) goto L19;
    L15:
        CastSeekBar.zzb(this.zza);
        CastSeekBar r6 = this.zza;
        int r7 = r6.zza.zzb / 20;
        if (r4 != 8192) goto L18;
        r7 = -r7;
    L18:
        CastSeekBar.zza(r6, r6.getProgress() + r7);
        CastSeekBar.zzc(this.zza);
        goto L19
    }
}
