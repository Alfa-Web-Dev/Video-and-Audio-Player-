package org.jaudiotagger.audio;

import com.google.android.gms.cast.HlsSegmentFormat;

/* JADX INFO: loaded from: classes7.dex */
public final enum SupportedFileFormat extends Enum<SupportedFileFormat> {
    private static final /* synthetic */ SupportedFileFormat[] $VALUES = null;
    public static final SupportedFileFormat AIF = null;
    public static final SupportedFileFormat AIFC = null;
    public static final SupportedFileFormat AIFF = null;
    public static final SupportedFileFormat DSF = null;
    public static final SupportedFileFormat FLAC = null;
    public static final SupportedFileFormat M4A = null;
    public static final SupportedFileFormat M4B = null;
    public static final SupportedFileFormat M4P = null;
    public static final SupportedFileFormat MP3 = null;
    public static final SupportedFileFormat MP4 = null;
    public static final SupportedFileFormat OGG = null;
    public static final SupportedFileFormat RA = null;
    public static final SupportedFileFormat RM = null;
    public static final SupportedFileFormat WAV = null;
    public static final SupportedFileFormat WMA = null;
    private String filesuffix;

    static {
        SupportedFileFormat r3 = new SupportedFileFormat("OGG", 0, "ogg");
        OGG = r3;
        SupportedFileFormat r4 = new SupportedFileFormat("MP3", 1, HlsSegmentFormat.MP3);
        MP3 = r4;
        SupportedFileFormat r5 = new SupportedFileFormat("FLAC", 2, "flac");
        FLAC = r5;
        SupportedFileFormat r6 = new SupportedFileFormat("MP4", 3, "mp4");
        MP4 = r6;
        SupportedFileFormat r7 = new SupportedFileFormat("M4A", 4, "m4a");
        M4A = r7;
        SupportedFileFormat r8 = new SupportedFileFormat("M4P", 5, "m4p");
        M4P = r8;
        SupportedFileFormat r9 = new SupportedFileFormat("WMA", 6, "wma");
        WMA = r9;
        SupportedFileFormat r10 = new SupportedFileFormat("WAV", 7, "wav");
        WAV = r10;
        SupportedFileFormat r11 = new SupportedFileFormat("RA", 8, "ra");
        RA = r11;
        SupportedFileFormat r12 = new SupportedFileFormat("RM", 9, "rm");
        RM = r12;
        SupportedFileFormat r13 = new SupportedFileFormat("M4B", 10, "m4b");
        M4B = r13;
        SupportedFileFormat r14 = new SupportedFileFormat("AIF", 11, "aif");
        AIF = r14;
        SupportedFileFormat r15 = new SupportedFileFormat("AIFF", 12, "aiff");
        AIFF = r15;
        SupportedFileFormat r16 = new SupportedFileFormat("AIFC", 13, "aifc");
        AIFC = r16;
        SupportedFileFormat r17 = new SupportedFileFormat("DSF", 14, "dsf");
        DSF = r17;
        $VALUES = new SupportedFileFormat[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17};
    }

    private SupportedFileFormat(String r3, int r4, String r5) {
        super(r3, r4);
        this.filesuffix = r5;
    }

    public static SupportedFileFormat valueOf(String r3) {
        return (SupportedFileFormat) Enum.valueOf(SupportedFileFormat.class, r3);
    }

    public static SupportedFileFormat[] values() {
        return (SupportedFileFormat[]) $VALUES.clone();
    }

    public String getFilesuffix() {
        return this.filesuffix;
    }
}
