package org.junit.runners.model;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes4.dex */
public interface Annotatable {
    Annotation getAnnotation(Class r3);

    Annotation[] getAnnotations();
}
