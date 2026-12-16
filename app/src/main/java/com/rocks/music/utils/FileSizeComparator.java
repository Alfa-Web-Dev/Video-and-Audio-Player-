package com.rocks.music.utils;

import com.malmstein.fenster.model.VideoFileInfo;
import com.rocks.themelibrary.MyLogsKt;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class FileSizeComparator implements Comparator<VideoFileInfo> {
    public FileSizeComparator() {
    }

    public int a(VideoFileInfo r3, VideoFileInfo r4) {
        return r4.getFileInfo().getSize().compareTo(r3.getFileInfo().getSize());
    L4:
        e = move-exception;
        MyLogsKt.a(e);
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(VideoFileInfo r3, VideoFileInfo r4) {
        return a(r3, r4);
    }
}
