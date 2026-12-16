package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

import android.text.SpannableStringBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
final class TtmlNode {
    public static final String ANONYMOUS_REGION_ID = "";
    public static final String ATTR_ID = "id";
    public static final String ATTR_TTS_BACKGROUND_COLOR = "backgroundColor";
    public static final String ATTR_TTS_COLOR = "color";
    public static final String ATTR_TTS_DISPLAY_ALIGN = "displayAlign";
    public static final String ATTR_TTS_EXTENT = "extent";
    public static final String ATTR_TTS_FONT_FAMILY = "fontFamily";
    public static final String ATTR_TTS_FONT_SIZE = "fontSize";
    public static final String ATTR_TTS_FONT_STYLE = "fontStyle";
    public static final String ATTR_TTS_FONT_WEIGHT = "fontWeight";
    public static final String ATTR_TTS_ORIGIN = "origin";
    public static final String ATTR_TTS_TEXT_ALIGN = "textAlign";
    public static final String ATTR_TTS_TEXT_DECORATION = "textDecoration";
    public static final String BOLD = "bold";
    public static final String CENTER = "center";
    public static final String END = "end";
    public static final String ITALIC = "italic";
    public static final String LEFT = "left";
    public static final String LINETHROUGH = "linethrough";
    public static final String NO_LINETHROUGH = "nolinethrough";
    public static final String NO_UNDERLINE = "nounderline";
    public static final String RIGHT = "right";
    public static final String START = "start";
    public static final String TAG_BODY = "body";
    public static final String TAG_BR = "br";
    public static final String TAG_DIV = "div";
    public static final String TAG_HEAD = "head";
    public static final String TAG_LAYOUT = "layout";
    public static final String TAG_METADATA = "metadata";
    public static final String TAG_P = "p";
    public static final String TAG_REGION = "region";
    public static final String TAG_SMPTE_DATA = "smpte:data";
    public static final String TAG_SMPTE_IMAGE = "smpte:image";
    public static final String TAG_SMPTE_INFORMATION = "smpte:information";
    public static final String TAG_SPAN = "span";
    public static final String TAG_STYLE = "style";
    public static final String TAG_STYLING = "styling";
    public static final String TAG_TT = "tt";
    public static final String UNDERLINE = "underline";
    private List<TtmlNode> children;
    public final long endTimeUs;
    public final boolean isTextNode;
    private final HashMap<String, Integer> nodeEndsByRegion;
    private final HashMap<String, Integer> nodeStartsByRegion;
    public final String regionId;
    public final long startTimeUs;
    public final TtmlStyle style;
    private final String[] styleIds;
    public final String tag;
    public final String text;

    private TtmlNode(String r3, String r4, long r5, long r6, TtmlStyle r7, String[] r8, String r9) {
        this.tag = r3;
        this.text = r4;
        this.style = r7;
        this.styleIds = r8;
        if (r4 == null) goto L5;
        boolean r10 = true;
    L6:
        this.isTextNode = r10;
        this.startTimeUs = r5;
        this.endTimeUs = r6;
        this.regionId = (String) Assertions.checkNotNull(r9);
        this.nodeStartsByRegion = new HashMap();
        this.nodeEndsByRegion = new HashMap();
        return;
    L5:
        r10 = false;
        goto L6
    }

    private void applyStyleToOutput(Map<String, TtmlStyle> r3, SpannableStringBuilder r4, int r5, int r6) {
        TtmlStyle r7 = TtmlRenderUtil.resolveStyle(this.style, this.styleIds, r3);
        if (r7 == null) goto L6;
        TtmlRenderUtil.applyStylesToSpan(r4, r5, r6, r7);
        return;
    }

    public static TtmlNode buildNode(String r10, long r11, long r13, TtmlStyle r15, String[] r16, String r17) {
        return new TtmlNode(r10, null, r11, r13, r15, r16, r17);
    }

    public static TtmlNode buildTextNode(String r10) {
        return new TtmlNode(null, TtmlRenderUtil.applyTextElementSpacePolicy(r10), -9223372036854775807L, -9223372036854775807L, null, null, "");
    }

