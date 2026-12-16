package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.vungle.ads.internal.protos.Sdk;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public final class Cea608Decoder extends CeaDecoder {
    private static final int[] BASIC_CHARACTER_SET = null;
    private static final int CC_FIELD_FLAG = 1;
    private static final byte CC_IMPLICIT_DATA_HEADER = -4;
    private static final int CC_MODE_PAINT_ON = 3;
    private static final int CC_MODE_POP_ON = 2;
    private static final int CC_MODE_ROLL_UP = 1;
    private static final int CC_MODE_UNKNOWN = 0;
    private static final int CC_TYPE_FLAG = 2;
    private static final int CC_VALID_608_ID = 4;
    private static final int CC_VALID_FLAG = 4;
    private static final int[] COLUMN_INDICES = null;
    private static final byte CTRL_BACKSPACE = 33;
    private static final byte CTRL_CARRIAGE_RETURN = 45;
    private static final byte CTRL_DELETE_TO_END_OF_ROW = 36;
    private static final byte CTRL_END_OF_CAPTION = 47;
    private static final byte CTRL_ERASE_DISPLAYED_MEMORY = 44;
    private static final byte CTRL_ERASE_NON_DISPLAYED_MEMORY = 46;
    private static final byte CTRL_RESUME_CAPTION_LOADING = 32;
    private static final byte CTRL_RESUME_DIRECT_CAPTIONING = 41;
    private static final byte CTRL_ROLL_UP_CAPTIONS_2_ROWS = 37;
    private static final byte CTRL_ROLL_UP_CAPTIONS_3_ROWS = 38;
    private static final byte CTRL_ROLL_UP_CAPTIONS_4_ROWS = 39;
    private static final int DEFAULT_CAPTIONS_ROW_COUNT = 4;
    private static final int NTSC_CC_FIELD_1 = 0;
    private static final int NTSC_CC_FIELD_2 = 1;
    private static final int[] ROW_INDICES = null;
    private static final int[] SPECIAL_CHARACTER_SET = null;
    private static final int[] SPECIAL_ES_FR_CHARACTER_SET = null;
    private static final int[] SPECIAL_PT_DE_CHARACTER_SET = null;
    private static final int[] STYLE_COLORS = null;
    private static final int STYLE_ITALICS = 7;
    private static final int STYLE_UNCHANGED = 8;
    private int captionMode;
    private int captionRowCount;
    private final ParsableByteArray ccData;
    private final ArrayList<CueBuilder> cueBuilders;
    private List<Cue> cues;
    private CueBuilder currentCueBuilder;
    private List<Cue> lastCues;
    private final int packetLength;
    private byte repeatableControlCc1;
    private byte repeatableControlCc2;
    private boolean repeatableControlSet;
    private final int selectedField;

    private static class CueBuilder {
        private static final int BASE_ROW = 15;
        private static final int SCREEN_CHARWIDTH = 32;
        private int captionMode;
        private int captionRowCount;
        private final StringBuilder captionStringBuilder;
        private final List<CueStyle> cueStyles;
        private int indent;
        private final List<SpannableString> rolledUpCaptions;
        private int row;
        private int tabOffset;

        private static class CueStyle {
            public int start;
            public final int style;
            public final boolean underline;

            public CueStyle(int r3, boolean r4, int r5) {
                this.style = r3;
                this.underline = r4;
                this.start = r5;
            }
        }

        public CueBuilder(int r3, int r4) {
            this.cueStyles = new ArrayList();
            this.rolledUpCaptions = new ArrayList();
            this.captionStringBuilder = new StringBuilder();
            reset(r3);
            setCaptionRowCount(r4);
        }

        private static void setColorSpan(SpannableStringBuilder r3, int r4, int r5, int r6) {
            if (r6 != (-1)) goto L5;
            return;
        L5:
            r3.setSpan(new ForegroundColorSpan(r6), r4, r5, 33);
        }

        private static void setItalicSpan(SpannableStringBuilder r3, int r4, int r5) {
            r3.setSpan(new StyleSpan(2), r4, r5, 33);
        }

        private static void setUnderlineSpan(SpannableStringBuilder r3, int r4, int r5) {
            r3.setSpan(new UnderlineSpan(), r4, r5, 33);
        }

        public void append(char r3) {
            this.captionStringBuilder.append(r3);
        }

        public void backspace() {
            int r3 = this.captionStringBuilder.length();
            if (r3 <= 0) goto L9;
            this.captionStringBuilder.delete(r3 - 1, r3);
            int r4 = this.cueStyles.size() - 1;
        L5:
            if (r4 < 0) goto L12;
            CueStyle r5 = this.cueStyles.get(r4);
            int r6 = r5.start;
            if (r6 != r3) goto L13;
            r5.start = r6 - 1;
            r4 = r4 - 1;
            goto L5
        L13:
            return;
        L12:
            return;
        }

        public Cue build() {
            SpannableStringBuilder r3 = new SpannableStringBuilder();
            int r4 = 0;
        L4:
            if (r4 >= this.rolledUpCaptions.size()) goto L6;
            r3.append(this.rolledUpCaptions.get(r4));
            r3.append('\n');
            r4 = r4 + 1;
            goto L4
        L6:
            r3.append(buildSpannableString());
            if (r3.length() != 0) goto L10;
            return null;
        L10:
            int r5 = this.indent + this.tabOffset;
            int r6 = (32 - r5) - r3.length();
            int r7 = r5 - r6;
            int r8 = 2;
            if (this.captionMode != 2) goto L17;
            if (Math.abs(r7) < 3) goto L15;
            if (r6 >= 0) goto L17;
        L15:
            float r9 = 0.5f;
            r8 = 1;
        L22:
            if (this.captionMode == 1) goto L27;
            int r10 = this.row;
            if (r10 > 7) goto L27;
            int r11 = 0;
        L29:
            return new Cue(r3, Layout.Alignment.ALIGN_NORMAL, r10, 1, r11, r9, r8, Float.MIN_VALUE);
        L27:
            r10 = this.row - 17;
            r11 = 2;
        L17:
            if (this.captionMode != 2) goto L20;
            if (r7 <= 0) goto L20;
            r9 = (((32 - r6) / 32.0f) * 0.8f) + 0.1f;
        L20:
            r9 = ((r5 / 32.0f) * 0.8f) + 0.1f;
            r8 = 0;
            goto L22
        }

        public SpannableString buildSpannableString() {
            SpannableStringBuilder r3 = new SpannableStringBuilder(this.captionStringBuilder);
            int r4 = r3.length();
            int r5 = -1;
            int r6 = -1;
            int r8 = -1;
            int r10 = -1;
            int r7 = 0;
            int r9 = 0;
            boolean r11 = false;
        L4:
            if (r7 >= this.cueStyles.size()) goto L34;
            CueStyle r12 = this.cueStyles.get(r7);
            boolean r13 = r12.underline;
            int r14 = r12.style;
            if (r14 != 8) goto L8;
        L14:
            int r15 = r12.start;
            r7 = r7 + 1;
            if (r7 >= this.cueStyles.size()) goto L17;
            int r16 = this.cueStyles.get(r7).start;
        L18:
            if (r15 == r16) goto L4;
            if (r5 == (-1)) goto L23;
            if (r13 == true) goto L23;
            setUnderlineSpan(r3, r5, r15);
            r5 = -1;
        L26:
            if (r6 == (-1)) goto L29;
            if (r11 == true) goto L29;
            setItalicSpan(r3, r6, r15);
            r6 = -1;
        L32:
            if (r10 == r8) goto L4;
            setColorSpan(r3, r9, r15, r8);
            r8 = r10;
            r9 = r15;
        L29:
            if (r6 != (-1)) goto L32;
            if (r11 == false) goto L32;
            r6 = r15;
        L23:
            if (r5 != (-1)) goto L26;
            if (r13 == false) goto L26;
            r5 = r15;
            goto L26
        L17:
            r16 = r4;
            goto L18
        L8:
            if (r14 != 7) goto L10;
            boolean r17 = true;
        L11:
            if (r14 != 7) goto L13;
        L12:
            r11 = r17;
            goto L14
        L13:
            r10 = Cea608Decoder.access$000()[r14];
            goto L12
        L10:
            r17 = false;
            goto L11
        L34:
            if (r5 == (-1)) goto L37;
            if (r5 == r4) goto L37;
            setUnderlineSpan(r3, r5, r4);
        L37:
            if (r6 == (-1)) goto L40;
            if (r6 == r4) goto L40;
            setItalicSpan(r3, r6, r4);
        L40:
            if (r9 == r4) goto L43;
            setColorSpan(r3, r9, r4, r8);
        L43:
            return new SpannableString(r3);
        }

        public int getRow() {
            return this.row;
        }

        public boolean isEmpty() {
            if (this.cueStyles.isEmpty() == true) goto L5;
            return false;
        L5:
            if (this.rolledUpCaptions.isEmpty() == true) goto L7;
            return false;
        L7:
            if (this.captionStringBuilder.length() != 0) goto L13;
            return true;
        L13:
            return false;
        }

        public void reset(int r3) {
            this.captionMode = r3;
            this.cueStyles.clear();
            this.rolledUpCaptions.clear();
            this.captionStringBuilder.setLength(0);
            this.row = 15;
            this.indent = 0;
            this.tabOffset = 0;
        }

        public void rollUp() {
            this.rolledUpCaptions.add(buildSpannableString());
            this.captionStringBuilder.setLength(0);
            this.cueStyles.clear();
            int r3 = Math.min(this.captionRowCount, this.row);
        L4:
            if (this.rolledUpCaptions.size() < r3) goto L6;
            this.rolledUpCaptions.remove(0);
            goto L4
        }

        public void setCaptionRowCount(int r3) {
            this.captionRowCount = r3;
        }

        public void setIndent(int r3) {
            this.indent = r3;
        }

        public void setRow(int r3) {
            this.row = r3;
        }

        public void setStyle(int r4, boolean r5) {
            this.cueStyles.add(new CueStyle(r4, r5, this.captionStringBuilder.length()));
        }

        public void setTab(int r3) {
            this.tabOffset = r3;
        }

        public String toString() {
            return this.captionStringBuilder.toString();
        }
    }

    static {
        ROW_INDICES = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
        COLUMN_INDICES = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
        STYLE_COLORS = new int[]{-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, -256, -65281};
        BASIC_CHARACTER_SET = new int[]{32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 116, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 122, WebmConstants.MkvEbmlElement.TIMESTAMP, WebmConstants.MkvEbmlElement.CUE_TRACK, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, WebmConstants.MkvEbmlElement.CUE_CLUSTER_POSITION, 9632};
        SPECIAL_CHARACTER_SET = new int[]{WebmConstants.MkvEbmlElement.TRACK_ENTRY, WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 189, 191, 8482, 162, WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 9834, 224, 32, 232, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 234, WebmConstants.MkvEbmlElement.BLOCK_ADD_ID, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, WebmConstants.MkvEbmlElement.REFERENCE_BLOCK};
        SPECIAL_ES_FR_CHARACTER_SET = new int[]{193, 201, 211, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 8216, WebmConstants.MkvEbmlElement.BLOCK, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 249, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, WebmConstants.MkvEbmlElement.PREV_SIZE, WebmConstants.MkvEbmlElement.CUE_POINT};
        SPECIAL_PT_DE_CHARACTER_SET = new int[]{195, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 205, 204, WebmConstants.MkvEbmlElement.VOID, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 242, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 92, 94, 95, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, 196, 228, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL, 164, 9474, 197, 229, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 248, 9484, 9488, 9492, 9496};
    }

    public Cea608Decoder(String r5, int r6) {
        this.ccData = new ParsableByteArray();
        this.cueBuilders = new ArrayList();
        this.currentCueBuilder = new CueBuilder(0, 4);
        if ("application/x-mp4-cea-608".equals(r5) == false) goto L5;
        int r7 = 2;
    L6:
        this.packetLength = r7;
        if (r6 == 3) goto L10;
        if (r6 == 4) goto L10;
        this.selectedField = 1;
    L11:
        setCaptionMode(0);
        resetCueBuilders();
        return;
    L10:
        this.selectedField = 2;
        goto L11
    L5:
        r7 = 3;
        goto L6
    }

    static /* synthetic */ int[] access$000() {
        return STYLE_COLORS;
    }

    private static char getChar(byte r3) {
        return (char) BASIC_CHARACTER_SET[(r3 & 127) - 32];
    }

    private List<Cue> getDisplayCues() {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L4:
        if (r4 >= this.cueBuilders.size()) goto L9;
        Cue r5 = this.cueBuilders.get(r4).build();
        if (r5 == null) goto L8;
        r3.add(r5);
    L8:
        r4 = r4 + 1;
        goto L4
    L9:
        return r3;
    }

    private static char getExtendedEsFrChar(byte r3) {
        int[] r4 = SPECIAL_ES_FR_CHARACTER_SET;
        return (char) r4[r3 & 31];
    }

    private static char getExtendedPtDeChar(byte r3) {
        int[] r4 = SPECIAL_PT_DE_CHARACTER_SET;
        return (char) r4[r3 & 31];
    }

    private static char getSpecialChar(byte r3) {
        int[] r4 = SPECIAL_CHARACTER_SET;
        return (char) r4[r3 & 15];
    }

    private boolean handleCtrl(byte r4, byte r5) {
        boolean r3 = isRepeatable(r4);
        if (r3 == false) goto L14;
        if (this.repeatableControlSet == true) goto L7;
    L12:
        this.repeatableControlSet = true;
        this.repeatableControlCc1 = r4;
        this.repeatableControlCc2 = r5;
        goto L14
    L7:
        if (this.repeatableControlCc1 != r4) goto L12;
        if (this.repeatableControlCc2 != r5) goto L12;
        this.repeatableControlSet = false;
        return true;
    L14:
        if (isMidrowCtrlCode(r4, r5) == false) goto L18;
        handleMidrowCtrl(r5);
        return r3;
    L18:
        if (isPreambleAddressCode(r4, r5) == false) goto L22;
        handlePreambleAddressCode(r4, r5);
        return r3;
    L22:
        if (isTabCtrlCode(r4, r5) == false) goto L26;
        this.currentCueBuilder.setTab(r5 - 32);
        return r3;
    L26:
        if (isMiscCode(r4, r5) == false) goto L28;
        handleMiscCode(r5);
    L28:
        return r3;
    }

    private void handleMidrowCtrl(byte r3) {
        this.currentCueBuilder.append(TokenParser.SP);
        if ((r3 & 1) != 1) goto L5;
        boolean r4 = true;
    L6:
        this.currentCueBuilder.setStyle((r3 >> 1) & 7, r4);
        return;
    L5:
        r4 = false;
        goto L6
    }

    private void handleMiscCode(byte r5) {
        if (r5 != 32) goto L5;
        setCaptionMode(2);
        return;
    L5:
        if (r5 != 41) goto L7;
        setCaptionMode(3);
        return;
    L7:
        switch(r5) {
            case 37: goto L37;
            case 38: goto L35;
            case 39: goto L33;
            default: goto L8;
        };
    L8:
        int r3 = this.captionMode;
        if (r3 != 0) goto L12;
        return;
    L12:
        if (r5 == 33) goto L31;
        switch(r5) {
            case 44: goto L24;
            case 45: goto L19;
            case 46: goto L17;
            case 47: goto L15;
            default: goto L46;
        };
    L15:
        this.cues = getDisplayCues();
        resetCueBuilders();
        return;
    L17:
        resetCueBuilders();
        return;
    L19:
        if (r3 == 1) goto L21;
        return;
    L21:
        if (this.currentCueBuilder.isEmpty() == true) goto L43;
        this.currentCueBuilder.rollUp();
        return;
    L43:
        return;
    L24:
        this.cues = null;
        if (r3 == 1) goto L29;
        if (r3 == 3) goto L29;
        return;
    L29:
        resetCueBuilders();
        return;
    L46:
        return;
    L31:
        this.currentCueBuilder.backspace();
        return;
    L33:
        setCaptionMode(1);
        setCaptionRowCount(4);
        return;
    L35:
        setCaptionMode(1);
        setCaptionRowCount(3);
        return;
    L37:
        setCaptionMode(1);
        setCaptionRowCount(2);
    }

    private void handlePreambleAddressCode(byte r5, byte r6) {
        int r7 = ROW_INDICES[r5 & 7];
        if ((r6 & CTRL_RESUME_CAPTION_LOADING) == 0) goto L6;
        r7 = r7 + 1;
    L6:
        if (r7 != this.currentCueBuilder.getRow()) goto L8;
    L13:
        boolean r3 = false;
        if ((r6 & 16) != 16) goto L16;
        boolean r8 = true;
    L18:
        if ((r6 & 1) != 1) goto L20;
        r3 = true;
    L20:
        int r9 = (r6 >> 1) & 7;
        CueBuilder r4 = this.currentCueBuilder;
        if (r8 == false) goto L23;
        int r10 = 8;
    L24:
        r4.setStyle(r10, r3);
        if (r8 == false) goto L28;
        this.currentCueBuilder.setIndent(COLUMN_INDICES[r9]);
        return;
    L28:
        return;
    L23:
        r10 = r9;
        goto L24
    L16:
        r8 = false;
        goto L18
    L8:
        if (this.captionMode != 1) goto L10;
    L12:
        this.currentCueBuilder.setRow(r7);
        goto L13
    L10:
        if (this.currentCueBuilder.isEmpty() == true) goto L12;
        CueBuilder r11 = new CueBuilder(this.captionMode, this.captionRowCount);
        this.currentCueBuilder = r11;
        this.cueBuilders.add(r11);
        goto L12
    }

    private static boolean isMidrowCtrlCode(byte r3, byte r4) {
        if ((r3 & 247) == 17) goto L5;
        return false;
    L5:
        if ((r4 & 240) != 32) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean isMiscCode(byte r3, byte r4) {
        if ((r3 & 247) == 20) goto L5;
        return false;
    L5:
        if ((r4 & 240) != 32) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean isPreambleAddressCode(byte r3, byte r4) {
        if ((r3 & 240) == 16) goto L5;
        return false;
    L5:
        if ((r4 & 192) != 64) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean isRepeatable(byte r3) {
        if ((r3 & 240) != 16) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean isTabCtrlCode(byte r3, byte r4) {
        if ((r3 & 247) == 23) goto L5;
        return false;
    L5:
        if (r4 >= 33) goto L7;
        return false;
    L7:
        if (r4 > 35) goto L13;
        return true;
    L13:
        return false;
    }

    private void resetCueBuilders() {
        this.currentCueBuilder.reset(this.captionMode);
        this.cueBuilders.clear();
        this.cueBuilders.add(this.currentCueBuilder);
    }

    private void setCaptionMode(int r3) {
        int r4 = this.captionMode;
        if (r4 == r3) goto L14;
        this.captionMode = r3;
        resetCueBuilders();
        if (r4 != 3) goto L8;
    L12:
        this.cues = null;
        return;
    L8:
        if (r3 == 1) goto L12;
        if (r3 == 0) goto L12;
        return;
    }

    private void setCaptionRowCount(int r3) {
        this.captionRowCount = r3;
        this.currentCueBuilder.setCaptionRowCount(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    protected Subtitle createSubtitle() {
        List<Cue> r3 = this.cues;
        this.lastCues = r3;
        return new CeaSubtitle(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    protected void decode(SubtitleInputBuffer r10) {
        this.ccData.reset(r10.data.array(), r10.data.limit());
        boolean r3 = false;
        boolean r4 = false;
    L3:
        int r5 = this.ccData.bytesLeft();
        int r6 = this.packetLength;
        if (r5 < r6) goto L43;
        if (r6 != 2) goto L8;
        byte r7 = CC_IMPLICIT_DATA_HEADER;
    L9:
        byte r8 = (byte) (this.ccData.readUnsignedByte() & 127);
        byte r9 = (byte) (this.ccData.readUnsignedByte() & 127);
        if ((r7 & 6) != 4) goto L3;
        int r11 = this.selectedField;
        if (r11 != 1) goto L16;
        if ((r7 & 1) != 0) goto L3;
    L16:
        if (r11 != 2) goto L20;
        if ((r7 & 1) != 1) goto L3;
    L20:
        if (r8 != 0) goto L24;
        if (r9 == 0) goto L3;
    L24:
        if ((r8 & 247) != 17) goto L29;
        if ((r9 & 240) != 48) goto L29;
        this.currentCueBuilder.append(getSpecialChar(r9));
    L39:
        r3 = true;
    L29:
        if ((r8 & 246) != 18) goto L37;
        if ((r9 & 224) != 32) goto L37;
        this.currentCueBuilder.backspace();
        if ((r8 & 1) != 0) goto L35;
        this.currentCueBuilder.append(getExtendedEsFrChar(r9));
        goto L39
    L35:
        this.currentCueBuilder.append(getExtendedPtDeChar(r9));
    L37:
        if ((r8 & 224) != 0) goto L40;
        r4 = handleCtrl(r8, r9);
        goto L39
    L40:
        this.currentCueBuilder.append(getChar(r8));
        if ((r9 & 224) == 0) goto L39;
        this.currentCueBuilder.append(getChar(r9));
        goto L39
    L8:
        r7 = (byte) this.ccData.readUnsignedByte();
        goto L9
    L43:
        if (r3 == false) goto L66;
        if (r4 == true) goto L46;
        this.repeatableControlSet = false;
    L46:
        int r12 = this.captionMode;
        if (r12 != 1) goto L49;
    L50:
        this.cues = getDisplayCues();
        return;
    L49:
        if (r12 == 3) goto L50;
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        return super.dequeueOutputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        setCaptionMode(0);
        setCaptionRowCount(4);
        resetCueBuilders();
        this.repeatableControlSet = false;
        this.repeatableControlCc1 = 0;
        this.repeatableControlCc2 = 0;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    protected boolean isNewSubtitleDataAvailable() {
        if (this.cues == this.lastCues) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer r3) throws SubtitleDecoderException {
        super.queueInputBuffer(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public void release() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long r3) {
        super.setPositionUs(r3);
    }
}
