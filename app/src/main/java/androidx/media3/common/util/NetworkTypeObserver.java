package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.InlineMe;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class NetworkTypeObserver {

    @Nullable
    private static NetworkTypeObserver staticInstance;
    private final Executor backgroundExecutor;

    @GuardedBy("lock")
    private boolean isInitialized;
    private final CopyOnWriteArrayList<ListenerHolder> listeners;
    private final Object lock;

    @GuardedBy("lock")
    private int networkType;

    /* JADX INFO: renamed from: androidx.media3.common.util.NetworkTypeObserver$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @RequiresApi(31)
    private static final class Api31 {

        private static final class DisplayInfoCallback extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
            private final NetworkTypeObserver instance;

            public DisplayInfoCallback(NetworkTypeObserver r3) {
                this.instance = r3;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo r3) {
                int r4 = j.a(r3);
                int r5 = 5;
                if (r4 != 3) goto L5;
            L9:
                boolean r6 = true;
            L10:
                NetworkTypeObserver r7 = this.instance;
                if (r6 == false) goto L13;
                r5 = 10;
            L13:
                NetworkTypeObserver.access$300(r7, r5);
                return;
            L5:
                if (r4 == 4) goto L9;
                if (r4 == 5) goto L9;
                r6 = false;
                goto L10
            }
        }

        private Api31() {
        }

        public static void disambiguate4gAnd5gNsa(Context r3, NetworkTypeObserver r4) {
            TelephonyManager r5 = (TelephonyManager) Preconditions.t((TelephonyManager) r3.getSystemService("phone"));     // Catch: RuntimeException -> L4
            DisplayInfoCallback r6 = new DisplayInfoCallback(r4);     // Catch: RuntimeException -> L4
            h.a(r5, NetworkTypeObserver.access$100(r4), r6);     // Catch: RuntimeException -> L4
            i.a(r5, r6);     // Catch: RuntimeException -> L4
            return;
        L4:
            NetworkTypeObserver.access$300(r4, 5);
        }
    }

    public interface Listener {
        void onNetworkTypeChanged(int r3);
    }

    private final class ListenerHolder {
        private final Executor executor;
        private final WeakReference<Listener> listener;
        final /* synthetic */ NetworkTypeObserver this$0;

        public ListenerHolder(NetworkTypeObserver r3, Listener r4, Executor r5) {
            this.this$0 = r3;
            this.listener = new WeakReference(r4);
            this.executor = r5;
        }

        public static /* synthetic */ void a(ListenerHolder r3) {
            Listener r4 = r3.listener.get();
            if (r4 == null) goto L6;
            r4.onNetworkTypeChanged(r3.this$0.getNetworkType());
            return;
        }

        public void callOnNetworkTypeChanged() {
            this.executor.execute(new k(this));
        }

        public boolean canBeRemoved() {
            if (this.listener.get() != null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    private final class Receiver extends BroadcastReceiver {
        final /* synthetic */ NetworkTypeObserver this$0;

        private Receiver(NetworkTypeObserver r3) {
            this.this$0 = r3;
        }

        public static /* synthetic */ void a(Receiver r3, Context r4) {
            NetworkTypeObserver.access$200(r3.this$0, r4);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context r3, Intent r4) {
            NetworkTypeObserver.access$100(this.this$0).execute(new l(this, r3));
        }

        /* synthetic */ Receiver(NetworkTypeObserver r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private NetworkTypeObserver(final Context r3) {
        Executor r4 = BackgroundExecutor.get();
        this.backgroundExecutor = r4;
        this.listeners = new CopyOnWriteArrayList();
        this.lock = new Object();
        this.networkType = 0;
        r4.execute(new g(this, r3));
    }

    public static /* synthetic */ void a(NetworkTypeObserver r3, Context r4) {
        r3.init(r4);
    }

    static /* synthetic */ Executor access$100(NetworkTypeObserver r3) {
        return r3.backgroundExecutor;
    }

    static /* synthetic */ void access$200(NetworkTypeObserver r3, Context r4) {
        r3.handleConnectivityActionBroadcast(r4);
    }

    static /* synthetic */ void access$300(NetworkTypeObserver r3, int r4) {
        r3.updateNetworkType(r4);
    }

    public static synchronized NetworkTypeObserver getInstance(Context r3) {
        monitor-enter(NetworkTypeObserver.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (staticInstance != null) goto L9;
        staticInstance = new NetworkTypeObserver(r3);     // Catch: Throwable -> L7
    L9:
        NetworkTypeObserver r4 = staticInstance;     // Catch: Throwable -> L7
        monitor-exit(NetworkTypeObserver.class);
        return r4;
    }

    private static int getMobileNetworkType(NetworkInfo r3) {
        switch(r3.getSubtype()) {
            case 1: goto L18;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L16;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L16;
            case 8: goto L16;
            case 9: goto L16;
            case 10: goto L16;
            case 11: goto L16;
            case 12: goto L16;
            case 13: goto L14;
            case 14: goto L16;
            case 15: goto L16;
            case 16: goto L4;
            case 17: goto L16;
            case 18: goto L12;
            case 19: goto L4;
            case 20: goto L7;
            default: goto L4;
        };
    L4:
        return 6;
    L12:
        return 2;
    L14:
        return 5;
    L16:
        return 4;
    L18:
        return 3;
    L7:
        if (Build.VERSION.SDK_INT < 29) goto L10;
        return 9;
    L10:
        return 0;
    }

    private static int getNetworkTypeFromConnectivityManager(Context r3) {
        ConnectivityManager r4 = (ConnectivityManager) r3.getSystemService("connectivity");
        int r5 = 0;
        if (r4 != null) goto L33;
        return 0;
    L33:
        NetworkInfo r6 = r4.getActiveNetworkInfo();     // Catch: SecurityException -> L32
        r5 = 1;
        if (r6 == null) goto L31;
        if (r6.isConnected() == false) goto L31;
        int r7 = r6.getType();
        if (r7 == 0) goto L30;
        if (r7 != 1) goto L15;
        return 2;
    L15:
        if (r7 == 4) goto L30;
        if (r7 == 5) goto L30;
        if (r7 != 6) goto L21;
        return 5;
    L21:
        if (r7 == 9) goto L24;
        return 8;
    L24:
        return 7;
    L30:
        return getMobileNetworkType(r6);
    L31:
        return r5;
    }

    private void handleConnectivityActionBroadcast(Context r4) {
        int r3 = getNetworkTypeFromConnectivityManager(r4);
        if (Build.VERSION.SDK_INT >= 31) goto L5;
    L8:
        updateNetworkType(r3);
        return;
    L5:
        if (r3 != 5) goto L8;
        Api31.disambiguate4gAnd5gNsa(r4, this);
    }

    @SuppressLint({"UnprotectedReceiver"})
    private void init(Context r4) {
        IntentFilter r3 = new IntentFilter();
        r3.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        r4.registerReceiver(new Receiver(this, null), r3);
    }

    private void removeClearedReferences() {
        Iterator<ListenerHolder> r3 = this.listeners.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        ListenerHolder r4 = r3.next();
        if (r4.canBeRemoved() == false) goto L4;
        this.listeners.remove(r4);
        goto L4
    }

    @VisibleForTesting
    public static synchronized void resetForTests() {
        monitor-enter(NetworkTypeObserver.class);
        staticInstance = null;     // Catch: Throwable -> L8
        monitor-exit(NetworkTypeObserver.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void updateNetworkType(int r3) {
        removeClearedReferences();
        Object r4 = this.lock;
        monitor-enter(r4);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.isInitialized == true) goto L7;
    L12:
        this.isInitialized = true;     // Catch: Throwable -> L10
        this.networkType = r3;     // Catch: Throwable -> L10
        Iterator<ListenerHolder> r5 = this.listeners.iterator();     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
    L15:
        if (r5.hasNext() == false) goto L17;
        r5.next().callOnNetworkTypeChanged();
        goto L15
    L17:
        return;
    L7:
        if (this.networkType != r3) goto L12;
        monitor-exit(r4);     // Catch: Throwable -> L10
    }

    public int getNetworkType() {
        Object r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.networkType;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @InlineMe
    @Deprecated
    public void register(Listener r3) {
        register(r3, new androidx.browser.customtabs.f(new Handler(Looper.getMainLooper())));
    }

    public void register(Listener r3, Executor r4) {
        removeClearedReferences();
        ListenerHolder r5 = new ListenerHolder(this, r3, r4);
        Object r6 = this.lock;
        monitor-enter(r6);
        this.listeners.add(r5);     // Catch: Throwable -> L9
        boolean r7 = this.isInitialized;     // Catch: Throwable -> L9
        monitor-exit(r6);     // Catch: Throwable -> L9
        if (r7 == false) goto L14;
        r5.callOnNetworkTypeChanged();
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
