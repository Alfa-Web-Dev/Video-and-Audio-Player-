package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ReflectJavaAnnotationArgument implements JavaAnnotationArgument {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Factory f87789b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Name f87790a;

    public static final class Factory {
        public /* synthetic */ Factory(DefaultConstructorMarker r3) {
            this();
        }

        public final ReflectJavaAnnotationArgument a(Object r3, Name r4) {
            Intrinsics.h(r3, "value");
            if (ReflectClassUtilKt.h(r3.getClass()) == false) goto L7;
            return new ReflectJavaEnumValueAnnotationArgument(r4, (Enum) r3);
        L7:
            if ((r3 instanceof Annotation) == false) goto L11;
            return new ReflectJavaAnnotationAsAnnotationArgument(r4, (Annotation) r3);
        L11:
            if ((r3 instanceof Object[]) == false) goto L15;
            return new ReflectJavaArrayAnnotationArgument(r4, (Object[]) r3);
        L15:
            if ((r3 instanceof Class) == false) goto L19;
            return new ReflectJavaClassObjectAnnotationArgument(r4, (Class) r3);
        L19:
            return new ReflectJavaLiteralAnnotationArgument(r4, r3);
        }

        private Factory() {
        }
    }

    static {
        f87789b = new Factory(null);
    }

    public /* synthetic */ ReflectJavaAnnotationArgument(Name r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument
    public Name getName() {
        return this.f87790a;
    }

    private ReflectJavaAnnotationArgument(Name r3) {
        this.f87790a = r3;
    }
}
