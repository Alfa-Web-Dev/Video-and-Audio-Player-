package org.jaudiotagger.audio.generic;

import java.io.IOException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFileAttributes;
import java.util.Iterator;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class Permissions {
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.generic");
    }

    public Permissions() {
    }

    public static String displayPermissions(Path r6) {
        StringBuilder r3 = new StringBuilder();
        r3.append("File " + r6 + " permissions\n");
        AclFileAttributeView r4 = p.a(o.a(r6, b.a(), new LinkOption[0]));     // Catch: IOException -> L14
        if (r4 == null) goto L10;
        r3.append("owner:" + j.a(c.a(r4)) + "\n");     // Catch: IOException -> L14
        Iterator r5 = d.a(r4).iterator();     // Catch: IOException -> L14
    L8:
        if (r5.hasNext() == false) goto L10;
        r3.append(e.a(r5.next()) + "\n");     // Catch: IOException -> L14
    L10:
        PosixFileAttributeView r7 = g.a(o.a(r6, f.a(), new LinkOption[0]));     // Catch: IOException -> L14
        if (r7 == null) goto L16;
        PosixFileAttributes r8 = h.a(r7);     // Catch: IOException -> L14
        r3.append(":owner:" + j.a(i.a(r8)) + ":group:" + l.a(k.a(r8)) + ":" + n.a(m.a(r8)) + "\n");     // Catch: IOException -> L14
    L16:
        return r3.toString();
    L14:
        logger.severe("Unable to read permissions for:" + org.jaudiotagger.audio.aiff.a.a(r6));
        goto L16
    }
}
