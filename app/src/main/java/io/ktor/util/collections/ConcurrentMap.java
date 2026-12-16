package io.ktor.util.collections;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import r2.a;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\u00162\u0014\u0010\u001c\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010\u0013J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R \u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010!R&\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010/0.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00101R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00028\u0001058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lio/ktor/util/collections/ConcurrentMap;", "Key", "Value", "", "", "initialCapacity", "<init>", "(I)V", "key", "Lkotlin/Function0;", "block", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "containsKey", "(Ljava/lang/Object;)Z", "value", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "", "clear", "()V", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", TypedValues.TransitionType.S_FROM, "putAll", "(Ljava/util/Map;)V", "remove", "hashCode", "()I", "", "other", "equals", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "delegate", "g", "size", "", "", "e", "()Ljava/util/Set;", "entries", "f", "keys", "", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/Collection;", "values", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConcurrentMap<Key, Value> implements Map<Key, Value>, KMutableMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f83980a;

    public ConcurrentMap(int r3) {
        this.f83980a = new ConcurrentHashMap(r3);
    }

    public static /* synthetic */ Object a(Function0 r3, Object r4) {
        return d(r3, r4);
    }

    private static final Object d(Function0 r3, Object r4) {
        Intrinsics.h(r3, "$block");
        return r3.invoke();
    }

    public final Object c(Object r3, final Function0 r4) {
        Intrinsics.h(r4, "block");
        return this.f83980a.computeIfAbsent(r3, new a(r4));
    }

    @Override // java.util.Map
    public void clear() {
        this.f83980a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object r3) {
        return this.f83980a.containsKey(r3);
    }

    @Override // java.util.Map
    public boolean containsValue(Object r3) {
        return this.f83980a.containsValue(r3);
    }

    public Set e() {
        Set r3 = this.f83980a.entrySet();
        Intrinsics.g(r3, "delegate.entries");
        return r3;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return e();
    }

    @Override // java.util.Map
    public boolean equals(Object r3) {
        if ((r3 instanceof Map) == true) goto L7;
        return false;
    L7:
        return Intrinsics.c(r3, this.f83980a);
    }

    public Set f() {
        Set r3 = this.f83980a.keySet();
        Intrinsics.g(r3, "delegate.keys");
        return r3;
    }

    public int g() {
        return this.f83980a.size();
    }

    @Override // java.util.Map
    public Object get(Object r3) {
        return this.f83980a.get(r3);
    }

    public Collection h() {
        Collection r3 = this.f83980a.values();
        Intrinsics.g(r3, "delegate.values");
        return r3;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f83980a.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f83980a.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return f();
    }

    @Override // java.util.Map
    public Object put(Object r3, Object r4) {
        return this.f83980a.put(r3, r4);
    }

    @Override // java.util.Map
    public void putAll(Map r3) {
        Intrinsics.h(r3, TypedValues.TransitionType.S_FROM);
        this.f83980a.putAll(r3);
    }

    @Override // java.util.Map
    public Object remove(Object r3) {
        return this.f83980a.remove(r3);
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return g();
    }

    public String toString() {
        return "ConcurrentMapJvm by " + this.f83980a;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return h();
    }

    public /* synthetic */ ConcurrentMap(int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = 32;
    L5:
        this(r3);
    }
}
