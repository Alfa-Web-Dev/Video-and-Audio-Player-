package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.ContentDescription;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class ContentDescriptionReader implements ChunkReader {
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_CONTENTDESCRIPTION};
    }

    protected ContentDescriptionReader() {
    }

    private int[] getStringSizes(InputStream r5) throws IOException {
        int[] r3 = new int[5];
        int r4 = 0;
    L3:
        if (r4 >= 5) goto L5;
        r3[r4] = Utils.readUINT16(r5);
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public boolean canFail() {
        return false;
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public GUID[] getApplyingIds() {
        return (GUID[]) APPLYING.clone();
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public Chunk read(GUID r7, InputStream r8, long r9) throws IOException {
        BigInteger r10 = Utils.readBig64(r8);
        int[] r3 = getStringSizes(r8);
        int r4 = r3.length;
        String[] r5 = new String[r4];
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L8;
        int r11 = r3[r6];
        if (r11 <= 0) goto L7;
        r5[r6] = Utils.readFixedSizeUTF16Str(r8, r11);
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        ContentDescription r12 = new ContentDescription(r9, r10);
        if (r3[0] <= 0) goto L12;
        r12.setTitle(r5[0]);
    L12:
        if (r3[1] <= 0) goto L15;
        r12.setAuthor(r5[1]);
    L15:
        if (r3[2] <= 0) goto L18;
        r12.setCopyright(r5[2]);
    L18:
        if (r3[3] <= 0) goto L21;
        r12.setComment(r5[3]);
    L21:
        if (r3[4] <= 0) goto L23;
        r12.setRating(r5[4]);
    L23:
        return r12;
    }
}
