package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface ExtractorInput {
    void advancePeekPosition(int r3) throws IOException, InterruptedException;

    boolean advancePeekPosition(int r3, boolean r4) throws IOException, InterruptedException;

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] r3, int r4, int r5) throws IOException, InterruptedException;

    boolean peekFully(byte[] r3, int r4, int r5, boolean r6) throws IOException, InterruptedException;

    int read(byte[] r3, int r4, int r5) throws IOException, InterruptedException;

    void readFully(byte[] r3, int r4, int r5) throws IOException, InterruptedException;

    boolean readFully(byte[] r3, int r4, int r5, boolean r6) throws IOException, InterruptedException;

    void resetPeekPosition();

    <E extends Throwable> void setRetryPosition(long r3, E r4) throws Throwable;

    int skip(int r3) throws IOException, InterruptedException;

    void skipFully(int r3) throws IOException, InterruptedException;

    boolean skipFully(int r3, boolean r4) throws IOException, InterruptedException;
}
