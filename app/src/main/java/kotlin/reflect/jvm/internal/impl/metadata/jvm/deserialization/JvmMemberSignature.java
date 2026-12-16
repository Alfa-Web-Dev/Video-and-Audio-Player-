package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JvmMemberSignature {

    public static final class Field extends JvmMemberSignature {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f89265b;

        public Field(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, CampaignEx.JSON_KEY_DESC);
            super(null);
            this.f89264a = r3;
            this.f89265b = r4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String a() {
            return c() + ':' + b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String b() {
            return this.f89265b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String c() {
            return this.f89264a;
        }

        public final String d() {
            return this.f89264a;
        }

        public final String e() {
            return this.f89265b;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Field) == true) goto L8;
            return false;
        L8:
            Field r6 = (Field) r5;
            if (Intrinsics.c(this.f89264a, r6.f89264a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f89265b, r6.f89265b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.f89264a.hashCode() * 31) + this.f89265b.hashCode();
        }
    }

    public static final class Method extends JvmMemberSignature {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f89267b;

        public Method(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, CampaignEx.JSON_KEY_DESC);
            super(null);
            this.f89266a = r3;
            this.f89267b = r4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String a() {
            return c() + b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String b() {
            return this.f89267b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        public String c() {
            return this.f89266a;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Method) == true) goto L8;
            return false;
        L8:
            Method r6 = (Method) r5;
            if (Intrinsics.c(this.f89266a, r6.f89266a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f89267b, r6.f89267b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.f89266a.hashCode() * 31) + this.f89267b.hashCode();
        }
    }

    public /* synthetic */ JvmMemberSignature(DefaultConstructorMarker r3) {
        this();
    }

    public abstract String a();

    public abstract String b();

    public abstract String c();

    public final String toString() {
        return a();
    }

    private JvmMemberSignature() {
    }
}
