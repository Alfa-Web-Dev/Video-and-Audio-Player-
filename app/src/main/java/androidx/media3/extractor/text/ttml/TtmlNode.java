package androidx.media3.extractor.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.common.text.Cue;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
final class TtmlNode {
    public static final String ANNOTATION_POSITION_AFTER = "after";
    public static final String ANNOTATION_POSITION_BEFORE = "before";
    public static final String ANNOTATION_POSITION_OUTSIDE = "outside";
    public static final String ANONYMOUS_REGION_ID = "";
    public static final String ATTR_EBUTTS_MULTI_ROW_ALIGN = "multiRowAlign";
    public static final String ATTR_ID = "id";
    public static final String ATTR_STYLE = "style";
    public static final String ATTR_TTS_BACKGROUND_COLOR = "backgroundColor";
    public static final String ATTR_TTS_COLOR = "color";
    public static final String ATTR_TTS_DISPLAY_ALIGN = "displayAlign";
    public static final String ATTR_TTS_EXTENT = "extent";
    public static final String ATTR_TTS_FONT_FAMILY = "fontFamily";
    public static final String ATTR_TTS_FONT_SIZE = "fontSize";
    public static final String ATTR_TTS_FONT_STYLE = "fontStyle";
    public static final String ATTR_TTS_FONT_WEIGHT = "fontWeight";
    public static final String ATTR_TTS_ORIGIN = "origin";
    public static final String ATTR_TTS_RUBY = "ruby";
    public static final String ATTR_TTS_RUBY_POSITION = "rubyPosition";
    public static final String ATTR_TTS_SHEAR = "shear";
    public static final String ATTR_TTS_TEXT_ALIGN = "textAlign";
    public static final String ATTR_TTS_TEXT_COMBINE = "textCombine";
    public static final String ATTR_TTS_TEXT_DECORATION = "textDecoration";
    public static final String ATTR_TTS_TEXT_EMPHASIS = "textEmphasis";
    public static final String ATTR_TTS_WRITING_MODE = "writingMode";
    public static final String BOLD = "bold";
    public static final String CENTER = "center";
    public static final String COMBINE_ALL = "all";
    public static final String COMBINE_NONE = "none";
    public static final String END = "end";
    public static final String ITALIC = "italic";
    public static final String LEFT = "left";
    public static final String LINETHROUGH = "linethrough";
    public static final String NO_LINETHROUGH = "nolinethrough";
    public static final String NO_UNDERLINE = "nounderline";
    public static final String RIGHT = "right";
    public static final String RUBY_BASE = "base";
    public static final String RUBY_BASE_CONTAINER = "baseContainer";
    public static final String RUBY_CONTAINER = "container";
    public static final String RUBY_DELIMITER = "delimiter";
    public static final String RUBY_TEXT = "text";
    public static final String RUBY_TEXT_CONTAINER = "textContainer";
    public static final String START = "start";
    public static final String TAG_BODY = "body";
    public static final String TAG_BR = "br";
    public static final String TAG_DATA = "data";
    public static final String TAG_DIV = "div";
    public static final String TAG_HEAD = "head";
    public static final String TAG_IMAGE = "image";
    public static final String TAG_INFORMATION = "information";
    public static final String TAG_LAYOUT = "layout";
    public static final String TAG_METADATA = "metadata";
    public static final String TAG_P = "p";
    public static final String TAG_REGION = "region";
    public static final String TAG_SPAN = "span";
    public static final String TAG_STYLE = "style";
    public static final String TAG_STYLING = "styling";
    public static final String TAG_TT = "tt";
    public static final String TEXT_EMPHASIS_AUTO = "auto";
    public static final String TEXT_EMPHASIS_MARK_CIRCLE = "circle";
    public static final String TEXT_EMPHASIS_MARK_DOT = "dot";
    public static final String TEXT_EMPHASIS_MARK_FILLED = "filled";
    public static final String TEXT_EMPHASIS_MARK_OPEN = "open";
    public static final String TEXT_EMPHASIS_MARK_SESAME = "sesame";
    public static final String TEXT_EMPHASIS_NONE = "none";
    public static final String UNDERLINE = "underline";
    public static final String VERTICAL = "tb";
    public static final String VERTICAL_LR = "tblr";
    public static final String VERTICAL_RL = "tbrl";
    private List<TtmlNode> children;
    public final long endTimeUs;

