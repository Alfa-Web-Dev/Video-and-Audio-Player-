package kotlin.reflect.jvm.internal.impl.descriptors;

import cz.msebera.android.httpclient.client.cache.HeaderConstants;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class Visibilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Visibilities f87426a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f87427b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Public f87428c = null;

    public static final class Inherited extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Inherited f87429c = null;

        static {
            f87429c = new Inherited();
        }

        private Inherited() {
            super("inherited", false);
        }
    }

    public static final class Internal extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Internal f87430c = null;

        static {
            f87430c = new Internal();
        }

        private Internal() {
            super("internal", false);
        }
    }

    public static final class InvisibleFake extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final InvisibleFake f87431c = null;

        static {
            f87431c = new InvisibleFake();
        }

        private InvisibleFake() {
            super("invisible_fake", false);
        }
    }

    public static final class Local extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Local f87432c = null;

        static {
            f87432c = new Local();
        }

        private Local() {
            super("local", false);
        }
    }

    public static final class Private extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Private f87433c = null;

        static {
            f87433c = new Private();
        }

        private Private() {
            super(HeaderConstants.PRIVATE, false);
        }
    }

    public static final class PrivateToThis extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PrivateToThis f87434c = null;

        static {
            f87434c = new PrivateToThis();
        }

        private PrivateToThis() {
            super("private_to_this", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public String b() {
            return "private/*private to this*/";
        }
    }

    public static final class Protected extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Protected f87435c = null;

        static {
            f87435c = new Protected();
        }

        private Protected() {
            super("protected", true);
        }
    }

    public static final class Public extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Public f87436c = null;

        static {
            f87436c = new Public();
        }

        private Public() {
            super(HeaderConstants.PUBLIC, true);
        }
    }

    public static final class Unknown extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Unknown f87437c = null;

        static {
            f87437c = new Unknown();
        }

        private Unknown() {
            super("unknown", false);
        }
    }

    static {
        f87426a = new Visibilities();
        Map r3 = MapsKt.c();
        r3.put(PrivateToThis.f87434c, 0);
        r3.put(Private.f87433c, 0);
        r3.put(Internal.f87430c, 1);
        r3.put(Protected.f87435c, 1);
        Public r4 = Public.f87436c;
        r3.put(r4, 2);
        f87427b = MapsKt.b(r3);
        f87428c = r4;
    }

    private Visibilities() {
    }

    public final Integer a(Visibility r3, Visibility r4) {
        Intrinsics.h(r3, "first");
        Intrinsics.h(r4, "second");
        if (r3 == r4) goto L5;
        Map r5 = f87427b;
        Integer r6 = (Integer) r5.get(r3);
        Integer r7 = (Integer) r5.get(r4);
        if (r6 == null) goto L14;
        if (r7 != null) goto L10;
        return null;
    L10:
        if (Intrinsics.c(r6, r7) == false) goto L13;
        return null;
    L13:
        return Integer.valueOf(r6.intValue() - r7.intValue());
    L14:
        return null;
    L5:
        return 0;
    }

    public final boolean b(Visibility r3) {
        Intrinsics.h(r3, "visibility");
        if (r3 != Private.f87433c) goto L5;
        return true;
    L5:
        if (r3 == PrivateToThis.f87434c) goto L11;
        return false;
    L11:
        return true;
    }
}
