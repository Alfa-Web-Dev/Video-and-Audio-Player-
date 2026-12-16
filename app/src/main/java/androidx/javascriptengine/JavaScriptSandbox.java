package androidx.javascriptengine;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.content.ContextCompat;
import androidx.core.content.pm.PackageInfoCompat;
import androidx.javascriptengine.common.Utils;
import androidx.media3.common.C;
import com.google.common.util.concurrent.ListenableFuture;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;
import org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate;
import org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolateClient;
import org.chromium.android_webview.js_sandbox.common.IJsSandboxService;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class JavaScriptSandbox implements AutoCloseable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String JS_FEATURE_CONSOLE_MESSAGING = "JS_FEATURE_CONSOLE_MESSAGING";
    public static final String JS_FEATURE_EVALUATE_FROM_FD = "JS_FEATURE_EVALUATE_FROM_FD";
    public static final String JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT = "JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT";
    static final String JS_FEATURE_ISOLATE_CLIENT = "JS_FEATURE_ISOLATE_CLIENT";
    public static final String JS_FEATURE_ISOLATE_MAX_HEAP_SIZE = "JS_FEATURE_ISOLATE_MAX_HEAP_SIZE";
    public static final String JS_FEATURE_ISOLATE_TERMINATION = "JS_FEATURE_ISOLATE_TERMINATION";
    public static final String JS_FEATURE_MESSAGE_PORTS = "JS_FEATURE_MESSAGE_PORTS";
    public static final String JS_FEATURE_PROMISE_RETURN = "JS_FEATURE_PROMISE_RETURN";
    public static final String JS_FEATURE_PROVIDE_CONSUME_ARRAY_BUFFER = "JS_FEATURE_PROVIDE_CONSUME_ARRAY_BUFFER";
    public static final String JS_FEATURE_WASM_COMPILATION = "JS_FEATURE_WASM_COMPILATION";
    private static final String JS_SANDBOX_SERVICE_NAME = "org.chromium.android_webview.js_sandbox.service.JsSandboxService0";
    private static final String TAG = "JavaScriptSandbox";
    static final AtomicBoolean sIsReadyToConnect = null;

    @GuardedBy
    private Set<JavaScriptIsolate> mActiveIsolateSet;
    private final HashSet<String> mClientSideFeatureSet;
    private final AtomicReference<ConnectionSetup> mConnection;
    private final Context mContext;
    private final CloseGuardHelper mGuard;

    @GuardedBy
    private final IJsSandboxService mJsSandboxService;
    private final Object mLock;

    @GuardedBy
    private State mState;
    final ExecutorService mThreadPoolTaskExecutor;

    static class ConnectionSetup implements ServiceConnection {
        private CallbackToFutureAdapter.Completer<JavaScriptSandbox> mCompleter;
        private final Context mContext;
        private JavaScriptSandbox mJsSandbox;

        ConnectionSetup(Context r3, CallbackToFutureAdapter.Completer<JavaScriptSandbox> r4) {
            this.mContext = r3;
            this.mCompleter = r4;
        }

        private void runShutdownTasks(Exception r3) {
            if (this.mJsSandbox == null) goto L5;
            Log.e(JavaScriptSandbox.TAG, "Sandbox has died", r3);
            this.mJsSandbox.killImmediatelyOnThread();
        L6:
            CallbackToFutureAdapter.Completer<JavaScriptSandbox> r4 = this.mCompleter;
            if (r4 == null) goto L9;
            r4.setException(r3);
        L9:
            this.mCompleter = null;
            return;
        L5:
            this.mContext.unbindService(this);
            JavaScriptSandbox.sIsReadyToConnect.set(true);
            goto L6
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName r3) {
            runShutdownTasks(new RuntimeException("JavaScriptSandbox internal error: onBindingDied()"));
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName r3) {
            runShutdownTasks(new RuntimeException("JavaScriptSandbox internal error: onNullBinding()"));
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r3, IBinder r4) {
            if (this.mCompleter != null) goto L5;
            return;
        L5:
            IJsSandboxService r5 = IJsSandboxService.Stub.N(r4);
            JavaScriptSandbox r6 = new JavaScriptSandbox(this.mContext, this, r5);     // Catch: RuntimeException -> L9 RemoteException -> L11 DeadObjectException -> L13
            this.mJsSandbox = r6;     // Catch: RuntimeException -> L9 RemoteException -> L11 DeadObjectException -> L13
            this.mCompleter.set(r6);
            this.mCompleter = null;
            return;
        L13:
            e = move-exception;
            runShutdownTasks(e);
            return;
        L11:
            e = e;
        L15:
            runShutdownTasks(e);
            throw Utils.exceptionToRuntimeException(e);
        L9:
            e = e;
            goto L15
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r3) {
            runShutdownTasks(new RuntimeException("JavaScriptSandbox internal error: onServiceDisconnected()"));
        }
    }

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface JsSandboxFeature {
    }

    private static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State ALIVE = null;
        public static final State CLOSED = null;
        public static final State DEAD = null;

        private static /* synthetic */ State[] $values() {
            return new State[]{ALIVE, DEAD, CLOSED};
        }

        static {
            ALIVE = new State("ALIVE", 0);
            DEAD = new State("DEAD", 1);
            CLOSED = new State("CLOSED", 2);
            $VALUES = $values();
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    static {
        sIsReadyToConnect = new AtomicBoolean(true);
    }

    JavaScriptSandbox(Context r3, ConnectionSetup r4, IJsSandboxService r5) throws RemoteException {
        this.mLock = new Object();
        CloseGuardHelper r6 = CloseGuardHelper.create();
        this.mGuard = r6;
        this.mThreadPoolTaskExecutor = Executors.newCachedThreadPool(new AnonymousClass1(this));
        this.mContext = r3;
        this.mConnection = new AtomicReference(r4);
        this.mJsSandboxService = r5;
        this.mClientSideFeatureSet = buildClientSideFeatureSet(r5.getSupportedFeatures());
        this.mActiveIsolateSet = new HashSet();
        this.mState = State.ALIVE;
        r6.open(CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
    }

    public static /* synthetic */ Object a(final Context r4, Intent r5, int r6, CallbackToFutureAdapter.Completer r7) {
        final ConnectionSetup r3 = new ConnectionSetup(r4, r7);
        AtomicBoolean r8 = sIsReadyToConnect;
        if (r8.compareAndSet(true, false) == true) goto L16;
        r7.setException(new IllegalStateException("Binding to already bound service"));
        return "JavaScriptSandbox Future";
    L16:
    L7:
        e = move-exception;
        r4.unbindService(r3);
        sIsReadyToConnect.set(true);
        r7.setException(e);
        return "JavaScriptSandbox Future";
    L5:
        if (r4.bindService(r5, r3, r6) == false) goto L9;
        r7.addCancellationListener(new q(r4, r3), ContextCompat.getMainExecutor(r4));     // Catch: SecurityException -> L7
    L15:
        return "JavaScriptSandbox Future";
    L9:
        r4.unbindService(r3);     // Catch: SecurityException -> L7
        r8.set(true);     // Catch: SecurityException -> L7
        r7.setException(new RuntimeException("bindService() returned false " + r5));     // Catch: SecurityException -> L7
        goto L15
    }

    public static /* synthetic */ void b(Context r3, ConnectionSetup r4) {
        r3.unbindService(r4);
    }

    private static ListenableFuture<JavaScriptSandbox> bindToServiceWithCallback(final Context r3, ComponentName r4, final int r5) {
        final Intent r6 = new Intent();
        r6.setComponent(r4);
        return CallbackToFutureAdapter.getFuture(new o(r3, r6, r5));
    }

    private HashSet<String> buildClientSideFeatureSet(List<String> r3) {
        HashSet<String> r4 = new HashSet();
        if (r3.contains("ISOLATE_TERMINATION") == false) goto L6;
        r4.add(JS_FEATURE_ISOLATE_TERMINATION);
    L6:
        if (r3.contains("WASM_FROM_ARRAY_BUFFER") == false) goto L9;
        r4.add(JS_FEATURE_PROMISE_RETURN);
        r4.add(JS_FEATURE_PROVIDE_CONSUME_ARRAY_BUFFER);
        r4.add(JS_FEATURE_WASM_COMPILATION);
    L9:
        if (r3.contains("ISOLATE_MAX_HEAP_SIZE_LIMIT") == false) goto L12;
        r4.add(JS_FEATURE_ISOLATE_MAX_HEAP_SIZE);
    L12:
        if (r3.contains("EVALUATE_WITHOUT_TRANSACTION_LIMIT") == false) goto L15;
        r4.add(JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT);
    L15:
        if (r3.contains("CONSOLE_MESSAGING") == false) goto L18;
        r4.add(JS_FEATURE_CONSOLE_MESSAGING);
    L18:
        if (r3.contains("ISOLATE_CLIENT") == false) goto L21;
        r4.add(JS_FEATURE_ISOLATE_CLIENT);
    L21:
        if (r3.contains("EVALUATE_FROM_FD") == false) goto L24;
        r4.add(JS_FEATURE_EVALUATE_FROM_FD);
    L24:
        if (r3.contains("MESSAGE_PORTS") == false) goto L26;
        r4.add(JS_FEATURE_MESSAGE_PORTS);
    L26:
        return r4;
    }

    public static ListenableFuture<JavaScriptSandbox> createConnectedInstanceAsync(Context r3) {
        Objects.requireNonNull(r3);
        PackageInfo r4 = n.a();
        if (r4 == null) goto L9;
        if (isSupported() == false) goto L9;
        return bindToServiceWithCallback(r3, new ComponentName(r4.packageName, JS_SANDBOX_SERVICE_NAME), C.RATE_UNSET_INT);
    L9:
        throw new SandboxUnsupportedException("The system does not support JavaScriptSandbox");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public static ListenableFuture<JavaScriptSandbox> createConnectedInstanceForTestingAsync(Context r3) {
        Objects.requireNonNull(r3);
        return bindToServiceWithCallback(r3, new ComponentName(r3, JS_SANDBOX_SERVICE_NAME), 1);
    }

    public static boolean isSupported() {
        PackageInfo r3 = n.a();
        if (r3 != null) goto L6;
        return false;
    L6:
        if (PackageInfoCompat.getLongVersionCode(r3) < 511200000) goto L9;
        return true;
    L9:
        return false;
    }

    private void notifyIsolatesAboutClosure() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        Set<JavaScriptIsolate> r4 = this.mActiveIsolateSet;     // Catch: Throwable -> L11
        this.mActiveIsolateSet = Collections.EMPTY_SET;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        Iterator<JavaScriptIsolate> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        r5.next().maybeSetIsolateDead(new TerminationInfo(2, "sandbox closed"));
        goto L8
    L10:
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private void notifyIsolatesAboutDeath() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        int r4 = 0;
        JavaScriptIsolate[] r5 = (JavaScriptIsolate[]) this.mActiveIsolateSet.toArray(new JavaScriptIsolate[0]);     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L10
        int r6 = r5.length;
    L7:
        if (r4 >= r6) goto L9;
        r5[r4].maybeSetSandboxDead();
        r4 = r4 + 1;
        goto L7
    L9:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        State r4 = this.mState;     // Catch: Throwable -> L8
        State r5 = State.CLOSED;     // Catch: Throwable -> L8
        if (r4 != r5) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        unbindService();     // Catch: Throwable -> L8
        sIsReadyToConnect.set(true);     // Catch: Throwable -> L8
        this.mState = r5;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        notifyIsolatesAboutClosure();
        this.mThreadPoolTaskExecutor.shutdown();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public JavaScriptIsolate createIsolate() {
        return createIsolate(new IsolateStartupParameters());
    }

    IJsSandboxIsolate createIsolateOnService(IsolateStartupParameters r5, IJsSandboxIsolateClient r6) throws RemoteException {
        Object r3 = this.mLock;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (isFeatureSupported(JS_FEATURE_ISOLATE_CLIENT) == false) goto L12;
        IJsSandboxIsolate r7 = this.mJsSandboxService.o(r5.getMaxHeapSizeBytes(), r6);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r7;
    L12:
        if (isFeatureSupported(JS_FEATURE_ISOLATE_MAX_HEAP_SIZE) == false) goto L16;
        IJsSandboxIsolate r8 = this.mJsSandboxService.f(r5.getMaxHeapSizeBytes());     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r8;
    L16:
        IJsSandboxIsolate r9 = this.mJsSandboxService.k();     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r9;
    }

    protected void finalize() throws Throwable {
        this.mGuard.warnIfOpen();     // Catch: Throwable -> L5
        close();     // Catch: Throwable -> L5
        super.finalize();
        return;
    L5:
        th = move-exception;
        super.finalize();
        throw th;
    }

    Executor getMainExecutor() {
        return ContextCompat.getMainExecutor(this.mContext);
    }

    public boolean isFeatureSupported(String r3) {
        Objects.requireNonNull(r3);
        return this.mClientSideFeatureSet.contains(r3);
    }

    void kill() {
        unbindService();
        getMainExecutor().execute(new p(this));
    }

    void killDueToException(Exception r3) {
        if ((r3 instanceof DeadObjectException) == false) goto L5;
        Log.e(TAG, "Sandbox died before or during during remote call", r3);
    L6:
        kill();
        return;
    L5:
        Log.e(TAG, "Killing sandbox due to exception", r3);
        goto L6
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public void killImmediatelyOnThread() {
        Object r3 = this.mLock;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.mState == State.ALIVE) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        this.mState = State.DEAD;     // Catch: Throwable -> L8
        unbindService();     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        notifyIsolatesAboutDeath();
    }

    void removeFromIsolateSet(JavaScriptIsolate r3) {
        Object r4 = this.mLock;
        monitor-enter(r4);
        this.mActiveIsolateSet.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public void unbindService() {
        ConnectionSetup r3 = this.mConnection.getAndSet(null);
        if (r3 == null) goto L6;
        this.mContext.unbindService(r3);
        return;
    }

    public JavaScriptIsolate createIsolate(IsolateStartupParameters r3) {
        Objects.requireNonNull(r3);
        Object r4 = this.mLock;
        monitor-enter(r4);
        int r5 = this.mState.ordinal();     // Catch: Throwable -> L12
        if (r5 != 0) goto L7;
        JavaScriptIsolate r6 = JavaScriptIsolate.create(this, r3);     // Catch: Throwable -> L12 RuntimeException -> L20 RemoteException -> L22 DeadObjectException -> L25
    L27:
        this.mActiveIsolateSet.add(r6);     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return r6;
    L25:
        e = move-exception;
        killDueToException(e);     // Catch: Throwable -> L12
        r6 = JavaScriptIsolate.createDead(this, "sandbox found dead during call to createIsolate");     // Catch: Throwable -> L12
    L22:
        e = e;
    L23:
        killDueToException(e);     // Catch: Throwable -> L12
        throw Utils.exceptionToRuntimeException(e);     // Catch: Throwable -> L12
    L20:
        e = e;
        goto L23
    L7:
        if (r5 != 1) goto L9;
        r6 = JavaScriptIsolate.createDead(this, "sandbox was dead before call to createIsolate");     // Catch: Throwable -> L12
        goto L27
    L9:
        if (r5 == 2) goto L15;
        throw new AssertionError("unreachable");     // Catch: Throwable -> L12
    L15:
        throw new IllegalStateException("Cannot create isolate in closed sandbox");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }
}