    @Nullable
    public final String imageId;
    public final boolean isTextNode;
    private final HashMap<String, Integer> nodeEndsByRegion;
    private final HashMap<String, Integer> nodeStartsByRegion;

    @Nullable
    public final TtmlNode parent;
    public final String regionId;
    public final long startTimeUs;

    @Nullable
    public final TtmlStyle style;

    @Nullable
    private final String[] styleIds;

    @Nullable
    public final String tag;

    @Nullable
    public final String text;

    private TtmlNode(@Nullable String r3, @Nullable String r4, long r5, long r6, @Nullable TtmlStyle r7, @Nullable String[] r8, String r9, @Nullable String r10, @Nullable TtmlNode r11) {
        this.tag = r3;
        this.text = r4;
        this.imageId = r10;
        this.style = r7;
        this.styleIds = r8;
        if (r4 == null) goto L5;
        boolean r12 = true;
    L6:
        this.isTextNode = r12;
        this.startTimeUs = r5;
        this.endTimeUs = r6;
        this.regionId = (String) Preconditions.t(r9);
        this.parent = r11;
        this.nodeStartsByRegion = new HashMap();
        this.nodeEndsByRegion = new HashMap();
        return;
    L5:
        r12 = false;
        goto L6
    }

    private void applyStyleToOutput(Map<String, TtmlStyle> r10, Cue.Builder r11, int r12, int r13, int r14) {
        TtmlStyle r5 = TtmlRenderUtil.resolveStyle(this.style, this.styleIds, r10);
        SpannableStringBuilder r3 = (SpannableStringBuilder) r11.getText();
        if (r3 != null) goto L5;
        r3 = new SpannableStringBuilder();
        r11.setText(r3);
    L5:
        SpannableStringBuilder r4 = r3;
        if (r5 == null) goto L19;
        TtmlRenderUtil.applyStylesToSpan(r4, r12, r13, r5, this.parent, r10, r14);
        if ("p".equals(this.tag) == true) goto L10;
        return;
    L10:
        if (r5.getShearPercentage() == Float.MAX_VALUE) goto L13;
        r11.setShearDegrees((r5.getShearPercentage() * (-90.0f)) / 100.0f);
    L13:
        if (r5.getTextAlign() == null) goto L16;
        r11.setTextAlignment(r5.getTextAlign());
    L16:
        if (r5.getMultiRowAlign() == null) goto L21;
        r11.setMultiRowAlignment(r5.getMultiRowAlign());
        return;
    L21:
        return;
    }

    public static TtmlNode buildNode(@Nullable String r12, long r13, long r15, @Nullable TtmlStyle r17, @Nullable String[] r18, String r19, @Nullable String r20, @Nullable TtmlNode r21) {
        return new TtmlNode(r12, null, r13, r15, r17, r18, r19, r20, r21);
    }

