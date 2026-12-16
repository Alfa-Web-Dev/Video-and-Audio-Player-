package org.jaudiotagger.audio.mp3;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioHeader;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.logging.Hex;

/* JADX INFO: loaded from: classes7.dex */
public class MP3AudioHeader implements AudioHeader {
    private static final int CONVERTS_BYTE_TO_BITS = 8;
    private static final int CONVERT_TO_KILOBITS = 1000;
    private static final int FILE_BUFFER_SIZE = 5000;
    private static final int MIN_BUFFER_REMAINING_REQUIRED = 196;
    private static final int NO_SECONDS_IN_HOUR = 3600;
    private static final String TYPE_MP3 = "mp3";
    private static final char isVbrIdentifier = '~';
    public static Logger logger;
    private static final SimpleDateFormat timeInFormat = null;
    private static final SimpleDateFormat timeOutFormat = null;
    private static final SimpleDateFormat timeOutOverAnHourFormat = null;
    private Long audioDataEndPosition;
    private Long audioDataStartPosition;
    private long bitrate;
    private String encoder;
    private long fileSize;
    protected MPEGFrameHeader mp3FrameHeader;
    protected VbriFrame mp3VbriFrame;
    protected XingFrame mp3XingFrame;
    private long numberOfFrames;
    private long numberOfFramesEstimate;
    private long startByte;
    private double timePerFrame;
    private double trackLength;

    static {
        Locale r3 = Locale.UK;
        timeInFormat = new SimpleDateFormat("ss", r3);
        timeOutFormat = new SimpleDateFormat("mm:ss", r3);
        timeOutOverAnHourFormat = new SimpleDateFormat("kk:mm:ss", r3);
        logger = Logger.getLogger("org.jaudiotagger.audio.mp3");
    }

    public MP3AudioHeader() {
        this.encoder = "";
    }

    private double getTimePerFrame() {
        return this.timePerFrame;
    }

