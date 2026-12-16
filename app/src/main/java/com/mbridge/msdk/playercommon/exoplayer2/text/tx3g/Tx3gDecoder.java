package com.mbridge.msdk.playercommon.exoplayer2.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class Tx3gDecoder extends SimpleSubtitleDecoder {
    private static final char BOM_UTF16_BE = 65279;
    private static final char BOM_UTF16_LE = 65534;
    private static final int DEFAULT_COLOR = -1;
    private static final int DEFAULT_FONT_FACE = 0;
    private static final String DEFAULT_FONT_FAMILY = "sans-serif";
    private static final float DEFAULT_VERTICAL_PLACEMENT = 0.85f;
    private static final int FONT_FACE_BOLD = 1;
    private static final int FONT_FACE_ITALIC = 2;
    private static final int FONT_FACE_UNDERLINE = 4;
    private static final int SIZE_ATOM_HEADER = 8;
    private static final int SIZE_BOM_UTF16 = 2;
    private static final int SIZE_SHORT = 2;
    private static final int SIZE_STYLE_RECORD = 12;
    private static final int SPAN_PRIORITY_HIGH = 0;
    private static final int SPAN_PRIORITY_LOW = 16711680;
    private static final String TX3G_SERIF = "Serif";
    private static final int TYPE_STYL = 0;
    private static final int TYPE_TBOX = 0;
    private int calculatedVideoTrackHeight;
    private boolean customVerticalPlacement;
    private int defaultColorRgba;
    private int defaultFontFace;
    private String defaultFontFamily;
    private float defaultVerticalPlacement;
    private final ParsableByteArray parsableByteArray;

    static {
        TYPE_STYL = Util.getIntegerCodeForString("styl");
        TYPE_TBOX = Util.getIntegerCodeForString("tbox");
    }

    public Tx3gDecoder(List<byte[]> r3) {
        super("Tx3gDecoder");
        this.parsableByteArray = new ParsableByteArray();
        decodeInitializationData(r3);
    }

    private void applyStyleRecord(ParsableByteArray r10, SpannableStringBuilder r11) throws SubtitleDecoderException {
        if (r10.bytesLeft() < 12) goto L5;
        boolean r3 = true;
    L6:
        assertTrue(r3);
        int r6 = r10.readUnsignedShort();
        int r7 = r10.readUnsignedShort();
        r10.skipBytes(2);
        int r4 = r10.readUnsignedByte();
        r10.skipBytes(1);
        int r12 = r10.readInt();
        attachFontFace(r11, r4, this.defaultFontFace, r6, r7, 0);
        attachColor(r11, r12, this.defaultColorRgba, r6, r7, 0);
        return;
    L5:
        r3 = false;
        goto L6
    }

    private static void assertTrue(boolean r3) throws SubtitleDecoderException {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new SubtitleDecoderException("Unexpected subtitle format.");
    }

    private static void attachColor(SpannableStringBuilder r3, int r4, int r5, int r6, int r7, int r8) {
        if (r4 == r5) goto L5;
        int r9 = (r4 & 255) << 24;
        r3.setSpan(new ForegroundColorSpan((r4 >>> 8) | r9), r6, r7, r8 | 33);
        return;
    }

    private static void attachFontFace(SpannableStringBuilder r5, int r6, int r7, int r8, int r9, int r10) {
        if (r6 == r7) goto L28;
        int r11 = r10 | 33;
        boolean r3 = true;
        if ((r6 & 1) == 0) goto L6;
        boolean r12 = true;
    L8:
        if ((r6 & 2) == 0) goto L10;
        boolean r4 = true;
    L11:
        if (r12 == false) goto L15;
        if (r4 == false) goto L14;
        r5.setSpan(new StyleSpan(3), r8, r9, r11);
    L18:
        if ((r6 & 4) != 0) goto L21;
        r3 = false;
    L21:
        if (r3 == false) goto L23;
        r5.setSpan(new UnderlineSpan(), r8, r9, r11);
    L23:
        if (r3 == true) goto L29;
        if (r12 == true) goto L30;
        if (r4 == true) goto L31;
        r5.setSpan(new StyleSpan(0), r8, r9, r11);
        return;
    L31:
        return;
    L30:
        return;
    L29:
        return;
    L14:
        r5.setSpan(new StyleSpan(1), r8, r9, r11);
        goto L18
    L15:
        if (r4 == false) goto L18;
        r5.setSpan(new StyleSpan(2), r8, r9, r11);
        goto L18
    L10:
        r4 = false;
        goto L11
    L6:
        r12 = false;
        goto L8
    }

    private static void attachFontFamily(SpannableStringBuilder r3, String r4, String r5, int r6, int r7, int r8) {
        if (r4 == r5) goto L5;
        r3.setSpan(new TypefaceSpan(r4), r6, r7, r8 | 33);
        return;
    }

    private void decodeInitializationData(List<byte[]> r7) {
        String r3 = "sans-serif";
        boolean r4 = false;
        if (r7 != null) goto L5;
    L22:
        this.defaultFontFace = 0;
        this.defaultColorRgba = -1;
        this.defaultFontFamily = "sans-serif";
        this.customVerticalPlacement = false;
        this.defaultVerticalPlacement = DEFAULT_VERTICAL_PLACEMENT;
        return;
    L5:
        if (r7.size() != 1) goto L22;
        if (r7.get(0).length != 48) goto L9;
    L10:
        byte[] r8 = r7.get(0);
        this.defaultFontFace = r8[24];
        this.defaultColorRgba = ((((r8[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r8[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r8[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r8[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (TX3G_SERIF.equals(Util.fromUtf8Bytes(r8, 43, r8.length - 43)) == false) goto L13;
        r3 = "serif";
    L13:
        this.defaultFontFamily = r3;
        int r5 = r8[25] * 20;
        this.calculatedVideoTrackHeight = r5;
        if ((r8[0] & 32) == 0) goto L16;
        r4 = true;
    L16:
        this.customVerticalPlacement = r4;
        if (r4 == false) goto L20;
        float r9 = ((r8[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r8[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) / r5;
        this.defaultVerticalPlacement = r9;
        this.defaultVerticalPlacement = Util.constrainValue(r9, 0.0f, 0.95f);
        return;
    L20:
        this.defaultVerticalPlacement = DEFAULT_VERTICAL_PLACEMENT;
        return;
    L9:
        if (r7.get(0).length != 53) goto L22;
        goto L10
    }

    private static String readSubtitleText(ParsableByteArray r3) throws SubtitleDecoderException {
        if (r3.bytesLeft() < 2) goto L5;
        boolean r4 = true;
    L6:
        assertTrue(r4);
        int r5 = r3.readUnsignedShort();
        if (r5 != 0) goto L11;
        return "";
    L11:
        if (r3.bytesLeft() < 2) goto L19;
        char r6 = r3.peekChar();
        if (r6 == 65279) goto L17;
        if (r6 != 65534) goto L19;
    L17:
        return r3.readString(r5, Charset.forName("UTF-16"));
    L19:
        return r3.readString(r5, Charset.forName("UTF-8"));
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder
    protected Subtitle decode(byte[] r10, int r11, boolean r12) throws SubtitleDecoderException {
        this.parsableByteArray.reset(r10, r11);
        String r13 = readSubtitleText(this.parsableByteArray);
        if (r13.isEmpty() == true) goto L5;
        SpannableStringBuilder r3 = new SpannableStringBuilder(r13);
        attachFontFace(r3, this.defaultFontFace, 0, 0, r3.length(), SPAN_PRIORITY_LOW);
        attachColor(r3, this.defaultColorRgba, -1, 0, r3.length(), SPAN_PRIORITY_LOW);
        attachFontFamily(r3, this.defaultFontFamily, "sans-serif", 0, r3.length(), SPAN_PRIORITY_LOW);
        float r4 = this.defaultVerticalPlacement;
    L8:
        if (this.parsableByteArray.bytesLeft() < 8) goto L28;
        int r14 = this.parsableByteArray.getPosition();
        int r15 = this.parsableByteArray.readInt();
        int r16 = this.parsableByteArray.readInt();
        boolean r5 = false;
        int r6 = 0;
        boolean r7 = true;
        if (r16 != TYPE_STYL) goto L19;
        if (this.parsableByteArray.bytesLeft() >= 2) goto L15;
        r7 = false;
    L15:
        assertTrue(r7);
        int r17 = this.parsableByteArray.readUnsignedShort();
    L16:
        if (r6 >= r17) goto L26;
        applyStyleRecord(this.parsableByteArray, r3);
        r6 = r6 + 1;
    L26:
        this.parsableByteArray.setPosition(r14 + r15);
        goto L8
    L19:
        if (r16 != TYPE_TBOX) goto L26;
        if (this.customVerticalPlacement == false) goto L26;
        if (this.parsableByteArray.bytesLeft() < 2) goto L25;
        r5 = true;
    L25:
        assertTrue(r5);
        r4 = Util.constrainValue(this.parsableByteArray.readUnsignedShort() / this.calculatedVideoTrackHeight, 0.0f, 0.95f);
        goto L26
    L28:
        return new Tx3gSubtitle(new Cue(r3, null, r4, 0, 0, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
    L5:
        return Tx3gSubtitle.EMPTY;
    }
}
