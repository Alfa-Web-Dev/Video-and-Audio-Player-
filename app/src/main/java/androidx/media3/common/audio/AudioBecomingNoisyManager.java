package androidx.media3.common.audio;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AudioBecomingNoisyManager {
    private final HandlerWrapper backgroundHandler;
    private final Context context;
    private boolean isEnabled;
    private final AudioBecomingNoisyReceiver receiver;

    /* JADX INFO: renamed from: androidx.media3.common.audio.AudioBecomingNoisyManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private final class AudioBecomingNoisyReceiver extends BroadcastReceiver {
        private final HandlerWrapper eventHandler;
        private final Listener listener;
        final /* synthetic */ AudioBecomingNoisyManager this$0;

        /* synthetic */ AudioBecomingNoisyReceiver(AudioBecomingNoisyManager r3, HandlerWrapper r4, Listener r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        public static /* synthetic */ void a(AudioBecomingNoisyReceiver r3) {
            r3.callListenerIfEnabled();
        }

        private void callListenerIfEnabled() {
            if (AudioBecomingNoisyManager.access$100(this.this$0) == false) goto L6;
            this.listener.onAudioBecomingNoisy();
            return;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(r4.getAction()) == false) goto L6;
            this.eventHandler.post(new c(this));
            return;
        }

        private AudioBecomingNoisyReceiver(AudioBecomingNoisyManager r3, HandlerWrapper r4, Listener r5) {
            this.this$0 = r3;
            this.eventHandler = r4;
            this.listener = r5;
        }
    }

    public interface Listener {
        void onAudioBecomingNoisy();
    }

    public AudioBecomingNoisyManager(Context r3, Looper r4, Looper r5, Listener r6, Clock r7) {
        this.context = r3.getApplicationContext();
        this.backgroundHandler = r7.createHandler(r4, null);
        HandlerWrapper r8 = r7.createHandler(r5, null);
        this.receiver = new AudioBecomingNoisyReceiver(this, r8, r6, null);
    }

    public static /* synthetic */ void a(AudioBecomingNoisyManager r3) {
        r3.context.registerReceiver(r3.receiver, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
    }

    static /* synthetic */ boolean access$100(AudioBecomingNoisyManager r3) {
        return r3.isEnabled;
    }

    public static /* synthetic */ void b(AudioBecomingNoisyManager r3) {
        r3.context.unregisterReceiver(r3.receiver);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public void setEnabled(boolean r3) {
        if (r3 != this.isEnabled) goto L5;
        return;
    L5:
        if (r3 == false) goto L8;
        this.backgroundHandler.post(new a(this));
        this.isEnabled = true;
        return;
    L8:
        this.backgroundHandler.post(new b(this));
        this.isEnabled = false;
    }
}
