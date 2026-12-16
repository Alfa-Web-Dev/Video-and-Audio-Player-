package org.jacoco.core.internal.analysis.filter;

/* JADX INFO: loaded from: classes7.dex */
public final class TryWithResourcesJavacFilter implements IFilter {

    /* JADX INFO: renamed from: org.jacoco.core.internal.analysis.filter.TryWithResourcesJavacFilter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f98923a = null;

        static {
            int[] r3 = new int[Matcher.JavacPattern.values().length];
            f98923a = r3;
            r3[Matcher.JavacPattern.f98927d.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f98923a[Matcher.JavacPattern.f98925b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f98923a[Matcher.JavacPattern.f98924a.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f98923a[Matcher.JavacPattern.f98926c.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static class Matcher extends AbstractMatcher {

        private static final enum JavacPattern extends Enum<JavacPattern> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final JavacPattern f98924a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final JavacPattern f98925b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final JavacPattern f98926c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final JavacPattern f98927d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static final /* synthetic */ JavacPattern[] f98928e = null;

            static {
                JavacPattern r3 = new JavacPattern("OPTIMAL", 0);
                f98924a = r3;
                JavacPattern r4 = new JavacPattern("FULL", 1);
                f98925b = r4;
                JavacPattern r5 = new JavacPattern("OMITTED_NULL_CHECK", 2);
                f98926c = r5;
                JavacPattern r6 = new JavacPattern("METHOD", 3);
                f98927d = r6;
                f98928e = new JavacPattern[]{r3, r4, r5, r6};
            }

            private JavacPattern(String r3, int r4) {
                super(r3, r4);
            }

            public static JavacPattern valueOf(String r3) {
                return (JavacPattern) Enum.valueOf(JavacPattern.class, r3);
            }

            public static final JavacPattern[] values() {
                return (JavacPattern[]) f98928e.clone();
            }
        }
    }
}
