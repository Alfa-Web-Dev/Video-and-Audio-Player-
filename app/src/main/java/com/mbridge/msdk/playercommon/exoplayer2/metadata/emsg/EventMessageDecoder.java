package com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class EventMessageDecoder implements MetadataDecoder {
    public EventMessageDecoder() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder
    public Metadata decode(MetadataInputBuffer r14) {
        ByteBuffer r15 = r14.data;
        byte[] r3 = r15.array();
        int r16 = r15.limit();
        ParsableByteArray r4 = new ParsableByteArray(r3, r16);
        String r5 = r4.readNullTerminatedString();
        String r6 = r4.readNullTerminatedString();
        long r9 = r4.readUnsignedInt();
        return new Metadata(new Metadata.Entry[]{new EventMessage(r5, r6, Util.scaleLargeTimestamp(r4.readUnsignedInt(), 1000, r9), r4.readUnsignedInt(), Arrays.copyOfRange(r3, r4.getPosition(), r16), Util.scaleLargeTimestamp(r4.readUnsignedInt(), 1000000, r9))});
    }
}
