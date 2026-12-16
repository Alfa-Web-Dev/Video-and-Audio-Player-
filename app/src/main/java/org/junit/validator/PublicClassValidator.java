package org.junit.validator;

import java.util.Collections;
import java.util.List;
import org.junit.runners.model.TestClass;

/* JADX INFO: loaded from: classes4.dex */
public class PublicClassValidator implements TestClassValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f99563a = null;

    static {
        f99563a = Collections.EMPTY_LIST;
    }

    public PublicClassValidator() {
    }

    @Override // org.junit.validator.TestClassValidator
    public List a(TestClass r4) {
        if (r4.m() == false) goto L7;
        return f99563a;
    L7:
        return Collections.singletonList(new Exception("The class " + r4.j() + " is not public."));
    }
}
