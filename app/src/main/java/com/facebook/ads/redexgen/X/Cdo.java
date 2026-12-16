package com.facebook.ads.redexgen.X;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.do, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class Cdo implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C5M A00;

    public Cdo(C5M r3) {
        this.A00 = r3;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int r3) {
        new Handler(Looper.getMainLooper()).post(new C0791Aw(this, r3));
    }
}
