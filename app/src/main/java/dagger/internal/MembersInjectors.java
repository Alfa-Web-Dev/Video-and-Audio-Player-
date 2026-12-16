package dagger.internal;

import dagger.MembersInjector;

/* JADX INFO: loaded from: classes6.dex */
public final class MembersInjectors {

    private static final enum NoOpMembersInjector extends Enum<NoOpMembersInjector> implements MembersInjector<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NoOpMembersInjector f81611a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ NoOpMembersInjector[] f81612b = null;

        static {
            f81611a = new NoOpMembersInjector("INSTANCE", 0);
            f81612b = d();
        }

        private NoOpMembersInjector(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ NoOpMembersInjector[] d() {
            return new NoOpMembersInjector[]{f81611a};
        }

        public static NoOpMembersInjector valueOf(String r3) {
            return (NoOpMembersInjector) Enum.valueOf(NoOpMembersInjector.class, r3);
        }

        public static NoOpMembersInjector[] values() {
            return (NoOpMembersInjector[]) f81612b.clone();
        }
    }
}
