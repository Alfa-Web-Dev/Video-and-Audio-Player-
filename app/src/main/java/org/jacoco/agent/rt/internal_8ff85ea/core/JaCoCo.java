package org.jacoco.agent.rt.internal_8ff85ea.core;

import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes7.dex */
public final class JaCoCo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f98795a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f98796b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f98797c = null;

    static {
        ResourceBundle r3 = ResourceBundle.getBundle("org.jacoco.agent.rt.internal_8ff85ea.core.jacoco");
        f98795a = r3.getString("VERSION");
        f98796b = r3.getString("HOMEURL");
        f98797c = r3.getString("RUNTIMEPACKAGE");
    }
}
