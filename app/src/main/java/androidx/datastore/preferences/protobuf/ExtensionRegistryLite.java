package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ExtensionRegistryLite {
    static final ExtensionRegistryLite EMPTY_REGISTRY_LITE = null;
    static final String EXTENSION_CLASS_NAME = "androidx.datastore.preferences.protobuf.Extension";
    private static volatile boolean eagerlyParseMessageSets = false;
    private static volatile ExtensionRegistryLite emptyRegistry;
    private final Map<ObjectIntPair, GeneratedMessageLite.GeneratedExtension<?, ?>> extensionsByNumber;

    private static class ExtensionClassHolder {
        static final Class<?> INSTANCE = null;

        static {
            INSTANCE = resolveExtensionClass();
        }

        private ExtensionClassHolder() {
        }

        static Class<?> resolveExtensionClass() {
            return Class.forName(ExtensionRegistryLite.EXTENSION_CLASS_NAME);
        L4:
            return null;
        }
    }

    private static final class ObjectIntPair {
        private final int number;
        private final Object object;

        ObjectIntPair(Object r3, int r4) {
            this.object = r3;
            this.number = r4;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof ObjectIntPair) == true) goto L5;
            return false;
        L5:
            ObjectIntPair r5 = (ObjectIntPair) r4;
            if (this.object == r5.object) goto L8;
        L11:
            return false;
        L8:
            if (this.number != r5.number) goto L11;
            return true;
        }

        public int hashCode() {
            return (System.identityHashCode(this.object) * 65535) + this.number;
        }
    }

    static {
        EMPTY_REGISTRY_LITE = new ExtensionRegistryLite(true);
    }

    ExtensionRegistryLite() {
        this.extensionsByNumber = new HashMap();
    }

    public static ExtensionRegistryLite getEmptyRegistry() {
        if (Protobuf.assumeLiteRuntime == true) goto L5;
        ExtensionRegistryLite r3 = emptyRegistry;
        if (r3 == null) goto L9;
        return r3;
    L9:
        monitor-enter(ExtensionRegistryLite.class);
        ExtensionRegistryLite r4 = emptyRegistry;     // Catch: Throwable -> L13
        if (r4 != null) goto L15;
        r4 = ExtensionRegistryFactory.createEmpty();     // Catch: Throwable -> L13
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
        if (Protobuf.assumeLiteRuntime == false) goto L7;
        return new ExtensionRegistryLite();
    L7:
        return ExtensionRegistryFactory.create();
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
        if (Protobuf.assumeLiteRuntime == false) goto L8;
        return;
    L8:
        if (ExtensionRegistryFactory.isFullRegistry(this) == false) goto L17;
        getClass().getMethod("add", new Class[]{ExtensionClassHolder.INSTANCE}).invoke(this, new Object[]{r4});     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", new Object[]{r4}), e);
    }

    ExtensionRegistryLite(boolean r3) {
        this.extensionsByNumber = Collections.EMPTY_MAP;
    }
}
