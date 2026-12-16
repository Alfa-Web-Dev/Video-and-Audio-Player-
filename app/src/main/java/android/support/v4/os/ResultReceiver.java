package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = null;
    final Handler mHandler;
    final boolean mLocal;
    IResultReceiver mReceiver;

    class MyResultReceiver extends IResultReceiver.Stub {
        final /* synthetic */ ResultReceiver this$0;

        MyResultReceiver(ResultReceiver r3) {
            this.this$0 = r3;
        }

        @Override // android.support.v4.os.IResultReceiver
        public void send(int r4, Bundle r5) {
            ResultReceiver r3 = this.this$0;
            Handler r6 = r3.mHandler;
            if (r6 == null) goto L6;
            r6.post(new MyRunnable(r3, r4, r5));
            return;
        L6:
            r3.onReceiveResult(r4, r5);
        }
    }

    class MyRunnable implements Runnable {
        final int mResultCode;
        final Bundle mResultData;
        final /* synthetic */ ResultReceiver this$0;

        MyRunnable(ResultReceiver r3, int r4, Bundle r5) {
            this.this$0 = r3;
            this.mResultCode = r4;
            this.mResultData = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.onReceiveResult(this.mResultCode, this.mResultData);
        }
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    public ResultReceiver(Handler r3) {
        this.mLocal = true;
        this.mHandler = r3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected void onReceiveResult(int r3, Bundle r4) {
    }

    public void send(int r3, Bundle r4) {
        if (this.mLocal == false) goto L10;
        Handler r5 = this.mHandler;
        if (r5 == null) goto L8;
        r5.post(new MyRunnable(this, r3, r4));
        return;
    L8:
        onReceiveResult(r3, r4);
        return;
    L10:
        IResultReceiver r6 = this.mReceiver;
        if (r6 == null) goto L17;
        r6.send(r3, r4);     // Catch: RemoteException -> L14
        return;
    L18:
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.mReceiver != null) goto L8;
        this.mReceiver = new MyResultReceiver(this);     // Catch: Throwable -> L6
    L8:
        r3.writeStrongBinder(this.mReceiver.asBinder());     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
    }

    ResultReceiver(Parcel r3) {
        this.mLocal = false;
        this.mHandler = null;
        this.mReceiver = IResultReceiver.Stub.asInterface(r3.readStrongBinder());
    }
}
