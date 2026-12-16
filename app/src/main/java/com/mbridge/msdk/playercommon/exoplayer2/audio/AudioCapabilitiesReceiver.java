package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class AudioCapabilitiesReceiver {
    AudioCapabilities audioCapabilities;
    private final Context context;
    private final Listener listener;
    private final BroadcastReceiver receiver;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilitiesReceiver$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
        final /* synthetic */ AudioCapabilitiesReceiver this$0;

        private HdmiAudioPlugBroadcastReceiver(AudioCapabilitiesReceiver r3) {
            this.this$0 = r3;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if (isInitialStickyBroadcast() == true) goto L8;
            AudioCapabilities r5 = AudioCapabilities.getCapabilities(r4);
            if (r5.equals(this.this$0.audioCapabilities) == true) goto L9;
            AudioCapabilitiesReceiver r6 = this.this$0;
            r6.audioCapabilities = r5;
            AudioCapabilitiesReceiver.access$100(r6).onAudioCapabilitiesChanged(r5);
            return;
        L9:
            return;
        }

        /* synthetic */ HdmiAudioPlugBroadcastReceiver(AudioCapabilitiesReceiver r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    public interface Listener {
        void onAudioCapabilitiesChanged(AudioCapabilities r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioCapabilitiesReceiver(Context r3, Listener r4) {
        this.context = (Context) Assertions.checkNotNull(r3);
        this.listener = (Listener) Assertions.checkNotNull(r4);
        HdmiAudioPlugBroadcastReceiver r5 = null;
        Object[] r6 = 0;
        if (Util.SDK_INT < 21) goto L5;
        r5 = new HdmiAudioPlugBroadcastReceiver(this, r6 == true ? 1 : 0);
    L5:
        this.receiver = r5;
    }

    static /* synthetic */ Listener access$100(AudioCapabilitiesReceiver r3) {
        return r3.listener;
    }

    public AudioCapabilities register() {
        BroadcastReceiver r3 = this.receiver;
        if (r3 != null) goto L5;
        Intent r4 = null;
    L6:
        AudioCapabilities r5 = AudioCapabilities.getCapabilities(r4);
        this.audioCapabilities = r5;
        return r5;
    L5:
        r4 = this.context.registerReceiver(r3, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        goto L6
    }

    public void unregister() {
        BroadcastReceiver r3 = this.receiver;
        if (r3 == null) goto L6;
        this.context.unregisterReceiver(r3);
        return;
    }
}
