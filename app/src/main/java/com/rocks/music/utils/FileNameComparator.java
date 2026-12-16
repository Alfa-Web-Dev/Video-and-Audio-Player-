package com.rocks.music.utils;

import com.malmstein.fenster.model.VideoFileInfo;
import com.rocks.themelibrary.MyLogsKt;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class FileNameComparator implements Comparator<VideoFileInfo> {
    public FileNameComparator() {
    }

    public int a(VideoFileInfo r3, VideoFileInfo r4) {
        String r5 = r4.file_name;     // Catch: Exception -> L9
        if (r5 != null) goto L6;
    L11:
        return 0;
    L6:
        if (r3.file_name == null) goto L11;
        return r5.toLowerCase().compareTo(r3.file_name.toLowerCase());
    L9:
        e = move-exception;
        MyLogsKt.a(e);
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(VideoFileInfo r3, VideoFileInfo r4) {
        return a(r3, r4);
    }
}
