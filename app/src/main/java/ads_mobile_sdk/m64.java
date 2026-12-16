package ads_mobile_sdk;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\"\n\u0002\u0010(\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0005B!\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0005¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR&\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lads_mobile_sdk/m64;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lads_mobile_sdk/j64;", "", "", "", "iterator", "()Ljava/util/Iterator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "delegate", "<init>", "(Ljava/util/Set;)V", "libs"}, k = 1, mv = {1, 9, 0})
public final class m64<K, V> extends j64<Map.Entry<? extends K, ? extends V>> implements Set<Map.Entry<? extends K, ? extends V>>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Set<Map.Entry<K, V>> f10066b;

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\u0010&\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"ads_mobile_sdk/m64$a", "", "", "", "hasNext", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Map$Entry;", "libs"}, k = 1, mv = {1, 9, 0})
    public static final class a implements Iterator<Map.Entry<? extends K, ? extends V>>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Iterator<Map.Entry<K, V>> f10067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterator<Map.Entry<K, V>> f10068b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Iterator<? extends Map.Entry<? extends K, ? extends V>> r3) {
            this.f10068b = r3;
            this.f10067a = r3;
        }

        @NotNull
        public Map.Entry<K, V> b() {
            return new n64(this.f10068b.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10067a.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m64(@NotNull Set<? extends Map.Entry<? extends K, ? extends V>> r3) {
        Intrinsics.h(r3, "delegate");
        super(r3);
        this.f10066b = r3;
    }

    public /* bridge */ boolean a(Map.Entry<? extends Object, ? extends Object> r3) {
        return super.contains(r3);
    }

    @Override // ads_mobile_sdk.j64, java.util.Collection
    public final /* bridge */ boolean contains(Object r3) {
        if ((r3 instanceof Map.Entry) == true) goto L7;
        return false;
    L7:
        return a((Map.Entry) r3);
    }

    @Override // ads_mobile_sdk.j64, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<Map.Entry<K, V>> iterator() {
        return new a(this.f10066b.iterator());
    }
}
