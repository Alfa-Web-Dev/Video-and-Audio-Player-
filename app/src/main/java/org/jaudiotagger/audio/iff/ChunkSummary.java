package org.jaudiotagger.audio.iff;

import org.jaudiotagger.logging.Hex;

/* JADX INFO: loaded from: classes7.dex */
public class ChunkSummary {
    private String chunkId;
    private long chunkSize;
    private long fileStartLocation;

    public ChunkSummary(String r3, long r4, long r5) {
        this.chunkId = r3;
        this.fileStartLocation = r4;
        this.chunkSize = r5;
    }

    public String getChunkId() {
        return this.chunkId;
    }

    public long getChunkSize() {
        return this.chunkSize;
    }

    public long getEndLocation() {
        return (this.fileStartLocation + this.chunkSize) + 8;
    }

    public long getFileStartLocation() {
        return this.fileStartLocation;
    }

    public void setChunkId(String r3) {
        this.chunkId = r3;
    }

    public void setChunkSize(long r3) {
        this.chunkSize = r3;
    }

    public void setFileStartLocation(long r3) {
        this.fileStartLocation = r3;
    }

    public String toString() {
        return this.chunkId + ":StartLocation:" + Hex.asDecAndHex(this.fileStartLocation) + ":SizeIncHeader:" + this.chunkSize + "8:EndLocation:" + Hex.asDecAndHex((this.fileStartLocation + this.chunkSize) + 8);
    }
}
