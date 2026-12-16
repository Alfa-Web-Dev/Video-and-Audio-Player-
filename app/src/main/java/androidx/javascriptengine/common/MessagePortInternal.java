package androidx.javascriptengine.common;

import android.content.res.AssetFileDescriptor;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.common.util.concurrent.MoreExecutors;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.android_webview.js_sandbox.common.IMessagePort;

/* JADX INFO: loaded from: classes.dex */
public final class MessagePortInternal {
    private static final int MAX_BINDER_ARRAY_BUFFER_SIZE = 65535;
    private static final int MAX_BINDER_STRING_LENGTH = 32767;
    public IBinder.DeathRecipient mDeathRecipient;
    public final ExecutorService mIoExecutor;
    public final MessagePortIpcClient mLocalIMessagePort;
    private final int mMaxMessageSize;
    public MessagePortClient mMessagePortClient;
    public final AtomicReference<IMessagePort> mRemoteIMessagePort;

    public interface MessagePortClient {
        void onArrayBuffer(byte[] r3);

        void onString(String r3);
    }

    private final class MessagePortIpcClient extends IMessagePort.Stub {
        final /* synthetic */ MessagePortInternal this$0;

        MessagePortIpcClient(MessagePortInternal r3) {
            this.this$0 = r3;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void close() {
            MessagePortInternal.access$100(this.this$0);
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void sendArrayBuffer(byte[] r4) {
            Objects.requireNonNull(r4);
            if (this.this$0.mRemoteIMessagePort.get() != null) goto L5;
            return;
        L5:
            long r3 = Binder.clearCallingIdentity();
            this.this$0.mMessagePortClient.onArrayBuffer(r4);     // Catch: Throwable -> L9
            Binder.restoreCallingIdentity(r3);
            return;
        L9:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v12, types: [long] */
        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void sendArrayBufferOverFd(AssetFileDescriptor r9) {
            Objects.requireNonNull(r9);
            long r3 = r9.getLength();     // Catch: Throwable -> L26
            if (r3 < 0) goto L45;
            if (r3 > MessagePortInternal.access$000(this.this$0)) goto L43;
            long r4 = this.this$0.mRemoteIMessagePort.get();     // Catch: Throwable -> L26
            if (r4 != 0) goto L49;
            Utils.closeQuietly(r9);
            return;
        L49:
            r4 = Binder.clearCallingIdentity();     // Catch: Throwable -> L26
            FileInputStream r5 = r9.createInputStream();     // Catch: Throwable -> L20 IOException -> L22
            int r6 = (int) r3;
            byte[] r7 = new byte[r6];     // Catch: Throwable -> L28
            int r8 = Utils.readNBytes(r5, r7, 0, r6);     // Catch: Throwable -> L28
            if (r8 != r6) goto L31;
            this.this$0.mMessagePortClient.onArrayBuffer(r7);     // Catch: Throwable -> L28
            if (r5 == null) goto L24;
            r5.close();     // Catch: Throwable -> L20 IOException -> L22
        L24:
            Binder.restoreCallingIdentity(r4);     // Catch: Throwable -> L26
            return;
        L31:
            throw new EOFException("Incomplete data read from file descriptor. Expected " + r6 + " bytes, but got " + r8);     // Catch: Throwable -> L28
        L28:
            th = move-exception;
            if (r5 != null) goto L50;
        L37:
            throw th;     // Catch: Throwable -> L20 IOException -> L22
        L50:
            r5.close();     // Catch: Throwable -> L35
        L35:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L20 IOException -> L22
        L22:
            e = move-exception;
            throw new RuntimeException(e);     // Catch: Throwable -> L20
        L20:
            th = move-exception;
            Binder.restoreCallingIdentity(r4);     // Catch: Throwable -> L26
            throw th;     // Catch: Throwable -> L26
        L43:
            throw new IllegalArgumentException("arrayBuffer is too large: " + r3);     // Catch: Throwable -> L26
        L45:
            throw new IllegalArgumentException("arrayBuffer has invalid length: " + r3);     // Catch: Throwable -> L26
        L26:
            th = move-exception;
            Utils.closeQuietly(r9);
            throw th;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void sendString(String r4) {
            Objects.requireNonNull(r4);
            if (this.this$0.mRemoteIMessagePort.get() != null) goto L5;
            return;
        L5:
            long r3 = Binder.clearCallingIdentity();
            this.this$0.mMessagePortClient.onString(r4);     // Catch: Throwable -> L9
            Binder.restoreCallingIdentity(r3);
            return;
        L9:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        }

        @Override // org.chromium.android_webview.js_sandbox.common.IMessagePort
        public void sendStringOverFd(AssetFileDescriptor r9) {
            Objects.requireNonNull(r9);
            long r3 = r9.getLength();     // Catch: Throwable -> L26
            if (r3 < 0) goto L45;
            if (r3 > MessagePortInternal.access$000(this.this$0)) goto L43;
            if (this.this$0.mRemoteIMessagePort.get() != null) goto L11;
            Utils.closeQuietly(r9);
            return;
        L11:
            long r4 = Binder.clearCallingIdentity();     // Catch: Throwable -> L26
            FileInputStream r5 = r9.createInputStream();     // Catch: Throwable -> L20 IOException -> L22
            int r6 = (int) r3;
            byte[] r7 = new byte[r6];     // Catch: Throwable -> L28
            int r8 = Utils.readNBytes(r5, r7, 0, r6);     // Catch: Throwable -> L28
            if (r8 != r6) goto L31;
            this.this$0.mMessagePortClient.onString(new String(r7, StandardCharsets.UTF_8));     // Catch: Throwable -> L28
            if (r5 == null) goto L24;
            r5.close();     // Catch: Throwable -> L20 IOException -> L22
        L24:
            Binder.restoreCallingIdentity(r4);     // Catch: Throwable -> L26
            return;
        L31:
            throw new EOFException("Incomplete data read from file descriptor. Expected " + r6 + " bytes, but got " + r8);     // Catch: Throwable -> L28
        L28:
            th = move-exception;
            if (r5 != null) goto L51;
        L37:
            throw th;     // Catch: Throwable -> L20 IOException -> L22
        L51:
            r5.close();     // Catch: Throwable -> L35
        L35:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L20 IOException -> L22
        L20:
            th = move-exception;
            Binder.restoreCallingIdentity(r4);     // Catch: Throwable -> L26
            throw th;     // Catch: Throwable -> L26
        L22:
            e = move-exception;
            throw new RuntimeException(e);     // Catch: Throwable -> L20
        L43:
            throw new IllegalArgumentException("string is too large: " + r3);     // Catch: Throwable -> L26
        L45:
            throw new IllegalArgumentException("string has invalid length: " + r3);     // Catch: Throwable -> L26
        L26:
            th = move-exception;
            Utils.closeQuietly(r9);
            throw th;
        }
    }

    public MessagePortInternal(ExecutorService r3, int r4) {
        this.mRemoteIMessagePort = new AtomicReference(null);
        this.mLocalIMessagePort = new MessagePortIpcClient(this);
        this.mIoExecutor = r3;
        this.mMessagePortClient = new AnonymousClass1(this);
        this.mMaxMessageSize = r4;
    }

    static /* synthetic */ int access$000(MessagePortInternal r3) {
        return r3.mMaxMessageSize;
    }

    static /* synthetic */ void access$100(MessagePortInternal r3) {
        r3.closeLocally();
    }

    private void closeLocally() {
        this.mRemoteIMessagePort.set(null);
    }

    public void close() {
        IMessagePort r3 = this.mRemoteIMessagePort.getAndSet(null);
        if (r3 != null) goto L5;
        return;
    L5:
        closeLocally();
        r3.close();     // Catch: RemoteException -> L8 DeadObjectException -> L11
        return;
    L11:
        return;
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public IMessagePort getLocalIMessagePort() {
        return this.mLocalIMessagePort;
    }

    public void postArrayBuffer(byte[] r4) {
        IMessagePort r3 = this.mRemoteIMessagePort.get();
        if (r3 == null) goto L39;
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    L29:
        closeLocally();
        return;
    L6:
        if (r4.length > 65535) goto L32;
        r3.sendArrayBuffer(r4);     // Catch: RemoteException -> L9 RejectedExecutionException -> L29 DeadObjectException -> L31
        return;
    L32:
        AssetFileDescriptor r5 = Utils.writeBytesIntoPipeAsync(r4, this.mIoExecutor);     // Catch: RemoteException -> L9 IOException -> L16 RejectedExecutionException -> L29 DeadObjectException -> L31
        r3.sendArrayBufferOverFd(r5);     // Catch: Throwable -> L18
        if (r5 == null) goto L38;
        r5.close();     // Catch: RemoteException -> L9 IOException -> L16 RejectedExecutionException -> L29 DeadObjectException -> L31
        return;
    L38:
        return;
    L18:
        th = move-exception;
        if (r5 != null) goto L35;
    L24:
        throw th;     // Catch: RemoteException -> L9 IOException -> L16 RejectedExecutionException -> L29 DeadObjectException -> L31
    L35:
        r5.close();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        th.addSuppressed(th);     // Catch: RemoteException -> L9 IOException -> L16 RejectedExecutionException -> L29 DeadObjectException -> L31
    L16:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: RemoteException -> L9 RejectedExecutionException -> L29 DeadObjectException -> L31
    L40:
        return;
    }

    public void postString(String r4) {
        IMessagePort r3 = this.mRemoteIMessagePort.get();
        if (r3 == null) goto L40;
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    L30:
        closeLocally();
        return;
    L6:
        if (r4.length() > MAX_BINDER_STRING_LENGTH) goto L11;
        r3.sendString(r4);     // Catch: RemoteException -> L9 RejectedExecutionException -> L30 DeadObjectException -> L32
        return;
    L11:
        byte[] r5 = r4.getBytes(StandardCharsets.UTF_8);     // Catch: RemoteException -> L9 RejectedExecutionException -> L30 DeadObjectException -> L32
        AssetFileDescriptor r6 = Utils.writeBytesIntoPipeAsync(r5, this.mIoExecutor);     // Catch: RemoteException -> L9 IOException -> L17 RejectedExecutionException -> L30 DeadObjectException -> L32
        r3.sendStringOverFd(r6);     // Catch: Throwable -> L19
        if (r6 == null) goto L39;
        r6.close();     // Catch: RemoteException -> L9 IOException -> L17 RejectedExecutionException -> L30 DeadObjectException -> L32
        return;
    L39:
        return;
    L19:
        th = move-exception;
        if (r6 != null) goto L35;
    L25:
        throw th;     // Catch: RemoteException -> L9 IOException -> L17 RejectedExecutionException -> L30 DeadObjectException -> L32
    L35:
        r6.close();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        th.addSuppressed(th);     // Catch: RemoteException -> L9 IOException -> L17 RejectedExecutionException -> L30 DeadObjectException -> L32
    L17:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: RemoteException -> L9 RejectedExecutionException -> L30 DeadObjectException -> L32
    L41:
        return;
    }

    public void setClient(MessagePortClient r3) {
        this.mMessagePortClient = r3;
    }

    public void setRemoteIMessagePort(IMessagePort r3) {
        this.mRemoteIMessagePort.set(r3);
        this.mDeathRecipient = new AnonymousClass3(this);
        r3.asBinder().linkToDeath(this.mDeathRecipient, 0);     // Catch: RemoteException -> L5
        return;
    L5:
        closeLocally();
    }

    public MessagePortInternal() {
        this.mRemoteIMessagePort = new AtomicReference(null);
        this.mLocalIMessagePort = new MessagePortIpcClient(this);
        this.mIoExecutor = MoreExecutors.d();
        this.mMessagePortClient = new AnonymousClass2(this);
        this.mMaxMessageSize = 0;
    }
}
