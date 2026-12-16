package org.junit.validator;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.junit.runners.model.Annotatable;
import org.junit.runners.model.FrameworkField;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.TestClass;

/* JADX INFO: loaded from: classes4.dex */
public final class AnnotationsValidator implements TestClassValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f99561a = null;

    /* JADX INFO: renamed from: org.junit.validator.AnnotationsValidator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static abstract class AnnotatableValidator<T extends Annotatable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final AnnotationValidatorFactory f99562a = null;

        static {
            f99562a = new AnnotationValidatorFactory();
        }

        private AnnotatableValidator() {
        }

        private List b(Annotatable r7) {
            ArrayList r3 = new ArrayList();
            Annotation[] r4 = r7.getAnnotations();
            int r5 = r4.length;
            int r6 = 0;
        L3:
            if (r6 >= r5) goto L8;
            ValidateWith r8 = (ValidateWith) r4[r6].annotationType().getAnnotation(ValidateWith.class);
            if (r8 == null) goto L7;
            r3.addAll(c(f99562a.a(r8), r7));
        L7:
            r6 = r6 + 1;
            goto L3
        L8:
            return r3;
        }

        abstract Iterable a(TestClass r3);

        abstract List c(AnnotationValidator r3, Annotatable r4);

        public List d(TestClass r3) {
            ArrayList r4 = new ArrayList();
            Iterator r5 = a(r3).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            r4.addAll(b((Annotatable) r5.next()));
            goto L4
        L6:
            return r4;
        }

        /* synthetic */ AnnotatableValidator(AnonymousClass1 r3) {
            this();
        }
    }

    private static class ClassValidator extends AnnotatableValidator<TestClass> {
        private ClassValidator() {
            super(null);
        }

        @Override // org.junit.validator.AnnotationsValidator.AnnotatableValidator
        Iterable a(TestClass r3) {
            return Collections.singletonList(r3);
        }

        @Override // org.junit.validator.AnnotationsValidator.AnnotatableValidator
        /* bridge */ /* synthetic */ List c(AnnotationValidator r3, Annotatable r4) {
            return e(r3, (TestClass) r4);
        }

        List e(AnnotationValidator r3, TestClass r4) {
            return r3.a(r4);
        }

        /* synthetic */ ClassValidator(AnonymousClass1 r3) {
            this();
        }
    }

    private static class FieldValidator extends AnnotatableValidator<FrameworkField> {
        private FieldValidator() {
            super(null);
        }

        @Override // org.junit.validator.AnnotationsValidator.AnnotatableValidator
        Iterable a(TestClass r3) {
            return r3.d();
        }

        @Override // org.junit.validator.AnnotationsValidator.AnnotatableValidator
        /* bridge */ /* synthetic */ List c(AnnotationValidator r3, Annotatable r4) {
            return e(r3, (FrameworkField) r4);
        }

        List e(AnnotationValidator r3, FrameworkField r4) {
            return r3.b(r4);
        }

        /* synthetic */ FieldValidator(AnonymousClass1 r3) {
            this();
        }
    }

    private static class MethodValidator extends AnnotatableValidator<FrameworkMethod> {
        private MethodValidator() {
            super(null);
        }

        @Override // org.junit.validator.AnnotationsValidator.AnnotatableValidator
        Iterable a(TestClass r3) {
            return r3.g();
        }

        @Override // org.junit.validator.AnnotationsValidator.AnnotatableValidator
        /* bridge */ /* synthetic */ List c(AnnotationValidator r3, Annotatable r4) {
            return e(r3, (FrameworkMethod) r4);
        }

        List e(AnnotationValidator r3, FrameworkMethod r4) {
            return r3.c(r4);
        }

        /* synthetic */ MethodValidator(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        AnonymousClass1 r3 = null;
        f99561a = Arrays.asList(new AnnotatableValidator[]{new ClassValidator(r3), new MethodValidator(r3), new FieldValidator(r3)});
    }

    public AnnotationsValidator() {
    }

    @Override // org.junit.validator.TestClassValidator
    public List a(TestClass r4) {
        ArrayList r3 = new ArrayList();
        Iterator r5 = f99561a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r3.addAll(((AnnotatableValidator) r5.next()).d(r4));
        goto L4
    L6:
        return r3;
    }
}
