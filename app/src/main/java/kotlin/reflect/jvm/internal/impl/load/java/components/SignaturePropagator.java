package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public interface SignaturePropagator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SignaturePropagator f88057a = null;

    public static class PropagatedSignature {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KotlinType f88058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final KotlinType f88059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f88060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f88061d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f88062e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f88063f;

        public PropagatedSignature(KotlinType r3, KotlinType r4, List r5, List r6, List r7, boolean r8) {
            if (r3 != null) goto L4;
            a(0);
        L4:
            if (r5 != null) goto L6;
            a(1);
        L6:
            if (r6 != null) goto L8;
            a(2);
        L8:
            if (r7 != null) goto L10;
            a(3);
        L10:
            this.f88058a = r3;
            this.f88059b = r4;
            this.f88060c = r5;
            this.f88061d = r6;
            this.f88062e = r7;
            this.f88063f = r8;
        }

        private static /* synthetic */ void a(int r10) {
            if (r10 == 4) goto L8;
            if (r10 == 5) goto L8;
            if (r10 == 6) goto L8;
            if (r10 == 7) goto L8;
            String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        L10:
            if (r10 == 4) goto L15;
            if (r10 == 5) goto L15;
            if (r10 == 6) goto L15;
            if (r10 == 7) goto L15;
            int r6 = 3;
        L16:
            Object[] r7 = new Object[r6];
            switch(r10) {
                case 1: goto L22;
                case 2: goto L21;
                case 3: goto L20;
                case 4: goto L19;
                case 5: goto L19;
                case 6: goto L19;
                case 7: goto L19;
                default: goto L18;
            };
        L18:
            r7[0] = "returnType";
        L24:
            if (r10 == 4) goto L32;
            if (r10 == 5) goto L31;
            if (r10 == 6) goto L30;
            if (r10 == 7) goto L29;
            r7[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
        L33:
            if (r10 == 4) goto L38;
            if (r10 == 5) goto L38;
            if (r10 == 6) goto L38;
            if (r10 == 7) goto L38;
            r7[2] = "<init>";
        L38:
            String r5 = String.format(r4, r7);
            if (r10 == 4) goto L45;
            if (r10 == 5) goto L45;
            if (r10 == 6) goto L45;
            if (r10 == 7) goto L45;
            throw new IllegalArgumentException(r5);
        L45:
            throw new IllegalStateException(r5);
        L29:
            r7[1] = "getErrors";
            goto L33
        L30:
            r7[1] = "getTypeParameters";
            goto L33
        L31:
            r7[1] = "getValueParameters";
            goto L33
        L32:
            r7[1] = "getReturnType";
            goto L33
        L19:
            r7[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            goto L24
        L20:
            r7[0] = "signatureErrors";
            goto L24
        L21:
            r7[0] = "typeParameters";
            goto L24
        L22:
            r7[0] = "valueParameters";
        L15:
            r6 = 2;
        L8:
            r4 = "@NotNull method %s.%s must not return null";
            goto L10
        }

        public List b() {
            List r3 = this.f88062e;
            if (r3 != null) goto L5;
            a(7);
        L5:
            return r3;
        }

        public KotlinType c() {
            return this.f88059b;
        }

        public KotlinType d() {
            KotlinType r3 = this.f88058a;
            if (r3 != null) goto L5;
            a(4);
        L5:
            return r3;
        }

        public List e() {
            List r3 = this.f88061d;
            if (r3 != null) goto L5;
            a(6);
        L5:
            return r3;
        }

        public List f() {
            List r3 = this.f88060c;
            if (r3 != null) goto L5;
            a(5);
        L5:
            return r3;
        }

        public boolean g() {
            return this.f88063f;
        }
    }

    static {
        f88057a = new AnonymousClass1();
    }

    PropagatedSignature a(JavaMethod r3, ClassDescriptor r4, KotlinType r5, KotlinType r6, List r7, List r8);

    void b(CallableMemberDescriptor r3, List r4);
}
