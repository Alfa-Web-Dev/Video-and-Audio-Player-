package retrofit2;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes8.dex */
final class SkipCallbackExecutorImpl implements SkipCallbackExecutor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SkipCallbackExecutor f100079b = null;

    static {
        f100079b = new SkipCallbackExecutorImpl();
    }

    SkipCallbackExecutorImpl() {
    }

    static Annotation[] a(Annotation[] r4) {
        if (Utils.l(r4, SkipCallbackExecutor.class) == false) goto L5;
        return r4;
    L5:
        Annotation[] r3 = new Annotation[r4.length + 1];
        r3[0] = f100079b;
        System.arraycopy(r4, 0, r3, 1, r4.length);
        return r3;
    }

    @Override // java.lang.annotation.Annotation
    public Class annotationType() {
        return SkipCallbackExecutor.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object r3) {
        return r3 instanceof SkipCallbackExecutor;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + SkipCallbackExecutor.class.getName() + "()";
    }
}
