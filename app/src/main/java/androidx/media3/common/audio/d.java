package androidx.media3.common.audio;

import android.media.AudioManager;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioFocusManager f20628a;

    public /* synthetic */ d(AudioFocusManager r3) {
        this.f20628a = r3;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int r3) {
        AudioFocusManager.a(this.f20628a, r3);
    }
}
