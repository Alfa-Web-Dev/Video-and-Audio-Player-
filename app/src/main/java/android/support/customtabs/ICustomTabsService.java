package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface ICustomTabsService extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements ICustomTabsService {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(String r3, Bundle r4) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(ICustomTabsCallback r3, Uri r4, Bundle r5, List<Bundle> r6) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newAuthTabSession(IAuthTabCallback r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(ICustomTabsCallback r3) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(ICustomTabsCallback r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(ICustomTabsCallback r3, String r4, Bundle r5) throws RemoteException {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public void prefetch(ICustomTabsCallback r3, Uri r4, Bundle r5) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public void prefetchWithMultipleUrls(ICustomTabsCallback r3, List<Uri> r4, Bundle r5) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(ICustomTabsCallback r3, Uri r4, int r5, Bundle r6) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(ICustomTabsCallback r3, Uri r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r3, Uri r4, Bundle r5) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean setEngagementSignalsCallback(ICustomTabsCallback r3, IBinder r4, Bundle r5) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(ICustomTabsCallback r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(ICustomTabsCallback r3, int r4, Uri r5, Bundle r6) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long r3) throws RemoteException {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements ICustomTabsService {
        static final int TRANSACTION_extraCommand = 5;
        static final int TRANSACTION_isEngagementSignalsApiAvailable = 13;
        static final int TRANSACTION_mayLaunchUrl = 4;
        static final int TRANSACTION_newAuthTabSession = 18;
        static final int TRANSACTION_newSession = 3;
        static final int TRANSACTION_newSessionWithExtras = 10;
        static final int TRANSACTION_postMessage = 8;
        static final int TRANSACTION_prefetch = 15;
        static final int TRANSACTION_prefetchWithMultipleUrls = 16;
        static final int TRANSACTION_receiveFile = 12;
        static final int TRANSACTION_requestPostMessageChannel = 7;
        static final int TRANSACTION_requestPostMessageChannelWithExtras = 11;
        static final int TRANSACTION_setEngagementSignalsCallback = 14;
        static final int TRANSACTION_updateVisuals = 6;
        static final int TRANSACTION_validateRelationship = 9;
        static final int TRANSACTION_warmup = 2;

        private static class Proxy implements ICustomTabsService {
            private IBinder mRemote;

            Proxy(IBinder r3) {
                this.mRemote = r3;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public Bundle extraCommand(String r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeString(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(5, r3, r6, 0);     // Catch: Throwable -> L6
                r6.readException();     // Catch: Throwable -> L6
                Bundle r7 = (Bundle) _Parcel.access$000(r6, Bundle.CREATOR);     // Catch: Throwable -> L6
                r6.recycle();
                r3.recycle();
                return r7;
            L6:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            public String getInterfaceDescriptor() {
                return ICustomTabsService.DESCRIPTOR;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r7 = false;
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(13, r3, r6, 0);     // Catch: Throwable -> L8
                r6.readException();     // Catch: Throwable -> L8
                if (r6.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r6.recycle();
                r3.recycle();
                return r7;
            L8:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean mayLaunchUrl(ICustomTabsCallback r4, Uri r5, Bundle r6, List<Bundle> r7) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r8 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r9 = false;
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L8
                _Parcel.access$100(r3, r6, 0);     // Catch: Throwable -> L8
                _Parcel.access$200(r3, r7, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(4, r3, r8, 0);     // Catch: Throwable -> L8
                r8.readException();     // Catch: Throwable -> L8
                if (r8.readInt() == 0) goto L6;
                r9 = true;
            L6:
                r8.recycle();
                r3.recycle();
                return r9;
            L8:
                th = move-exception;
                r8.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean newAuthTabSession(IAuthTabCallback r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r7 = false;
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(18, r3, r6, 0);     // Catch: Throwable -> L8
                r6.readException();     // Catch: Throwable -> L8
                if (r6.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r6.recycle();
                r3.recycle();
                return r7;
            L8:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean newSession(ICustomTabsCallback r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r4 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r5);     // Catch: Throwable -> L8
                boolean r6 = false;
                this.mRemote.transact(3, r3, r4, 0);     // Catch: Throwable -> L8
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

            @Override // android.support.customtabs.ICustomTabsService
            public boolean newSessionWithExtras(ICustomTabsCallback r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r7 = false;
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(10, r3, r6, 0);     // Catch: Throwable -> L8
                r6.readException();     // Catch: Throwable -> L8
                if (r6.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r6.recycle();
                r3.recycle();
                return r7;
            L8:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public int postMessage(ICustomTabsCallback r4, String r5, Bundle r6) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r7 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L6
                r3.writeString(r5);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r6, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(8, r3, r7, 0);     // Catch: Throwable -> L6
                r7.readException();     // Catch: Throwable -> L6
                int r8 = r7.readInt();     // Catch: Throwable -> L6
                r7.recycle();
                r3.recycle();
                return r8;
            L6:
                th = move-exception;
                r7.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public void prefetch(ICustomTabsCallback r4, Uri r5, Bundle r6) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r7 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r6, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(15, r3, r7, 0);     // Catch: Throwable -> L6
                r7.readException();     // Catch: Throwable -> L6
                r7.recycle();
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r7.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public void prefetchWithMultipleUrls(ICustomTabsCallback r4, List<Uri> r5, Bundle r6) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r7 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L6
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L6
                _Parcel.access$200(r3, r5, 0);     // Catch: Throwable -> L6
                _Parcel.access$100(r3, r6, 0);     // Catch: Throwable -> L6
                this.mRemote.transact(16, r3, r7, 0);     // Catch: Throwable -> L6
                r7.readException();     // Catch: Throwable -> L6
                r7.recycle();
                r3.recycle();
                return;
            L6:
                th = move-exception;
                r7.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean receiveFile(ICustomTabsCallback r4, Uri r5, int r6, Bundle r7) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r8 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r9 = false;
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L8
                r3.writeInt(r6);     // Catch: Throwable -> L8
                _Parcel.access$100(r3, r7, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(12, r3, r8, 0);     // Catch: Throwable -> L8
                r8.readException();     // Catch: Throwable -> L8
                if (r8.readInt() == 0) goto L6;
                r9 = true;
            L6:
                r8.recycle();
                r3.recycle();
                return r9;
            L8:
                th = move-exception;
                r8.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean requestPostMessageChannel(ICustomTabsCallback r4, Uri r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r7 = false;
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(7, r3, r6, 0);     // Catch: Throwable -> L8
                r6.readException();     // Catch: Throwable -> L8
                if (r6.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r6.recycle();
                r3.recycle();
                return r7;
            L8:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r4, Uri r5, Bundle r6) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r7 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r8 = false;
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L8
                _Parcel.access$100(r3, r6, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(11, r3, r7, 0);     // Catch: Throwable -> L8
                r7.readException();     // Catch: Throwable -> L8
                if (r7.readInt() == 0) goto L6;
                r8 = true;
            L6:
                r7.recycle();
                r3.recycle();
                return r8;
            L8:
                th = move-exception;
                r7.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean setEngagementSignalsCallback(ICustomTabsCallback r4, IBinder r5, Bundle r6) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r7 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                r3.writeStrongBinder(r5);     // Catch: Throwable -> L8
                boolean r8 = false;
                _Parcel.access$100(r3, r6, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(14, r3, r7, 0);     // Catch: Throwable -> L8
                r7.readException();     // Catch: Throwable -> L8
                if (r7.readInt() == 0) goto L6;
                r8 = true;
            L6:
                r7.recycle();
                r3.recycle();
                return r8;
            L8:
                th = move-exception;
                r7.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean updateVisuals(ICustomTabsCallback r4, Bundle r5) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r6 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r7 = false;
                _Parcel.access$100(r3, r5, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(6, r3, r6, 0);     // Catch: Throwable -> L8
                r6.readException();     // Catch: Throwable -> L8
                if (r6.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r6.recycle();
                r3.recycle();
                return r7;
            L8:
                th = move-exception;
                r6.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean validateRelationship(ICustomTabsCallback r4, int r5, Uri r6, Bundle r7) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r8 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeStrongInterface(r4);     // Catch: Throwable -> L8
                r3.writeInt(r5);     // Catch: Throwable -> L8
                boolean r9 = false;
                _Parcel.access$100(r3, r6, 0);     // Catch: Throwable -> L8
                _Parcel.access$100(r3, r7, 0);     // Catch: Throwable -> L8
                this.mRemote.transact(9, r3, r8, 0);     // Catch: Throwable -> L8
                r8.readException();     // Catch: Throwable -> L8
                if (r8.readInt() == 0) goto L6;
                r9 = true;
            L6:
                r8.recycle();
                r3.recycle();
                return r9;
            L8:
                th = move-exception;
                r8.recycle();
                r3.recycle();
                throw th;
            }

            @Override // android.support.customtabs.ICustomTabsService
            public boolean warmup(long r4) throws RemoteException {
                Parcel r3 = Parcel.obtain();
                Parcel r5 = Parcel.obtain();
                r3.writeInterfaceToken(ICustomTabsService.DESCRIPTOR);     // Catch: Throwable -> L8
                r3.writeLong(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                this.mRemote.transact(2, r3, r5, 0);     // Catch: Throwable -> L8
                r5.readException();     // Catch: Throwable -> L8
                if (r5.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r5.recycle();
                r3.recycle();
                return r6;
            L8:
                th = move-exception;
                r5.recycle();
                r3.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, ICustomTabsService.DESCRIPTOR);
        }

        public static ICustomTabsService asInterface(IBinder r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            IInterface r4 = r3.queryLocalInterface(ICustomTabsService.DESCRIPTOR);
            if (r4 == null) goto L12;
            if ((r4 instanceof ICustomTabsService) == false) goto L12;
            return (ICustomTabsService) r4;
        L12:
            return new Proxy(r3);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r3 = ICustomTabsService.DESCRIPTOR;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r3);
        L8:
            if (r4 != 1598968902) goto L11;
            r6.writeString(r3);
            return true;
        L11:
            switch(r4) {
                case 2: goto L29;
                case 3: goto L28;
                case 4: goto L27;
                case 5: goto L26;
                case 6: goto L25;
                case 7: goto L24;
                case 8: goto L23;
                case 9: goto L22;
                case 10: goto L21;
                case 11: goto L20;
                case 12: goto L19;
                case 13: goto L18;
                case 14: goto L17;
                case 15: goto L16;
                case 16: goto L15;
                case 17: goto L13;
                case 18: goto L14;
                default: goto L13;
            };
        L14:
            boolean r8 = newAuthTabSession(IAuthTabCallback.Stub.asInterface(r5.readStrongBinder()), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r8 ? 1 : 0);
        L30:
            return true;
        L15:
            prefetchWithMultipleUrls(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), r5.createTypedArrayList(Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            goto L30
        L16:
            prefetch(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            goto L30
        L17:
            boolean r9 = setEngagementSignalsCallback(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), r5.readStrongBinder(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r9 ? 1 : 0);
            goto L30
        L18:
            boolean r10 = isEngagementSignalsApiAvailable(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r10 ? 1 : 0);
            goto L30
        L19:
            boolean r11 = receiveFile(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR), r5.readInt(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r11 ? 1 : 0);
            goto L30
        L20:
            boolean r12 = requestPostMessageChannelWithExtras(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r12 ? 1 : 0);
            goto L30
        L21:
            boolean r13 = newSessionWithExtras(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r13 ? 1 : 0);
            goto L30
        L22:
            boolean r14 = validateRelationship(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), r5.readInt(), (Uri) _Parcel.access$000(r5, Uri.CREATOR), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r14 ? 1 : 0);
            goto L30
        L23:
            int r15 = postMessage(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), r5.readString(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r15);
            goto L30
        L24:
            boolean r16 = requestPostMessageChannel(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Uri) _Parcel.access$000(r5, Uri.CREATOR));
            r6.writeNoException();
            r6.writeInt(r16 ? 1 : 0);
            goto L30
        L25:
            boolean r17 = updateVisuals(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            r6.writeInt(r17 ? 1 : 0);
            goto L30
        L26:
            Bundle r18 = extraCommand(r5.readString(), (Bundle) _Parcel.access$000(r5, Bundle.CREATOR));
            r6.writeNoException();
            _Parcel.access$100(r6, r18, 1);
            goto L30
        L27:
            ICustomTabsCallback r19 = ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder());
            Uri r20 = (Uri) _Parcel.access$000(r5, Uri.CREATOR);
            Parcelable.Creator r21 = Bundle.CREATOR;
            boolean r22 = mayLaunchUrl(r19, r20, (Bundle) _Parcel.access$000(r5, r21), r5.createTypedArrayList(r21));
            r6.writeNoException();
            r6.writeInt(r22 ? 1 : 0);
            goto L30
        L28:
            boolean r23 = newSession(ICustomTabsCallback.Stub.asInterface(r5.readStrongBinder()));
            r6.writeNoException();
            r6.writeInt(r23 ? 1 : 0);
            goto L30
        L29:
            boolean r24 = warmup(r5.readLong());
            r6.writeNoException();
            r6.writeInt(r24 ? 1 : 0);
            goto L30
        L13:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    public static class _Parcel {
        public _Parcel() {
        }

        static /* synthetic */ Object access$000(Parcel r3, Parcelable.Creator r4) {
            return readTypedObject(r3, r4);
        }

        static /* synthetic */ void access$100(Parcel r3, Parcelable r4, int r5) {
            writeTypedObject(r3, r4, r5);
        }

        static /* synthetic */ void access$200(Parcel r3, List r4, int r5) {
            writeTypedList(r3, r4, r5);
        }

        private static <T> T readTypedObject(Parcel r3, Parcelable.Creator<T> r4) {
            if (r3.readInt() != 0) goto L5;
            return null;
        L5:
            return r4.createFromParcel(r3);
        }

        private static <T extends Parcelable> void writeTypedList(Parcel r3, List<T> r4, int r5) {
            if (r4 != null) goto L5;
            r3.writeInt(-1);
            return;
        L5:
            int r6 = r4.size();
            r3.writeInt(r6);
            int r7 = 0;
        L6:
            if (r7 >= r6) goto L8;
            writeTypedObject(r3, r4.get(r7), r5);
            r7 = r7 + 1;
            goto L6
        }

        private static <T extends Parcelable> void writeTypedObject(Parcel r3, T r4, int r5) {
            if (r4 == null) goto L5;
            r3.writeInt(1);
            r4.writeToParcel(r3, r5);
            return;
        L5:
            r3.writeInt(0);
        }
    }

    static {
        DESCRIPTOR = "android$support$customtabs$ICustomTabsService".replace('$', '.');
    }

    Bundle extraCommand(String r3, Bundle r4) throws RemoteException;

    boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r3, Bundle r4) throws RemoteException;

    boolean mayLaunchUrl(ICustomTabsCallback r3, Uri r4, Bundle r5, List<Bundle> r6) throws RemoteException;

    boolean newAuthTabSession(IAuthTabCallback r3, Bundle r4) throws RemoteException;

    boolean newSession(ICustomTabsCallback r3) throws RemoteException;

    boolean newSessionWithExtras(ICustomTabsCallback r3, Bundle r4) throws RemoteException;

    int postMessage(ICustomTabsCallback r3, String r4, Bundle r5) throws RemoteException;

    void prefetch(ICustomTabsCallback r3, Uri r4, Bundle r5) throws RemoteException;

    void prefetchWithMultipleUrls(ICustomTabsCallback r3, List<Uri> r4, Bundle r5) throws RemoteException;

    boolean receiveFile(ICustomTabsCallback r3, Uri r4, int r5, Bundle r6) throws RemoteException;

    boolean requestPostMessageChannel(ICustomTabsCallback r3, Uri r4) throws RemoteException;

    boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r3, Uri r4, Bundle r5) throws RemoteException;

    boolean setEngagementSignalsCallback(ICustomTabsCallback r3, IBinder r4, Bundle r5) throws RemoteException;

    boolean updateVisuals(ICustomTabsCallback r3, Bundle r4) throws RemoteException;

    boolean validateRelationship(ICustomTabsCallback r3, int r4, Uri r5, Bundle r6) throws RemoteException;

    boolean warmup(long r3) throws RemoteException;
}
