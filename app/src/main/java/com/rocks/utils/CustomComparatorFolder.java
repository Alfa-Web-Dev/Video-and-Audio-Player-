package com.rocks.utils;

import com.malmstein.fenster.model.VideoFolderinfo;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/utils/CustomComparatorFolder;", "Ljava/util/Comparator;", "Lcom/malmstein/fenster/model/VideoFolderinfo;", "Lkotlin/Comparator;", "<init>", "()V", "o1", "o2", "", "a", "(Lcom/malmstein/fenster/model/VideoFolderinfo;Lcom/malmstein/fenster/model/VideoFolderinfo;)I", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomComparatorFolder implements Comparator<VideoFolderinfo> {
    public CustomComparatorFolder() {
    }

    public int a(VideoFolderinfo r3, VideoFolderinfo r4) {
        if (r4 == null) goto L6;
        if (r3 == null) goto L8;
        long r5 = r4.getCreatedTime().longValue();
        Long r6 = r3.getCreatedTime();
        Intrinsics.g(r6, "getCreatedTime(...)");
        return Intrinsics.k(r5, r6.longValue());
    L8:
        return 0;
    L6:
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(VideoFolderinfo r3, VideoFolderinfo r4) {
        return a(r3, r4);
    }
}
