package org.junit.runner;

import java.util.Collections;
import java.util.List;
import org.junit.FixMethodOrder;
import org.junit.runners.model.TestClass;
import org.junit.validator.AnnotationValidator;

/* JADX INFO: loaded from: classes3.dex */
public final class OrderWithValidator extends AnnotationValidator {
    @Override // org.junit.validator.AnnotationValidator
    public List a(TestClass r3) {
        if (r3.getAnnotation(FixMethodOrder.class) == null) goto L7;
        return Collections.singletonList(new Exception("@FixMethodOrder cannot be combined with @OrderWith"));
    L7:
        return Collections.EMPTY_LIST;
    }
}
