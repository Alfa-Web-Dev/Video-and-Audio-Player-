package androidx.browser.trusted;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.fragment.app.FragmentTransaction;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class TrustedWebActivityServiceConnectionPool {
    private static final String TAG = "TWAConnectionPool";
    private final Map<Uri, ConnectionHolder> mConnections;
    private final Context mContext;

    static class BindToServiceAsyncTask extends AsyncTask<Void, Void, Exception> {
        private final Context mAppContext;
        private final ConnectionHolder mConnection;
        private final Intent mIntent;

        BindToServiceAsyncTask(Context r3, Intent r4, ConnectionHolder r5) {
            this.mAppContext = r3.getApplicationContext();
            this.mIntent = r4;
            this.mConnection = r5;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Exception doInBackground(Void[] r3) {
            return doInBackground2(r3);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Exception r3) {
            onPostExecute2(r3);
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Exception doInBackground2(Void... r4) {
        L8:
            e = move-exception;
            Log.w(TrustedWebActivityServiceConnectionPool.TAG, "SecurityException while binding.", e);
            return e;
        L3:
            if (this.mAppContext.bindService(this.mIntent, this.mConnection, FragmentTransaction.TRANSIT_FRAGMENT_OPEN) == false) goto L6;
            return null;
        L6:
            this.mAppContext.unbindService(this.mConnection);     // Catch: SecurityException -> L8
            return new IllegalStateException("Could not bind to the service");
        }

        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(Exception r3) {
            if (r3 == null) goto L5;
            this.mConnection.cancel(r3);
            return;
        }
    }

    private TrustedWebActivityServiceConnectionPool(Context r3) {
        this.mConnections = new HashMap();
        this.mContext = r3.getApplicationContext();
    }

    public static /* synthetic */ void a(TrustedWebActivityServiceConnectionPool r3, Uri r4) {
        r3.mConnections.remove(r4);
    }

    public static TrustedWebActivityServiceConnectionPool create(Context r3) {
        return new TrustedWebActivityServiceConnectionPool(r3);
    }

    private Intent createServiceIntent(Context r8, Uri r9, Set<Token> r10, boolean r11) {
        if (r10 != null) goto L5;
    L30:
        return null;
    L5:
        if (r10.size() == 0) goto L30;
        Intent r3 = new Intent();
        r3.setData(r9);
        r3.setAction("android.intent.action.VIEW");
        Iterator<ResolveInfo> r4 = r8.getPackageManager().queryIntentActivities(r3, 65536).iterator();
        String r5 = null;
    L9:
        if (r4.hasNext() == false) goto L17;
        String r6 = r4.next().activityInfo.packageName;
        Iterator<Token> r7 = r10.iterator();
    L12:
        if (r7.hasNext() == false) goto L9;
        if (r7.next().matches(r6, r8.getPackageManager()) == false) goto L12;
        r5 = r6;
        goto L9
    L17:
        if (r5 != null) goto L21;
        if (r11 == false) goto L20;
        Log.w(TAG, "No TWA candidates for " + r9 + " have been registered.");
    L20:
        return null;
    L21:
        Intent r12 = new Intent();
        r12.setPackage(r5);
        r12.setAction(TrustedWebActivityService.ACTION_TRUSTED_WEB_ACTIVITY_SERVICE);
        ResolveInfo r13 = r8.getPackageManager().resolveService(r12, 131072);
        if (r13 != null) goto L26;
        if (r11 == false) goto L25;
        Log.w(TAG, "Could not find TWAService for " + r5);
    L25:
        return null;
    L26:
        if (r11 == false) goto L28;
        Log.i(TAG, "Found " + r13.serviceInfo.name + " to handle request for " + r9);
    L28:
        Intent r14 = new Intent();
        r14.setComponent(new ComponentName(r5, r13.serviceInfo.name));
        return r14;
    }

    @MainThread
    public ListenableFuture<TrustedWebActivityServiceConnection> connect(final Uri r3, Set<Token> r4, Executor r5) {
        ConnectionHolder r6 = this.mConnections.get(r3);
        if (r6 != null) goto L5;
        Intent r7 = createServiceIntent(this.mContext, r3, r4, true);
        if (r7 == null) goto L9;
        ConnectionHolder r8 = new ConnectionHolder(new h(this, r3));
        this.mConnections.put(r3, r8);
        new BindToServiceAsyncTask(this.mContext, r7, r8).executeOnExecutor(r5, new Void[0]);
        return r8.getServiceWrapper();
    L9:
        return FutureUtils.immediateFailedFuture(new IllegalArgumentException("No service exists for scope"));
    L5:
        return r6.getServiceWrapper();
    }

    @MainThread
    public boolean serviceExistsForScope(Uri r4, Set<Token> r5) {
        if (this.mConnections.get(r4) == null) goto L6;
        return true;
    L6:
        if (createServiceIntent(this.mContext, r4, r5, false) == null) goto L8;
        return true;
    L8:
        return false;
    }

    void unbindAllConnections() {
        Iterator<ConnectionHolder> r3 = this.mConnections.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ConnectionHolder r4 = r3.next();
        this.mContext.unbindService(r4);
        goto L4
    L6:
        this.mConnections.clear();
    }
}
