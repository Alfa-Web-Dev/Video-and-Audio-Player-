package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
public final class ProtoEnumFlags {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ProtoEnumFlags f90006a = null;

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90007a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f90008b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f90009c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f90010d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f90011e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f90012f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int[] f90013g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ int[] f90014h = null;

        static {
            int[] r3 = new int[ProtoBuf.Modality.values().length];
            r3[ProtoBuf.Modality.f88814b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L54
        L109:
            r3[ProtoBuf.Modality.f88815c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L55
        L121:
            r3[ProtoBuf.Modality.f88816d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L56
        L135:
            r3[ProtoBuf.Modality.f88817e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L57
        L10:
            f90007a = r3;
            int[] r4 = new int[Modality.values().length];
            r4[Modality.f87386b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L58
        L157:
            r4[Modality.f87388d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L59
        L93:
            r4[Modality.f87389e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L60
        L103:
            r4[Modality.f87387c.ordinal()] = 4;     // Catch: NoSuchFieldError -> L61
        L15:
            f90008b = r4;
            int[] r5 = new int[ProtoBuf.Visibility.values().length];
            r5[ProtoBuf.Visibility.f89099b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L62
        L127:
            r5[ProtoBuf.Visibility.f89100c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L63
        L139:
            r5[ProtoBuf.Visibility.f89103f.ordinal()] = 3;     // Catch: NoSuchFieldError -> L64
        L149:
            r5[ProtoBuf.Visibility.f89101d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L65
        L159:
            r5[ProtoBuf.Visibility.f89102e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L66
        L95:
            r5[ProtoBuf.Visibility.f89104g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L67
        L24:
            f90009c = r5;
            int[] r6 = new int[ProtoBuf.Class.Kind.values().length];
            r6[ProtoBuf.Class.Kind.f88677b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L68
        L129:
            r6[ProtoBuf.Class.Kind.f88678c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L69
        L141:
            r6[ProtoBuf.Class.Kind.f88679d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L70
        L151:
            r6[ProtoBuf.Class.Kind.f88680e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L71
        L161:
            r6[ProtoBuf.Class.Kind.f88681f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L72
        L97:
            r6[ProtoBuf.Class.Kind.f88682g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L73
        L107:
            r6[ProtoBuf.Class.Kind.f88683h.ordinal()] = 7;     // Catch: NoSuchFieldError -> L74
        L32:
            f90010d = r6;
            int[] r7 = new int[ClassKind.values().length];
            r7[ClassKind.f87352b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L75
        L131:
            r7[ClassKind.f87353c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L76
        L143:
            r7[ClassKind.f87354d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L77
        L153:
            r7[ClassKind.f87355e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L78
        L163:
            r7[ClassKind.f87356f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L79
        L99:
            r7[ClassKind.f87357g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L80
        L39:
            f90011e = r7;
            int[] r8 = new int[ProtoBuf.TypeParameter.Variance.values().length];
            r8[ProtoBuf.TypeParameter.Variance.f89024b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L81
        L123:
            r8[ProtoBuf.TypeParameter.Variance.f89025c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L82
        L133:
            r8[ProtoBuf.TypeParameter.Variance.f89026d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L83
        L43:
            f90012f = r8;
            int[] r9 = new int[ProtoBuf.Type.Argument.Projection.values().length];
            r9[ProtoBuf.Type.Argument.Projection.f88957b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L84
        L155:
            r9[ProtoBuf.Type.Argument.Projection.f88958c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L85
        L91:
            r9[ProtoBuf.Type.Argument.Projection.f88959d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L86
        L101:
            r9[ProtoBuf.Type.Argument.Projection.f88960e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L87
        L48:
            f90013g = r9;
            int[] r10 = new int[Variance.values().length];
            r10[Variance.f90371f.ordinal()] = 1;     // Catch: NoSuchFieldError -> L88
        L125:
            r10[Variance.f90372g.ordinal()] = 2;     // Catch: NoSuchFieldError -> L89
        L137:
            r10[Variance.f90370e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L90
        L52:
            f90014h = r10;
        }
    }

    static {
        f90006a = new ProtoEnumFlags();
    }

    private ProtoEnumFlags() {
    }

    public final ClassKind a(ProtoBuf.Class.Kind r3) {
        if (r3 != null) goto L4;
        int r4 = -1;
    L5:
        switch(r4) {
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L9;
            case 7: goto L9;
            default: goto L7;
        };
    L7:
        return ClassKind.f87352b;
    L9:
        return ClassKind.f87357g;
    L11:
        return ClassKind.f87356f;
    L13:
        return ClassKind.f87355e;
    L15:
        return ClassKind.f87354d;
    L17:
        return ClassKind.f87353c;
    L19:
        return ClassKind.f87352b;
    L4:
        r4 = WhenMappings.f90010d[r3.ordinal()];
        goto L5
    }

    public final Modality b(ProtoBuf.Modality r3) {
        if (r3 != null) goto L4;
        int r4 = -1;
    L6:
        if (r4 == 1) goto L22;
        if (r4 == 2) goto L20;
        if (r4 == 3) goto L18;
        if (r4 == 4) goto L16;
        return Modality.f87386b;
    L16:
        return Modality.f87387c;
    L18:
        return Modality.f87389e;
    L20:
        return Modality.f87388d;
    L22:
        return Modality.f87386b;
    L4:
        r4 = WhenMappings.f90007a[r3.ordinal()];
        goto L6
    }

    public final Variance c(ProtoBuf.Type.Argument.Projection r4) {
        Intrinsics.h(r4, "projection");
        int r3 = WhenMappings.f90013g[r4.ordinal()];
        if (r3 == 1) goto L19;
        if (r3 == 2) goto L17;
        if (r3 == 3) goto L15;
        if (r3 == 4) goto L13;
        throw new NoWhenBranchMatchedException();
    L13:
        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + r4);
    L15:
        return Variance.f90370e;
    L17:
        return Variance.f90372g;
    L19:
        return Variance.f90371f;
    }

    public final Variance d(ProtoBuf.TypeParameter.Variance r3) {
        Intrinsics.h(r3, "variance");
        int r4 = WhenMappings.f90012f[r3.ordinal()];
        if (r4 == 1) goto L15;
        if (r4 == 2) goto L13;
        if (r4 != 3) goto L11;
        return Variance.f90370e;
    L11:
        throw new NoWhenBranchMatchedException();
    L13:
        return Variance.f90372g;
    L15:
        return Variance.f90371f;
    }
}
