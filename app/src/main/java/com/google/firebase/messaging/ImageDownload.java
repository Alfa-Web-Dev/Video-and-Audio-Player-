package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public class ImageDownload implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f44257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Future f44258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Task f44259c;

    private ImageDownload(URL r3) {
        this.f44257a = r3;
    }

    public static /* synthetic */ void a(ImageDownload r3, TaskCompletionSource r4) {
        r3.getClass();
        r4.setResult(r3.d());     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r4.setException(e);
    }

    private byte[] h() {
        URLConnection r3 = this.f44257a.openConnection();
        if (r3.getContentLength() > 1048576) goto L24;
        InputStream r4 = r3.getInputStream();
        byte[] r5 = ByteStreams.d(ByteStreams.b(r4, 1048577));     // Catch: Throwable -> L16
        if (r4 == null) goto L9;
        r4.close();
    L9:
        if (Log.isLoggable("FirebaseMessaging", 2) == false) goto L12;
        Log.v("FirebaseMessaging", "Downloaded " + r5.length + " bytes from " + this.f44257a);
    L12:
        if (r5.length > 1048576) goto L15;
        return r5;
    L15:
        throw new IOException("Image exceeds max size of 1048576");
    L16:
        th = move-exception;
        if (r4 != null) goto L27;
    L22:
        throw th;
    L27:
        r4.close();     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        th.addSuppressed(th);
        goto L22
    L24:
        throw new IOException("Content-Length exceeds max size of 1048576");
    }

    public static ImageDownload j(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return null;
    L9:
        return new ImageDownload(new URL(r3));
    L7:
        Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + r3);
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f44258b.cancel(true);
    }

    public Bitmap d() {
        if (Log.isLoggable("FirebaseMessaging", 4) == false) goto L5;
        Log.i("FirebaseMessaging", "Starting download of: " + this.f44257a);
    L5:
        byte[] r3 = h();
        Bitmap r4 = BitmapFactory.decodeByteArray(r3, 0, r3.length);
        if (r4 == null) goto L12;
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L10;
        Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f44257a);
    L10:
        return r4;
    L12:
        throw new IOException("Failed to decode image: " + this.f44257a);
    }

    public Task k() {
        return (Task) Preconditions.checkNotNull(this.f44259c);
    }

    public void l(ExecutorService r3) {
        final TaskCompletionSource r4 = new TaskCompletionSource();
        this.f44258b = r3.submit(new v(this, r4));
        this.f44259c = r4.getTask();
    }
}
