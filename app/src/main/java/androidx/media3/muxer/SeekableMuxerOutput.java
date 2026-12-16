package androidx.media3.muxer;

import androidx.media3.common.util.UnstableApi;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface SeekableMuxerOutput extends WritableByteChannel {
    static SeekableMuxerOutput of(FileOutputStream r3) {
        return new FileOutputStreamSeekableMuxerOutput(r3);
    }

    long getPosition() throws IOException;

    long getSize() throws IOException;

    void setPosition(long r3) throws IOException;

    void truncate(long r3) throws IOException;

    static SeekableMuxerOutput of(String r3) throws FileNotFoundException {
        return new FileOutputStreamSeekableMuxerOutput(new FileOutputStream(r3));
    }
}
