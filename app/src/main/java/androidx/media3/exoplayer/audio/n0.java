package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class n0 {
    public static /* bridge */ /* synthetic */ AudioTrack.Builder a(AudioTrack.Builder r3, boolean r4) {
        return r3.setOffloadedPlayback(r4);
    }
}
