package androidx.media3.extractor.mkv;

import androidx.media3.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
interface EbmlReader {
    void init(EbmlProcessor r3);

    boolean read(ExtractorInput r3) throws IOException;

    void reset();
}
