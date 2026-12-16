package com.rocks.music.utils;

import com.malmstein.fenster.model.VideoFileInfo;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class FileDurationComparator implements Comparator<VideoFileInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f69175a;

    public FileDurationComparator(boolean r3) {
        this.f69175a = r3;
    }

    public int a(VideoFileInfo r3, VideoFileInfo r4) {
        int r5 = r4.getFileInfo().getDuration().compareTo(r3.getFileInfo().getDuration());     // Catch: Exception -> L6
        if (this.f69175a == true) goto L5;
        return r5;
    L5:
        return -r5;
    L6:
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(VideoFileInfo r3, VideoFileInfo r4) {
        return a(r3, r4);
    }

    public FileDurationComparator() {
        this(false);
    }
}
