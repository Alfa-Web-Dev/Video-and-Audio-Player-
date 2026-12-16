package kotlin.reflect.jvm.internal.impl.resolve.scopes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DescriptorKindExclude {

    public static final class NonExtensions extends DescriptorKindExclude {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NonExtensions f89792a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f89793b = 0;

        static {
            f89792a = new NonExtensions();
            DescriptorKindFilter.Companion r3 = DescriptorKindFilter.f89795c;
            int r4 = r3.b();
            int r5 = r3.d();
            f89793b = (~(r3.i() | r5)) & r4;
        }

        private NonExtensions() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude
        public int a() {
            return f89793b;
        }
    }

    public static final class TopLevelPackages extends DescriptorKindExclude {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TopLevelPackages f89794a = null;

        static {
            f89794a = new TopLevelPackages();
        }

        private TopLevelPackages() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude
        public int a() {
            return 0;
        }
    }

    public DescriptorKindExclude() {
    }

    public abstract int a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
