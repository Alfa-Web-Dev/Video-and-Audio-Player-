package org.jaudiotagger.audio.wav;

import androidx.media3.extractor.WavUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final enum WavSubFormat extends Enum<WavSubFormat> {
    private static final /* synthetic */ WavSubFormat[] $VALUES = null;
    public static final WavSubFormat FORMAT_ALAW = null;
    public static final WavSubFormat FORMAT_EXTENSIBLE = null;
    public static final WavSubFormat FORMAT_FLOAT = null;
    public static final WavSubFormat FORMAT_GSM_COMPRESSED = null;
    public static final WavSubFormat FORMAT_MULAW = null;
    public static final WavSubFormat FORMAT_PCM = null;
    private static final Map<Integer, WavSubFormat> lookup = null;
    private int code;
    private String description;

    static {
        int r6 = 0;
        WavSubFormat r3 = new WavSubFormat("FORMAT_PCM", 0, 1, "WAV PCM");
        FORMAT_PCM = r3;
        WavSubFormat r4 = new WavSubFormat("FORMAT_FLOAT", 1, 3, "WAV IEEE_FLOAT");
        FORMAT_FLOAT = r4;
        WavSubFormat r5 = new WavSubFormat("FORMAT_ALAW", 2, 6, "WAV A-LAW");
        FORMAT_ALAW = r5;
        WavSubFormat r7 = new WavSubFormat("FORMAT_MULAW", 3, 7, "WAV µ-LAW");
        FORMAT_MULAW = r7;
        WavSubFormat r8 = new WavSubFormat("FORMAT_EXTENSIBLE", 4, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, "EXTENSIBLE");
        FORMAT_EXTENSIBLE = r8;
        WavSubFormat r9 = new WavSubFormat("FORMAT_GSM_COMPRESSED", 5, 49, "GSM_COMPRESSED");
        FORMAT_GSM_COMPRESSED = r9;
        $VALUES = new WavSubFormat[]{r3, r4, r5, r7, r8, r9};
        lookup = new HashMap();
        WavSubFormat[] r10 = values();
        int r11 = r10.length;
    L3:
        if (r6 >= r11) goto L5;
        WavSubFormat r12 = r10[r6];
        lookup.put(Integer.valueOf(r12.getCode()), r12);
        r6 = r6 + 1;
        goto L3
    }

    private WavSubFormat(String r3, int r4, int r5, String r6) {
        super(r3, r4);
        this.code = r5;
        this.description = r6;
    }

    public static WavSubFormat getByCode(Integer r3) {
        return lookup.get(r3);
    }

    public static WavSubFormat valueOf(String r3) {
        return (WavSubFormat) Enum.valueOf(WavSubFormat.class, r3);
    }

    public static WavSubFormat[] values() {
        return (WavSubFormat[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }

    public String getDescription() {
        return this.description;
    }
}
