package marabillas.loremar.lmvideodownloader.downloaderapi;

import androidx.annotation.Keep;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/downloaderapi/ApiVideoModel;", "Ljava/util/ArrayList;", "Lmarabillas/loremar/lmvideodownloader/downloaderapi/ApiVideoModelItem;", "Lkotlin/collections/ArrayList;", "<init>", "()V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApiVideoModel extends ArrayList<ApiVideoModelItem> {
    public ApiVideoModel() {
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object r3) {
        if ((r3 instanceof ApiVideoModelItem) == true) goto L7;
        return false;
    L7:
        return contains((ApiVideoModelItem) r3);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object r3) {
        if ((r3 instanceof ApiVideoModelItem) == true) goto L7;
        return -1;
    L7:
        return indexOf((ApiVideoModelItem) r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object r3) {
        if ((r3 instanceof ApiVideoModelItem) == true) goto L7;
        return -1;
    L7:
        return lastIndexOf((ApiVideoModelItem) r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ ApiVideoModelItem remove(int r3) {
        return removeAt(r3);
    }

    public /* bridge */ ApiVideoModelItem removeAt(int r3) {
        return (ApiVideoModelItem) super.remove(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(ApiVideoModelItem r3) {
        return super.contains(r3);
    }

    public /* bridge */ int indexOf(ApiVideoModelItem r3) {
        return super.indexOf(r3);
    }

    public /* bridge */ int lastIndexOf(ApiVideoModelItem r3) {
        return super.lastIndexOf(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object r3) {
        if ((r3 instanceof ApiVideoModelItem) == true) goto L7;
        return false;
    L7:
        return remove((ApiVideoModelItem) r3);
    }

    public /* bridge */ boolean remove(ApiVideoModelItem r3) {
        return super.remove(r3);
    }
}
