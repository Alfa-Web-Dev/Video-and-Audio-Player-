package org.jaudiotagger.audio.asf.io;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class AsfExtHeaderModifier implements ChunkModifier {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final List<ChunkModifier> modifierList;

    static {
    }

    public AsfExtHeaderModifier(List<ChunkModifier> r3) {
        this.modifierList = new ArrayList(r3);
    }

    private void copyChunk(GUID r5, InputStream r6, OutputStream r7) throws IOException {
        long r3 = Utils.readUINT64(r6);
        r7.write(r5.getBytes());
        Utils.writeUINT64(r3, r7);
        Utils.copy(r6, r7, r3 - 24);
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkModifier
    public boolean isApplicable(GUID r3) {
        return GUID.GUID_HEADER_EXTENSION.equals(r3);
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkModifier
    public ModificationResult modify(GUID r18, InputStream r19, OutputStream r20) throws IOException {
        ArrayList r3 = new ArrayList(this.modifierList);
        HashSet r4 = new HashSet();
        r4.add(r18);
        BigInteger r5 = Utils.readBig64(r19);
        GUID r6 = Utils.readGUID(r19);
        int r7 = Utils.readUINT16(r19);
        long r8 = Utils.readUINT32(r19);
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();
        CountingInputStream r10 = new CountingInputStream(r19);
        long r11 = 0;
    L3:
        int r14 = 0;
        if (r10.getReadCount() >= r8) goto L16;
        GUID r13 = Utils.readGUID(r10);
        GUID r110 = r6;
        boolean r15 = false;
    L7:
        if (r14 >= r3.size()) goto L13;
        if (r15 == true) goto L13;
        if (((ChunkModifier) r3.get(r14)).isApplicable(r13) == false) goto L12;
        ModificationResult r12 = ((ChunkModifier) r3.get(r14)).modify(r13, r10, r9);
        r11 = r11 + r12.getByteDifference();
        r4.addAll(r12.getOccuredGUIDs());
        r3.remove(r14);
        r15 = true;
    L12:
        r14 = r14 + 1;
    L13:
        if (r15 == true) goto L15;
        r4.add(r13);
        copyChunk(r13, r10, r9);
    L15:
        r6 = r110;
        goto L3
    L16:
        GUID r111 = r6;
        Iterator r16 = r3.iterator();
    L18:
        if (r16.hasNext() == false) goto L20;
        ModificationResult r17 = ((ChunkModifier) r16.next()).modify(null, null, r9);
        r11 = r11 + r17.getByteDifference();
        r4.addAll(r17.getOccuredGUIDs());
        goto L18
    L20:
        r20.write(GUID.GUID_HEADER_EXTENSION.getBytes());
        Utils.writeUINT64(r5.add(BigInteger.valueOf(r11)).longValue(), r20);
        r20.write(r111.getBytes());
        Utils.writeUINT16(r7, r20);
        Utils.writeUINT32(r8 + r11, r20);
        r20.write(r9.toByteArray());
        return new ModificationResult(0, r11, r4);
    }
}
