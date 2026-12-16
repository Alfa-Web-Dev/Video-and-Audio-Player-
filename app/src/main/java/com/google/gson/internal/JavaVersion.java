package com.google.gson.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class JavaVersion {
    private static final int majorJavaVersion = 0;

    static {
        majorJavaVersion = determineMajorJavaVersion();
    }

    private JavaVersion() {
    }

    private static int determineMajorJavaVersion() {
        return parseMajorJavaVersion(System.getProperty("java.version"));
    }

    private static int extractBeginningInt(String r4) {
        StringBuilder r3 = new StringBuilder();     // Catch: NumberFormatException -> L10
        int r5 = 0;
    L4:
        if (r5 >= r4.length()) goto L8;
        char r6 = r4.charAt(r5);     // Catch: NumberFormatException -> L10
        if (Character.isDigit(r6) == false) goto L8;
        r3.append(r6);     // Catch: NumberFormatException -> L10
        r5 = r5 + 1;     // Catch: NumberFormatException -> L10
    L8:
        return Integer.parseInt(r3.toString());
    L10:
        return -1;
    }

    public static int getMajorJavaVersion() {
        return majorJavaVersion;
    }

    public static boolean isJava9OrLater() {
        if (majorJavaVersion < 9) goto L6;
        return true;
    L6:
        return false;
    }

    private static int parseDotted(String r3) {
        String[] r4 = r3.split("[._]", 3);     // Catch: NumberFormatException -> L9
        int r5 = Integer.parseInt(r4[0]);     // Catch: NumberFormatException -> L9
        if (r5 == 1) goto L5;
    L8:
        return r5;
    L5:
        if (r4.length <= 1) goto L8;
        return Integer.parseInt(r4[1]);
    L9:
        return -1;
    }

    static int parseMajorJavaVersion(String r3) {
        int r4 = parseDotted(r3);
        if (r4 != (-1)) goto L5;
        r4 = extractBeginningInt(r3);
    L5:
        if (r4 != (-1)) goto L8;
        return 6;
    L8:
        return r4;
    }
}
