package org.jacoco.agent.rt.internal_8ff85ea.core.internal.instr;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class SignatureRemover {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f98822a = null;

    static {
        f98822a = Pattern.compile("META-INF/[^/]*\\.SF|META-INF/[^/]*\\.DSA|META-INF/[^/]*\\.RSA|META-INF/SIG-[^/]*");
    }
}
