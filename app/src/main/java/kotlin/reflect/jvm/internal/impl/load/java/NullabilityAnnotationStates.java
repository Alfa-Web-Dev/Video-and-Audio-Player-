package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.MapsKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public interface NullabilityAnnotationStates<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f87982a = null;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f87983a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final NullabilityAnnotationStates f87984b = null;

        static {
            f87983a = new Companion();
            f87984b = new NullabilityAnnotationStatesImpl(MapsKt.j());
        }

        private Companion() {
        }

        public final NullabilityAnnotationStates a() {
            return f87984b;
        }
    }

    static {
        f87982a = Companion.f87983a;
    }

    Object a(FqName r3);
}
