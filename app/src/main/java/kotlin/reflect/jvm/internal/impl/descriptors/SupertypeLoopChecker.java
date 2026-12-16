package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* JADX INFO: loaded from: classes7.dex */
public interface SupertypeLoopChecker {

    public static final class EMPTY implements SupertypeLoopChecker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EMPTY f87422a = null;

        static {
            f87422a = new EMPTY();
        }

        private EMPTY() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker
        public Collection a(TypeConstructor r3, Collection r4, Function1 r5, Function1 r6) {
            Intrinsics.h(r3, "currentTypeConstructor");
            Intrinsics.h(r4, "superTypes");
            Intrinsics.h(r5, "neighbors");
            Intrinsics.h(r6, "reportLoop");
            return r4;
        }
    }

    Collection a(TypeConstructor r3, Collection r4, Function1 r5, Function1 r6);
}
