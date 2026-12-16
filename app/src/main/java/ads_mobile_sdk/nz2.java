package ads_mobile_sdk;

import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.common.util.IOUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class nz2 {
    public static File a(File r3, String r4, String r5) {
        File r6 = null;
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L13:
        return null;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L13;
        if (TextUtils.isEmpty(r4) == true) goto L12;
        r6 = b(new File(r3, r4), false);
    L12:
        return new File(r6, r5);
    }

    public static File b(File r3, boolean r4) {
        if (r4 == false) goto L9;
        if (r3.exists() == false) goto L9;
        if (r3.isDirectory() == true) goto L9;
        r3.delete();
    L9:
        if (r3.exists() == true) goto L11;
        r3.mkdirs();
    L11:
        return r3;
    }

    public static boolean c(File r7) {
        if (r7.exists() == true) goto L5;
        return true;
    L5:
        File[] r3 = r7.listFiles();
        if (r3 == null) goto L17;
        int r4 = r3.length;
        boolean r5 = true;
        int r6 = 0;
    L8:
        if (r6 >= r4) goto L19;
        File r8 = r3[r6];
        if (r8 != null) goto L12;
    L15:
        r5 = false;
    L16:
        r6 = r6 + 1;
        goto L8
    L12:
        if (c(r8) == false) goto L15;
        if (r5 == false) goto L15;
        r5 = true;
    L19:
        if (r7.delete() == false) goto L22;
        if (r5 == false) goto L22;
        return true;
    L22:
        return false;
    L17:
        r5 = true;
        goto L19
    }

    public static boolean d(File r3, byte[] r4) {
        FileOutputStream r5 = null;
        FileOutputStream r6 = new FileOutputStream(r3);     // Catch: Throwable -> L14 IOException -> L19
    L13:
        r5 = r6;
    L7:
        th = th;
        r5 = r6;
    L15:
        IOUtils.closeQuietly(r5);
        throw th;
    L5:
        if (Build.VERSION.SDK_INT < 34) goto L9;
        r3.setReadOnly();     // Catch: Throwable -> L7 IOException -> L13
    L9:
        r6.write(r4);     // Catch: Throwable -> L7 IOException -> L13
        r6.flush();     // Catch: Throwable -> L7 IOException -> L13
        IOUtils.closeQuietly(r6);
        return true;
    L14:
        th = th;
    L17:
        IOUtils.closeQuietly(r5);
        return false;
    }
}
