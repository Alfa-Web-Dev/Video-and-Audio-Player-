package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.ContainerType;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.data.MetadataContainer;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataReader implements ChunkReader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{ContainerType.EXTENDED_CONTENT.getContainerGUID(), ContainerType.METADATA_OBJECT.getContainerGUID(), ContainerType.METADATA_LIBRARY_OBJECT.getContainerGUID()};
    }

    public MetadataReader() {
    }

    private boolean readBoolean(InputStream r5, int r6) throws IOException {
        byte[] r3 = new byte[r6];
        r5.read(r3);
        int r4 = 0;
        boolean r7 = false;
    L3:
        if (r4 >= r6) goto L11;
        if (r4 != (r6 - 1)) goto L10;
        if (r3[r4] != 1) goto L9;
        r7 = true;
        goto L10
    L9:
        r7 = false;
    L10:
        r4 = r4 + 1;
        goto L3
    L11:
        return r7;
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
    public Chunk read(GUID r17, InputStream r18, long r19) throws IOException {
        MetadataContainer r3 = new MetadataContainer(r17, r19, Utils.readBig64(r18));
        if (r3.getContainerType() != ContainerType.EXTENDED_CONTENT) goto L5;
        boolean r4 = true;
    L6:
        int r5 = Utils.readUINT16(r18);
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L35;
        if (r4 == true) goto L10;
        int r13 = Utils.readUINT16(r18);
        int r12 = Utils.readUINT16(r18);
    L11:
        int r7 = Utils.readUINT16(r18);
        if (r4 == false) goto L14;
        String r8 = Utils.readFixedSizeUTF16Str(r18, r7);
    L15:
        int r11 = Utils.readUINT16(r18);
        if (r4 == false) goto L19;
        long r9 = Utils.readUINT16(r18);
    L18:
        long r14 = r9;
        if (r4 == true) goto L22;
        r8 = Utils.readFixedSizeUTF16Str(r18, r7);
    L22:
        MetadataDescriptor r10 = new MetadataDescriptor(r3.getContainerType(), r8, r11, r12, r13);
        switch(r11) {
            case 0: goto L32;
            case 1: goto L31;
            case 2: goto L30;
            case 3: goto L29;
            case 4: goto L28;
            case 5: goto L27;
            case 6: goto L26;
            default: goto L24;
        };
    L24:
        r10.setStringValue("Invalid datatype: " + new String(Utils.readBinary(r18, r14)));
    L33:
        r3.addDescriptor(r10);
        r6 = r6 + 1;
        goto L7
    L26:
        r10.setGUIDValue(Utils.readGUID(r18));
        goto L33
    L27:
        r10.setWordValue(Utils.readUINT16(r18));
        goto L33
    L28:
        r10.setQWordValue(Utils.readUINT64(r18));
        goto L33
    L29:
        r10.setDWordValue(Utils.readUINT32(r18));
        goto L33
    L30:
        r10.setBooleanValue(readBoolean(r18, (int) r14));
        goto L33
    L31:
        r10.setBinaryValue(Utils.readBinary(r18, r14));
        goto L33
    L32:
        r10.setStringValue(Utils.readFixedSizeUTF16Str(r18, (int) r14));
        goto L33
    L19:
        r9 = Utils.readUINT32(r18);
        goto L18
    L14:
        r8 = null;
        goto L15
    L10:
        r12 = 0;
        r13 = 0;
        goto L11
    L35:
        return r3;
    L5:
        r4 = false;
        goto L6
    }
}
