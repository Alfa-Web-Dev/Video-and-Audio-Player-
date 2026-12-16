package org.objectweb.asm;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
final class Constants {
    static void a(Object r3) {
        Class<?> r4 = r3.getClass();
        String r5 = r4.getName().replace('.', '/');
        if (c(r5) == true) goto L6;
        b(r4.getClassLoader().getResourceAsStream(r5 + ".class"));
        return;
    }

    static void b(InputStream r3) {
        if (r3 == null) goto L18;
        DataInputStream r4 = new DataInputStream(r3);     // Catch: IOException -> L14
        r4.readInt();     // Catch: Throwable -> L11
        int r5 = r4.readUnsignedShort();     // Catch: Throwable -> L11
        r4.close();     // Catch: IOException -> L14
        if (r5 != 65535) goto L10;
        return;
    L10:
        throw new IllegalStateException("ASM9_EXPERIMENTAL can only be used by classes compiled with --enable-preview");
    L11:
        th = move-exception;
        r4.close();     // Catch: Throwable -> L19
    L13:
        throw th;     // Catch: IOException -> L14
    L14:
        e = move-exception;
        throw new IllegalStateException("I/O error, can't check class version", e);
    L18:
        throw new IllegalStateException("Bytecode not available, can't check class version");
    }

    static boolean c(String r4) {
        if (r4.startsWith("org/objectweb/asm/") == true) goto L6;
        return false;
    L6:
        if (r4.contains("Test$") == false) goto L8;
        return true;
    L8:
        if (Pattern.matches("org/objectweb/asm/util/Trace(Annotation|Class|Field|Method|Module|RecordComponent|Signature)Visitor(\\$.*)?", r4) == false) goto L10;
        return true;
    L10:
        if (Pattern.matches("org/objectweb/asm/util/Check(Annotation|Class|Field|Method|Module|RecordComponent|Signature)Adapter(\\$.*)?", r4) == true) goto L16;
        return false;
    L16:
        return true;
    }
}
