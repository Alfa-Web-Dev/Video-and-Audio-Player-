package com.rocks.music.utils;

import com.malmstein.fenster.model.VideoFileInfo;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class CustomComparator implements Comparator<VideoFileInfo> {
    public CustomComparator() {
    }

    public int a(VideoFileInfo r3, VideoFileInfo r4) {
        if (r3 != null) goto L6;
        if (r4 != null) goto L6;
        return 0;
    L6:
        if (r3 != null) goto L9;
        return 1;
    L9:
        if (r4 != null) goto L12;
        return -1;
    L12:
        long r5 = r3.createdTime;
        return Long.compare(r4.createdTime, r5);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(VideoFileInfo r3, VideoFileInfo r4) {
        return a(r3, r4);
    }
}
