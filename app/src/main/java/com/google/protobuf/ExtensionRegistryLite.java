package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ExtensionRegistryLite {
    static final ExtensionRegistryLite EMPTY_REGISTRY_LITE = null;
    static final String EXTENSION_CLASS_NAME = "com.google.protobuf.Extension";
    private static boolean doFullRuntimeInheritanceCheck = true;
    private static volatile boolean eagerlyParseMessageSets = false;
    private static volatile ExtensionRegistryLite emptyRegistry;
    private final Map<ObjectIntPair, GeneratedMessageLite.GeneratedExtension<?, ?>> extensionsByNumber;

    private static class ExtensionClassHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Class f45228a = null;

        static {
            f45228a = a();
        }

        static Class a() {
            return Class.forName(ExtensionRegistryLite.EXTENSION_CLASS_NAME);
        L4:
            return null;
        }
    }

    private static final class ObjectIntPair {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f45229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f45230b;

        ObjectIntPair(Object r3, int r4) {
            this.f45229a = r3;
            this.f45230b = r4;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof ObjectIntPair) == true) goto L5;
            return false;
        L5:
            ObjectIntPair r5 = (ObjectIntPair) r4;
            if (this.f45229a == r5.f45229a) goto L8;
        L11:
            return false;
        L8:
            if (this.f45230b != r5.f45230b) goto L11;
            return true;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f45229a) * 65535) + this.f45230b;
        }
    }

    static {
        EMPTY_REGISTRY_LITE = new ExtensionRegistryLite(true);
    }

    ExtensionRegistryLite() {
        this.extensionsByNumber = new HashMap();
    }

    public static ExtensionRegistryLite getEmptyRegistry() {
        if (doFullRuntimeInheritanceCheck == false) goto L5;
        ExtensionRegistryLite r3 = emptyRegistry;
        if (r3 == null) goto L9;
        return r3;
    L9:
        monitor-enter(ExtensionRegistryLite.class);
        ExtensionRegistryLite r4 = emptyRegistry;     // Catch: Throwable -> L13
        if (r4 != null) goto L15;
        r4 = ExtensionRegistryFactory.b();     // Catch: Throwable -> L13
        emptyRegistry = r4;     // Catch: Throwable -> L13
    L15:
        monitor-exit(ExtensionRegistryLite.class);     // Catch: Throwable -> L13
        return r4;
    L13:
        th = move-exception;
        throw th;
    L5:
        return EMPTY_REGISTRY_LITE;
    }

    public static boolean isEagerlyParseMessageSets() {
        return eagerlyParseMessageSets;
    }

    public static ExtensionRegistryLite newInstance() {
        if (doFullRuntimeInheritanceCheck == false) goto L7;
        return ExtensionRegistryFactory.a();
    L7:
        return new ExtensionRegistryLite();
    }

    public static void setEagerlyParseMessageSets(boolean r3) {
        eagerlyParseMessageSets = r3;
    }

    public final void add(GeneratedMessageLite.GeneratedExtension<?, ?> r5) {
        this.extensionsByNumber.put(new ObjectIntPair(r5.getContainingTypeDefaultInstance(), r5.getNumber()), r5);
    }

    public <ContainingType extends MessageLite> GeneratedMessageLite.GeneratedExtension<ContainingType, ?> findLiteExtensionByNumber(ContainingType r3, int r4) {
        return (GeneratedMessageLite.GeneratedExtension) this.extensionsByNumber.get(new ObjectIntPair(r3, r4));
    }

    public ExtensionRegistryLite getUnmodifiable() {
        return new ExtensionRegistryLite(this);
    }

    ExtensionRegistryLite(ExtensionRegistryLite r3) {
        if (r3 != EMPTY_REGISTRY_LITE) goto L6;
        this.extensionsByNumber = Collections.EMPTY_MAP;
        return;
    L6:
        this.extensionsByNumber = Collections.unmodifiableMap(r3.extensionsByNumber);
    }

    public final void add(ExtensionLite<?, ?> r4) {
        if (GeneratedMessageLite.GeneratedExtension.class.isAssignableFrom(r4.getClass()) == false) goto L6;
        add((GeneratedMessageLite.GeneratedExtension) r4);
    L6:
        if (doFullRuntimeInheritanceCheck == true) goto L8;
        return;
    L8:
        if (ExtensionRegistryFactory.d(this) == false) goto L17;
        getClass().getMethod("add", new Class[]{ExtensionClassHolder.f45228a}).invoke(this, new Object[]{r4});     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", new Object[]{r4}), e);
    }

    ExtensionRegistryLite(boolean r3) {
        this.extensionsByNumber = Collections.EMPTY_MAP;
    }
}
