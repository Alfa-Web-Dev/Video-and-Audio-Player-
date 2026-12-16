package com.mbridge.msdk.foundation.tools;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    static /* synthetic */ class a {
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f54117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f54118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f54119c;

        b(c r3, String r4, boolean r5) {
            this.f54119c = r3;
            this.f54117a = r4;
            this.f54118b = r5;
        }

        public String a() {
            return this.f54117a;
        }

        public boolean b() {
            return this.f54118b;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.c$c, reason: collision with other inner class name */
    private final class ServiceConnectionC0264c implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedBlockingQueue<IBinder> f54120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f54121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f54122c;

        private ServiceConnectionC0264c(c r3) {
            this.f54122c = r3;
            this.f54120a = new LinkedBlockingQueue(1);
            this.f54121b = false;
        }

        public IBinder a() throws InterruptedException {
            if (this.f54121b == true) goto L7;
            this.f54121b = true;
            return this.f54120a.take();
        L7:
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r3, IBinder r4) {
            this.f54120a.put(r4);     // Catch: InterruptedException -> L4
            return;
        L4:
            e = move-exception;
            q0.b("AdvertisingIdClient", e.getMessage());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r3) {
        }

        /* synthetic */ ServiceConnectionC0264c(c r3, a r4) {
            this(r3);
        }
    }

    private final class d implements IInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IBinder f54123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f54124b;

        public d(c r3, IBinder r4) {
            this.f54124b = r3;
            this.f54123a = r4;
        }

        public boolean a(boolean r5) throws RemoteException {
            Parcel r3 = Parcel.obtain();
            Parcel r4 = Parcel.obtain();
            boolean r6 = false;
            r3.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L8
            r3.writeInt(r5 ? 1 : 0);     // Catch: Throwable -> L8
            this.f54123a.transact(2, r3, r4, 0);     // Catch: Throwable -> L8
            r4.readException();     // Catch: Throwable -> L8
            if (r4.readInt() == 0) goto L6;
            r6 = true;
        L6:
            r4.recycle();
            r3.recycle();
            return r6;
        L8:
            th = move-exception;
            q0.b("AdvertisingIdClient", th.getMessage());     // Catch: Throwable -> L12
            r4.recycle();
            r3.recycle();
            return false;
        L12:
            th = move-exception;
            r4.recycle();
            r3.recycle();
            throw th;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f54123a;
        }

        public String getId() throws RemoteException {
            Parcel r3 = Parcel.obtain();
            Parcel r4 = Parcel.obtain();
            r3.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L5
            this.f54123a.transact(1, r3, r4, 0);     // Catch: Throwable -> L5
            r4.readException();     // Catch: Throwable -> L5
            String r5 = r4.readString();     // Catch: Throwable -> L5
        L8:
            r4.recycle();
            r3.recycle();
            return r5;
        L5:
            th = move-exception;
            q0.b("AdvertisingIdClient", th.getMessage());     // Catch: Throwable -> L10
            r5 = null;
        L10:
            th = move-exception;
            r4.recycle();
            r3.recycle();
            throw th;
        }
    }

    public c() {
    }

    public b a(Context r6) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L18;
        r6.getPackageManager().getPackageInfo("com.android.vending", 0);
        ServiceConnectionC0264c r3 = new ServiceConnectionC0264c(this, null);
        Intent r4 = new Intent("com.google.android.gms.ads.identifier.service.START");
        r4.setPackage("com.google.android.gms");
        if (r6.bindService(r4, r3, 1) == false) goto L16;
        d r5 = new d(this, r3.a());     // Catch: Throwable -> L9 Exception -> L11
        b r7 = new b(this, r5.getId(), r5.a(true));     // Catch: Throwable -> L9 Exception -> L11
        r6.unbindService(r3);
        return r7;
    L11:
        e = move-exception;
        throw e;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        r6.unbindService(r3);
        throw th;
    L16:
        throw new IOException("Google Play connection failed");
    L18:
        throw new IllegalStateException("Cannot be called from the main thread");
    }
}