    private SpannableStringBuilder cleanUpText(SpannableStringBuilder r8) {
        int r3 = r8.length();
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L17;
        if (r8.charAt(r5) != ' ') goto L16;
        int r6 = r5 + 1;
        int r7 = r6;
    L9:
        if (r7 >= r8.length()) goto L13;
        if (r8.charAt(r7) != ' ') goto L13;
        r7 = r7 + 1;
    L13:
        int r9 = r7 - r6;
        if (r9 <= 0) goto L16;
        r8.delete(r5, r5 + r9);
        r3 = r3 - r9;
    L16:
        r5 = r5 + 1;
        goto L4
    L17:
        if (r3 > 0) goto L19;
    L21:
        int r10 = 0;
    L22:
        int r11 = r3 - 1;
        if (r10 >= r11) goto L30;
        if (r8.charAt(r10) != '\n') goto L29;
        int r12 = r10 + 1;
        if (r8.charAt(r12) != ' ') goto L29;
        r8.delete(r12, r10 + 2);
        r3 = r3 - 1;
    L29:
        r10 = r10 + 1;
        goto L22
    L30:
        if (r3 <= 0) goto L34;
        if (r8.charAt(r11) != ' ') goto L34;
        r8.delete(r11, r3);
        r3 = r3 - 1;
    L34:
        int r13 = r3 - 1;
        if (r4 >= r13) goto L42;
        if (r8.charAt(r4) != ' ') goto L41;
        int r14 = r4 + 1;
        if (r8.charAt(r14) != '\n') goto L41;
        r8.delete(r4, r14);
        r3 = r3 - 1;
    L41:
        r4 = r4 + 1;
        goto L34
    L42:
        if (r3 > 0) goto L44;
    L46:
        return r8;
    L44:
        if (r8.charAt(r13) != '\n') goto L46;
        r8.delete(r13, r3);
        goto L46
    L19:
        if (r8.charAt(0) != ' ') goto L21;
        r8.delete(0, 1);
        r3 = r3 - 1;
        goto L21
    }

    private void getEventTimes(TreeSet<Long> r7, boolean r8) {
        boolean r3 = "p".equals(this.tag);
        if (r8 == true) goto L5;
        if (r3 == true) goto L5;
    L12:
        if (this.children == null) goto L24;
        int r4 = 0;
    L16:
        if (r4 >= this.children.size()) goto L28;
        TtmlNode r5 = this.children.get(r4);
        if (r8 == true) goto L22;
        if (r3 == true) goto L22;
        boolean r6 = false;
    L23:
        r5.getEventTimes(r7, r6);
        r4 = r4 + 1;
    L22:
        r6 = true;
        goto L23
    L28:
        return;
    L24:
        return;
    L5:
        long r9 = this.startTimeUs;
        if (r9 == (-9223372036854775807L)) goto L8;
        r7.add(Long.valueOf(r9));
    L8:
        long r10 = this.endTimeUs;
        if (r10 == (-9223372036854775807L)) goto L12;
        r7.add(Long.valueOf(r10));
        goto L12
    }

    private static SpannableStringBuilder getRegionOutput(String r3, Map<String, SpannableStringBuilder> r4) {
        if (r4.containsKey(r3) == true) goto L6;
        r4.put(r3, new SpannableStringBuilder());
    L6:
        return r4.get(r3);
    }

    private void traverseForStyle(long r6, Map<String, TtmlStyle> r8, Map<String, SpannableStringBuilder> r9) {
        if (isActive(r6) == false) goto L17;
        Iterator<Map.Entry<String, Integer>> r3 = this.nodeEndsByRegion.entrySet().iterator();
    L6:
        int r4 = 0;
        if (r3.hasNext() == false) goto L15;
        Map.Entry<String, Integer> r5 = r3.next();
        String r7 = r5.getKey();
        if (this.nodeStartsByRegion.containsKey(r7) == false) goto L11;
        r4 = this.nodeStartsByRegion.get(r7).intValue();
    L11:
        int r10 = r5.getValue().intValue();
        if (r4 == r10) goto L6;
        applyStyleToOutput(r8, r9.get(r7), r4, r10);
    L15:
        if (r4 >= getChildCount()) goto L24;
        getChild(r4).traverseForStyle(r6, r8, r9);
        r4 = r4 + 1;
        goto L15
    L24:
        return;
    }

