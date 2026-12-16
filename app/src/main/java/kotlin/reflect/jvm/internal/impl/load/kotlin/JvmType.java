package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JvmType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f88475a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Primitive f88476b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Primitive f88477c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Primitive f88478d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Primitive f88479e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Primitive f88480f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Primitive f88481g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Primitive f88482h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Primitive f88483i = null;

    public static final class Array extends JvmType {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final JvmType f88484j;

        public Array(JvmType r3) {
            Intrinsics.h(r3, "elementType");
            super(null);
            this.f88484j = r3;
        }

        public final JvmType i() {
            return this.f88484j;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Primitive a() {
            return JvmType.a();
        }

        public final Primitive b() {
            return JvmType.b();
        }

        public final Primitive c() {
            return JvmType.c();
        }

        public final Primitive d() {
            return JvmType.d();
        }

        public final Primitive e() {
            return JvmType.e();
        }

        public final Primitive f() {
            return JvmType.f();
        }

        public final Primitive g() {
            return JvmType.g();
        }

        public final Primitive h() {
            return JvmType.h();
        }

        private Companion() {
        }
    }

    public static final class Object extends JvmType {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f88485j;

        public Object(String r3) {
            Intrinsics.h(r3, "internalName");
            super(null);
            this.f88485j = r3;
        }

        public final String i() {
            return this.f88485j;
        }
    }

    public static final class Primitive extends JvmType {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final JvmPrimitiveType f88486j;

        public Primitive(JvmPrimitiveType r3) {
            super(null);
            this.f88486j = r3;
        }

        public final JvmPrimitiveType i() {
            return this.f88486j;
        }
    }

    static {
        f88475a = new Companion(null);
        f88476b = new Primitive(JvmPrimitiveType.f89767e);
        f88477c = new Primitive(JvmPrimitiveType.f89768f);
        f88478d = new Primitive(JvmPrimitiveType.f89769g);
        f88479e = new Primitive(JvmPrimitiveType.f89770h);
        f88480f = new Primitive(JvmPrimitiveType.f89771i);
        f88481g = new Primitive(JvmPrimitiveType.f89772j);
        f88482h = new Primitive(JvmPrimitiveType.f89773k);
        f88483i = new Primitive(JvmPrimitiveType.f89774l);
    }

    public /* synthetic */ JvmType(DefaultConstructorMarker r3) {
        this();
    }

    public static final /* synthetic */ Primitive a() {
        return f88476b;
    }

    public static final /* synthetic */ Primitive b() {
        return f88478d;
    }

    public static final /* synthetic */ Primitive c() {
        return f88477c;
    }

    public static final /* synthetic */ Primitive d() {
        return f88483i;
    }

    public static final /* synthetic */ Primitive e() {
        return f88481g;
    }

    public static final /* synthetic */ Primitive f() {
        return f88480f;
    }

    public static final /* synthetic */ Primitive g() {
        return f88482h;
    }

    public static final /* synthetic */ Primitive h() {
        return f88479e;
    }

    public String toString() {
        return JvmTypeFactoryImpl.f88487a.l(this);
    }

    private JvmType() {
    }
}
