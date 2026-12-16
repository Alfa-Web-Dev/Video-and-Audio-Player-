package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.util.GlideSuppliers;
import com.bumptech.glide.util.Util;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class SingletonConnectivityReceiver {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile SingletonConnectivityReceiver f25350d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameworkConnectivityMonitor f25351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f25352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25353c;

    private interface FrameworkConnectivityMonitor {
        boolean a();

        void b();
    }

    @RequiresApi(24)
    private static final class FrameworkConnectivityMonitorPostApi24 implements FrameworkConnectivityMonitor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f25357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ConnectivityMonitor.ConnectivityListener f25358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final GlideSuppliers.GlideSupplier f25359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f25360d;

        /* JADX INFO: renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$FrameworkConnectivityMonitorPostApi24$1, reason: invalid class name */
        class AnonymousClass1 extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ FrameworkConnectivityMonitorPostApi24 f25361a;

            AnonymousClass1(FrameworkConnectivityMonitorPostApi24 r3) {
                this.f25361a = r3;
            }

            private void b(final boolean r3) {
                Util.w(new RunnableC00271(this, r3));
            }

            void a(boolean r3) {
                Util.b();
                FrameworkConnectivityMonitorPostApi24 r4 = this.f25361a;
                boolean r5 = r4.f25357a;
                r4.f25357a = r3;
                if (r5 == r3) goto L6;
                r4.f25358b.a(r3);
                return;
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network r3) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network r3) {
                b(false);
            }
        }

        FrameworkConnectivityMonitorPostApi24(GlideSuppliers.GlideSupplier r3, ConnectivityMonitor.ConnectivityListener r4) {
            this.f25360d = new AnonymousClass1(this);
            this.f25359c = r3;
            this.f25358b = r4;
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.FrameworkConnectivityMonitor
        public boolean a() {
            if (((ConnectivityManager) this.f25359c.get()).getActiveNetwork() == null) goto L5;
            boolean r3 = true;
        L6:
            this.f25357a = r3;
            ((ConnectivityManager) this.f25359c.get()).registerDefaultNetworkCallback(this.f25360d);     // Catch: RuntimeException -> L9
            return true;
        L9:
            e = move-exception;
            if (Log.isLoggable("ConnectivityMonitor", 5) == false) goto L13;
            Log.w("ConnectivityMonitor", "Failed to register callback", e);
        L13:
            return false;
        L5:
            r3 = false;
            goto L6
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.FrameworkConnectivityMonitor
        public void b() {
            ((ConnectivityManager) this.f25359c.get()).unregisterNetworkCallback(this.f25360d);
        }
    }

    private static final class FrameworkConnectivityMonitorPreApi24 implements FrameworkConnectivityMonitor {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final Executor f25364g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f25365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ConnectivityMonitor.ConnectivityListener f25366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final GlideSuppliers.GlideSupplier f25367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f25368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f25369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final BroadcastReceiver f25370f;

        /* JADX INFO: renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$FrameworkConnectivityMonitorPreApi24$1, reason: invalid class name */
        class AnonymousClass1 extends BroadcastReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ FrameworkConnectivityMonitorPreApi24 f25371a;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context r3, Intent r4) {
                this.f25371a.e();
            }
        }

        static {
            f25364g = AsyncTask.SERIAL_EXECUTOR;
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.FrameworkConnectivityMonitor
        public boolean a() {
            f25364g.execute(new AnonymousClass2(this));
            return true;
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.FrameworkConnectivityMonitor
        public void b() {
            f25364g.execute(new AnonymousClass3(this));
        }

        boolean c() {
            NetworkInfo r3 = ((ConnectivityManager) this.f25367c.get()).getActiveNetworkInfo();     // Catch: RuntimeException -> L10
            if (r3 != null) goto L6;
            return false;
        L6:
            if (r3.isConnected() == false) goto L17;
            return true;
        L17:
            return false;
        L10:
            e = move-exception;
            if (Log.isLoggable("ConnectivityMonitor", 5) == false) goto L14;
            Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
        L14:
            return true;
        }

        void d(final boolean r3) {
            Util.w(new AnonymousClass5(this, r3));
        }

        void e() {
            f25364g.execute(new AnonymousClass4(this));
        }
    }

    private SingletonConnectivityReceiver(final Context r3) {
        this.f25352b = new HashSet();
        this.f25351a = new FrameworkConnectivityMonitorPostApi24(GlideSuppliers.a(new AnonymousClass1(this, r3)), new AnonymousClass2(this));
    }

    static SingletonConnectivityReceiver a(Context r3) {
        if (f25350d != null) goto L16;
        monitor-enter(SingletonConnectivityReceiver.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f25350d != null) goto L11;
        f25350d = new SingletonConnectivityReceiver(r3.getApplicationContext());     // Catch: Throwable -> L9
    L11:
        monitor-exit(SingletonConnectivityReceiver.class);     // Catch: Throwable -> L9
    L16:
        return f25350d;
    }

    private void b() {
        if (this.f25353c == false) goto L5;
        return;
    L5:
        if (this.f25352b.isEmpty() == true) goto L10;
        this.f25353c = this.f25351a.a();
        return;
    }

    private void c() {
        if (this.f25353c == true) goto L5;
        return;
    L5:
        if (this.f25352b.isEmpty() == false) goto L10;
        this.f25351a.b();
        this.f25353c = false;
        return;
    }

    synchronized void d(ConnectivityMonitor.ConnectivityListener r3) {
        monitor-enter(this);
        this.f25352b.add(r3);     // Catch: Throwable -> L6
        b();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void e(ConnectivityMonitor.ConnectivityListener r3) {
        monitor-enter(this);
        this.f25352b.remove(r3);     // Catch: Throwable -> L6
        c();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
