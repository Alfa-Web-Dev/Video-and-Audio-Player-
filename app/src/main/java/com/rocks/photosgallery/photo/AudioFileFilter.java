package com.rocks.photosgallery.photo;

import com.google.android.gms.cast.HlsSegmentFormat;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes6.dex */
public class AudioFileFilter implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f72794a = null;

    static {
        f72794a = new String[]{HlsSegmentFormat.MP3, "mp2", "wav", "flac", "ogg", "au", "snd", "mid", "midi", "kar", "mga", "aif", "aiff", "aifc", "m3u", "oga", "spx"};
    }

    public AudioFileFilter() {
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File r5, String r6) {
        int r3 = 0;
    L3:
        String[] r4 = f72794a;
        if (r3 >= r4.length) goto L10;
        if (r6.endsWith("." + r4[r3]) == true) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return true;
    L10:
        return false;
    }
}
