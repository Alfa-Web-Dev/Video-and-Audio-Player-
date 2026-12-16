package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.provider.FontsContractCompat;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class TypefaceCompatUtil {
    private static final String CACHE_FILE_PREFIX = ".font";
    private static final String TAG = "TypefaceCompatUtil";

    private TypefaceCompatUtil() {
    }

    public static void closeQuietly(@Nullable Closeable r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    @Nullable
    public static ByteBuffer copyToDirectBuffer(@NonNull Context r3, @NonNull Resources r4, int r5) {
        File r6 = getTempFile(r3);
        if (r6 != null) goto L15;
        return null;
    L15:
    L12:
        th = move-exception;
        r6.delete();
        throw th;
    L6:
        if (copyToFile(r6, r4, r5) == true) goto L9;
        r6.delete();
        return null;
    L9:
        ByteBuffer r7 = mmap(r6);     // Catch: Throwable -> L12
        r6.delete();
        return r7;
    }

    public static boolean copyToFile(@NonNull File r5, @NonNull InputStream r6) {
        StrictMode.ThreadPolicy r3 = StrictMode.allowThreadDiskWrites();
        FileOutputStream r4 = null;
        FileOutputStream r7 = new FileOutputStream(r5, false);     // Catch: Throwable -> L16 IOException -> L18
        byte[] r8 = new byte[1024];     // Catch: Throwable -> L10 IOException -> L12
    L6:
        int r9 = r6.read(r8);     // Catch: Throwable -> L10 IOException -> L12
        if (r9 == (-1)) goto L14;
        r7.write(r8, 0, r9);     // Catch: Throwable -> L10 IOException -> L12
    L14:
        closeQuietly(r7);
        StrictMode.setThreadPolicy(r3);
        return true;
    L12:
        e = e;
        r4 = r7;
    L19:
        Log.e(TAG, "Error copying resource contents to temp file: " + e.getMessage());     // Catch: Throwable -> L16
        closeQuietly(r4);
        StrictMode.setThreadPolicy(r3);
        return false;
    L10:
        th = th;
        r4 = r7;
    L22:
        closeQuietly(r4);
        StrictMode.setThreadPolicy(r3);
        throw th;
    L18:
        e = e;
    L16:
        th = th;
        goto L22
    }

    @Nullable
    public static File getTempFile(@NonNull Context r5) {
        File r6 = r5.getCacheDir();
        if (r6 != null) goto L5;
        return null;
    L5:
        String r3 = CACHE_FILE_PREFIX + Process.myPid() + "-" + Process.myTid() + "-";
        int r4 = 0;
    L7:
        if (r4 >= 100) goto L13;
        File r7 = new File(r6, r3 + r4);
        if (r7.createNewFile() == false) goto L12;
        return r7;
    L12:
        r4 = r4 + 1;
        goto L7
    L13:
        return null;
    }

    @Nullable
    private static ByteBuffer mmap(File r8) {
        FileInputStream r3 = new FileInputStream(r8);     // Catch: IOException -> L13
        FileChannel r4 = r3.getChannel();     // Catch: Throwable -> L6
        long r6 = r4.size();     // Catch: Throwable -> L6
        MappedByteBuffer r9 = r4.map(FileChannel.MapMode.READ_ONLY, 0, r6);     // Catch: Throwable -> L6
        r3.close();     // Catch: IOException -> L13
        return r9;
    L6:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L10
    L20:
        throw th;     // Catch: IOException -> L13
    L10:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L13
        throw th;     // Catch: IOException -> L13
    L13:
        return null;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Map<Uri, ByteBuffer> readFontInfoIntoByteBuffer(@NonNull Context r5, @NonNull FontsContractCompat.FontInfo[] r6, @Nullable CancellationSignal r7) {
        HashMap r3 = new HashMap();
        int r4 = r6.length;
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L13;
        FontsContractCompat.FontInfo r9 = r6[r8];
        if (r9.getResultCode() != 0) goto L11;
        Uri r10 = r9.getUri();
        if (r3.containsKey(r10) == true) goto L11;
        r3.put(r10, mmap(r5, r7, r10));
    L11:
        r8 = r8 + 1;
        goto L3
    L13:
        return Collections.unmodifiableMap(r3);
    }

    @Nullable
    public static ByteBuffer mmap(@NonNull Context r8, @Nullable CancellationSignal r9, @NonNull Uri r10) {
        ParcelFileDescriptor r11 = r8.getContentResolver().openFileDescriptor(r10, "r", r9);     // Catch: IOException -> L29
        if (r11 != null) goto L30;
        if (r11 == null) goto L7;
        r11.close();     // Catch: IOException -> L29
    L7:
        return null;
    L30:
        FileInputStream r12 = new FileInputStream(r11.getFileDescriptor());     // Catch: Throwable -> L13
        FileChannel r3 = r12.getChannel();     // Catch: Throwable -> L15
        long r6 = r3.size();     // Catch: Throwable -> L15
        MappedByteBuffer r13 = r3.map(FileChannel.MapMode.READ_ONLY, 0, r6);     // Catch: Throwable -> L15
        r12.close();     // Catch: Throwable -> L13
        r11.close();     // Catch: IOException -> L29
        return r13;
    L15:
        th = move-exception;
        r12.close();     // Catch: Throwable -> L19
    L38:
        throw th;     // Catch: Throwable -> L13
    L19:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r11.close();     // Catch: Throwable -> L25
    L39:
        throw th;     // Catch: IOException -> L29
    L25:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L29
        throw th;     // Catch: IOException -> L29
    L29:
        return null;
    }

    public static boolean copyToFile(@NonNull File r3, @NonNull Resources r4, int r5) {
        InputStream r6 = r4.openRawResource(r5);     // Catch: Throwable -> L8
        boolean r7 = copyToFile(r3, r6);     // Catch: Throwable -> L6
        closeQuietly(r6);
        return r7;
    L6:
        th = th;
    L10:
        closeQuietly(r6);
        throw th;
    L8:
        th = th;
        r6 = null;
        goto L10
    }
}
