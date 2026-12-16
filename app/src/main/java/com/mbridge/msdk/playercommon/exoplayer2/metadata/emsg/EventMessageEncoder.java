package com.mbridge.msdk.playercommon.exoplayer2.metadata.emsg;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class EventMessageEncoder {
    private final ByteArrayOutputStream byteArrayOutputStream;
    private final DataOutputStream dataOutputStream;

    public EventMessageEncoder() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream(512);
        this.byteArrayOutputStream = r3;
        this.dataOutputStream = new DataOutputStream(r3);
    }

    private static void writeNullTerminatedString(DataOutputStream r3, String r4) throws IOException {
        r3.writeBytes(r4);
        r3.writeByte(0);
    }

    private static void writeUnsignedInt(DataOutputStream r3, long r4) throws IOException {
        r3.writeByte(((int) (r4 >>> 24)) & 255);
        r3.writeByte(((int) (r4 >>> 16)) & 255);
        r3.writeByte(((int) (r4 >>> 8)) & 255);
        r3.writeByte(((int) r4) & 255);
    }

    @Nullable
    public byte[] encode(EventMessage r8, long r9) {
        if (r9 < 0) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkArgument(r3);
        this.byteArrayOutputStream.reset();
        writeNullTerminatedString(this.dataOutputStream, r8.schemeIdUri);     // Catch: IOException -> L13
        String r4 = r8.value;     // Catch: IOException -> L13
        if (r4 != null) goto L11;
        r4 = "";
    L11:
        writeNullTerminatedString(this.dataOutputStream, r4);     // Catch: IOException -> L13
        writeUnsignedInt(this.dataOutputStream, r9);     // Catch: IOException -> L13
        long r10 = Util.scaleLargeTimestamp(r8.presentationTimeUs, r9, 1000000);     // Catch: IOException -> L13
        writeUnsignedInt(this.dataOutputStream, r10);     // Catch: IOException -> L13
        long r11 = Util.scaleLargeTimestamp(r8.durationMs, r9, 1000);     // Catch: IOException -> L13
        writeUnsignedInt(this.dataOutputStream, r11);     // Catch: IOException -> L13
        writeUnsignedInt(this.dataOutputStream, r8.id);     // Catch: IOException -> L13
        this.dataOutputStream.write(r8.messageData);     // Catch: IOException -> L13
        this.dataOutputStream.flush();     // Catch: IOException -> L13
        return this.byteArrayOutputStream.toByteArray();
    L13:
        e = move-exception;
        throw new RuntimeException(e);
    L5:
        r3 = false;
        goto L6
    }
}
