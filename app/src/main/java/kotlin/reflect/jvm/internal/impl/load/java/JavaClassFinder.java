package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaClassFinder {

    public static final class Request {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClassId f87899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f87900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final JavaClass f87901c;

        public Request(ClassId r3, byte[] r4, JavaClass r5) {
            Intrinsics.h(r3, "classId");
            this.f87899a = r3;
            this.f87900b = r4;
            this.f87901c = r5;
        }

        public final ClassId a() {
            return this.f87899a;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Request) == true) goto L8;
            return false;
        L8:
            Request r6 = (Request) r5;
            if (Intrinsics.c(this.f87899a, r6.f87899a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f87900b, r6.f87900b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.f87901c, r6.f87901c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            int r3 = this.f87899a.hashCode() * 31;
            byte[] r4 = this.f87900b;
            int r5 = 0;
            if (r4 != null) goto L5;
            int r6 = 0;
        L6:
            int r7 = (r3 + r6) * 31;
            JavaClass r8 = this.f87901c;
            if (r8 == null) goto L11;
            r5 = r8.hashCode();
        L11:
            return r7 + r5;
        L5:
            r6 = Arrays.hashCode(r4);
            goto L6
        }

        public String toString() {
            return "Request(classId=" + this.f87899a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f87900b) + ", outerClass=" + this.f87901c + ')';
        }

        public /* synthetic */ Request(ClassId r3, byte[] r4, JavaClass r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 2) == 0) goto L6;
            r4 = null;
        L6:
            if ((r6 & 4) == 0) goto L8;
            r5 = null;
        L8:
            this(r3, r4, r5);
        }
    }

    Set a(FqName r3);

    JavaClass b(Request r3);

    JavaPackage c(FqName r3, boolean r4);
}
