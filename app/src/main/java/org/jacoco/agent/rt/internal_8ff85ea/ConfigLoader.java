package org.jacoco.agent.rt.internal_8ff85ea;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
final class ConfigLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f98746a = null;

    static {
        f98746a = Pattern.compile("\\$\\{([^\\}]+)\\}");
    }

    static Properties a(String r3, Properties r4) {
        Properties r5 = new Properties();
        b(r3, r5);
        c(r4, r5);
        d(r5, r4);
        return r5;
    }

    private static void b(String r3, Properties r4) {
        InputStream r5 = Offline.class.getResourceAsStream(r3);
        if (r5 != null) goto L10;
        return;
    L10:
        r4.load(r5);     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private static void c(Properties r3, Properties r4) {
        Iterator r5 = r3.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Map.Entry r6 = (Map.Entry) r5.next();
        String r7 = r6.getKey().toString();
        if (r7.startsWith("jacoco-agent.") == false) goto L4;
        r4.put(r7.substring(13), r6.getValue());
        goto L4
    }

    private static void d(Properties r7, Properties r8) {
        Iterator r9 = r7.entrySet().iterator();
    L4:
        if (r9.hasNext() == false) goto L13;
        Map.Entry r3 = (Map.Entry) r9.next();
        String r4 = (String) r3.getValue();
        StringBuilder r5 = new StringBuilder();
        Matcher r6 = f98746a.matcher(r4);
        int r10 = 0;
    L7:
        if (r6.find() == false) goto L12;
        r5.append(r4.substring(r10, r6.start()));
        String r11 = r8.getProperty(r6.group(1));
        if (r11 != null) goto L11;
        r11 = r6.group(0);
    L11:
        r5.append(r11);
        r10 = r6.end();
        goto L7
    L12:
        r5.append(r4.substring(r10));
        r3.setValue(r5.toString());
        goto L4
    }
}
