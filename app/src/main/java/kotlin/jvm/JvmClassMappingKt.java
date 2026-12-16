package kotlin.jvm;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u001b\n\u0002\b\u0004\"-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018G¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\"-\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\b\b\u0000\u0010\u0000*\u00020\b*\b\u0012\u0004\u0012\u00028\u00000\u00018F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0004\"+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\b*\b\u0012\u0004\u0012\u00028\u00000\u00018F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0004\"+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\b*\b\u0012\u0004\u0012\u00028\u00000\u00028G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"'\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0010*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"T", "Lkotlin/reflect/KClass;", "Ljava/lang/Class;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KClass;)Ljava/lang/Class;", "getJavaClass$annotations", "(Lkotlin/reflect/KClass;)V", "java", "", "d", "javaPrimitiveType", "c", "javaObjectType", "e", "(Ljava/lang/Class;)Lkotlin/reflect/KClass;", "kotlin", "", "a", "(Ljava/lang/annotation/Annotation;)Lkotlin/reflect/KClass;", "annotationClass", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName
public final class JvmClassMappingKt {
    public static final KClass a(Annotation r3) {
        Intrinsics.h(r3, "<this>");
        Class<? extends Annotation> r4 = r3.annotationType();
        Intrinsics.g(r4, "annotationType(...)");
        KClass r5 = e(r4);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return r5;
    }

    public static final Class b(KClass r3) {
        Intrinsics.h(r3, "<this>");
        Class r4 = ((ClassBasedDeclarationContainer) r3).a();
        Intrinsics.f(r4, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return r4;
    }

    public static final Class c(KClass r3) {
        Intrinsics.h(r3, "<this>");
        Class r4 = ((ClassBasedDeclarationContainer) r3).a();
        if (r4.isPrimitive() == true) goto L6;
        Intrinsics.f(r4, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return r4;
    L6:
        String r5 = r4.getName();
        switch(r5.hashCode()) {
            case -1325958191: goto L42;
            case 104431: goto L38;
            case 3039496: goto L34;
            case 3052374: goto L30;
            case 3327612: goto L26;
            case 3625364: goto L22;
            case 64711720: goto L18;
            case 97526364: goto L14;
            case 109413500: goto L10;
            default: goto L45;
        };
    L45:
        Intrinsics.f(r4, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return r4;
    L10:
        if (r5.equals("short") == false) goto L45;
        r4 = Short.class;
        goto L45
    L14:
        if (r5.equals(TypedValues.Custom.S_FLOAT) == false) goto L45;
        r4 = Float.class;
        goto L45
    L18:
        if (r5.equals(TypedValues.Custom.S_BOOLEAN) == false) goto L45;
        r4 = Boolean.class;
        goto L45
    L22:
        if (r5.equals("void") == false) goto L45;
        r4 = Void.class;
        goto L45
    L26:
        if (r5.equals("long") == false) goto L45;
        r4 = Long.class;
        goto L45
    L30:
        if (r5.equals("char") == false) goto L45;
        r4 = Character.class;
        goto L45
    L34:
        if (r5.equals("byte") == false) goto L45;
        r4 = Byte.class;
        goto L45
    L38:
        if (r5.equals("int") == false) goto L45;
        r4 = Integer.class;
        goto L45
    L42:
        if (r5.equals("double") == false) goto L45;
        r4 = Double.class;
        goto L45
    }

    public static final Class d(KClass r3) {
        Intrinsics.h(r3, "<this>");
        Class r4 = ((ClassBasedDeclarationContainer) r3).a();
        if (r4.isPrimitive() == false) goto L6;
        Intrinsics.f(r4, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
        return r4;
    L6:
        String r5 = r4.getName();
        switch(r5.hashCode()) {
            case -2056817302: goto L50;
            case -527879800: goto L45;
            case -515992664: goto L40;
            case 155276373: goto L35;
            case 344809556: goto L30;
            case 398507100: goto L25;
            case 398795216: goto L20;
            case 399092968: goto L15;
            case 761287205: goto L10;
            default: goto L55;
        };
    L55:
        return null;
    L10:
        if (r5.equals("java.lang.Double") == true) goto L13;
        return null;
    L13:
        return Double.TYPE;
    L15:
        if (r5.equals("java.lang.Void") == true) goto L18;
        return null;
    L18:
        return Void.TYPE;
    L20:
        if (r5.equals("java.lang.Long") == true) goto L23;
        return null;
    L23:
        return Long.TYPE;
    L25:
        if (r5.equals("java.lang.Byte") == true) goto L28;
        return null;
    L28:
        return Byte.TYPE;
    L30:
        if (r5.equals("java.lang.Boolean") == true) goto L33;
        return null;
    L33:
        return Boolean.TYPE;
    L35:
        if (r5.equals("java.lang.Character") == true) goto L38;
        return null;
    L38:
        return Character.TYPE;
    L40:
        if (r5.equals("java.lang.Short") == true) goto L43;
        return null;
    L43:
        return Short.TYPE;
    L45:
        if (r5.equals("java.lang.Float") == true) goto L48;
        return null;
    L48:
        return Float.TYPE;
    L50:
        if (r5.equals("java.lang.Integer") == true) goto L54;
        return null;
    L54:
        return Integer.TYPE;
    }

    public static final KClass e(Class r3) {
        Intrinsics.h(r3, "<this>");
        return Reflection.b(r3);
    }
}
