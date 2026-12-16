package org.jaudiotagger.audio.generic;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.tag.Tag;

/* JADX INFO: loaded from: classes7.dex */
public interface TagWriter {
    void delete(Tag r3, RandomAccessFile r4, RandomAccessFile r5) throws IOException, CannotWriteException;

    void write(AudioFile r3, Tag r4, RandomAccessFile r5, RandomAccessFile r6) throws CannotWriteException, IOException;
}
