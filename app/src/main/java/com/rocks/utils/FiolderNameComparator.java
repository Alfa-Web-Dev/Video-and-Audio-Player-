package com.rocks.utils;

import com.malmstein.fenster.model.VideoFolderinfo;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/utils/FiolderNameComparator;", "Ljava/util/Comparator;", "Lcom/malmstein/fenster/model/VideoFolderinfo;", "Lkotlin/Comparator;", "<init>", "()V", "o1", "o2", "", "a", "(Lcom/malmstein/fenster/model/VideoFolderinfo;Lcom/malmstein/fenster/model/VideoFolderinfo;)I", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FiolderNameComparator implements Comparator<VideoFolderinfo> {
    public FiolderNameComparator() {
    }

    public int a(VideoFolderinfo r3, VideoFolderinfo r4) {
        Intrinsics.h(r3, "o1");
        Intrinsics.h(r4, "o2");
        String r5 = r4.folderName;     // Catch: Exception -> L5
        Intrinsics.g(r5, "folderName");     // Catch: Exception -> L5
        String r6 = r3.folderName;     // Catch: Exception -> L5
        Intrinsics.g(r6, "folderName");     // Catch: Exception -> L5
        return StringsKt.E(r5, r6, true);
    L5:
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(VideoFolderinfo r3, VideoFolderinfo r4) {
        return a(r3, r4);
    }
}
