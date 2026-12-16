package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class ExtensionRegistryFactory {
    static final Class<?> EXTENSION_REGISTRY_CLASS = null;
    static final String FULL_REGISTRY_CLASS_NAME = "androidx.datastore.preferences.protobuf.ExtensionRegistry";

    static {
        EXTENSION_REGISTRY_CLASS = reflectExtensionRegistry();
    }

    ExtensionRegistryFactory() {
    }

    public static ExtensionRegistryLite create() {
        ExtensionRegistryLite r3 = invokeSubclassFactory("newInstance");
        if (r3 == null) goto L6;
        return r3;
    L6:
        return new ExtensionRegistryLite();
    }

    public static ExtensionRegistryLite createEmpty() {
        ExtensionRegistryLite r3 = invokeSubclassFactory("getEmptyRegistry");
        if (r3 == null) goto L6;
        return r3;
    L6:
        return ExtensionRegistryLite.EMPTY_REGISTRY_LITE;
    }

    private static final ExtensionRegistryLite invokeSubclassFactory(String r3) {
        Class<?> r4 = EXTENSION_REGISTRY_CLASS;
        if (r4 != null) goto L8;
        return null;
    L8:
        return (ExtensionRegistryLite) r4.getDeclaredMethod(r3, null).invoke(null, null);
    L7:
        return null;
    }

    static boolean isFullRegistry(ExtensionRegistryLite r3) {
        if (Protobuf.assumeLiteRuntime == true) goto L10;
        Class<?> r4 = EXTENSION_REGISTRY_CLASS;
        if (r4 != null) goto L7;
        return false;
    L7:
        if (r4.isAssignableFrom(r3.getClass()) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    static Class<?> reflectExtensionRegistry() {
        return Class.forName(FULL_REGISTRY_CLASS_NAME);
    L4:
        return null;
    }
}
