package androidx.collection;

import androidx.annotation.IntRange;
import androidx.collection.internal.Lock;
import androidx.collection.internal.LruHashMap;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u000f\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0011\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0007\u001a\u00020\u0005J/\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u00012\b\u0010\u0019\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0015J\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\u001c\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\u0013J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u001d\u0010\u001d\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001¢\u0006\u0002\u0010\u001fJ\u0006\u0010\u000f\u001a\u00020\u0005J\u0015\u0010 \u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0002\u0010\u0013J\u0012\u0010!\u001a\u00020\u00152\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0016J\u001d\u0010\"\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010#J\u0006\u0010\u0010\u001a\u00020\u0005J\u001d\u0010$\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0014¢\u0006\u0002\u0010#J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010&J\b\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Landroidx/collection/LruCache;", "K", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "maxSize", "", "(I)V", "createCount", "evictionCount", "hitCount", "lock", "Landroidx/collection/internal/Lock;", "map", "Landroidx/collection/internal/LruHashMap;", "missCount", "putCount", "size", "create", "key", "(Ljava/lang/Object;)Ljava/lang/Object;", "entryRemoved", "", "evicted", "", "oldValue", "newValue", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "evictAll", "get", "put", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "resize", "safeSizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "sizeOf", "snapshot", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "trimToSize", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public class LruCache<K, V> {
    private int createCount;
    private int evictionCount;
    private int hitCount;

    @NotNull
    private final Lock lock;

    @NotNull
    private final LruHashMap<K, V> map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public LruCache(@IntRange(from = 1, to = Long.MAX_VALUE) int r3) {
        this.maxSize = r3;
        if (r3 <= 0) goto L7;
        this.map = new LruHashMap(0, 0.75f);
        this.lock = new Lock();
        return;
    L7:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private final int safeSizeOf(K r3, V r4) {
        int r5 = sizeOf(r3, r4);
        if (r5 < 0) goto L6;
        return r5;
    L6:
        throw new IllegalStateException(("Negative size: " + r3 + '=' + r4).toString());
    }

    @Nullable
    protected V create(@NotNull K r3) {
        Intrinsics.h(r3, "key");
        return null;
    }

    public final int createCount() {
        Lock r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.createCount;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    protected void entryRemoved(boolean r3, @NotNull K r4, @NotNull V r5, @Nullable V r6) {
        Intrinsics.h(r4, "key");
        Intrinsics.h(r5, "oldValue");
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int evictionCount() {
        Lock r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.evictionCount;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    public final V get(@NotNull K r6) {
        Intrinsics.h(r6, "key");
        Lock r3 = this.lock;
        monitor-enter(r3);
        V r4 = this.map.get(r6);     // Catch: Throwable -> L9
        if (r4 == null) goto L11;
        this.hitCount++;     // Catch: Throwable -> L9
        monitor-exit(r3);
        return r4;
    L11:
        this.missCount++;     // Catch: Throwable -> L9
        monitor-exit(r3);
        V r5 = create(r6);
        if (r5 != null) goto L17;
        return null;
    L17:
        Lock r7 = this.lock;
        monitor-enter(r7);
        this.createCount++;     // Catch: Throwable -> L22
        V r8 = (V) this.map.put(r6, r5);
        if (r8 == null) goto L24;
        this.map.put(r6, r8);     // Catch: Throwable -> L22
    L25:
        monitor-exit(r7);
        if (r8 == null) goto L29;
        entryRemoved(false, r6, r5, r8);
        return r8;
    L29:
        trimToSize(this.maxSize);
        return r5;
    L24:
        this.size += safeSizeOf(r6, r5);     // Catch: Throwable -> L22
        Unit r9 = Unit.f86163a;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L9:
        th = move-exception;
        throw th;
    }

    public final int hitCount() {
        Lock r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.hitCount;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final int maxSize() {
        Lock r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.maxSize;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final int missCount() {
        Lock r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.missCount;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final V put(@NotNull K r5, @NotNull V r6) {
        Intrinsics.h(r5, "key");
        Intrinsics.h(r6, "value");
        Lock r3 = this.lock;
        monitor-enter(r3);
        this.putCount++;     // Catch: Throwable -> L7
        this.size += safeSizeOf(r5, r6);     // Catch: Throwable -> L7
        V r4 = this.map.put(r5, r6);     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        this.size -= safeSizeOf(r5, r4);     // Catch: Throwable -> L7
    L9:
        Unit r7 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(r3);
        if (r4 == null) goto L13;
        entryRemoved(false, r5, r4, r6);
    L13:
        trimToSize(this.maxSize);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final int putCount() {
        Lock r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.putCount;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final V remove(@NotNull K r5) {
        Intrinsics.h(r5, "key");
        Lock r3 = this.lock;
        monitor-enter(r3);
        V r4 = this.map.remove(r5);     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        this.size -= safeSizeOf(r5, r4);     // Catch: Throwable -> L7
    L9:
        Unit r6 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(r3);
        if (r4 == null) goto L13;
        entryRemoved(false, r5, r4, null);
    L13:
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void resize(@IntRange(from = 1, to = Long.MAX_VALUE) int r3) {
        if (r3 <= 0) goto L13;
        Lock r4 = this.lock;
        monitor-enter(r4);
        this.maxSize = r3;     // Catch: Throwable -> L9
        Unit r5 = Unit.f86163a;     // Catch: Throwable -> L9
        monitor-exit(r4);
        trimToSize(r3);
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final int size() {
        Lock r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.size;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    protected int sizeOf(@NotNull K r3, @NotNull V r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "value");
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final Map<K, V> snapshot() {
        LinkedHashMap r3 = new LinkedHashMap();
        Lock r4 = this.lock;
        monitor-enter(r4);
        Iterator<T> r5 = this.map.getEntries().iterator();     // Catch: Throwable -> L8
    L6:
        if (r5.hasNext() == false) goto L10;
        Map.Entry r6 = (Map.Entry) r5.next();     // Catch: Throwable -> L8
        r3.put(r6.getKey(), r6.getValue());     // Catch: Throwable -> L8
        goto L6
    L10:
        Unit r7 = Unit.f86163a;     // Catch: Throwable -> L8
        monitor-exit(r4);
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    @NotNull
    public String toString() {
        Lock r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.hitCount;     // Catch: Throwable -> L7
        int r5 = this.missCount + r4;     // Catch: Throwable -> L7
        if (r5 == 0) goto L9;
        int r6 = (r4 * 100) / r5;     // Catch: Throwable -> L7
    L10:
        String r7 = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + r6 + "%]";     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r7;
    L9:
        r6 = 0;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void trimToSize(int r6) {
    L2:
        Lock r3 = this.lock;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.size < 0) goto L28;
        if (this.map.isEmpty() == false) goto L14;
        if (this.size != 0) goto L28;
    L14:
        if (this.size <= r6) goto L25;
        if (this.map.isEmpty() == true) goto L25;
        Map.Entry r4 = (Map.Entry) CollectionsKt.s0(this.map.getEntries());     // Catch: Throwable -> L11
        if (r4 == null) goto L20;
        Object r5 = r4.getKey();     // Catch: Throwable -> L11
        Object r7 = r4.getValue();     // Catch: Throwable -> L11
        this.map.remove((K) r5);     // Catch: Throwable -> L11
        this.size -= safeSizeOf(r5, r7);     // Catch: Throwable -> L11
        this.evictionCount++;     // Catch: Throwable -> L11
        monitor-exit(r3);
        entryRemoved(true, r5, r7, null);
        goto L2
    L20:
        monitor-exit(r3);
        return;
    L25:
        monitor-exit(r3);
        return;
    L28:
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");     // Catch: Throwable -> L11
    }
}
