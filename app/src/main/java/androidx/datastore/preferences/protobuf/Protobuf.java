package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class Protobuf {
    private static final Protobuf INSTANCE = null;
    static boolean assumeLiteRuntime;
    private final ConcurrentMap<Class<?>, Schema<?>> schemaCache;
    private final SchemaFactory schemaFactory;

    static {
        INSTANCE = new Protobuf();
        assumeLiteRuntime = false;
    }

    private Protobuf() {
        this.schemaCache = new ConcurrentHashMap();
        this.schemaFactory = new ManifestSchemaFactory();
    }

    public static Protobuf getInstance() {
        return INSTANCE;
    }

    int getTotalSchemaSize() {
        Iterator<Schema<?>> r3 = this.schemaCache.values().iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L8;
        Schema<?> r5 = r3.next();
        if ((r5 instanceof MessageSchema) == false) goto L4;
        r4 = r4 + ((MessageSchema) r5).getSchemaSize();
        goto L4
    L8:
        return r4;
    }

    <T> boolean isInitialized(T r3) {
        return schemaFor(r3).isInitialized(r3);
    }

    public <T> void makeImmutable(T r3) {
        schemaFor(r3).makeImmutable(r3);
    }

    public <T> void mergeFrom(T r3, Reader r4) throws IOException {
        mergeFrom(r3, r4, ExtensionRegistryLite.getEmptyRegistry());
    }

    public Schema<?> registerSchema(Class<?> r3, Schema<?> r4) {
        Internal.checkNotNull(r3, "messageType");
        Internal.checkNotNull(r4, "schema");
        return this.schemaCache.putIfAbsent(r3, r4);
    }

    @CanIgnoreReturnValue
    public Schema<?> registerSchemaOverride(Class<?> r3, Schema<?> r4) {
        Internal.checkNotNull(r3, "messageType");
        Internal.checkNotNull(r4, "schema");
        return this.schemaCache.put(r3, r4);
    }

    public <T> Schema<T> schemaFor(Class<T> r3) {
        Internal.checkNotNull(r3, "messageType");
        Schema<T> r4 = (Schema) this.schemaCache.get(r3);
        if (r4 != null) goto L7;
        r4 = this.schemaFactory.createSchema(r3);
        Schema<T> r5 = (Schema<T>) registerSchema(r3, r4);
        if (r5 == null) goto L7;
        return r5;
    L7:
        return r4;
    }

    public <T> void writeTo(T r3, Writer r4) throws IOException {
        schemaFor(r3).writeTo(r3, r4);
    }

    public <T> void mergeFrom(T r3, Reader r4, ExtensionRegistryLite r5) throws IOException {
        schemaFor(r3).mergeFrom(r3, r4, r5);
    }

    public <T> Schema<T> schemaFor(T r3) {
        return schemaFor(r3.getClass());
    }
}
