package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class StreamChunk extends Chunk {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean contentEncrypted;
    private int streamNumber;
    private long streamSpecificDataSize;
    private long timeOffset;
    private final GUID type;
    private long typeSpecificDataSize;

    static {
    }

    public StreamChunk(GUID r3, BigInteger r4) {
        super(GUID.GUID_STREAM, r4);
        this.type = r3;
    }

    public int getStreamNumber() {
        return this.streamNumber;
    }

    public long getStreamSpecificDataSize() {
        return this.streamSpecificDataSize;
    }

    public GUID getStreamType() {
        return this.type;
    }

    public long getTimeOffset() {
        return this.timeOffset;
    }

    public long getTypeSpecificDataSize() {
        return this.typeSpecificDataSize;
    }

    public boolean isContentEncrypted() {
        return this.contentEncrypted;
    }

    @Override // org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r5) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r5));
        r3.append(r5);
        r3.append("  |-> Stream number: ");
        r3.append(getStreamNumber());
        String r4 = Utils.LINE_SEPARATOR;
        r3.append(r4);
        r3.append(r5);
        r3.append("  |-> Type specific data size  : ");
        r3.append(getTypeSpecificDataSize());
        r3.append(r4);
        r3.append(r5);
        r3.append("  |-> Stream specific data size: ");
        r3.append(getStreamSpecificDataSize());
        r3.append(r4);
        r3.append(r5);
        r3.append("  |-> Time Offset              : ");
        r3.append(getTimeOffset());
        r3.append(r4);
        r3.append(r5);
        r3.append("  |-> Content Encryption       : ");
        r3.append(isContentEncrypted());
        r3.append(r4);
        return r3.toString();
    }

    public void setContentEncrypted(boolean r3) {
        this.contentEncrypted = r3;
    }

    public void setStreamNumber(int r3) {
        this.streamNumber = r3;
    }

    public void setStreamSpecificDataSize(long r3) {
        this.streamSpecificDataSize = r3;
    }

    public void setTimeOffset(long r3) {
        this.timeOffset = r3;
    }

    public void setTypeSpecificDataSize(long r3) {
        this.typeSpecificDataSize = r3;
    }
}
