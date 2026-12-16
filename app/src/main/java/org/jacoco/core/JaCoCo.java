package org.jacoco.core;

import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes7.dex */
public final class JaCoCo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f98855a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f98856b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f98857c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f98858d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f98859e = null;

    static {
        ResourceBundle r3 = ResourceBundle.getBundle("org.jacoco.core.jacoco");
        f98855a = r3.getString("VERSION");
        String r4 = r3.getString("COMMITID");
        f98856b = r4;
        f98857c = r4.substring(0, 7);
        f98858d = r3.getString("HOMEURL");
        f98859e = r3.getString("RUNTIMEPACKAGE");
    }
}