    private boolean isNextFrameValid(File r5, long r6, ByteBuffer r8, FileChannel r9) throws IOException {
        if (logger.isLoggable(Level.FINEST) == false) goto L5;
        logger.finer("Checking next frame" + r5.getName() + ":fpc:" + r6 + "skipping to:" + (((long) this.mp3FrameHeader.getFrameLength()) + r6));
    L5:
        int r7 = r8.position();
        boolean r3 = false;
        if (this.mp3FrameHeader.getFrameLength() <= 4804) goto L10;
        logger.finer("Frame size is too large to be a frame:" + this.mp3FrameHeader.getFrameLength());
        return false;
    L10:
        if (r8.remaining() > (this.mp3FrameHeader.getFrameLength() + MIN_BUFFER_REMAINING_REQUIRED)) goto L20;
        logger.finer("Buffer too small, need to reload, buffer size:" + r8.remaining());
        r8.clear();
        r9.position(r6);
        r9.read(r8, r9.position());
        r8.flip();
        if (r8.limit() > MIN_BUFFER_REMAINING_REQUIRED) goto L16;
        logger.finer("Nearly at end of file, no header found:");
        return false;
    L16:
        if (r8.limit() > (this.mp3FrameHeader.getFrameLength() + MIN_BUFFER_REMAINING_REQUIRED)) goto L19;
        logger.finer("Nearly at end of file, no room for next frame, no header found:");
        return false;
    L19:
        r7 = 0;
    L20:
        r8.position(r8.position() + this.mp3FrameHeader.getFrameLength());
        if (MPEGFrameHeader.isMPEGFrame(r8) == true) goto L28;
        logger.finer("isMPEGFrame has identified this is not an audio header");
    L26:
        r8.position(r7);
        return r3;
    L28:
        MPEGFrameHeader.parseMPEGHeader(r8);     // Catch: InvalidAudioFrameException -> L24
        logger.finer("Check next frame confirms is an audio header ");     // Catch: InvalidAudioFrameException -> L24
        r3 = true;
    L24:
        logger.finer("Check next frame has identified this is not an audio header");
        goto L26
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Long getAudioDataEndPosition() {
        return this.audioDataEndPosition;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Long getAudioDataLength() {
        return 0L;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Long getAudioDataStartPosition() {
        return this.audioDataStartPosition;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getBitRate() {
        XingFrame r3 = this.mp3XingFrame;
        if (r3 == null) goto L9;
        if (r3.isVbr() == false) goto L9;
        return isVbrIdentifier + String.valueOf(this.bitrate);
    L9:
        if (this.mp3VbriFrame == null) goto L13;
        return isVbrIdentifier + String.valueOf(this.bitrate);
    L13:
        return String.valueOf(this.bitrate);
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public long getBitRateAsNumber() {
        return this.bitrate;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public int getBitsPerSample() {
        return 16;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Integer getByteRate() {
        return null;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getChannels() {
        return this.mp3FrameHeader.getChannelModeAsString();
    }

    public String getEmphasis() {
        return this.mp3FrameHeader.getEmphasisAsString();
    }

    public String getEncoder() {
        return this.encoder;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getEncodingType() {
        return "mp3";
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getFormat() {
        return this.mp3FrameHeader.getVersionAsString() + " " + this.mp3FrameHeader.getLayerAsString();
    }

    public long getMp3StartByte() {
        return this.startByte;
    }

    public String getMpegLayer() {
        return this.mp3FrameHeader.getLayerAsString();
    }

    public String getMpegVersion() {
        return this.mp3FrameHeader.getVersionAsString();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Long getNoOfSamples() {
        return Long.valueOf(this.numberOfFrames);
    }

    public long getNumberOfFrames() {
        return this.numberOfFrames;
    }

    public long getNumberOfFramesEstimate() {
        return this.numberOfFramesEstimate;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public double getPreciseTrackLength() {
        return this.trackLength;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getSampleRate() {
        return String.valueOf(this.mp3FrameHeader.getSamplingRate());
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public int getSampleRateAsNumber() {
        return this.mp3FrameHeader.getSamplingRate().intValue();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public int getTrackLength() {
        return (int) getPreciseTrackLength();
    }

    public String getTrackLengthAsString() {
        long r3 = getTrackLength();     // Catch: ParseException -> L16
        SimpleDateFormat r4 = timeInFormat;     // Catch: ParseException -> L16
        monitor-enter(r4);     // Catch: ParseException -> L16
        Date r5 = r4.parse(String.valueOf(r3));     // Catch: Throwable -> L26
        monitor-exit(r4);     // Catch: Throwable -> L26
    L7:
        if (r3 >= 3600) goto L18;
        SimpleDateFormat r6 = timeOutFormat;     // Catch: ParseException -> L16
        monitor-enter(r6);     // Catch: ParseException -> L16
        String r7 = r6.format(r5);     // Catch: Throwable -> L13
        monitor-exit(r6);     // Catch: Throwable -> L13
        return r7;
    L13:
        th = move-exception;
        throw th;     // Catch: ParseException -> L16
    L18:
        SimpleDateFormat r8 = timeOutOverAnHourFormat;     // Catch: ParseException -> L16
        monitor-enter(r8);     // Catch: ParseException -> L16
        String r9 = r8.format(r5);     // Catch: Throwable -> L23
        monitor-exit(r8);     // Catch: Throwable -> L23
        return r9;
    L23:
        th = move-exception;
        throw th;     // Catch: ParseException -> L16
    L26:
        th = move-exception;
        throw th;     // Catch: ParseException -> L16
    L16:
        e = move-exception;
        logger.warning("Unable to parse:" + getPreciseTrackLength() + " failed with ParseException:" + e.getMessage());
        return "";
    }

    public boolean isCopyrighted() {
        return this.mp3FrameHeader.isCopyrighted();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public boolean isLossless() {
        return false;
    }

    public boolean isOriginal() {
        return this.mp3FrameHeader.isOriginal();
    }

    public boolean isPadding() {
        return this.mp3FrameHeader.isPadding();
    }

    public boolean isPrivate() {
        return this.mp3FrameHeader.isPrivate();
    }

    public boolean isProtected() {
        return this.mp3FrameHeader.isProtected();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public boolean isVariableBitRate() {
        XingFrame r3 = this.mp3XingFrame;
        if (r3 != null) goto L5;
        VbriFrame r4 = this.mp3VbriFrame;
        if (r4 == null) goto L11;
        return r4.isVbr();
    L11:
        return this.mp3FrameHeader.isVariableBitRate();
    L5:
        return r3.isVbr();
    }

    public boolean seek(File r12, long r13) throws IOException {
        FileInputStream r3 = new FileInputStream(r12);
        FileChannel r7 = r3.getChannel();
        ByteBuffer r6 = ByteBuffer.allocateDirect(5000);
        r7.position(r13);
        r7.read(r6, r13);
        r6.flip();
        boolean r8 = false;
        long r4 = r13;
        boolean r14 = false;
    L86:
    L54:
        e = e;
        File r5 = r12;
    L49:
        EOFException r15 = e;
    L65:
        logger.log(Level.WARNING, "Reached end of file without finding sync match", r15);     // Catch: Throwable -> L44
    L61:
        r7.close();
        r3.close();
        if (logger.isLoggable(Level.FINEST) == false) goto L70;
        logger.finer("Return found matching mp3 header starting at" + r4);
    L70:
        setFileSize(r5.length());
        setMp3StartByte(r4);
        setTimePerFrame();
        setNumberOfFrames();
        setTrackLength();
        setBitRate();
        setEncoder();
        return r8;
    L52:
        e = e;
    L47:
        IOException r16 = e;
    L63:
        logger.log(Level.SEVERE, "IOException occurred whilst trying to find sync", r16);     // Catch: Throwable -> L44
        throw r16;     // Catch: Throwable -> L44
    L50:
        th = th;
    L45:
        Throwable r17 = th;
    L72:
        r7.close();
        r3.close();
        throw r17;
    L5:
        if (r6.remaining() > MIN_BUFFER_REMAINING_REQUIRED) goto L18;
        r6.clear();     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14
        r7.position(r4);     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14
        r7.read(r6, r7.position());     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14
        r6.flip();     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14
        if (r6.limit() > MIN_BUFFER_REMAINING_REQUIRED) goto L18;
        r7.close();
        r3.close();
        return false;
    L14:
        e = move-exception;
        r15 = e;
        r5 = r12;
    L12:
        e = move-exception;
        r16 = e;
    L10:
        th = move-exception;
        r17 = th;
    L18:
        if (MPEGFrameHeader.isMPEGFrame(r6) == true) goto L78;
    L56:
        r5 = r12;
    L57:
        r6.position(r6.position() + 1);     // Catch: Throwable -> L44 IOException -> L46 EOFException -> L48
        r4 = r4 + 1;
        if (r14 == true) goto L43;
        r12 = r5;
    L43:
        r8 = r14;
        goto L61
    L78:
        Logger r18 = logger;     // Catch: Throwable -> L50 IOException -> L52 EOFException -> L54 InvalidAudioFrameException -> L76
        Level r9 = Level.FINEST;     // Catch: Throwable -> L50 IOException -> L52 EOFException -> L54 InvalidAudioFrameException -> L76
        if (r18.isLoggable(r9) == false) goto L22;
        logger.finest("Found Possible header at:" + r4);     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14 InvalidAudioFrameException -> L76
    L22:
        MPEGFrameHeader r19 = MPEGFrameHeader.parseMPEGHeader(r6);     // Catch: Throwable -> L50 IOException -> L52 EOFException -> L54 InvalidAudioFrameException -> L76
        this.mp3FrameHeader = r19;     // Catch: Throwable -> L50 IOException -> L52 EOFException -> L54 InvalidAudioFrameException -> L76
        ByteBuffer r110 = XingFrame.isXingFrame(r6, r19);     // Catch: InvalidAudioFrameException -> L29 Throwable -> L50 IOException -> L52 EOFException -> L54
        if (r110 != null) goto L26;
        ByteBuffer r111 = VbriFrame.isVbriFrame(r6, this.mp3FrameHeader);     // Catch: InvalidAudioFrameException -> L29 Throwable -> L50 IOException -> L52 EOFException -> L54
        if (r111 != null) goto L36;
        r5 = r12;
        r14 = isNextFrameValid(r5, r4, r6, r7);     // Catch: InvalidAudioFrameException -> L75 Throwable -> L44 IOException -> L46 EOFException -> L48
        if (r14 == false) goto L57;
    L44:
        th = th;
    L48:
        e = e;
    L46:
        e = e;
    L30:
        r14 = true;
        goto L57
    L36:
        if (logger.isLoggable(r9) == false) goto L38;
        logger.finest("Found Possible VbriHeader");     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14 InvalidAudioFrameException -> L29
    L38:
        this.mp3VbriFrame = VbriFrame.parseVBRIFrame(r111);     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14 InvalidAudioFrameException -> L74
    L80:
        goto L39
    L26:
        if (logger.isLoggable(r9) == false) goto L31;
        logger.finest("Found Possible XingHeader");     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14 InvalidAudioFrameException -> L29
    L31:
        this.mp3XingFrame = XingFrame.parseXingFrame(r110);     // Catch: Throwable -> L10 IOException -> L12 EOFException -> L14 InvalidAudioFrameException -> L74
    L39:
        r5 = r12;
        r8 = true;
    L29:
        r5 = r12;
        goto L30
    }

    public void setAudioDataEndPosition(Long r3) {
        this.audioDataEndPosition = r3;
    }

    public void setAudioDataStartPosition(Long r3) {
        this.audioDataStartPosition = r3;
    }

    protected void setBitRate() {
        XingFrame r3 = this.mp3XingFrame;
        if (r3 != null) goto L5;
    L14:
        VbriFrame r4 = this.mp3VbriFrame;
        if (r4 != null) goto L17;
        this.bitrate = this.mp3FrameHeader.getBitRate().intValue();
        return;
    L17:
        if (r4.getAudioSize() <= 0) goto L20;
        this.bitrate = (long) (((double) (this.mp3VbriFrame.getAudioSize() * 8)) / ((this.timePerFrame * getNumberOfFrames()) * 1000.0d));
        return;
    L20:
        this.bitrate = (long) (((this.fileSize - this.startByte) * 8) / ((this.timePerFrame * getNumberOfFrames()) * 1000.0d));
        return;
    L5:
        if (r3.isVbr() == false) goto L14;
        if (this.mp3XingFrame.isAudioSizeEnabled() == true) goto L9;
    L12:
        this.bitrate = (long) (((this.fileSize - this.startByte) * 8) / ((this.timePerFrame * getNumberOfFrames()) * 1000.0d));
        return;
    L9:
        if (this.mp3XingFrame.getAudioSize() <= 0) goto L12;
        this.bitrate = (long) (((double) (this.mp3XingFrame.getAudioSize() * 8)) / ((this.timePerFrame * getNumberOfFrames()) * 1000.0d));
    }

    protected void setEncoder() {
        XingFrame r3 = this.mp3XingFrame;
        if (r3 != null) goto L5;
        VbriFrame r4 = this.mp3VbriFrame;
        if (r4 == null) goto L13;
        this.encoder = r4.getEncoder();
        return;
    L13:
        return;
    L5:
        if (r3.getLameFrame() == null) goto L12;
        this.encoder = this.mp3XingFrame.getLameFrame().getEncoder();
        return;
    }

    protected void setFileSize(long r3) {
        this.fileSize = r3;
    }

    protected void setMp3StartByte(long r3) {
        this.startByte = r3;
    }

    protected void setNumberOfFrames() {
        this.numberOfFramesEstimate = (this.fileSize - this.startByte) / ((long) this.mp3FrameHeader.getFrameLength());
        XingFrame r3 = this.mp3XingFrame;
        if (r3 != null) goto L5;
    L8:
        VbriFrame r4 = this.mp3VbriFrame;
        if (r4 == null) goto L12;
        this.numberOfFrames = r4.getFrameCount();
        return;
    L12:
        this.numberOfFrames = this.numberOfFramesEstimate;
        return;
    L5:
        if (r3.isFrameCountEnabled() == false) goto L8;
        this.numberOfFrames = this.mp3XingFrame.getFrameCount();
    }

    protected void setTimePerFrame() {
        this.timePerFrame = ((double) this.mp3FrameHeader.getNoOfSamples()) / this.mp3FrameHeader.getSamplingRate().doubleValue();
        if (this.mp3FrameHeader.getVersion() == 2) goto L7;
        if (this.mp3FrameHeader.getVersion() == 0) goto L7;
        return;
    L7:
        if (this.mp3FrameHeader.getLayer() == 2) goto L11;
        if (this.mp3FrameHeader.getLayer() == 1) goto L11;
        return;
    L11:
        if (this.mp3FrameHeader.getNumberOfChannels() != 1) goto L16;
        this.timePerFrame /= 2.0d;
        return;
    }

    protected void setTrackLength() {
        this.trackLength = this.numberOfFrames * getTimePerFrame();
    }

    public String toString() {
        String r3 = "fileSize:" + this.fileSize + " encoder:" + this.encoder + " startByte:" + Hex.asHex(this.startByte) + " numberOfFrames:" + this.numberOfFrames + " numberOfFramesEst:" + this.numberOfFramesEstimate + " timePerFrame:" + this.timePerFrame + " bitrate:" + this.bitrate + " trackLength:" + getTrackLengthAsString();
        if (this.mp3FrameHeader == null) goto L5;
        String r4 = r3 + this.mp3FrameHeader.toString();
    L7:
        if (this.mp3XingFrame == null) goto L9;
        String r5 = r4 + this.mp3XingFrame.toString();
    L11:
        if (this.mp3VbriFrame == null) goto L15;
        return r5 + this.mp3VbriFrame.toString();
    L15:
        return r5 + " mp3VbriFrame:false";
    L9:
        r5 = r4 + " mp3XingFrame:false";
        goto L11
    L5:
        r4 = r3 + " mpegframeheader:false";
        goto L7
    }

    public MP3AudioHeader(File r4) throws IOException, InvalidAudioFrameException {
        this.encoder = "";
        if (seek(r4, 0) == false) goto L6;
        return;
    L6:
        throw new InvalidAudioFrameException("No audio header found within" + r4.getName());
    }

    public MP3AudioHeader(File r3, long r4) throws IOException, InvalidAudioFrameException {
        this.encoder = "";
        if (seek(r3, r4) == false) goto L6;
        return;
    L6:
        throw new InvalidAudioFrameException(ErrorMessage.NO_AUDIO_HEADER_FOUND.getMsg(new Object[]{r3.getName()}));
    }
}
