package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalBroadcastManager {
    private static final boolean DEBUG = false;
    static final int MSG_EXEC_PENDING_BROADCASTS = 1;
    private static final String TAG = "LocalBroadcastManager";
    private static LocalBroadcastManager mInstance;
    private static final Object mLock = null;
    private final HashMap<String, ArrayList<ReceiverRecord>> mActions;
    private final Context mAppContext;
    private final Handler mHandler;
    private final ArrayList<BroadcastRecord> mPendingBroadcasts;
    private final HashMap<BroadcastReceiver, ArrayList<ReceiverRecord>> mReceivers;

    private static final class BroadcastRecord {
        final Intent intent;
        final ArrayList<ReceiverRecord> receivers;

        BroadcastRecord(Intent r3, ArrayList<ReceiverRecord> r4) {
            this.intent = r3;
            this.receivers = r4;
        }
    }

    private static final class ReceiverRecord {
        boolean broadcasting;
        boolean dead;
        final IntentFilter filter;
        final BroadcastReceiver receiver;

        ReceiverRecord(IntentFilter r3, BroadcastReceiver r4) {
            this.filter = r3;
            this.receiver = r4;
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder(128);
            r3.append("Receiver{");
            r3.append(this.receiver);
            r3.append(" filter=");
            r3.append(this.filter);
            if (this.dead == false) goto L5;
            r3.append(" DEAD");
        L5:
            r3.append("}");
            return r3.toString();
        }
    }

    static {
        mLock = new Object();
    }

    private LocalBroadcastManager(Context r3) {
        this.mReceivers = new HashMap();
        this.mActions = new HashMap();
        this.mPendingBroadcasts = new ArrayList();
        this.mAppContext = r3;
        final Looper r4 = r3.getMainLooper();
        this.mHandler = new AnonymousClass1(this, r4);
    }

    @NonNull
    public static LocalBroadcastManager getInstance(@NonNull Context r3) {
        Object r4 = mLock;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L9;
        mInstance = new LocalBroadcastManager(r3.getApplicationContext());     // Catch: Throwable -> L7
    L9:
        LocalBroadcastManager r5 = mInstance;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    }

    void executePendingBroadcasts() {
    L2:
        HashMap<BroadcastReceiver, ArrayList<ReceiverRecord>> r3 = this.mReceivers;
        monitor-enter(r3);
        int r4 = this.mPendingBroadcasts.size();     // Catch: Throwable -> L8
        if (r4 <= 0) goto L6;
        BroadcastRecord[] r5 = new BroadcastRecord[r4];     // Catch: Throwable -> L8
        this.mPendingBroadcasts.toArray(r5);     // Catch: Throwable -> L8
        this.mPendingBroadcasts.clear();     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        int r6 = 0;
    L13:
        if (r6 >= r4) goto L2;
        BroadcastRecord r7 = r5[r6];
        int r8 = r7.receivers.size();
        int r9 = 0;
    L15:
        if (r9 >= r8) goto L20;
        ReceiverRecord r10 = r7.receivers.get(r9);
        if (r10.dead == true) goto L19;
        r10.receiver.onReceive(this.mAppContext, r7.intent);
    L19:
        r9 = r9 + 1;
        goto L15
    L20:
        r6 = r6 + 1;
        goto L13
    L6:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void registerReceiver(@NonNull BroadcastReceiver r7, @NonNull IntentFilter r8) {
        HashMap<BroadcastReceiver, ArrayList<ReceiverRecord>> r3 = this.mReceivers;
        monitor-enter(r3);
        ReceiverRecord r4 = new ReceiverRecord(r8, r7);     // Catch: Throwable -> L7
        ArrayList<ReceiverRecord> r5 = this.mReceivers.get(r7);     // Catch: Throwable -> L7
        if (r5 != null) goto L9;
        r5 = new ArrayList(1);     // Catch: Throwable -> L7
        this.mReceivers.put(r7, r5);     // Catch: Throwable -> L7
    L9:
        r5.add(r4);     // Catch: Throwable -> L7
        int r9 = 0;
    L11:
        if (r9 >= r8.countActions()) goto L16;
        String r6 = r8.getAction(r9);     // Catch: Throwable -> L7
        ArrayList<ReceiverRecord> r10 = this.mActions.get(r6);     // Catch: Throwable -> L7
        if (r10 != null) goto L15;
        r10 = new ArrayList(1);     // Catch: Throwable -> L7
        this.mActions.put(r6, r10);     // Catch: Throwable -> L7
    L15:
        r10.add(r4);     // Catch: Throwable -> L7
        r9 = r9 + 1;     // Catch: Throwable -> L7
        goto L11
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean sendBroadcast(@NonNull Intent r19) {
        HashMap<BroadcastReceiver, ArrayList<ReceiverRecord>> r3 = this.mReceivers;
        monitor-enter(r3);
        String r4 = r19.getAction();     // Catch: Throwable -> L10
        String r5 = r19.resolveTypeIfNeeded(this.mAppContext.getContentResolver());     // Catch: Throwable -> L10
        Uri r7 = r19.getData();     // Catch: Throwable -> L10
        String r6 = r19.getScheme();     // Catch: Throwable -> L10
        Set<String> r8 = r19.getCategories();     // Catch: Throwable -> L10
        if ((r19.getFlags() & 8) == 0) goto L7;
        boolean r12 = true;
    L8:
        if (r12 == false) goto L12;
        Log.v(TAG, "Resolving type " + r5 + " scheme " + r6 + " of intent " + r19);     // Catch: Throwable -> L10
    L12:
        ArrayList<ReceiverRecord> r13 = this.mActions.get(r19.getAction());     // Catch: Throwable -> L10
        if (r13 == null) goto L62;
        if (r12 == false) goto L16;
        Log.v(TAG, "Action list: " + r13);     // Catch: Throwable -> L10
    L16:
        ArrayList r14 = null;
        int r15 = 0;
    L18:
        if (r15 >= r13.size()) goto L52;
        ReceiverRecord r9 = r13.get(r15);     // Catch: Throwable -> L10
        if (r12 == false) goto L23;
        Log.v(TAG, "Matching against filter " + r9.filter);     // Catch: Throwable -> L10
    L23:
        if (r9.broadcasting == false) goto L27;
        if (r12 == false) goto L26;
        Log.v(TAG, "  Filter's target already added");     // Catch: Throwable -> L10
    L26:
        r4 = r4;
    L51:
        r15 = r15 + 1;     // Catch: Throwable -> L10
        r4 = r4;
        goto L18
    L27:
        int r10 = r9.filter.match(r4, r5, r6, r7, r8, TAG);     // Catch: Throwable -> L10
        if (r10 < 0) goto L35;
        if (r12 == false) goto L32;
        Log.v(TAG, "  Filter matched!  match=0x" + Integer.toHexString(r10));     // Catch: Throwable -> L10
    L32:
        if (r14 != null) goto L34;
        r14 = new ArrayList();     // Catch: Throwable -> L10
    L34:
        r14.add(r9);     // Catch: Throwable -> L10
        r9.broadcasting = true;     // Catch: Throwable -> L10
        goto L51
    L35:
        r4 = r4;
        if (r12 == false) goto L51;
        if (r10 != (-4)) goto L40;
        String r11 = "category";
    L50:
        Log.v(TAG, "  Filter did not match: " + r11);     // Catch: Throwable -> L10
        goto L51
    L40:
        if (r10 != (-3)) goto L42;
        r11 = "action";
        goto L50
    L42:
        if (r10 != (-2)) goto L44;
        r11 = "data";
        goto L50
    L44:
        if (r10 == (-1)) goto L46;
        r11 = "unknown reason";
        goto L50
    L46:
        r11 = "type";
        goto L50
    L52:
        if (r14 == null) goto L62;
        int r16 = 0;
    L55:
        if (r16 >= r14.size()) goto L57;
        ((ReceiverRecord) r14.get(r16)).broadcasting = false;     // Catch: Throwable -> L10
        r16 = r16 + 1;     // Catch: Throwable -> L10
        goto L55
    L57:
        this.mPendingBroadcasts.add(new BroadcastRecord(r19, r14));     // Catch: Throwable -> L10
        if (this.mHandler.hasMessages(1) == true) goto L60;
        this.mHandler.sendEmptyMessage(1);     // Catch: Throwable -> L10
    L60:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return true;
    L62:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return false;
    L7:
        r12 = false;
    L10:
        th = move-exception;
        throw th;
    }

    public void sendBroadcastSync(@NonNull Intent r3) {
        if (sendBroadcast(r3) == false) goto L6;
        executePendingBroadcasts();
        return;
    }

    public void unregisterReceiver(@NonNull BroadcastReceiver r12) {
        HashMap<BroadcastReceiver, ArrayList<ReceiverRecord>> r3 = this.mReceivers;
        monitor-enter(r3);
        ArrayList<ReceiverRecord> r4 = this.mReceivers.remove(r12);     // Catch: Throwable -> L8
        if (r4 != null) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        int r5 = r4.size() - 1;     // Catch: Throwable -> L8
    L11:
        if (r5 < 0) goto L28;
        ReceiverRecord r6 = r4.get(r5);     // Catch: Throwable -> L8
        r6.dead = true;     // Catch: Throwable -> L8
        int r7 = 0;
    L14:
        if (r7 >= r6.filter.countActions()) goto L27;
        String r8 = r6.filter.getAction(r7);     // Catch: Throwable -> L8
        ArrayList<ReceiverRecord> r9 = this.mActions.get(r8);     // Catch: Throwable -> L8
        if (r9 == null) goto L26;
        int r10 = r9.size() - 1;     // Catch: Throwable -> L8
    L18:
        if (r10 < 0) goto L24;
        ReceiverRecord r11 = r9.get(r10);     // Catch: Throwable -> L8
        if (r11.receiver != r12) goto L22;
        r11.dead = true;     // Catch: Throwable -> L8
        r9.remove(r10);     // Catch: Throwable -> L8
    L22:
        r10 = r10 - 1;     // Catch: Throwable -> L8
        goto L18
    L24:
        if (r9.size() > 0) goto L26;
        this.mActions.remove(r8);     // Catch: Throwable -> L8
    L26:
        r7 = r7 + 1;     // Catch: Throwable -> L8
        goto L14
    L27:
        r5 = r5 - 1;     // Catch: Throwable -> L8
        goto L11
    L28:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
