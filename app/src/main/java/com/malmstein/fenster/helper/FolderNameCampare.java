package com.malmstein.fenster.helper;

import com.malmstein.fenster.model.VideoFolderinfo;
import com.rocks.themelibrary.MyLogsKt;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class FolderNameCampare implements Comparator<VideoFolderinfo> {
    public int a(VideoFolderinfo r3, VideoFolderinfo r4) {
        return r4.folderName.toLowerCase().compareTo(r3.folderName.toLowerCase());
    L4:
        e = move-exception;
        MyLogsKt.a(e);
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(VideoFolderinfo r3, VideoFolderinfo r4) {
        return a(r3, r4);
    }
}
