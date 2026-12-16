package org.jaudiotagger.audio.aiff.chunk;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final enum AiffCompressionType extends Enum<AiffCompressionType> {
    private static final /* synthetic */ AiffCompressionType[] $VALUES = null;
    public static final AiffCompressionType ALAW = null;
    public static final AiffCompressionType FL32 = null;
    public static final AiffCompressionType IN24 = null;
    public static final AiffCompressionType IN32 = null;
    public static final AiffCompressionType MAC3 = null;
    public static final AiffCompressionType MAC6 = null;
    public static final AiffCompressionType NONE = null;
    public static final AiffCompressionType RAW = null;
    public static final AiffCompressionType SOWT = null;
    public static final AiffCompressionType TWOS = null;
    public static final AiffCompressionType ULAW = null;
    public static final AiffCompressionType alaw = null;
    public static final AiffCompressionType fl32 = null;
    public static final AiffCompressionType ll64 = null;
    private static final Map<String, AiffCompressionType> lookup = null;
    public static final AiffCompressionType rt24 = null;
    public static final AiffCompressionType rt29 = null;
    public static final AiffCompressionType ulaw = null;
    private final String code;
    private final String compression;
    private final String dataType;
    private final boolean isLossless;
    private final String provider;

    static {
        AiffCompressionType r3 = new AiffCompressionType(ListAdTypeShortCode.NONE, 0, ListAdTypeShortCode.NONE, "not compressed", "big-endian", "Apple", true);
        NONE = r3;
        AiffCompressionType r4 = new AiffCompressionType("RAW", 1, "raw ", "PCM 8-bit", "offset-binary", "Apple", false);
        RAW = r4;
        AiffCompressionType r5 = new AiffCompressionType("TWOS", 2, "twos", "PCM 16-bit", "twos-complement little-endian", "Apple", false);
        TWOS = r5;
        AiffCompressionType r6 = new AiffCompressionType("SOWT", 3, "sowt", "not compressed", "little-endian", "Apple", true);
        SOWT = r6;
        AiffCompressionType r7 = new AiffCompressionType("fl32", 4, "fl32", "PCM 32-bit", "floating point,", "Apple", false);
        fl32 = r7;
        AiffCompressionType r8 = new AiffCompressionType("ll64", 5, "fl64", "PCM 64-bit", "floating point", "Apple", false);
        ll64 = r8;
        AiffCompressionType r9 = new AiffCompressionType("IN24", 6, "in24", "PCM 24-bit", TypedValues.Custom.S_INT, "Apple", false);
        IN24 = r9;
        AiffCompressionType r10 = new AiffCompressionType("IN32", 7, "in32", "PCM 32-bit", TypedValues.Custom.S_INT, "Apple", false);
        IN32 = r10;
        AiffCompressionType r11 = new AiffCompressionType("alaw", 8, "alaw", "Alaw 2:1", "8-bit ITU-T G.711 A-law", "Apple", false);
        alaw = r11;
        AiffCompressionType r12 = new AiffCompressionType("ulaw", 9, "ulaw", "µlaw 2:1", "8-bit ITU-T G.711 µ-law", "Apple", false);
        ulaw = r12;
        AiffCompressionType r13 = new AiffCompressionType("MAC3", 10, "MAC3", "MACE 3-to-1", "", "Apple", false);
        MAC3 = r13;
        AiffCompressionType r14 = new AiffCompressionType("MAC6", 11, "MAC6", "MACE 6-to-1", "", "Apple", false);
        MAC6 = r14;
        AiffCompressionType r15 = new AiffCompressionType("ALAW", 12, "ALAW", "CCITT G.711 A-law", "8-bit ITU-T G.711 A-law (64 kbit/s)", "SGI", false);
        ALAW = r15;
        AiffCompressionType r16 = new AiffCompressionType("ULAW", 13, "ULAW", "CCITT G.711 u-law", "8-bit ITU-T G.711 A-law (64 kbit/s)", "SGI", false);
        ULAW = r16;
        AiffCompressionType r17 = new AiffCompressionType("FL32", 14, "FL32", "Float 32", "IEEE 32-bit float", "SoundHack & Csound", false);
        FL32 = r17;
        AiffCompressionType r18 = new AiffCompressionType("rt24", 15, "rt24", "RT24 50:1", "", "Voxware", false);
        rt24 = r18;
        AiffCompressionType r19 = new AiffCompressionType("rt29", 16, "rt29", "RT29 50:1", "", "Voxware", false);
        rt29 = r19;
        $VALUES = new AiffCompressionType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19};
        lookup = new HashMap();
        AiffCompressionType[] r20 = values();
        int r21 = r20.length;
        int r22 = 0;
    L3:
        if (r22 >= r21) goto L5;
        AiffCompressionType r23 = r20[r22];
        lookup.put(r23.getCode(), r23);
        r22 = r22 + 1;
        goto L3
    }

    private AiffCompressionType(String r3, int r4, String r5, String r6, String r7, String r8, boolean r9) {
        super(r3, r4);
        this.code = r5;
        this.compression = r6;
        this.dataType = r7;
        this.provider = r8;
        this.isLossless = r9;
    }

    public static AiffCompressionType getByCode(String r3) {
        return lookup.get(r3);
    }

    public static AiffCompressionType valueOf(String r3) {
        return (AiffCompressionType) Enum.valueOf(AiffCompressionType.class, r3);
    }

    public static AiffCompressionType[] values() {
        return (AiffCompressionType[]) $VALUES.clone();
    }

    public String getCode() {
        return this.code;
    }

    public String getCompression() {
        return this.compression;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getProvider() {
        return this.provider;
    }

    public boolean isLossless() {
        return this.isLossless;
    }
}
