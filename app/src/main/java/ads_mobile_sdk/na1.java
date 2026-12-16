package ads_mobile_sdk;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class na1 implements la1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f10718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10720c;

    public na1(ExecutorService r3, String r4, long r5) {
        this.f10718a = r3;
        this.f10719b = r4;
        this.f10720c = r5;
    }

    public final ListenableFuture a(final String r7, final boolean r8, final byte[] r9, final String r10) {
        return CallbackToFutureAdapter.getFuture(new dk4(this, r7, r8, r10, r9));
    }

    public final /* synthetic */ void a(String r4, CallbackToFutureAdapter.Completer r5, boolean r6, String r7, byte[] r8) {
        HttpURLConnection r3 = null;
        final HttpURLConnection r9 = (HttpURLConnection) URI.create(r4).toURL().openConnection();     // Catch: Throwable -> L26 SocketTimeoutException -> L28
        Objects.requireNonNull(r9);     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        r5.addCancellationListener(new fk4(r9), this.f10718a);     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        r9.setRequestProperty("User-Agent", this.f10719b);     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        r9.setConnectTimeout((int) this.f10720c);     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        r9.setReadTimeout((int) this.f10720c);     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        if (r6 == false) goto L23;
        r9.setDoOutput(true);     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        r9.setRequestMethod("POST");     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        if (r7 == null) goto L13;
        r9.setRequestProperty("Content-Type", r7);     // Catch: Throwable -> L9 SocketTimeoutException -> L11
    L13:
        BufferedOutputStream r10 = new BufferedOutputStream(r9.getOutputStream());     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        r10.write(r8);     // Catch: Throwable -> L17
        r10.close();     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        goto L23
    L17:
        th = move-exception;
        r10.close();     // Catch: Throwable -> L20
    L22:
        throw th;     // Catch: Throwable -> L9 SocketTimeoutException -> L11
    L20:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L9 SocketTimeoutException -> L11
    L23:
        int r11 = r9.getResponseCode();     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        r5.set(new ma1(a(r9, r11), r11));     // Catch: Throwable -> L9 SocketTimeoutException -> L11
        r9.disconnect();
        return;
    L11:
        e = e;
        r3 = r9;
    L35:
        r5.setException(new TimeoutException("Timeout: " + e.getMessage()));     // Catch: Throwable -> L33
        if (r3 == null) goto L42;
    L37:
        r3.disconnect();
    L42:
        return;
    L9:
        th = th;
        r3 = r9;
    L30:
        r5.setException(th);     // Catch: Throwable -> L33
        if (r3 == null) goto L42;
    L33:
        th = move-exception;
        if (r3 == null) goto L41;
        r3.disconnect();
    L41:
        throw th;
    L28:
        e = e;
    L26:
        th = th;
        goto L30
    }

    public final /* synthetic */ Object a(final String r9, final boolean r10, final String r11, final byte[] r12, final CallbackToFutureAdapter.Completer r13) {
        this.f10718a.execute(new ek4(this, r9, r13, r10, r11, r12));
        return "";
    }

    public static byte[] a(HttpURLConnection r4, int r5) {
        if (r5 >= 400) goto L5;
        InputStream r6 = r4.getInputStream();
    L38:
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();     // Catch: Throwable -> L14
        if (r6 != null) goto L19;
        byte[] r3 = new byte[0];     // Catch: Throwable -> L16
        r7.close();     // Catch: Throwable -> L14
        if (r6 == null) goto L13;
        r6.close();
    L13:
        return r3;
    L19:
        byte[] r8 = new byte[4096];     // Catch: Throwable -> L16
    L20:
        int r9 = r6.read(r8);     // Catch: Throwable -> L16
        if (r9 == (-1)) goto L23;
        r7.write(r8, 0, r9);     // Catch: Throwable -> L16
        goto L20
    L23:
        byte[] r10 = r7.toByteArray();     // Catch: Throwable -> L16
        r7.close();     // Catch: Throwable -> L14
        r6.close();
        return r10;
    L16:
        th = move-exception;
        r7.close();     // Catch: Throwable -> L29
    L31:
        throw th;     // Catch: Throwable -> L14
    L29:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        if (r6 != null) goto L42;
    L37:
        throw th;
    L42:
        r6.close();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        th.addSuppressed(th);
        goto L37
    L5:
        r6 = r4.getErrorStream();
        goto L38
    }
}
