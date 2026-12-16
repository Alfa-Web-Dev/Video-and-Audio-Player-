package com.unity3d.services.core.device;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.unity3d.services.core.log.DeviceLog;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(9)
public class OpenAdvertisingId {
    static long BINDER_TIMEOUT_SECONDS = 10;
    private static final String HW_DEVICE_NAME = "HUAWEI";
    private static final String HW_OPEN_ADVERTISING_ID_SERVICE_NAME = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";
    private static OpenAdvertisingId instance;
    private boolean limitedOpenAdTracking;
    private String openAdvertisingIdentifier;

    private interface HWAdvertisingInfo extends IInterface {

        public static abstract class HWAdvertisingInfoBinder extends Binder implements HWAdvertisingInfo {

            private static class HWAdvertisingInfoImplementation implements HWAdvertisingInfo {
                private final IBinder _binder;

                HWAdvertisingInfoImplementation(IBinder r3) {
                    this._binder = r3;
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this._binder;
                }

                @Override // com.unity3d.services.core.device.OpenAdvertisingId.HWAdvertisingInfo
                public boolean getEnabled(boolean r5) throws RemoteException {
                    Parcel r3 = Parcel.obtain();
                    Parcel r4 = Parcel.obtain();
                    r3.writeInterfaceToken(OpenAdvertisingId.HW_OPEN_ADVERTISING_ID_SERVICE_NAME);     // Catch: Throwable -> L8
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

                @Override // com.unity3d.services.core.device.OpenAdvertisingId.HWAdvertisingInfo
                public String getId() throws RemoteException {
                    Parcel r3 = Parcel.obtain();
                    Parcel r4 = Parcel.obtain();
                    r3.writeInterfaceToken(OpenAdvertisingId.HW_OPEN_ADVERTISING_ID_SERVICE_NAME);     // Catch: Throwable -> L6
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

            public HWAdvertisingInfoBinder() {
            }

            public static HWAdvertisingInfo create(IBinder r3) {
                if (r3 != null) goto L5;
                return null;
            L5:
                IInterface r4 = r3.queryLocalInterface(OpenAdvertisingId.HW_OPEN_ADVERTISING_ID_SERVICE_NAME);
                if (r4 == null) goto L12;
                if ((r4 instanceof HWAdvertisingInfo) == false) goto L12;
                return (HWAdvertisingInfo) r4;
            L12:
                return new HWAdvertisingInfoImplementation(r3);
            }

            @Override // android.os.Binder
            public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
                if (r4 != 1) goto L5;
                r5.enforceInterface(OpenAdvertisingId.HW_OPEN_ADVERTISING_ID_SERVICE_NAME);
                String r8 = getId();
                r6.writeNoException();
                r6.writeString(r8);
                return true;
            L5:
                if (r4 != 2) goto L7;
                r5.enforceInterface(OpenAdvertisingId.HW_OPEN_ADVERTISING_ID_SERVICE_NAME);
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

    class HWAdvertisingServiceConnection implements ServiceConnection {
        private final BlockingQueue<IBinder> _binderQueue;
        boolean _consumed;
        final /* synthetic */ OpenAdvertisingId this$0;

        HWAdvertisingServiceConnection(OpenAdvertisingId r3) {
            this.this$0 = r3;
            this._consumed = false;
            this._binderQueue = new LinkedBlockingQueue();
        }

        public IBinder getBinder() throws InterruptedException, TimeoutException {
            if (this._consumed == true) goto L10;
            this._consumed = true;
            IBinder r3 = this._binderQueue.poll(OpenAdvertisingId.BINDER_TIMEOUT_SECONDS, TimeUnit.SECONDS);
            if (r3 == null) goto L8;
            return r3;
        L8:
            throw new TimeoutException("Timed out waiting for Huawei OAID service connection");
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

    public OpenAdvertisingId() {
        this.openAdvertisingIdentifier = null;
        this.limitedOpenAdTracking = false;
    }

    private boolean fetchOAId(Context r6) {
        HWAdvertisingServiceConnection r3 = new HWAdvertisingServiceConnection(this);
        Intent r4 = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        r4.setPackage("com.huawei.hwid");
        if (r6.bindService(r4, r3, 1) == true) goto L26;
        return false;
    L26:
        HWAdvertisingInfo r5 = HWAdvertisingInfo.HWAdvertisingInfoBinder.create(r3.getBinder());     // Catch: Throwable -> L9 Exception -> L11 TimeoutException -> L13
        this.openAdvertisingIdentifier = r5.getId();     // Catch: Throwable -> L9 Exception -> L11 TimeoutException -> L13
        this.limitedOpenAdTracking = r5.getEnabled(true);     // Catch: Throwable -> L9 Exception -> L11 TimeoutException -> L13
        r6.unbindService(r3);
        return true;
    L13:
        e = move-exception;
        DeviceLog.exception("Timed out getting Huawei OAID service connection", e);     // Catch: Throwable -> L9
    L16:
        r6.unbindService(r3);
        return false;
    L11:
        e = move-exception;
        DeviceLog.exception("Couldn't get openAdvertising info", e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        r6.unbindService(r3);
        throw th;
    L22:
        e = move-exception;
        DeviceLog.exception("Couldn't bind to identifier service intent", e);
        return false;
    }

    private static OpenAdvertisingId getInstance() {
        if (instance != null) goto L6;
        instance = new OpenAdvertisingId();
    L6:
        return instance;
    }

    public static boolean getLimitedOpenAdTracking() {
        return getInstance().limitedOpenAdTracking;
    }

    public static String getOpenAdvertisingTrackingId() {
        return getInstance().openAdvertisingIdentifier;
    }

    public static boolean init(Context r3) {
        if (Build.MANUFACTURER.toUpperCase(Locale.ROOT).equals(HW_DEVICE_NAME) == true) goto L5;
        return false;
    L5:
        return getInstance().fetchOAId(r3);
    }
}
