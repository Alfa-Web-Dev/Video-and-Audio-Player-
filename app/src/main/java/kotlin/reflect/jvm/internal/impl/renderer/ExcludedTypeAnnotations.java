package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public final class ExcludedTypeAnnotations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExcludedTypeAnnotations f89641a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f89642b = null;

    static {
        f89641a = new ExcludedTypeAnnotations();
        f89642b = SetsKt.j(new FqName[]{new FqName("kotlin.internal.NoInfer"), new FqName("kotlin.internal.Exact")});
    }

    private ExcludedTypeAnnotations() {
    }

    public final Set a() {
        return f89642b;
    }
}
