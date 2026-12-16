package com.rocks.themelibrary;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class ExternalStorage {
    public static String a(Context r7) {
        String r3 = System.getenv("SECONDARY_STORAGE");     // Catch: Exception -> L27
        if (r3 != null) goto L6;
    L7:
        r3 = System.getenv("EXTERNAL_SDCARD_STORAGE");     // Catch: Exception -> L27
    L8:
        File[] r8 = r7.getExternalCacheDirs();     // Catch: Exception -> L27
        int r4 = r8.length;     // Catch: Exception -> L27
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L15;
        File r6 = r8[r5];     // Catch: Exception -> L27
        if (Environment.isExternalStorageRemovable(r6) == true) goto L13;
        r5 = r5 + 1;     // Catch: Exception -> L27
        goto L9
    L13:
        return r6.getPath().split("/Android")[0];
    L15:
        if (r3 != null) goto L17;
        return null;
    L17:
        if (r3.contains(":") == false) goto L19;
        r3 = r3.substring(0, r3.indexOf(":"));     // Catch: Exception -> L27
    L19:
        File r9 = new File(r3);     // Catch: Exception -> L27
        if (r9.exists() == true) goto L22;
        return null;
    L22:
        if (r9.canWrite() == true) goto L24;
        return null;
    L24:
        return r9.getPath();
    L6:
        if (r3.length() != 0) goto L8;
    L33:
        return null;
    }
}
