package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ExtensionRegistryLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExtensionRegistryLite f89422b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f89423a;

    private static final class ObjectIntPair {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f89424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f89425b;

        ObjectIntPair(Object r3, int r4) {
            this.f89424a = r3;
            this.f89425b = r4;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof ObjectIntPair) == true) goto L5;
            return false;
        L5:
            ObjectIntPair r5 = (ObjectIntPair) r4;
            if (this.f89424a == r5.f89424a) goto L8;
        L11:
            return false;
        L8:
            if (this.f89425b != r5.f89425b) goto L11;
            return true;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f89424a) * 65535) + this.f89425b;
        }
    }

    static {
        f89422b = new ExtensionRegistryLite(true);
    }

    ExtensionRegistryLite() {
        this.f89423a = new HashMap();
    }

    public static ExtensionRegistryLite c() {
        return f89422b;
    }

    public static ExtensionRegistryLite d() {
        return new ExtensionRegistryLite();
    }

    public final void a(GeneratedMessageLite.GeneratedExtension r5) {
        this.f89423a.put(new ObjectIntPair(r5.b(), r5.d()), r5);
    }

    public GeneratedMessageLite.GeneratedExtension b(MessageLite r3, int r4) {
        return (GeneratedMessageLite.GeneratedExtension) this.f89423a.get(new ObjectIntPair(r3, r4));
    }

    private ExtensionRegistryLite(boolean r3) {
        this.f89423a = Collections.EMPTY_MAP;
    }
}
