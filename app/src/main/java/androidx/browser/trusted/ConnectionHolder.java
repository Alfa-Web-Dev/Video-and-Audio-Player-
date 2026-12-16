package androidx.browser.trusted;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.annotation.MainThread;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ConnectionHolder implements ServiceConnection {
    private static final int STATE_AWAITING_CONNECTION = 0;
    private static final int STATE_CANCELLED = 3;
    private static final int STATE_CONNECTED = 1;
    private static final int STATE_DISCONNECTED = 2;
    private Exception mCancellationException;
    private final Runnable mCloseRunnable;
    private List<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> mCompleters;
    private TrustedWebActivityServiceConnection mService;
    private int mState;
    private final WrapperFactory mWrapperFactory;

    static class WrapperFactory {
        WrapperFactory() {
        }

        TrustedWebActivityServiceConnection create(ComponentName r3, IBinder r4) {
            return new TrustedWebActivityServiceConnection(ITrustedWebActivityService.Stub.asInterface(r4), r3);
        }
    }

    @MainThread
    ConnectionHolder(Runnable r3) {
        this(r3, new WrapperFactory());
    }

    public static /* synthetic */ Object a(ConnectionHolder r3, CallbackToFutureAdapter.Completer r4) {
        int r5 = r3.mState;
        if (r5 != 0) goto L5;
        r3.mCompleters.add(r4);
    L23:
        return "ConnectionHolder, state = " + r3.mState;
    L5:
        if (r5 != 1) goto L7;
        TrustedWebActivityServiceConnection r6 = r3.mService;
        if (r6 == null) goto L20;
        r4.set(r6);
        goto L23
    L20:
        throw new IllegalStateException("ConnectionHolder state is incorrect.");
    L7:
        if (r5 == 2) goto L15;
        if (r5 == 3) goto L13;
        throw new IllegalStateException("Connection state is invalid");
    L13:
        throw r3.mCancellationException;
    L15:
        throw new IllegalStateException("Service has been disconnected.");
    }

    @MainThread
    public void cancel(Exception r3) {
        Iterator<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> r4 = this.mCompleters.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().setException(r3);
        goto L4
    L6:
        this.mCompleters.clear();
        this.mCloseRunnable.run();
        this.mState = 3;
        this.mCancellationException = r3;
    }

    @MainThread
    public ListenableFuture<TrustedWebActivityServiceConnection> getServiceWrapper() {
        return CallbackToFutureAdapter.getFuture(new a(this));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public void onServiceConnected(ComponentName r3, IBinder r4) {
        this.mService = this.mWrapperFactory.create(r3, r4);
        Iterator<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> r5 = this.mCompleters.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().set(this.mService);
        goto L4
    L6:
        this.mCompleters.clear();
        this.mState = 1;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public void onServiceDisconnected(ComponentName r3) {
        this.mService = null;
        this.mCloseRunnable.run();
        this.mState = 2;
    }

    @MainThread
    ConnectionHolder(Runnable r3, WrapperFactory r4) {
        this.mState = 0;
        this.mCompleters = new ArrayList();
        this.mCloseRunnable = r3;
        this.mWrapperFactory = r4;
    }
}
