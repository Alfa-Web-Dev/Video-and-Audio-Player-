package org.jaudiotagger.audio.mp3;

import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;

/* JADX INFO: loaded from: classes7.dex */
public class ByteArrayMP3AudioHeader extends MP3AudioHeader {
    public ByteArrayMP3AudioHeader(byte[] r7) {
        ByteBuffer r3 = ByteBuffer.wrap(r7);
        long r4 = 0;
        boolean r5 = false;
    L4:
        if (MPEGFrameHeader.isMPEGFrame(r3) == true) goto L22;
    L14:
        r3.position(r3.position() + 1);
        r4 = r4 + 1;
        if (r5 == false) goto L4;
    L16:
        setFileSize(r7.length);
        setMp3StartByte(r4);
        setTimePerFrame();
        setNumberOfFrames();
        setTrackLength();
        setBitRate();
        setEncoder();
        return;
    L22:
        MPEGFrameHeader r6 = MPEGFrameHeader.parseMPEGHeader(r3);     // Catch: InvalidAudioFrameException -> L19
        this.mp3FrameHeader = r6;     // Catch: InvalidAudioFrameException -> L19
        ByteBuffer r8 = XingFrame.isXingFrame(r3, r6);     // Catch: InvalidAudioFrameException -> L13
        if (r8 != null) goto L24;
        r5 = isNextFrameValid(r3);     // Catch: InvalidAudioFrameException -> L13
        if (r5 == false) goto L14;
    L24:
        this.mp3XingFrame = XingFrame.parseXingFrame(r8);     // Catch: InvalidAudioFrameException -> L18
    L13:
        r5 = true;
        goto L14
    }

    private boolean isNextFrameValid(ByteBuffer r5) {
        int r3 = r5.position();
        r5.position(r5.position() + this.mp3FrameHeader.getFrameLength());
        boolean r4 = false;
        if (MPEGFrameHeader.isMPEGFrame(r5) == true) goto L9;
    L7:
        r5.position(r3);
        return r4;
    L9:
        MPEGFrameHeader.parseMPEGHeader(r5);     // Catch: InvalidAudioFrameException -> L6
        MP3AudioHeader.logger.finer("Check next frame confirms is an audio header ");     // Catch: InvalidAudioFrameException -> L6
        r4 = true;
    L6:
        MP3AudioHeader.logger.finer("Check next frame has identified this is not an audio header");
        goto L7
    }
}
