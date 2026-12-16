package cz.msebera.android.httpclient.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes6.dex */
public class VersionInfo {
    public static final String PROPERTY_MODULE = "info.module";
    public static final String PROPERTY_RELEASE = "info.release";
    public static final String PROPERTY_TIMESTAMP = "info.timestamp";
    public static final String UNAVAILABLE = "UNAVAILABLE";
    public static final String VERSION_PROPERTY_FILE = "version.properties";
    private final String infoClassloader;
    private final String infoModule;
    private final String infoPackage;
    private final String infoRelease;
    private final String infoTimestamp;

    protected VersionInfo(String r3, String r4, String r5, String r6, String r7) {
        Args.notNull(r3, "Package identifier");
        this.infoPackage = r3;
        if (r4 != null) goto L6;
        r4 = "UNAVAILABLE";
    L6:
        this.infoModule = r4;
        if (r5 != null) goto L10;
        r5 = "UNAVAILABLE";
    L10:
        this.infoRelease = r5;
        if (r6 != null) goto L14;
        r6 = "UNAVAILABLE";
    L14:
        this.infoTimestamp = r6;
        if (r7 != null) goto L18;
        r7 = "UNAVAILABLE";
    L18:
        this.infoClassloader = r7;
    }

    protected static VersionInfo fromMap(String r10, Map<?, ?> r11, ClassLoader r12) {
        Args.notNull(r10, "Package identifier");
        String r3 = null;
        if (r11 == null) goto L25;
        String r4 = (String) r11.get("info.module");
        if (r4 != null) goto L7;
    L9:
        String r5 = (String) r11.get("info.release");
        if (r5 != null) goto L12;
    L16:
        String r13 = (String) r11.get("info.timestamp");
        if (r13 != null) goto L19;
    L24:
        String r8 = r13;
    L23:
        String r6 = r4;
        String r7 = r5;
    L26:
        if (r12 == null) goto L29;
        r3 = r12.toString();
    L29:
        return new VersionInfo(r10, r6, r7, r8, r3);
    L19:
        if (r13.length() >= 1) goto L21;
    L22:
        r8 = null;
        goto L23
    L21:
        if (r13.equals("${mvn.timestamp}") == false) goto L24;
    L12:
        if (r5.length() >= 1) goto L14;
    L15:
        r5 = null;
        goto L16
    L14:
        if (r5.equals("${pom.version}") == false) goto L16;
    L7:
        if (r4.length() >= 1) goto L9;
        r4 = null;
        goto L9
    L25:
        r6 = null;
        r7 = null;
        r8 = null;
        goto L26
    }

    public static String getUserAgent(String r3, String r4, Class<?> r5) {
        VersionInfo r6 = loadVersionInfo(r4, r5.getClassLoader());
        if (r6 == null) goto L5;
        String r7 = r6.getRelease();
    L7:
        return String.format("%s/%s (Java/%s)", new Object[]{r3, r7, System.getProperty("java.version")});
    L5:
        r7 = "UNAVAILABLE";
        goto L7
    }

    public static VersionInfo[] loadVersionInfo(String[] r4, ClassLoader r5) {
        Args.notNull(r4, "Package identifier array");
        ArrayList r3 = new ArrayList(r4.length);
        int r6 = r4.length;
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L9;
        VersionInfo r8 = loadVersionInfo(r4[r7], r5);
        if (r8 == null) goto L7;
        r3.add(r8);
    L7:
        r7 = r7 + 1;
        goto L3
    L9:
        return (VersionInfo[]) r3.toArray(new VersionInfo[r3.size()]);
    }

    public final String getClassloader() {
        return this.infoClassloader;
    }

    public final String getModule() {
        return this.infoModule;
    }

    public final String getPackage() {
        return this.infoPackage;
    }

    public final String getRelease() {
        return this.infoRelease;
    }

    public final String getTimestamp() {
        return this.infoTimestamp;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(((((this.infoPackage.length() + 20) + this.infoModule.length()) + this.infoRelease.length()) + this.infoTimestamp.length()) + this.infoClassloader.length());
        r3.append("VersionInfo(");
        r3.append(this.infoPackage);
        r3.append(':');
        r3.append(this.infoModule);
        if ("UNAVAILABLE".equals(this.infoRelease) == true) goto L6;
        r3.append(':');
        r3.append(this.infoRelease);
    L6:
        if ("UNAVAILABLE".equals(this.infoTimestamp) == true) goto L8;
        r3.append(':');
        r3.append(this.infoTimestamp);
    L8:
        r3.append(')');
        if ("UNAVAILABLE".equals(this.infoClassloader) == true) goto L12;
        r3.append('@');
        r3.append(this.infoClassloader);
    L12:
        return r3.toString();
    }

    public static VersionInfo loadVersionInfo(String r4, ClassLoader r5) {
        Args.notNull(r4, "Package identifier");
        if (r5 != null) goto L23;
        r5 = Thread.currentThread().getContextClassLoader();
    L23:
        InputStream r3 = r5.getResourceAsStream(r4.replace('.', '/') + "/version.properties");     // Catch: IOException -> L20
        if (r3 == null) goto L15;
        Properties r6 = new Properties();     // Catch: Throwable -> L12
        r6.load(r3);     // Catch: Throwable -> L12
        goto L15
    L25:
        r3.close();     // Catch: IOException -> L19
    L16:
        if (r6 != null) goto L18;
        return null;
    L18:
        return fromMap(r4, r6, r5);
    L12:
        th = move-exception;
        r3.close();     // Catch: IOException -> L20
        throw th;     // Catch: IOException -> L20
    L15:
        r6 = null;
        goto L16
    }
}
