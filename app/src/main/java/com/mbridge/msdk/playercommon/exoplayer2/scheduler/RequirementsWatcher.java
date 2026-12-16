package com.mbridge.msdk.playercommon.exoplayer2.scheduler;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class RequirementsWatcher {
    private static final String TAG = "RequirementsWatcher";
    private final Context context;
    private final Listener listener;
    private CapabilityValidatedCallback networkCallback;
    private DeviceStatusChangeReceiver receiver;
    private final Requirements requirements;
    private boolean requirementsWereMet;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.scheduler.RequirementsWatcher$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @RequiresApi(api = 21)
    private final class CapabilityValidatedCallback extends ConnectivityManager.NetworkCallback {
        final /* synthetic */ RequirementsWatcher this$0;

        private CapabilityValidatedCallback(RequirementsWatcher r3) {
            this.this$0 = r3;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network r3) {
            super.onAvailable(r3);
            RequirementsWatcher.access$200(this.this$0 + " NetworkCallback.onAvailable");
            RequirementsWatcher.access$300(this.this$0, false);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network r3) {
            super.onLost(r3);
            RequirementsWatcher.access$200(this.this$0 + " NetworkCallback.onLost");
            RequirementsWatcher.access$300(this.this$0, false);
        }

        /* synthetic */ CapabilityValidatedCallback(RequirementsWatcher r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class DeviceStatusChangeReceiver extends BroadcastReceiver {
        final /* synthetic */ RequirementsWatcher this$0;

        private DeviceStatusChangeReceiver(RequirementsWatcher r3) {
            this.this$0 = r3;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if (isInitialStickyBroadcast() == true) goto L6;
            RequirementsWatcher.access$200(this.this$0 + " received " + r4.getAction());
            RequirementsWatcher.access$300(this.this$0, false);
            return;
        }

        /* synthetic */ DeviceStatusChangeReceiver(RequirementsWatcher r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    public interface Listener {
        void requirementsMet(RequirementsWatcher r3);

        void requirementsNotMet(RequirementsWatcher r3);
    }

    public RequirementsWatcher(Context r3, Listener r4, Requirements r5) {
        this.requirements = r5;
        this.listener = r4;
        this.context = r3.getApplicationContext();
        logd(this + " created");
    }

    static /* synthetic */ void access$200(String r3) {
        logd(r3);
    }

    static /* synthetic */ void access$300(RequirementsWatcher r3, boolean r4) {
        r3.checkRequirements(r4);
    }

    private void checkRequirements(boolean r3) {
        boolean r4 = this.requirements.checkRequirements(this.context);
        if (r3 == false) goto L5;
    L8:
        this.requirementsWereMet = r4;
        if (r4 == false) goto L12;
        logd("start job");
        this.listener.requirementsMet(this);
        return;
    L12:
        logd("stop job");
        this.listener.requirementsNotMet(this);
        return;
    L5:
        if (r4 != this.requirementsWereMet) goto L8;
        logd("requirementsAreMet is still " + r4);
    }

    private static void logd(String r3) {
    }

    @TargetApi(23)
    private void registerNetworkCallbackV23() {
        ConnectivityManager r3 = (ConnectivityManager) this.context.getSystemService("connectivity");
        NetworkRequest r4 = new NetworkRequest.Builder().addCapability(16).build();
        CapabilityValidatedCallback r5 = new CapabilityValidatedCallback(this, null);
        this.networkCallback = r5;
        r3.registerNetworkCallback(r4, r5);
    }

    private void unregisterNetworkCallback() {
        if (Util.SDK_INT < 21) goto L6;
        ((ConnectivityManager) this.context.getSystemService("connectivity")).unregisterNetworkCallback(this.networkCallback);
        this.networkCallback = null;
        return;
    }

    public Requirements getRequirements() {
        return this.requirements;
    }

    public void start() {
        Assertions.checkNotNull(Looper.myLooper());
        checkRequirements(true);
        IntentFilter r3 = new IntentFilter();
        if (this.requirements.getRequiredNetworkType() == 0) goto L9;
        if (Util.SDK_INT < 23) goto L7;
        registerNetworkCallbackV23();
        goto L9
    L7:
        r3.addAction("android.net.conn.CONNECTIVITY_CHANGE");
    L9:
        if (this.requirements.isChargingRequired() == false) goto L12;
        r3.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        r3.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
    L12:
        if (this.requirements.isIdleRequired() == true) goto L14;
    L17:
        DeviceStatusChangeReceiver r4 = new DeviceStatusChangeReceiver(this, null);
        this.receiver = r4;
        this.context.registerReceiver(r4, r3, null, new Handler());
        logd(this + " started");
        return;
    L14:
        if (Util.SDK_INT < 23) goto L16;
        r3.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        goto L17
    L16:
        r3.addAction("android.intent.action.SCREEN_ON");
        r3.addAction("android.intent.action.SCREEN_OFF");
        goto L17
    }

    public void stop() {
        this.context.unregisterReceiver(this.receiver);
        this.receiver = null;
        if (this.networkCallback == null) goto L5;
        unregisterNetworkCallback();
    L5:
        logd(this + " stopped");
    }

    public String toString() {
        return super.toString();
    }
}
