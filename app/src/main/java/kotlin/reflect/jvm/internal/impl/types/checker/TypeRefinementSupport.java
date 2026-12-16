package kotlin.reflect.jvm.internal.impl.types.checker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TypeRefinementSupport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f90419a;

    public static final class Enabled extends TypeRefinementSupport {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final KotlinTypeRefiner f90420b;

        public final KotlinTypeRefiner b() {
            return this.f90420b;
        }
    }

    public final boolean a() {
        return this.f90419a;
    }
}
