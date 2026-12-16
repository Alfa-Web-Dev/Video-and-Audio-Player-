package org.jaudiotagger.audio.ogg.util;

import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;
import org.jaudiotagger.audio.ogg.VorbisVersion;

/* JADX INFO: loaded from: classes7.dex */
public class VorbisIdentificationHeader implements VorbisHeader {
    public static final int FIELD_AUDIO_CHANNELS_LENGTH = 1;
    public static final int FIELD_AUDIO_CHANNELS_POS = 11;
    public static final int FIELD_AUDIO_SAMPLE_RATE_LENGTH = 4;
    public static final int FIELD_AUDIO_SAMPLE_RATE_POS = 12;
    public static final int FIELD_BITRATE_MAX_LENGTH = 4;
    public static final int FIELD_BITRATE_MAX_POS = 16;
    public static final int FIELD_BITRATE_MIN_LENGTH = 4;
    public static final int FIELD_BITRATE_MIN_POS = 24;
    public static final int FIELD_BITRATE_NOMAIML_LENGTH = 4;
    public static final int FIELD_BITRATE_NOMAIML_POS = 20;
    public static final int FIELD_BLOCKSIZE_LENGTH = 1;
    public static final int FIELD_BLOCKSIZE_POS = 28;
    public static final int FIELD_FRAMING_FLAG_LENGTH = 1;
    public static final int FIELD_FRAMING_FLAG_POS = 29;
    public static final int FIELD_VORBIS_VERSION_LENGTH = 4;
    public static final int FIELD_VORBIS_VERSION_POS = 7;
    public static Logger logger;
    private int audioChannels;
    private int audioSampleRate;
    private int bitrateMaximal;
    private int bitrateMinimal;
    private int bitrateNominal;
    private boolean isValid;
    private int vorbisVersion;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.ogg.atom");
    }

    public VorbisIdentificationHeader(byte[] r3) {
        this.isValid = false;
        decodeHeader(r3);
    }

    private int u(int r3) {
        return r3 & 255;
    }

    public void decodeHeader(byte[] r12) {
        byte r3 = r12[0];
        logger.fine("packetType" + r3);
        String r4 = new String(r12, 1, 6, StandardCharsets.ISO_8859_1);
        if (r3 == VorbisPacketType.IDENTIFICATION_HEADER.getType()) goto L5;
        return;
    L5:
        if (r4.equals(VorbisHeader.CAPTURE_PATTERN) == false) goto L11;
        this.vorbisVersion = ((r12[7] + (r12[8] << 8)) + (r12[9] << 16)) + (r12[10] << 24);
        logger.fine("vorbisVersion" + this.vorbisVersion);
        this.audioChannels = u(r12[11]);
        logger.fine("audioChannels" + this.audioChannels);
        this.audioSampleRate = ((u(r12[12]) + (u(r12[13]) << 8)) + (u(r12[14]) << 16)) + (u(r12[15]) << 24);
        logger.fine("audioSampleRate" + this.audioSampleRate);
        logger.fine("audioSampleRate" + r12[12] + " " + r12[13] + " " + r12[14]);
        this.bitrateMinimal = ((u(r12[16]) + (u(r12[17]) << 8)) + (u(r12[18]) << 16)) + (u(r12[19]) << 24);
        this.bitrateNominal = ((u(r12[20]) + (u(r12[21]) << 8)) + (u(r12[22]) << 16)) + (u(r12[23]) << 24);
        this.bitrateMaximal = ((u(r12[24]) + (u(r12[25]) << 8)) + (u(r12[26]) << 16)) + (u(r12[27]) << 24);
        byte r13 = r12[29];
        logger.fine("framingFlag" + r13);
        if (r13 == 0) goto L12;
        this.isValid = true;
        return;
    L12:
        return;
    }

    public int getChannelNumber() {
        return this.audioChannels;
    }

    public String getEncodingType() {
        return VorbisVersion.values()[this.vorbisVersion].toString();
    }

    public int getMaxBitrate() {
        return this.bitrateMaximal;
    }

    public int getMinBitrate() {
        return this.bitrateMinimal;
    }

    public int getNominalBitrate() {
        return this.bitrateNominal;
    }

    public int getSamplingRate() {
        return this.audioSampleRate;
    }

    public boolean isValid() {
        return this.isValid;
    }
}
