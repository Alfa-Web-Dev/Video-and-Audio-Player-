package kotlin.reflect.jvm.internal.impl.incremental.components;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public interface LookupTracker {

    public static final class DO_NOTHING implements LookupTracker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DO_NOTHING f87828a = null;

        static {
            f87828a = new DO_NOTHING();
        }

        private DO_NOTHING() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker
        public boolean a() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker
        public void b(String r3, Position r4, String r5, ScopeKind r6, String r7) {
            Intrinsics.h(r3, "filePath");
            Intrinsics.h(r4, "position");
            Intrinsics.h(r5, "scopeFqName");
            Intrinsics.h(r6, "scopeKind");
            Intrinsics.h(r7, "name");
        }
    }

    boolean a();

    void b(String r3, Position r4, String r5, ScopeKind r6, String r7);
}
