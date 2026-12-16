package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\n*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0012*\u00020\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001b"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Set;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)[Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlin/reflect/KClass;", "", "f", "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "e", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "className", "d", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/reflect/KType;", "", "c", "(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;", "Lkotlin/reflect/KTypeProjection;", "g", "(Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/KType;", "[Lkotlinx/serialization/descriptors/SerialDescriptor;", "EMPTY_DESCRIPTOR_ARRAY", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class Platform_commonKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SerialDescriptor[] f93068a = null;

    static {
        f93068a = new SerialDescriptor[0];
    }

    public static final Set a(SerialDescriptor r4) {
        Intrinsics.h(r4, "<this>");
        if ((r4 instanceof CachedNames) == true) goto L5;
        HashSet r3 = new HashSet(r4.e());
        int r5 = r4.e();
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L9;
        r3.add(r4.f(r6));
        r6 = r6 + 1;
        goto L7
    L9:
        return r3;
    L5:
        return ((CachedNames) r4).a();
    }

    public static final SerialDescriptor[] b(List r3) {
        List r4 = r3;
        if (r4 != null) goto L5;
    L6:
        r3 = null;
    L7:
        if (r3 == null) goto L13;
        SerialDescriptor[] r5 = (SerialDescriptor[]) r3.toArray(new SerialDescriptor[0]);
        if (r5 == null) goto L13;
        return r5;
    L13:
        return f93068a;
    L5:
        if (r4.isEmpty() == false) goto L7;
        goto L6
    }

    public static final KClass c(KType r3) {
        Intrinsics.h(r3, "<this>");
        KClassifier r4 = r3.j();
        if ((r4 instanceof KClass) == false) goto L7;
        return (KClass) r4;
    L7:
        if ((r4 instanceof KTypeParameter) == false) goto L11;
        throw new IllegalArgumentException("Captured type parameter " + r4 + " from generic non-reified function. Such functionality cannot be supported because " + r4 + " is erased, either specify serializer explicitly or make calling function inline with reified " + r4 + '.');
    L11:
        throw new IllegalArgumentException("Only KClass supported as classifier, got " + r4);
    }

    public static final String d(String r3) {
        Intrinsics.h(r3, "className");
        return "Serializer for class '" + r3 + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    public static final String e(KClass r3) {
        Intrinsics.h(r3, "<this>");
        String r4 = r3.r();
        if (r4 != null) goto L6;
        r4 = "<local class name not available>";
    L6:
        return d(r4);
    }

    public static final Void f(KClass r3) {
        Intrinsics.h(r3, "<this>");
        throw new SerializationException(e(r3));
    }

    public static final KType g(KTypeProjection r3) {
        Intrinsics.h(r3, "<this>");
        KType r4 = r3.c();
        if (r4 == null) goto L6;
        return r4;
    L6:
        throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + r3.c()).toString());
    }
}
