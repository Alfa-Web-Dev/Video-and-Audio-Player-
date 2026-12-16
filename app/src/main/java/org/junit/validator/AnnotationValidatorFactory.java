package org.junit.validator;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class AnnotationValidatorFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap f99560a = null;

    static {
        f99560a = new ConcurrentHashMap();
    }

    public AnnotationValidatorFactory() {
    }

    public AnnotationValidator a(ValidateWith r5) {
        ConcurrentHashMap r3 = f99560a;
        AnnotationValidator r4 = (AnnotationValidator) r3.get(r5);
        if (r4 == null) goto L5;
        return r4;
    L5:
        Class r6 = r5.value();
        r3.putIfAbsent(r5, (AnnotationValidator) r6.newInstance());     // Catch: Exception -> L8
        return (AnnotationValidator) r3.get(r5);
    L8:
        e = move-exception;
        throw new RuntimeException("Exception received when creating AnnotationValidator class " + r6.getName(), e);
    }
}
