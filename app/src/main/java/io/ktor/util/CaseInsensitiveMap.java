package io.ktor.util;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J!\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u00122\u0014\u0010\u0017\u001a\u0010\u0012\u0006\b\u0001\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u001a\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010$\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001fR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R&\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000)0%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010'R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lio/ktor/util/CaseInsensitiveMap;", "", "Value", "", "", "<init>", "()V", "key", "", "a", "(Ljava/lang/String;)Z", "value", "containsValue", "(Ljava/lang/Object;)Z", "c", "(Ljava/lang/String;)Ljava/lang/Object;", "isEmpty", "()Z", "", "clear", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "", TypedValues.TransitionType.S_FROM, "putAll", "(Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "other", "equals", "", "hashCode", "()I", "Lio/ktor/util/CaseInsensitiveString;", "Ljava/util/Map;", "delegate", "f", "size", "", "e", "()Ljava/util/Set;", "keys", "", "d", "entries", "", "g", "()Ljava/util/Collection;", "values", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CaseInsensitiveMap<Value> implements Map<String, Value>, KMutableMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f83836a;

    public CaseInsensitiveMap() {
        this.f83836a = new LinkedHashMap();
    }

    public boolean a(String r3) {
        Intrinsics.h(r3, "key");
        return this.f83836a.containsKey(new CaseInsensitiveString(r3));
    }

    public Object c(String r3) {
        Intrinsics.h(r3, "key");
        return this.f83836a.get(TextKt.a(r3));
    }

    @Override // java.util.Map
    public void clear() {
        this.f83836a.clear();
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object r3) {
        if ((r3 instanceof String) == true) goto L7;
        return false;
    L7:
        return a((String) r3);
    }

    @Override // java.util.Map
    public boolean containsValue(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return this.f83836a.containsValue(r3);
    }

    public Set d() {
        return new DelegatingMutableSet(this.f83836a.entrySet(), CaseInsensitiveMap$entries$1.f83837i, CaseInsensitiveMap$entries$2.f83838i);
    }

    public Set e() {
        return new DelegatingMutableSet(this.f83836a.keySet(), CaseInsensitiveMap$keys$1.f83839i, CaseInsensitiveMap$keys$2.f83840i);
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return d();
    }

    @Override // java.util.Map
    public boolean equals(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if ((r3 instanceof CaseInsensitiveMap) == true) goto L7;
        return false;
    L7:
        return Intrinsics.c(((CaseInsensitiveMap) r3).f83836a, this.f83836a);
    }

    public int f() {
        return this.f83836a.size();
    }

    public Collection g() {
        return this.f83836a.values();
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object r3) {
        if ((r3 instanceof String) == true) goto L7;
        return null;
    L7:
        return c((String) r3);
    }

    public Object h(String r3, Object r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "value");
        return this.f83836a.put(TextKt.a(r3), r4);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f83836a.hashCode();
    }

    public Object i(String r3) {
        Intrinsics.h(r3, "key");
        return this.f83836a.remove(TextKt.a(r3));
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f83836a.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return e();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(String r3, Object r4) {
        return h(r3, r4);
    }

    @Override // java.util.Map
    public void putAll(Map r3) {
        Intrinsics.h(r3, TypedValues.TransitionType.S_FROM);
        Iterator r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry r5 = (Map.Entry) r4.next();
        h((String) r5.getKey(), r5.getValue());
        goto L4
    }

    @Override // java.util.Map
    public final /* bridge */ Object remove(Object r3) {
        if ((r3 instanceof String) == true) goto L7;
        return null;
    L7:
        return i((String) r3);
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return f();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return g();
    }
}
