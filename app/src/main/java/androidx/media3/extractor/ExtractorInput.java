package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ExtractorInput extends DataReader {
    void advancePeekPosition(int r3) throws IOException;

    boolean advancePeekPosition(int r3, boolean r4) throws IOException;

    long getLength();

    long getPeekPosition();

    long getPosition();

    int peek(byte[] r3, int r4, int r5) throws IOException;

    void peekFully(byte[] r3, int r4, int r5) throws IOException;

    boolean peekFully(byte[] r3, int r4, int r5, boolean r6) throws IOException;

    @Override // androidx.media3.common.DataReader
    int read(byte[] r3, int r4, int r5) throws IOException;

    void readFully(byte[] r3, int r4, int r5) throws IOException;

    boolean readFully(byte[] r3, int r4, int r5, boolean r6) throws IOException;

    void resetPeekPosition();

    <E extends Throwable> void setRetryPosition(long r3, E r4) throws Throwable;

    int skip(int r3) throws IOException;

    void skipFully(int r3) throws IOException;

    boolean skipFully(int r3, boolean r4) throws IOException;
}
