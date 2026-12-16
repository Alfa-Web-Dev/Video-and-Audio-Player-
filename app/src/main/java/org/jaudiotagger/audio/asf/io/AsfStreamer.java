package org.jaudiotagger.audio.asf.io;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class AsfStreamer {
    public AsfStreamer() {
    }

    private void copyChunk(GUID r5, InputStream r6, OutputStream r7) throws IOException {
        long r3 = Utils.readUINT64(r6);
        r7.write(r5.getBytes());
        Utils.writeUINT64(r3, r7);
        Utils.copy(r6, r7, r3 - 24);
    }

    private void modifyFileHeader(InputStream r5, OutputStream r6, long r7) throws IOException {
        r6.write(GUID.GUID_FILE.getBytes());
        long r3 = Utils.readUINT64(r5);
        Utils.writeUINT64(r3, r6);
        r6.write(Utils.readGUID(r5).getBytes());
        Utils.writeUINT64(Utils.readUINT64(r5) + r7, r6);
        Utils.copy(r5, r6, r3 - 48);
    }

    public void createModifiedCopy(InputStream r26, OutputStream r27, List<ChunkModifier> r28) throws IOException {
        ArrayList r4 = new ArrayList();
        if (r28 == null) goto L5;
        r4.addAll(r28);
    L5:
        GUID r3 = Utils.readGUID(r26);
        if (GUID.GUID_HEADER.equals(r3) == false) goto L33;
        long r5 = Utils.readUINT64(r26);
        long r7 = Utils.readUINT32(r26);
        byte[] r11 = {(byte) (r26.read() & 255), (byte) (r26.read() & 255)};
        ByteArrayOutputStream r10 = new ByteArrayOutputStream();
        long r14 = 0;
        long r16 = 0;
        long r18 = 0;
        byte[] r9 = null;
    L9:
        if (r14 >= r7) goto L26;
        GUID r12 = Utils.readGUID(r26);
        if (GUID.GUID_FILE.equals(r12) == false) goto L13;
        ByteArrayOutputStream r13 = new ByteArrayOutputStream();
        long r15 = Utils.readUINT64(r26);
        Utils.writeUINT64(r15, r13);
        Utils.copy(r26, r13, r15 - 24);
        r9 = r13.toByteArray();
        GUID r22 = r3;
        long r23 = r5;
    L25:
        r14 = r14 + 1;
        r3 = r22;
        r5 = r23;
        goto L9
    L13:
        r22 = r3;
        int r17 = 0;
        boolean r21 = false;
    L15:
        if (r17 >= r4.size()) goto L22;
        if (r21 == true) goto L22;
        if (((ChunkModifier) r4.get(r17)).isApplicable(r12) == false) goto L21;
        ModificationResult r6 = ((ChunkModifier) r4.get(r17)).modify(r12, r26, r10);
        r18 = r18 + ((long) r6.getChunkCountDifference());
        r16 = r16 + r6.getByteDifference();
        r4.remove(r17);
        r21 = true;
    L21:
        r17 = r17 + 1;
        r5 = r5;
    L22:
        r23 = r5;
        if (r21 == true) goto L25;
        copyChunk(r12, r26, r10);
        goto L25
    L26:
        GUID r24 = r3;
        long r25 = r5;
        Iterator r8 = r4.iterator();
        long r19 = r16;
    L28:
        if (r8.hasNext() == false) goto L30;
        ModificationResult r20 = ((ChunkModifier) r8.next()).modify(null, null, r10);
        r18 = r18 + ((long) r20.getChunkCountDifference());
        r19 = r19 + r20.getByteDifference();
        goto L28
    L30:
        r27.write(r24.getBytes());
        Utils.writeUINT64(r25 + r19, r27);
        Utils.writeUINT32(r7 + r18, r27);
        r27.write(r11);
        modifyFileHeader(new ByteArrayInputStream(r9), r27, r19);
        r27.write(r10.toByteArray());
        Utils.flush(r26, r27);
        return;
    L33:
        throw new IllegalArgumentException("No ASF header object.");
    }
}
