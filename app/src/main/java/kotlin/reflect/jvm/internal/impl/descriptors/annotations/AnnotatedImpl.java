package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

/* JADX INFO: loaded from: classes7.dex */
public class AnnotatedImpl implements Annotated {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Annotations f87440a;

    public AnnotatedImpl(Annotations r3) {
        if (r3 != null) goto L4;
        l0(0);
    L4:
        this.f87440a = r3;
    }

    private static /* synthetic */ void l0(int r7) {
        if (r7 == 1) goto L5;
        String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L7:
        if (r7 == 1) goto L9;
        int r4 = 3;
    L10:
        Object[] r5 = new Object[r4];
        if (r7 == 1) goto L13;
        r5[0] = "annotations";
    L14:
        if (r7 == 1) goto L16;
        r5[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
    L17:
        if (r7 == 1) goto L19;
        r5[2] = "<init>";
    L19:
        String r6 = String.format(r3, r5);
        if (r7 == 1) goto L23;
        throw new IllegalArgumentException(r6);
    L23:
        throw new IllegalStateException(r6);
    L16:
        r5[1] = "getAnnotations";
        goto L17
    L13:
        r5[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        goto L14
    L9:
        r4 = 2;
        goto L10
    L5:
        r3 = "@NotNull method %s.%s must not return null";
        goto L7
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        Annotations r3 = this.f87440a;
        if (r3 != null) goto L5;
        l0(1);
    L5:
        return r3;
    }
}
