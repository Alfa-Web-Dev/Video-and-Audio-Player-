package org.jacoco.agent.rt.internal_8ff85ea;

import java.lang.instrument.ClassFileTransformer;

/* JADX INFO: loaded from: classes7.dex */
public class CoverageTransformer implements ClassFileTransformer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f98747a = null;

    static {
        String r3 = CoverageTransformer.class.getName();
        f98747a = a(r3.substring(0, r3.lastIndexOf(46)));
    }

    private static String a(String r3) {
        return r3.replace('.', '/');
    }
}