    public static TtmlNode buildTextNode(String r12) {
        return new TtmlNode(null, TtmlRenderUtil.applyTextElementSpacePolicy(r12), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void cleanUpText(SpannableStringBuilder r7) {
        int r3 = 0;
        DeleteTextSpan[] r4 = (DeleteTextSpan[]) r7.getSpans(0, r7.length(), DeleteTextSpan.class);
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        DeleteTextSpan r8 = r4[r6];
        r7.replace(r7.getSpanStart(r8), r7.getSpanEnd(r8), "");
        r6 = r6 + 1;
        goto L3
    L5:
        int r9 = 0;
    L7:
        if (r9 >= r7.length()) goto L21;
        if (r7.charAt(r9) != ' ') goto L19;
        int r10 = r9 + 1;
        int r11 = r10;
    L12:
        if (r11 >= r7.length()) goto L16;
        if (r7.charAt(r11) != ' ') goto L16;
        r11 = r11 + 1;
    L16:
        int r12 = r11 - r10;
        if (r12 <= 0) goto L19;
        r7.delete(r9, r12 + r9);
    L19:
        r9 = r9 + 1;
        goto L7
    L21:
        if (r7.length() > 0) goto L23;
    L25:
        int r13 = 0;
    L27:
        if (r13 >= (r7.length() - 1)) goto L35;
        if (r7.charAt(r13) != '\n') goto L33;
        int r14 = r13 + 1;
        if (r7.charAt(r14) != ' ') goto L33;
        r7.delete(r14, r13 + 2);
    L33:
        r13 = r13 + 1;
        goto L27
    L35:
        if (r7.length() <= 0) goto L40;
        if (r7.charAt(r7.length() - 1) != ' ') goto L40;
        r7.delete(r7.length() - 1, r7.length());
    L40:
        if (r3 >= (r7.length() - 1)) goto L48;
        if (r7.charAt(r3) != ' ') goto L46;
        int r15 = r3 + 1;
        if (r7.charAt(r15) != '\n') goto L46;
        r7.delete(r3, r15);
    L46:
        r3 = r3 + 1;
        goto L40
    L48:
        if (r7.length() > 0) goto L50;
        return;
    L50:
        if (r7.charAt(r7.length() - 1) != '\n') goto L70;
        r7.delete(r7.length() - 1, r7.length());
        return;
    L70:
        return;
    L23:
        if (r7.charAt(0) != ' ') goto L25;
        r7.delete(0, 1);
        goto L25
    }

    private void getEventTimes(TreeSet<Long> r7, boolean r8) {
        boolean r3 = "p".equals(this.tag);
        boolean r4 = "div".equals(this.tag);
        if (r8 == true) goto L8;
        if (r3 == true) goto L8;
        if (r4 == false) goto L15;
        if (this.imageId != null) goto L8;
    L15:
        if (this.children == null) goto L27;
        int r5 = 0;
    L19:
        if (r5 >= this.children.size()) goto L31;
        TtmlNode r6 = this.children.get(r5);
        if (r8 == true) goto L25;
        if (r3 == true) goto L25;
        boolean r9 = false;
    L26:
        r6.getEventTimes(r7, r9);
        r5 = r5 + 1;
    L25:
        r9 = true;
        goto L26
    L31:
        return;
    L27:
        return;
    L8:
        long r10 = this.startTimeUs;
        if (r10 == (-9223372036854775807L)) goto L11;
        r7.add(Long.valueOf(r10));
    L11:
        long r11 = this.endTimeUs;
        if (r11 == (-9223372036854775807L)) goto L15;
        r7.add(Long.valueOf(r11));
        goto L15
    }

    private static SpannableStringBuilder getRegionOutputText(String r3, Map<String, Cue.Builder> r4) {
        if (r4.containsKey(r3) == true) goto L6;
        Cue.Builder r5 = new Cue.Builder();
        r5.setText(new SpannableStringBuilder());
        r4.put(r3, r5);
    L6:
        return (SpannableStringBuilder) Preconditions.t(r4.get(r3).getText());
    }

    private void traverseForImage(long r3, String r5, List<Pair<String, String>> r6) {
        if ("".equals(this.regionId) == true) goto L7;
        r5 = this.regionId;
    L7:
        if (isActive(r3) == true) goto L9;
    L14:
        int r4 = 0;
    L16:
        if (r4 >= getChildCount()) goto L18;
        getChild(r4).traverseForImage(r3, r5, r6);
        r4 = r4 + 1;
        goto L16
    L18:
        return;
    L9:
        if ("div".equals(this.tag) == false) goto L14;
        if (this.imageId == null) goto L14;
        r6.add(new Pair(r5, this.imageId));
    }

    private void traverseForStyle(long r10, Map<String, TtmlStyle> r12, Map<String, TtmlRegion> r13, String r14, Map<String, Cue.Builder> r15) {
        if (isActive(r10) == true) goto L6;
        return;
    L6:
        if ("".equals(this.regionId) == false) goto L8;
        String r7 = r14;
    L9:
        Iterator<Map.Entry<String, Integer>> r6 = this.nodeEndsByRegion.entrySet().iterator();
    L10:
        int r3 = 0;
        if (r6.hasNext() == false) goto L18;
        Map.Entry<String, Integer> r4 = r6.next();
        String r5 = r4.getKey();
        if (this.nodeStartsByRegion.containsKey(r5) == false) goto L15;
        r3 = this.nodeStartsByRegion.get(r5).intValue();
    L15:
        int r8 = r4.getValue().intValue();
        if (r3 == r8) goto L10;
        applyStyleToOutput(r12, (Cue.Builder) Preconditions.t(r15.get(r5)), r3, r8, ((TtmlRegion) Preconditions.t(r13.get(r7))).verticalType);
        goto L10
    L18:
        int r9 = 0;
    L20:
        if (r9 >= getChildCount()) goto L29;
        getChild(r9).traverseForStyle(r10, r12, r13, r7, r15);
        r9 = r9 + 1;
        goto L20
    L29:
        return;
    L8:
        r7 = this.regionId;
        goto L9
    }

    private void traverseForText(long r9, boolean r11, String r12, Map<String, Cue.Builder> r13) {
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
        getRegionOutputText(r4, r13).append((CharSequence) Preconditions.t(this.text));
        return;
    L15:
        if ("br".equals(this.tag) == false) goto L20;
        if (r11 == false) goto L20;
        getRegionOutputText(r4, r13).append('\n');
        return;
    L20:
        if (isActive(r9) == false) goto L42;
        Iterator<Map.Entry<String, Cue.Builder>> r14 = r13.entrySet().iterator();
    L23:
        if (r14.hasNext() == false) goto L25;
        Map.Entry<String, Cue.Builder> r3 = r14.next();
        this.nodeStartsByRegion.put(r3.getKey(), Integer.valueOf(((CharSequence) Preconditions.t(r3.getValue().getText())).length()));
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
        Map<String, Cue.Builder> r8 = r13;
        if (r15 == false) goto L38;
        TtmlRenderUtil.endParagraph(getRegionOutputText(r4, r8));
    L38:
        Iterator<Map.Entry<String, Cue.Builder>> r10 = r8.entrySet().iterator();
    L40:
        if (r10.hasNext() == false) goto L49;
        Map.Entry<String, Cue.Builder> r16 = r10.next();
        this.nodeEndsByRegion.put(r16.getKey(), Integer.valueOf(((CharSequence) Preconditions.t(r16.getValue().getText())).length()));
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

    public List<Cue> getCues(long r10, Map<String, TtmlStyle> r12, Map<String, TtmlRegion> r13, Map<String, String> r14) {
        List<Pair<String, String>> r3 = new ArrayList();
        traverseForImage(r10, this.regionId, r3);
        TreeMap r7 = new TreeMap();
        traverseForText(r10, false, this.regionId, r7);
        traverseForStyle(r10, r12, r13, this.regionId, r7);
        ArrayList r11 = new ArrayList();
        Iterator<Pair<String, String>> r15 = r3.iterator();
    L4:
        if (r15.hasNext() == false) goto L9;
        Pair<String, String> r16 = r15.next();
        String r17 = r14.get(r16.second);
        if (r17 == null) goto L4;
        byte[] r18 = Base64.decode(r17, 0);
        Bitmap r19 = BitmapFactory.decodeByteArray(r18, 0, r18.length);
        TtmlRegion r110 = (TtmlRegion) Preconditions.t(r13.get(r16.first));
        r11.add(new Cue.Builder().setBitmap(r19).setPosition(r110.position).setPositionAnchor(0).setLine(r110.line, 0).setLineAnchor(r110.lineAnchor).setSize(r110.width).setBitmapHeight(r110.height).setVerticalType(r110.verticalType).build());
        goto L4
    L9:
        Iterator r111 = r7.entrySet().iterator();
    L11:
        if (r111.hasNext() == false) goto L13;
        Map.Entry r112 = (Map.Entry) r111.next();
        TtmlRegion r113 = (TtmlRegion) Preconditions.t(r13.get(r112.getKey()));
        Cue.Builder r114 = (Cue.Builder) r112.getValue();
        cleanUpText((SpannableStringBuilder) Preconditions.t(r114.getText()));
        r114.setLine(r113.line, r113.lineType);
        r114.setLineAnchor(r113.lineAnchor);
        r114.setPosition(r113.position);
        r114.setSize(r113.width);
        r114.setTextSize(r113.textSize, r113.textSizeType);
        r114.setVerticalType(r113.verticalType);
        r11.add(r114.build());
        goto L11
    L13:
        return r11;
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

    @Nullable
    public String[] getStyleIds() {
        return this.styleIds;
    }

    public boolean isActive(long r7) {
        long r3 = this.startTimeUs;
        if (r3 != (-9223372036854775807L)) goto L7;
        if (this.endTimeUs != (-9223372036854775807L)) goto L7;
        return true;
    L7:
        if (r3 > r7) goto L11;
        if (this.endTimeUs != (-9223372036854775807L)) goto L11;
        return true;
    L11:
        if (r3 != (-9223372036854775807L)) goto L15;
        if (r7 >= this.endTimeUs) goto L15;
        return true;
    L15:
        if (r3 <= r7) goto L17;
        return false;
    L17:
        if (r7 >= this.endTimeUs) goto L25;
        return true;
    L25:
        return false;
    }
}