    private void traverseForText(long r9, boolean r11, String r12, Map<String, SpannableStringBuilder> r13) {
        this.nodeStartsByRegion.clear();
        this.nodeEndsByRegion.clear();
        if ("metadata".equals(this.tag) == false) goto L6;
        return;
    L6:
        if ("".equals(this.regionId) == false) goto L8;
    L7:
        String r4 = r12;
        if (this.isTextNode == false) goto L15;
        if (r11 == false) goto L15;
        getRegionOutput(r4, r13).append(this.text);
        return;
    L15:
        if ("br".equals(this.tag) == false) goto L20;
        if (r11 == false) goto L20;
        getRegionOutput(r4, r13).append('\n');
        return;
    L20:
        if (isActive(r9) == false) goto L42;
        Iterator<Map.Entry<String, SpannableStringBuilder>> r14 = r13.entrySet().iterator();
    L23:
        if (r14.hasNext() == false) goto L25;
        Map.Entry<String, SpannableStringBuilder> r3 = r14.next();
        this.nodeStartsByRegion.put(r3.getKey(), Integer.valueOf(r3.getValue().length()));
        goto L23
    L25:
        boolean r15 = "p".equals(this.tag);
        int r7 = 0;
    L27:
        if (r7 >= getChildCount()) goto L35;
        TtmlNode r5 = getChild(r7);
        if (r11 == true) goto L33;
        if (r15 == true) goto L33;
        boolean r6 = false;
    L34:
        r5.traverseForText(r9, r6, r4, r13);
        r7 = r7 + 1;
        r9 = r9;
        r13 = r13;
    L33:
        r6 = true;
        goto L34
    L35:
        Map<String, SpannableStringBuilder> r8 = r13;
        if (r15 == false) goto L38;
        TtmlRenderUtil.endParagraph(getRegionOutput(r4, r8));
    L38:
        Iterator<Map.Entry<String, SpannableStringBuilder>> r10 = r8.entrySet().iterator();
    L40:
        if (r10.hasNext() == false) goto L49;
        Map.Entry<String, SpannableStringBuilder> r16 = r10.next();
        this.nodeEndsByRegion.put(r16.getKey(), Integer.valueOf(r16.getValue().length()));
        goto L40
    L49:
        return;
    L42:
        return;
    L8:
        r12 = this.regionId;
        goto L7
    }

    public void addChild(TtmlNode r3) {
        if (this.children != null) goto L5;
        this.children = new ArrayList();
    L5:
        this.children.add(r3);
    }

    public TtmlNode getChild(int r3) {
        List<TtmlNode> r4 = this.children;
        if (r4 == null) goto L7;
        return r4.get(r3);
    L7:
        throw new IndexOutOfBoundsException();
    }

    public int getChildCount() {
        List<TtmlNode> r3 = this.children;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.size();
    }

    public List<Cue> getCues(long r18, Map<String, TtmlStyle> r20, Map<String, TtmlRegion> r21) {
        TreeMap r5 = new TreeMap();
        traverseForText(r18, false, this.regionId, r5);
        traverseForStyle(r18, r20, r5);
        ArrayList r3 = new ArrayList();
        Iterator r4 = r5.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry r6 = (Map.Entry) r4.next();
        TtmlRegion r7 = r21.get(r6.getKey());
        r3.add(new Cue(cleanUpText((SpannableStringBuilder) r6.getValue()), null, r7.line, r7.lineType, r7.lineAnchor, r7.position, Integer.MIN_VALUE, r7.width, r7.textSizeType, r7.textSize));
        goto L4
    L6:
        return r3;
    }

    public long[] getEventTimesUs() {
        TreeSet<Long> r3 = new TreeSet();
        int r4 = 0;
        getEventTimes(r3, false);
        long[] r5 = new long[r3.size()];
        Iterator<Long> r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5[r4] = r6.next().longValue();
        r4 = r4 + 1;
        goto L4
    L6:
        return r5;
    }

    public String[] getStyleIds() {
        return this.styleIds;
    }

    public boolean isActive(long r8) {
        long r3 = this.startTimeUs;
        if (r3 != (-9223372036854775807L)) goto L7;
        if (this.endTimeUs != (-9223372036854775807L)) goto L7;
        return true;
    L7:
        if (r3 <= r8) goto L9;
    L10:
        if (r3 == (-9223372036854775807L)) goto L12;
    L13:
        if (r3 <= r8) goto L15;
        return false;
    L15:
        if (r8 >= this.endTimeUs) goto L23;
        return true;
    L23:
        return false;
    L12:
        if (r8 >= this.endTimeUs) goto L13;
        return true;
    L9:
        if (this.endTimeUs != (-9223372036854775807L)) goto L10;
        return true;
    }
}
