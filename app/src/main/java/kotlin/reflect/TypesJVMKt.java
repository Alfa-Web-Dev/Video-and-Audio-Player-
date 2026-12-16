package kotlin.reflect;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\t8BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lkotlin/reflect/KType;", "", "forceWrapper", "Ljava/lang/reflect/Type;", "c", "(Lkotlin/reflect/KType;Z)Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "jClass", "", "Lkotlin/reflect/KTypeProjection;", "arguments", "e", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;", "type", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/reflect/Type;)Ljava/lang/String;", "f", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(Lkotlin/reflect/KType;)V", "javaType", "g", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;", "(Lkotlin/reflect/KTypeProjection;)V", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class TypesJVMKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86766a = null;

        static {
            int[] r3 = new int[KVariance.values().length];
            r3[KVariance.f86751b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r3[KVariance.f86750a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r3[KVariance.f86752c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            f86766a = r3;
        }
    }

    public static final /* synthetic */ Type a(KType r3, boolean r4) {
        return c(r3, r4);
    }

    public static final /* synthetic */ String b(Type r3) {
        return h(r3);
    }

    private static final Type c(KType r3, boolean r4) {
        KClassifier r5 = r3.j();
        if ((r5 instanceof KTypeParameter) == false) goto L7;
        return new TypeVariableImpl((KTypeParameter) r5);
    L7:
        if ((r5 instanceof KClass) == false) goto L46;
        KClass r6 = (KClass) r5;
        if (r4 == false) goto L11;
        Class r7 = JvmClassMappingKt.c(r6);
    L12:
        List r8 = r3.k();
        if (r8.isEmpty() == false) goto L16;
        return r7;
    L16:
        if (r7.isArray() == false) goto L44;
        if (r7.getComponentType().isPrimitive() == true) goto L49;
        KTypeProjection r9 = (KTypeProjection) CollectionsKt.T0(r8);
        if (r9 == null) goto L42;
        KVariance r10 = r9.a();
        KType r11 = r9.b();
        if (r10 != null) goto L25;
        int r12 = -1;
    L26:
        if (r12 != (-1)) goto L28;
        return r7;
    L28:
        if (r12 != 1) goto L30;
        return r7;
    L30:
        if (r12 != 2) goto L32;
    L36:
        Intrinsics.e(r11);
        Type r13 = d(r11, false, 1, null);
        if ((r13 instanceof Class) == false) goto L40;
        return r7;
    L40:
        return new GenericArrayTypeImpl(r13);
    L32:
        if (r12 == 3) goto L36;
        throw new NoWhenBranchMatchedException();
    L25:
        r12 = WhenMappings.f86766a[r10.ordinal()];
        goto L26
    L42:
        throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + r3);
    L49:
        return r7;
    L44:
        return e(r7, r8);
    L11:
        r7 = JvmClassMappingKt.b(r6);
        goto L12
    L46:
        throw new UnsupportedOperationException("Unsupported type classifier: " + r3);
    }

    static /* synthetic */ Type d(KType r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        return c(r3, r4);
    }

    private static final Type e(Class r4, List r5) {
        Class<?> r3 = r4.getDeclaringClass();
        if (r3 != null) goto L11;
        List r6 = r5;
        ArrayList r7 = new ArrayList(CollectionsKt.y(r6, 10));
        Iterator r8 = r6.iterator();
    L6:
        if (r8.hasNext() == false) goto L9;
        r7.add(g((KTypeProjection) r8.next()));
        goto L6
    L9:
        return new ParameterizedTypeImpl(r4, null, r7);
    L11:
        if (Modifier.isStatic(r4.getModifiers()) == false) goto L18;
        List r9 = r5;
        ArrayList r10 = new ArrayList(CollectionsKt.y(r9, 10));
        Iterator r11 = r9.iterator();
    L14:
        if (r11.hasNext() == false) goto L17;
        r10.add(g((KTypeProjection) r11.next()));
        goto L14
    L17:
        return new ParameterizedTypeImpl(r4, r3, r10);
    L18:
        int r12 = r4.getTypeParameters().length;
        Type r13 = e(r3, r5.subList(r12, r5.size()));
        List r14 = r5.subList(0, r12);
        ArrayList r15 = new ArrayList(CollectionsKt.y(r14, 10));
        Iterator r16 = r14.iterator();
    L20:
        if (r16.hasNext() == false) goto L23;
        r15.add(g((KTypeProjection) r16.next()));
        goto L20
    L23:
        return new ParameterizedTypeImpl(r4, r13, r15);
    }

    public static final Type f(KType r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof KTypeBase) == false) goto L8;
        Type r4 = ((KTypeBase) r3).d();
        if (r4 == null) goto L8;
        return r4;
    L8:
        return d(r3, false, 1, null);
    }

    private static final Type g(KTypeProjection r4) {
        KVariance r3 = r4.d();
        if (r3 == null) goto L5;
        KType r5 = r4.c();
        Intrinsics.e(r5);
        int r6 = WhenMappings.f86766a[r3.ordinal()];
        if (r6 == 1) goto L19;
        if (r6 == 2) goto L17;
        if (r6 != 3) goto L15;
        return new WildcardTypeImpl(c(r5, true), null);
    L15:
        throw new NoWhenBranchMatchedException();
    L17:
        return c(r5, true);
    L19:
        return new WildcardTypeImpl(null, c(r5, true));
    L5:
        return WildcardTypeImpl.f86768c.a();
    }

    private static final String h(Type r3) {
        if ((r3 instanceof Class) == false) goto L11;
        Class r4 = (Class) r3;
        if (r4.isArray() == false) goto L8;
        Sequence r5 = SequencesKt.n(r3, TypesJVMKt$typeToString$unwrap$1.f86767b);
        return ((Class) SequencesKt.K(r5)).getName() + StringsKt.Q("[]", SequencesKt.x(r5));
    L8:
        String r6 = r4.getName();
        Intrinsics.g(r6, "getName(...)");
        return r6;
    L11:
        return r3.toString();
    }
}
