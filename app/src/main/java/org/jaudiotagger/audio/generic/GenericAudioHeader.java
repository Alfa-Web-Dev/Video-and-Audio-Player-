package org.jaudiotagger.audio.generic;

import org.jaudiotagger.audio.AudioHeader;

/* JADX INFO: loaded from: classes7.dex */
public class GenericAudioHeader implements AudioHeader {
    private Long audioDataEndPosition;
    private Long audioDataLength;
    private Long audioDataStartPosition;
    private Integer bitRate;
    private Integer bitsPerSample;
    private Integer byteRate;
    private String encodingType;
    private Boolean isLossless;
    private Boolean isVbr;
    private Integer noOfChannels;
    private Long noOfSamples;
    private Integer samplingRate;
    private Double trackLength;

    public GenericAudioHeader() {
        this.isVbr = Boolean.TRUE;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Long getAudioDataEndPosition() {
        return this.audioDataEndPosition;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Long getAudioDataLength() {
        return this.audioDataLength;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Long getAudioDataStartPosition() {
        return this.audioDataStartPosition;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getBitRate() {
        return String.valueOf(this.bitRate);
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public long getBitRateAsNumber() {
        return this.bitRate.intValue();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public int getBitsPerSample() {
        Integer r3 = this.bitsPerSample;
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.intValue();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Integer getByteRate() {
        return this.byteRate;
    }

    public int getChannelNumber() {
        return this.noOfChannels.intValue();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getChannels() {
        return String.valueOf(getChannelNumber());
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getEncodingType() {
        return this.encodingType;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getFormat() {
        return this.encodingType;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public Long getNoOfSamples() {
        return this.noOfSamples;
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public double getPreciseTrackLength() {
        return this.trackLength.doubleValue();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public String getSampleRate() {
        return String.valueOf(this.samplingRate);
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public int getSampleRateAsNumber() {
        return this.samplingRate.intValue();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public int getTrackLength() {
        return (int) Math.round(getPreciseTrackLength());
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public boolean isLossless() {
        Boolean r3 = this.isLossless;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.booleanValue();
    }

    @Override // org.jaudiotagger.audio.AudioHeader
    public boolean isVariableBitRate() {
        Boolean r3 = this.isVbr;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.booleanValue();
    }

    public void setAudioDataEndPosition(Long r3) {
        this.audioDataEndPosition = r3;
    }

    public void setAudioDataLength(long r3) {
        this.audioDataLength = Long.valueOf(r3);
    }

    public void setAudioDataStartPosition(Long r3) {
        this.audioDataStartPosition = r3;
    }

    public void setBitRate(int r3) {
        this.bitRate = Integer.valueOf(r3);
    }

    public void setBitsPerSample(int r3) {
        this.bitsPerSample = Integer.valueOf(r3);
    }

    public void setByteRate(int r3) {
        this.byteRate = Integer.valueOf(r3);
    }

    public void setChannelNumber(int r3) {
        this.noOfChannels = Integer.valueOf(r3);
    }

    public void setEncodingType(String r3) {
        this.encodingType = r3;
    }

    public void setLossless(boolean r3) {
        this.isLossless = Boolean.valueOf(r3);
    }

    public void setNoOfSamples(Long r3) {
        this.noOfSamples = r3;
    }

    public void setPreciseLength(double r3) {
        this.trackLength = Double.valueOf(r3);
    }

    public void setSamplingRate(int r3) {
        this.samplingRate = Integer.valueOf(r3);
    }

    public void setVariableBitRate(boolean r3) {
        this.isVbr = Boolean.valueOf(r3);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("Audio Header content:\n");
        if (this.audioDataLength == null) goto L6;
        r3.append("\taudioDataLength:" + this.audioDataLength + "\n");
    L6:
        if (this.audioDataStartPosition == null) goto L9;
        r3.append("\taudioDataStartPosition:" + this.audioDataStartPosition + "\n");
    L9:
        if (this.audioDataEndPosition == null) goto L12;
        r3.append("\taudioDataEndPosition:" + this.audioDataEndPosition + "\n");
    L12:
        if (this.byteRate == null) goto L15;
        r3.append("\tbyteRate:" + this.byteRate + "\n");
    L15:
        if (this.bitRate == null) goto L18;
        r3.append("\tbitRate:" + this.bitRate + "\n");
    L18:
        if (this.samplingRate == null) goto L21;
        r3.append("\tsamplingRate:" + this.samplingRate + "\n");
    L21:
        if (this.bitsPerSample == null) goto L24;
        r3.append("\tbitsPerSample:" + this.bitsPerSample + "\n");
    L24:
        if (this.noOfSamples == null) goto L27;
        r3.append("\ttotalNoSamples:" + this.noOfSamples + "\n");
    L27:
        if (this.noOfChannels == null) goto L30;
        r3.append("\tnumberOfChannels:" + this.noOfChannels + "\n");
    L30:
        if (this.encodingType == null) goto L33;
        r3.append("\tencodingType:" + this.encodingType + "\n");
    L33:
        if (this.isVbr == null) goto L36;
        r3.append("\tisVbr:" + this.isVbr + "\n");
    L36:
        if (this.isLossless == null) goto L39;
        r3.append("\tisLossless:" + this.isLossless + "\n");
    L39:
        if (this.trackLength == null) goto L42;
        r3.append("\ttrackDuration:" + this.trackLength + "\n");
    L42:
        return r3.toString();
    }
}
