package androidx.media3.common;

import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class BundleListRetriever extends Binder {
    private static final int REPLY_BREAK = 2;
    private static final int REPLY_CONTINUE = 1;
    private static final int REPLY_END_OF_LIST = 0;
    private static final int SUGGESTED_MAX_IPC_SIZE = 0;
    private final ImmutableList<Bundle> list;

    static {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        int r3 = j.a();
    L6:
        SUGGESTED_MAX_IPC_SIZE = r3;
        return;
    L5:
        r3 = 65536;
        goto L6
    }

    public BundleListRetriever(List<Bundle> r3) {
        this.list = ImmutableList.y(r3);
    }

    public static ImmutableList<Bundle> getList(IBinder r3) {
        if ((r3 instanceof BundleListRetriever) == false) goto L7;
        return ((BundleListRetriever) r3).list;
    L7:
        return getListFromRemoteBinder(r3);
    }

    @VisibleForTesting
    static ImmutableList<Bundle> getListFromRemoteBinder(IBinder r7) {
        ImmutableList.Builder r3 = ImmutableList.u();
        int r4 = 0;
        int r5 = 1;
    L3:
        if (r5 == 0) goto L20;
        Parcel r6 = Parcel.obtain();
        Parcel r8 = Parcel.obtain();
        r6.writeInt(r4);     // Catch: Throwable -> L11
        r7.transact(1, r6, r8, 0);     // Catch: Throwable -> L11 RemoteException -> L14
    L7:
        int r9 = r8.readInt();     // Catch: Throwable -> L11
        if (r9 != 1) goto L13;
        r3.i((Bundle) Preconditions.t(r8.readBundle()));     // Catch: Throwable -> L11
        r4 = r4 + 1;
        goto L7
    L13:
        r8.recycle();
        r6.recycle();
        r5 = r9;
        goto L3
    L14:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        r8.recycle();
        r6.recycle();
        throw th;
    L20:
        return r3.m();
    }

    @Override // android.os.Binder
    protected boolean onTransact(int r4, Parcel r5, @Nullable Parcel r6, int r7) throws RemoteException {
        if (r4 != 1) goto L5;
        int r8 = 0;
        if (r6 != null) goto L9;
        return false;
    L9:
        int r9 = this.list.size();
        int r10 = r5.readInt();
    L10:
        if (r10 >= r9) goto L14;
        if (r6.dataSize() >= SUGGESTED_MAX_IPC_SIZE) goto L14;
        r6.writeInt(1);
        r6.writeBundle(this.list.get(r10));
        r10 = r10 + 1;
    L14:
        if (r10 >= r9) goto L16;
        r8 = 2;
    L16:
        r6.writeInt(r8);
        return true;
    L5:
        return super.onTransact(r4, r5, r6, r7);
    }
}
