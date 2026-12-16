package com.malmstein.fenster.helper;

import com.malmstein.fenster.model.VideoFileInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class SaveBookMarkDataAsynTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final VideoFileInfo f50614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f50615b;

    public SaveBookMarkDataAsynTask(VideoFileInfo r3, long r4) {
        this.f50614a = r3;
        this.f50615b = r4;
    }

    public void a() {
        if (this.f50614a == null) goto L9;
        HashMap r3 = ExoPlayerBookmarkDataHolder.h();
        if (r3 != null) goto L7;
        r3 = new HashMap();
    L7:
        r3.put(this.f50614a.file_name, Long.valueOf(this.f50615b));
        ExoPlayerBookmarkDataHolder.p(r3);
        return;
    }
}
