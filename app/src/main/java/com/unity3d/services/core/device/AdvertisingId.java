package com.unity3d.services.core.device;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.unity3d.services.core.log.DeviceLog;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(9)
public class AdvertisingId {
    private static final String ADVERTISING_ID_SERVICE_NAME = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
    static long BINDER_TIMEOUT_SECONDS = 10;
    private static AdvertisingId instance;
    private String advertisingIdentifier;
    private boolean limitedAdvertisingTracking;

    private interface GoogleAdvertisingInfo extends IInterface {

        public static abstract class GoogleAdvertisingInfoBinder extends Binder implements GoogleAdvertisingInfo {

            private static class GoogleAdvertisingInfoImplementation implements GoogleAdvertisingInfo {
                private final IBinder _binder;

                GoogleAdvertisingInfoImplementation(IBinder r3) {
                    this._binder = r3;
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this._binder;
                }

                @Override // com.unity3d.services.core.device.AdvertisingId.GoogleAdvertisingInfo
                public boolean getEnabled(boolean r5) throws RemoteException {
                    Parcel r3 = Parcel.obtain();
                    Parcel r4 = Parcel.obtain();
                    r3.writeInterfaceToken(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);     // Catch: Throwable -> L8
                    r3.writeInt(r5 ? 1 : 0);     // Catch: Throwable -> L8
                    boolean r6 = false;
                    this._binder.transact(2, r3, r4, 0);     // Catch: Throwable -> L8
                    r4.readException();     // Catch: Throwable -> L8
                    if (r4.readInt() == 0) goto L6;
                    r6 = true;
                L6:
                    r4.recycle();
                    r3.recycle();
                    return r6;
                L8:
                    th = move-exception;
                    r4.recycle();
                    r3.recycle();
                    throw th;
                }

                @Override // com.unity3d.services.core.device.AdvertisingId.GoogleAdvertisingInfo
                public String getId() throws RemoteException {
                    Parcel r3 = Parcel.obtain();
                    Parcel r4 = Parcel.obtain();
                    r3.writeInterfaceToken(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);     // Catch: Throwable -> L6
                    this._binder.transact(1, r3, r4, 0);     // Catch: Throwable -> L6
                    r4.readException();     // Catch: Throwable -> L6
                    String r5 = r4.readString();     // Catch: Throwable -> L6
                    r4.recycle();
                    r3.recycle();
                    return r5;
                L6:
                    th = move-exception;
                    r4.recycle();
                    r3.recycle();
                    throw th;
                }
            }

            public GoogleAdvertisingInfoBinder() {
            }

            public static GoogleAdvertisingInfo create(IBinder r3) {
                if (r3 != null) goto L5;
                return null;
            L5:
                IInterface r4 = r3.queryLocalInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                if (r4 == null) goto L12;
                if ((r4 instanceof GoogleAdvertisingInfo) == false) goto L12;
                return (GoogleAdvertisingInfo) r4;
            L12:
                return new GoogleAdvertisingInfoImplementation(r3);
            }

            @Override // android.os.Binder
            public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
                if (r4 != 1) goto L5;
                r5.enforceInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                String r8 = getId();
                r6.writeNoException();
                r6.writeString(r8);
                return true;
            L5:
                if (r4 != 2) goto L7;
                r5.enforceInterface(AdvertisingId.ADVERTISING_ID_SERVICE_NAME);
                if (r5.readInt() == 0) goto L11;
                boolean r9 = true;
            L12:
                boolean r10 = getEnabled(r9);
                r6.writeNoException();
                r6.writeInt(r10 ? 1 : 0);
                return true;
            L11:
                r9 = false;
                goto L12
            L7:
                return super.onTransact(r4, r5, r6, r7);
            }
        }

        boolean getEnabled(boolean r3) throws RemoteException;

        String getId() throws RemoteException;
    }

    class GoogleAdvertisingServiceConnection implements ServiceConnection {
        private final BlockingQueue<IBinder> _binderQueue;
        boolean _consumed;
        final /* synthetic */ AdvertisingId this$0;

        GoogleAdvertisingServiceConnection(AdvertisingId r3) {
            this.this$0 = r3;
            this._consumed = false;
            this._binderQueue = new LinkedBlockingQueue();
        }

        public IBinder getBinder() throws InterruptedException, TimeoutException {
            if (this._consumed == true) goto L10;
            this._consumed = true;
            IBinder r3 = this._binderQueue.poll(AdvertisingId.BINDER_TIMEOUT_SECONDS, TimeUnit.SECONDS);
            if (r3 == null) goto L8;
            return r3;
        L8:
            throw new TimeoutException("Timed out waiting for advertising ID service connection");
        L10:
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r3, IBinder r4) {
            this._binderQueue.put(r4);     // Catch: InterruptedException -> L4
            return;
        L4:
            DeviceLog.debug("Couldn't put service to binder que");
            Thread.currentThread().interrupt();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r3) {
        }
    }

    static {
    }

    public AdvertisingId() {
        this.advertisingIdentifier = null;
        this.limitedAdvertisingTracking = false;
    }

    private boolean fetchAdvertisingId(Context r7) {
        GoogleAdvertisingServiceConnection r3 = new GoogleAdvertisingServiceConnection(this);
        Intent r4 = new Intent("com.google.android.gms.ads.identifier.service.START");
        r4.setPackage("com.google.android.gms");
        boolean r5 = r7.bindService(r4, r3, 1);     // Catch: Exception -> L5
    L32:
        if (r5 == true) goto L33;
        if (r5 == true) goto L20;
    L29:
        return false;
    L20:
        r7.unbindService(r3);
        goto L29
    L33:
        GoogleAdvertisingInfo r6 = GoogleAdvertisingInfo.GoogleAdvertisingInfoBinder.create(r3.getBinder());     // Catch: Throwable -> L12 Exception -> L14 TimeoutException -> L16
        this.advertisingIdentifier = r6.getId();     // Catch: Throwable -> L12 Exception -> L14 TimeoutException -> L16
        this.limitedAdvertisingTracking = r6.getEnabled(true);     // Catch: Throwable -> L12 Exception -> L14 TimeoutException -> L16
        if (r5 == false) goto L11;
        r7.unbindService(r3);
    L11:
        return true;
    L16:
        e = move-exception;
        DeviceLog.exception("Timed out getting advertising ID service connection", e);     // Catch: Throwable -> L12
        if (r5 == false) goto L29;
    L14:
        e = move-exception;
        DeviceLog.exception("Couldn't get advertising info", e);     // Catch: Throwable -> L12
        if (r5 == false) goto L29;
    L12:
        th = move-exception;
        if (r5 == false) goto L26;
        r7.unbindService(r3);
    L26:
        throw th;
    L5:
        e = move-exception;
        DeviceLog.exception("Couldn't bind to identifier service intent", e);
        r5 = false;
        goto L32
    }

    public static String getAdvertisingTrackingId() {
        return getInstance().advertisingIdentifier;
    }

    private static AdvertisingId getInstance() {
        if (instance != null) goto L6;
        instance = new AdvertisingId();
    L6:
        return instance;
    }

    public static boolean getLimitedAdTracking() {
        return getInstance().limitedAdvertisingTracking;
    }

    public static boolean init(Context r3) {
        return getInstance().fetchAdvertisingId(r3);
    }
}
