package com.mbridge.msdk.foundation.download.utils;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class UnzipUtility {
    private static final int BUFFER_SIZE = 4096;
    private static final String TAG = "UnzipUtility";

    public UnzipUtility() {
    }

    private void extractFile(ZipInputStream r4, String r5) throws IOException {
        File r3 = new File(r5);
        if (r3.getParentFile().exists() == true) goto L29;
        r3.getParentFile().mkdirs();
    L29:
        BufferedOutputStream r6 = new BufferedOutputStream(new FileOutputStream(r3));     // Catch: Throwable -> L20 IOException -> L22
        byte[] r7 = new byte[4096];     // Catch: Throwable -> L13 IOException -> L15
    L9:
        int r8 = r4.read(r7);     // Catch: Throwable -> L13 IOException -> L15
        if (r8 == (-1)) goto L17;
        r6.write(r7, 0, r8);     // Catch: Throwable -> L13 IOException -> L15
    L17:
        r6.close();
        return;
    L15:
        e = e;
    L24:
        throw new IOException(e);     // Catch: Throwable -> L20
    L13:
        th = th;
    L26:
        if (r6 == null) goto L28;
        r6.close();
    L28:
        throw th;
    L20:
        th = th;
        r6 = null;
    L22:
        e = e;
        goto L24
    }

    public int unzip(String r14, String r15) throws IOException {
        if (r14 == null) goto L139;
        if (r15 == null) goto L139;
        if (r15.endsWith("/") == true) goto L9;
        r15 = r15 + "/";
    L9:
        File r4 = new File(r14);
        if (r4.exists() == true) goto L13;
        return 1;
    L13:
        FileOutputStream r16 = null;
        InputStream r17 = null;
        FileOutputStream r18 = null;
        ZipFile r5 = new ZipFile(r4);     // Catch: Throwable -> L107 IOException -> L109
        Enumeration<? extends ZipEntry> r6 = r5.entries();     // Catch: Throwable -> L107 IOException -> L109
        FileOutputStream r7 = null;
    L156:
    L57:
        e = move-exception;
        IOException r3 = e;
        InputStream r19 = r17;
        r18 = r7;
    L111:
        FileOutputStream r9 = r18;
        r17 = r19;
        IOException e3 = r3;
    L150:
        q0.b(TAG, e3.getMessage());     // Catch: Throwable -> L125
        if (r17 != null) goto L148;
    L118:
        if (r9 == null) goto L192;
        r9.close();     // Catch: IOException -> L121
        return 3;
    L121:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        return 3;
    L192:
        return 3;
    L148:
        r17.close();     // Catch: IOException -> L116
    L116:
        e = move-exception;
        q0.b(TAG, e.getMessage());
    L125:
        th = move-exception;
        Throwable r8 = th;
        InputStream r110 = r17;
        r16 = r9;
    L127:
        r9 = r16;
        r17 = r110;
        Throwable th = r8;
    L128:
        if (r17 != null) goto L140;
    L133:
        if (r9 == null) goto L190;
        r9.close();     // Catch: IOException -> L136
        throw th;
    L136:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        throw th;
    L190:
        throw th;
    L140:
        r17.close();     // Catch: IOException -> L131
    L131:
        e = move-exception;
        q0.b(TAG, e.getMessage());
    L42:
        th = move-exception;
        r8 = th;
        r110 = r17;
        r16 = r7;
        goto L127
    L17:
        if (r6.hasMoreElements() == false) goto L95;
        ZipEntry r10 = r6.nextElement();     // Catch: Throwable -> L42 IOException -> L57
        if (r10 == null) goto L21;
        String r11 = r10.getName();     // Catch: Throwable -> L42 IOException -> L57
        if (TextUtils.isEmpty(r11) == true) goto L84;
        if (r11.startsWith("..") == true) goto L84;
        if (r11.startsWith("../") == true) goto L84;
        File r12 = new File(r15 + r11);     // Catch: Throwable -> L42 IOException -> L57
        String r13 = r12.getCanonicalPath();     // Catch: Throwable -> L42 IOException -> L44
    L46:
        if (TextUtils.isEmpty(r13) == true) goto L73;
        if (r13.startsWith(r15) == false) goto L73;
        if (r13.startsWith("..") == true) goto L73;
        if (r13.startsWith("../") == true) goto L73;
        if (r10.isDirectory() == true) goto L56;
        if (r12.getParentFile().exists() == true) goto L62;
        r12.getParentFile().mkdirs();     // Catch: Throwable -> L42 IOException -> L57
    L62:
        r9 = new FileOutputStream(r12);     // Catch: Throwable -> L42 IOException -> L57
        r17 = r5.getInputStream(r10);     // Catch: Throwable -> L68 IOException -> L70
        byte[] r20 = new byte[1024];     // Catch: Throwable -> L68 IOException -> L70
    L64:
        int r111 = r17.read(r20, 0, 1024);     // Catch: Throwable -> L68 IOException -> L70
        if (r111 == (-1)) goto L72;
        r9.write(r20, 0, r111);     // Catch: Throwable -> L68 IOException -> L70
        r9.flush();     // Catch: Throwable -> L68 IOException -> L70
    L72:
        r7 = r9;
    L70:
        e3 = e;
    L68:
        th = th;
        goto L128
    L56:
        r12.mkdirs();     // Catch: Throwable -> L42 IOException -> L57
    L73:
        if (r17 != null) goto L154;
    L78:
        if (r7 != null) goto L142;
    L83:
        return 2;
    L142:
        r7.close();     // Catch: IOException -> L81
    L81:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        goto L83
    L154:
        r17.close();     // Catch: IOException -> L76
    L76:
        e = move-exception;
        q0.b(TAG, e.getMessage());
    L44:
        r13 = "";
    L84:
        if (r17 != null) goto L160;
    L89:
        if (r7 != null) goto L146;
    L94:
        return 2;
    L146:
        r7.close();     // Catch: IOException -> L92
    L92:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        goto L94
    L160:
        r17.close();     // Catch: IOException -> L87
    L87:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        goto L89
    L21:
        if (r17 != null) goto L152;
    L26:
        if (r7 != null) goto L168;
    L31:
        return 2;
    L168:
        r7.close();     // Catch: IOException -> L29
    L29:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        goto L31
    L152:
        r17.close();     // Catch: IOException -> L24
    L24:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        goto L26
    L95:
        r5.close();     // Catch: Throwable -> L42 IOException -> L57
        if (r17 != null) goto L158;
    L101:
        if (r7 != null) goto L144;
    L106:
        return 0;
    L144:
        r7.close();     // Catch: IOException -> L104
    L104:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        goto L106
    L158:
        r17.close();     // Catch: IOException -> L99
    L99:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        goto L101
    L109:
        e = move-exception;
        r3 = e;
        r19 = null;
    L107:
        th = move-exception;
        r8 = th;
        r110 = null;
    L139:
        return -1;
    }
}
