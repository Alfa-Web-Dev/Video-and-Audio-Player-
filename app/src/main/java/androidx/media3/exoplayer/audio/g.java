package androidx.media3.exoplayer.audio;

import android.media.AudioAttributes;
import android.media.AudioManager;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ List a(AudioManager r3, AudioAttributes r4) {
        return r3.getDirectProfilesForAttributes(r4);
    }
}
