package com.google.ads.mediation.mintegral;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class MintegralExtras {

    public static class Builder {
        private boolean muteAudio;

        public Builder() {
        }

        @NonNull
        public Bundle build() {
            Bundle r3 = new Bundle();
            r3.putBoolean("mute_audio", this.muteAudio);
            return r3;
        }

        @NonNull
        public Builder setMuteAudio(boolean r3) {
            this.muteAudio = r3;
            return this;
        }
    }

    static class Keys {
        static final String MUTE_AUDIO = "mute_audio";

        Keys() {
        }
    }

    public MintegralExtras() {
    }
}
