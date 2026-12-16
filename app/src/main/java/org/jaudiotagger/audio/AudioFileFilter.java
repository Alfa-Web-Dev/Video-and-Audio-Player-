package org.jaudiotagger.audio;

import java.io.File;
import java.io.FileFilter;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class AudioFileFilter implements FileFilter {
    private final boolean allowDirectories;

    public AudioFileFilter(boolean r3) {
        this.allowDirectories = r3;
    }

    @Override // java.io.FileFilter
    public boolean accept(File r3) {
        if (r3.isHidden() == false) goto L5;
    L16:
        return false;
    L5:
        if (r3.canRead() == false) goto L16;
        if (r3.isDirectory() == false) goto L18;
        return this.allowDirectories;
    L18:
        if (SupportedFileFormat.valueOf(Utils.getExtension(r3).toUpperCase()) == null) goto L16;
        return true;
    }

    public AudioFileFilter() {
        this(true);
    }
}
