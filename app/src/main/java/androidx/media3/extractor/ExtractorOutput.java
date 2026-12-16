package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ExtractorOutput {
    public static final ExtractorOutput PLACEHOLDER = null;

    static {
        PLACEHOLDER = new AnonymousClass1();
    }

    void endTracks();

    void seekMap(SeekMap r3);

    TrackOutput track(int r3, int r4);
}
