package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class Chunk {
    protected final BigInteger chunkLength;
    protected final GUID guid;
    protected long position;

    public Chunk(GUID r3, BigInteger r4) {
        if (r3 == null) goto L12;
        if (r4 == null) goto L10;
        if (r4.compareTo(BigInteger.ZERO) < 0) goto L10;
        this.guid = r3;
        this.chunkLength = r4;
        return;
    L10:
        throw new IllegalArgumentException("chunkLen must not be null nor negative.");
    L12:
        throw new IllegalArgumentException("GUID must not be null.");
    }

    @Deprecated
    public long getChunckEnd() {
        return this.position + this.chunkLength.longValue();
    }

    public long getChunkEnd() {
        return this.position + this.chunkLength.longValue();
    }

    public BigInteger getChunkLength() {
        return this.chunkLength;
    }

    public GUID getGuid() {
        return this.guid;
    }

    public long getPosition() {
        return this.position;
    }

    public String prettyPrint(String r7) {
        StringBuilder r3 = new StringBuilder();
        r3.append(r7);
        r3.append("-> GUID: ");
        r3.append(GUID.getGuidDescription(this.guid));
        String r4 = Utils.LINE_SEPARATOR;
        r3.append(r4);
        r3.append(r7);
        r3.append("  | : Starts at position: ");
        r3.append(getPosition());
        r3.append(r4);
        r3.append(r7);
        r3.append("  | : Last byte at: ");
        r3.append(getChunkEnd() - 1);
        r3.append(r4);
        return r3.toString();
    }

    public void setPosition(long r3) {
        this.position = r3;
    }

    public String toString() {
        return prettyPrint("");
    }

    public Chunk(GUID r3, long r4, BigInteger r6) {
        if (r3 == null) goto L16;
        if (r4 < 0) goto L14;
        if (r6 == null) goto L12;
        if (r6.compareTo(BigInteger.ZERO) < 0) goto L12;
        this.guid = r3;
        this.position = r4;
        this.chunkLength = r6;
        return;
    L12:
        throw new IllegalArgumentException("chunkLen must not be null nor negative.");
    L14:
        throw new IllegalArgumentException("Position of header can't be negative.");
    L16:
        throw new IllegalArgumentException("GUID must not be null");
    }
}
