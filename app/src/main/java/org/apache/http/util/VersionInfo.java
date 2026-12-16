package org.apache.http.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes7.dex */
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
        if (r3 == null) goto L23;
        this.infoPackage = r3;
        if (r4 != null) goto L8;
        r4 = "UNAVAILABLE";
    L8:
        this.infoModule = r4;
        if (r5 != null) goto L12;
        r5 = "UNAVAILABLE";
    L12:
        this.infoRelease = r5;
        if (r6 != null) goto L16;
        r6 = "UNAVAILABLE";
    L16:
        this.infoTimestamp = r6;
        if (r7 != null) goto L20;
        r7 = "UNAVAILABLE";
    L20:
        this.infoClassloader = r7;
        return;
    L23:
        throw new IllegalArgumentException("Package identifier must not be null.");
    }

    protected static final VersionInfo fromMap(String r10, Map r11, ClassLoader r12) {
        if (r10 == null) goto L32;
        String r3 = null;
        if (r11 == null) goto L26;
        String r4 = (String) r11.get("info.module");
        if (r4 != null) goto L8;
    L10:
        String r5 = (String) r11.get("info.release");
        if (r5 != null) goto L13;
    L17:
        String r13 = (String) r11.get("info.timestamp");
        if (r13 != null) goto L20;
    L25:
        String r8 = r13;
    L24:
        String r6 = r4;
        String r7 = r5;
    L27:
        if (r12 == null) goto L30;
        r3 = r12.toString();
    L30:
        return new VersionInfo(r10, r6, r7, r8, r3);
    L20:
        if (r13.length() >= 1) goto L22;
    L23:
        r8 = null;
        goto L24
    L22:
        if (r13.equals("${mvn.timestamp}") == false) goto L25;
    L13:
        if (r5.length() >= 1) goto L15;
    L16:
        r5 = null;
        goto L17
    L15:
        if (r5.equals("${pom.version}") == false) goto L17;
    L8:
        if (r4.length() >= 1) goto L10;
        r4 = null;
        goto L10
    L26:
        r6 = null;
        r7 = null;
        r8 = null;
        goto L27
    L32:
        throw new IllegalArgumentException("Package identifier must not be null.");
    }

    public static final VersionInfo[] loadVersionInfo(String[] r3, ClassLoader r4) {
        if (r3 == null) goto L13;
        ArrayList r5 = new ArrayList(r3.length);
        int r6 = 0;
    L5:
        if (r6 >= r3.length) goto L11;
        VersionInfo r7 = loadVersionInfo(r3[r6], r4);
        if (r7 == null) goto L9;
        r5.add(r7);
    L9:
        r6 = r6 + 1;
        goto L5
    L11:
        return (VersionInfo[]) r5.toArray(new VersionInfo[r5.size()]);
    L13:
        throw new IllegalArgumentException("Package identifier list must not be null.");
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
        StringBuffer r3 = new StringBuffer(((((this.infoPackage.length() + 20) + this.infoModule.length()) + this.infoRelease.length()) + this.infoTimestamp.length()) + this.infoClassloader.length());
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

    public static final VersionInfo loadVersionInfo(String r4, ClassLoader r5) {
        if (r4 == null) goto L19;
        if (r5 != null) goto L24;
        r5 = Thread.currentThread().getContextClassLoader();
    L24:
        StringBuffer r3 = new StringBuffer();     // Catch: IOException -> L21
        r3.append(r4.replace('.', '/'));     // Catch: IOException -> L21
        r3.append("/");     // Catch: IOException -> L21
        r3.append("version.properties");     // Catch: IOException -> L21
        InputStream r6 = r5.getResourceAsStream(r3.toString());     // Catch: IOException -> L21
        if (r6 == null) goto L14;
        Properties r7 = new Properties();     // Catch: Throwable -> L11
        r7.load(r6);     // Catch: Throwable -> L11
        r6.close();     // Catch: IOException -> L20
    L15:
        if (r7 != null) goto L17;
        return null;
    L17:
        return fromMap(r4, r7, r5);
    L11:
        th = move-exception;
        r6.close();     // Catch: IOException -> L21
        throw th;     // Catch: IOException -> L21
    L14:
        r7 = null;
        goto L15
    L19:
        throw new IllegalArgumentException("Package identifier must not be null.");
    }
}
