package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;

/* JADX INFO: loaded from: classes7.dex */
public interface KotlinClassFinder extends KotlinMetadataFinder {

    public static abstract class Result {

        public static final class ClassFileContent extends Result {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final byte[] f88489a;

            public final byte[] b() {
                return this.f88489a;
            }
        }

        public static final class KotlinClass extends Result {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final KotlinJvmBinaryClass f88490a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final byte[] f88491b;

            public KotlinClass(KotlinJvmBinaryClass r3, byte[] r4) {
                Intrinsics.h(r3, "kotlinJvmBinaryClass");
                super(null);
                this.f88490a = r3;
                this.f88491b = r4;
            }

            public final KotlinJvmBinaryClass b() {
                return this.f88490a;
            }

            public /* synthetic */ KotlinClass(KotlinJvmBinaryClass r3, byte[] r4, int r5, DefaultConstructorMarker r6) {
                if ((r5 & 2) == 0) goto L5;
                r4 = null;
            L5:
                this(r3, r4);
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker r3) {
            this();
        }

        public final KotlinJvmBinaryClass a() {
            if ((this instanceof KotlinClass) == false) goto L5;
            KotlinClass r3 = (KotlinClass) this;
        L6:
            if (r3 != null) goto L8;
            return null;
        L8:
            return r3.b();
        L5:
            r3 = null;
            goto L6
        }

        private Result() {
        }
    }

    Result a(ClassId r3, JvmMetadataVersion r4);

    Result b(JavaClass r3, JvmMetadataVersion r4);
}
