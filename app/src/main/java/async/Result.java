package async;

import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001J\u001a\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005R&\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lasync/Result;", "", "Lasync/Action;", "", "iterator", "()Ljava/util/Iterator;", "Ljava/util/HashMap;", "", "a", "Ljava/util/HashMap;", "mMap", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class Result implements Iterable<Action<?>>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f22140a;

    @Override // java.lang.Iterable
    public Iterator<Action<?>> iterator() {
        return this.f22140a.values().iterator();
    }
}
