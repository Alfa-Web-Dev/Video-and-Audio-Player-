package androidx.media3.extractor.mp4;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.SniffFailure;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class IncorrectFragmentationSniffFailure implements SniffFailure {
    public static final IncorrectFragmentationSniffFailure FILE_FRAGMENTED = null;
    public static final IncorrectFragmentationSniffFailure FILE_NOT_FRAGMENTED = null;
    public final boolean fileIsFragmented;

    static {
        FILE_FRAGMENTED = new IncorrectFragmentationSniffFailure(true);
        FILE_NOT_FRAGMENTED = new IncorrectFragmentationSniffFailure(false);
    }

    private IncorrectFragmentationSniffFailure(boolean r3) {
        this.fileIsFragmented = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("IncorrectFragmentation{expected=");
        r3.append(!this.fileIsFragmented);
        r3.append("}");
        return r3.toString();
    }
}
