package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public interface Annotations extends Iterable<AnnotationDescriptor>, KMappedMarker {
    public static final Companion pp = null;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f87461a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Annotations f87462b = null;

        static {
            f87461a = new Companion();
            f87462b = new Annotations$Companion$EMPTY$1();
        }

        private Companion() {
        }

        public final Annotations a(List r3) {
            Intrinsics.h(r3, "annotations");
            if (r3.isEmpty() == false) goto L7;
            return f87462b;
        L7:
            return new AnnotationsImpl(r3);
        }

        public final Annotations b() {
            return f87462b;
        }
    }

    @SourceDebugExtension
    public static final class DefaultImpls {
        public static AnnotationDescriptor a(Annotations r3, FqName r4) {
            Intrinsics.h(r4, "fqName");
            Iterator<AnnotationDescriptor> r5 = r3.iterator();
        L4:
            if (r5.hasNext() == false) goto L8;
            AnnotationDescriptor r6 = r5.next();
            if (Intrinsics.c(r6.d(), r4) == false) goto L4;
        L10:
            return r6;
        L8:
            r6 = null;
            goto L10
        }

        public static boolean b(Annotations r3, FqName r4) {
            Intrinsics.h(r4, "fqName");
            if (r3.b(r4) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        pp = Companion.f87461a;
    }

    boolean O0(FqName r3);

    AnnotationDescriptor b(FqName r3);

    boolean isEmpty();
}
