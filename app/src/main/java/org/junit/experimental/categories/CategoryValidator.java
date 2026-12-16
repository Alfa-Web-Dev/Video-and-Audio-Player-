package org.junit.experimental.categories;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.runners.model.FrameworkMethod;
import org.junit.validator.AnnotationValidator;

/* JADX INFO: loaded from: classes6.dex */
public final class CategoryValidator extends AnnotationValidator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f99270b = null;

    static {
        f99270b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Class[]{BeforeClass.class, AfterClass.class, Before.class, After.class})));
    }

    private void d(List r3, Class r4) {
        r3.add(new Exception(String.format("@%s can not be combined with @Category", new Object[]{r4.getSimpleName()})));
    }

    @Override // org.junit.validator.AnnotationValidator
    public List c(FrameworkMethod r8) {
        ArrayList r3 = new ArrayList();
        Annotation[] r9 = r8.getAnnotations();
        int r4 = r9.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L12;
        Annotation r6 = r9[r5];
        Iterator r7 = f99270b.iterator();
    L6:
        if (r7.hasNext() == false) goto L10;
        Class<?> r10 = (Class) r7.next();
        if (r6.annotationType().isAssignableFrom(r10) == false) goto L6;
        d(r3, r10);
        goto L6
    L10:
        r5 = r5 + 1;
        goto L3
    L12:
        return Collections.unmodifiableList(r3);
    }
}
