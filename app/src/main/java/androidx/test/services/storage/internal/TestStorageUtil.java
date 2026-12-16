package androidx.test.services.storage.internal;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.Checks;
import androidx.test.services.storage.TestStorageException;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class TestStorageUtil {
    private TestStorageUtil() {
    }

    public static InputStream getInputStream(Uri r4, ContentResolver r5) throws FileNotFoundException {
        Checks.checkNotNull(r4);
        ContentProviderClient r3 = null;
        r3 = makeContentProviderClient(r5, r4);     // Catch: Throwable -> L6 RemoteException -> L8
        BufferedInputStream r6 = new BufferedInputStream(new ParcelFileDescriptor.AutoCloseInputStream(r3.openFile(r4, "r")));     // Catch: Throwable -> L6 RemoteException -> L8
        r3.release();
        return r6;
    L8:
        e = move-exception;
        throw new TestStorageException("Unable to access content provider: " + r4, e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        if (r3 == null) goto L13;
        r3.release();
    L13:
        throw th;
    }

    public static OutputStream getOutputStream(Uri r3, ContentResolver r4) throws FileNotFoundException {
        return getOutputStream(r3, r4, false);
    }

    private static ContentProviderClient makeContentProviderClient(ContentResolver r3, Uri r4) {
        Checks.checkNotNull(r3);
        ContentProviderClient r5 = r3.acquireContentProviderClient(r4);
        if (r5 == null) goto L6;
        return r5;
    L6:
        throw new TestStorageException(String.format("No content provider registered for: %s. Are all test services apks installed?", new Object[]{r4}));
    }

    public static OutputStream getOutputStream(Uri r3, ContentResolver r4, boolean r5) throws FileNotFoundException {
        Checks.checkNotNull(r3);
        ContentProviderClient r6 = null;
        r6 = makeContentProviderClient(r4, r3);     // Catch: Throwable -> L6 RemoteException -> L8
        if (r5 == false) goto L10;
        String r7 = "wa";
    L11:
        ParcelFileDescriptor.AutoCloseOutputStream r8 = new ParcelFileDescriptor.AutoCloseOutputStream(r6.openFile(r3, r7));     // Catch: Throwable -> L6 RemoteException -> L8
        r6.release();
        return r8;
    L10:
        r7 = "wt";
    L8:
        e = move-exception;
        throw new TestStorageException("Unable to access content provider: " + r3, e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        if (r6 == null) goto L18;
        r6.release();
    L18:
        throw th;
    }
}
