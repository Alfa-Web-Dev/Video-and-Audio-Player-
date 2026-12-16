package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ExtensionRegistryLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ExtensionRegistryLite f40344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final ExtensionRegistryLite f40345c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f40346a;

    private static class ExtensionClassHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Class f40347a = null;

        static {
            f40347a = a();
        }

        static Class a() {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.Extension");
        L4:
            return null;
        }
    }

    private static final class ObjectIntPair {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f40348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f40349b;

        ObjectIntPair(Object r3, int r4) {
            this.f40348a = r3;
            this.f40349b = r4;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof ObjectIntPair) == true) goto L5;
            return false;
        L5:
            ObjectIntPair r5 = (ObjectIntPair) r4;
            if (this.f40348a == r5.f40348a) goto L8;
        L11:
            return false;
        L8:
            if (this.f40349b != r5.f40349b) goto L11;
            return true;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f40348a) * 65535) + this.f40349b;
        }
    }

    static {
        f40345c = new ExtensionRegistryLite(true);
    }

    ExtensionRegistryLite(boolean r3) {
        this.f40346a = Collections.EMPTY_MAP;
    }

    public static ExtensionRegistryLite b() {
        if (Android.f39998b == true) goto L5;
        ExtensionRegistryLite r3 = f40344b;
        if (r3 == null) goto L9;
        return r3;
    L9:
        monitor-enter(ExtensionRegistryLite.class);
        ExtensionRegistryLite r4 = f40344b;     // Catch: Throwable -> L13
        if (r4 != null) goto L15;
        r4 = ExtensionRegistryFactory.a();     // Catch: Throwable -> L13
        f40344b = r4;     // Catch: Throwable -> L13
    L15:
        monitor-exit(ExtensionRegistryLite.class);     // Catch: Throwable -> L13
        return r4;
    L13:
        th = move-exception;
        throw th;
    L5:
        return f40345c;
    }

    public GeneratedMessageLite.GeneratedExtension a(MessageLite r3, int r4) {
        return (GeneratedMessageLite.GeneratedExtension) this.f40346a.get(new ObjectIntPair(r3, r4));
    }
}
