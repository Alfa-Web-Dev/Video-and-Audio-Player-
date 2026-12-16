package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;

/* JADX INFO: loaded from: classes7.dex */
public interface KotlinJvmBinaryClass {

    public interface AnnotationArgumentVisitor {
        void a();

        void b(Name r3, ClassId r4, Name r5);

        AnnotationArgumentVisitor c(Name r3, ClassId r4);

        void d(Name r3, ClassLiteralValue r4);

        void e(Name r3, Object r4);

        AnnotationArrayArgumentVisitor f(Name r3);
    }

    public interface AnnotationArrayArgumentVisitor {
        void a();

        void b(Object r3);

        AnnotationArgumentVisitor c(ClassId r3);

        void d(ClassId r3, Name r4);

        void e(ClassLiteralValue r3);
    }

    public interface AnnotationVisitor {
        void a();

        AnnotationArgumentVisitor c(ClassId r3, SourceElement r4);
    }

    public interface MemberVisitor {
        MethodAnnotationVisitor a(Name r3, String r4);

        AnnotationVisitor b(Name r3, String r4, Object r5);
    }

    public interface MethodAnnotationVisitor extends AnnotationVisitor {
        AnnotationArgumentVisitor b(int r3, ClassId r4, SourceElement r5);
    }

    ClassId a();

    void b(MemberVisitor r3, byte[] r4);

    KotlinClassHeader c();

    void d(AnnotationVisitor r3, byte[] r4);

    String getLocation();
}
