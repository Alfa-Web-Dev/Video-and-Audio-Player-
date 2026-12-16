package ads_mobile_sdk;

import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00028\u00008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00028\u00018\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\f"}, d2 = {"Lads_mobile_sdk/n64;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "getKey", "()Ljava/lang/Object;", "key", "getValue", "value", "delegate", "<init>", "(Ljava/util/Map$Entry;)V", "libs"}, k = 1, mv = {1, 9, 0})
public final class n64<K, V> implements Map.Entry<K, V>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Map.Entry<K, V> f10664a;

    /* JADX WARN: Multi-variable type inference failed */
    public n64(@NotNull Map.Entry<? extends K, ? extends V> r3) {
        Intrinsics.h(r3, "delegate");
        this.f10664a = r3;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return this.f10664a.getKey();
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.f10664a.getValue();
    }

    @Override // java.util.Map.Entry
    public V setValue(V r3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
