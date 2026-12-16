package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.appevents.UserDataStore;
import com.facebook.appevents.integrity.IntegrityManager;
import com.google.android.gms.cast.MediaTrack;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes6.dex */
abstract enum HtmlTreeBuilderState extends Enum<HtmlTreeBuilderState> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99079a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99080b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99081c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99082d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99083e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99084f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99085g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99086h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99087i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99088j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99089k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99090l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99091m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99092n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99093o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99094p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99095q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99096r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99097s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99098t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99099u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99100v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final HtmlTreeBuilderState f99101w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f99102x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ HtmlTreeBuilderState[] f99103y = null;

    /* JADX INFO: renamed from: org.jsoup.parser.HtmlTreeBuilderState$24, reason: invalid class name */
    static /* synthetic */ class AnonymousClass24 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f99104a = null;

        static {
            int[] r3 = new int[Token.TokenType.values().length];
            f99104a = r3;
            r3[Token.TokenType.f99152d.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            f99104a[Token.TokenType.f99149a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            f99104a[Token.TokenType.f99150b.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            f99104a[Token.TokenType.f99151c.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            f99104a[Token.TokenType.f99153e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            f99104a[Token.TokenType.f99154f.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static final class Constants {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final String[] f99105a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final String[] f99106b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final String[] f99107c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final String[] f99108d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final String[] f99109e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final String[] f99110f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final String[] f99111g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final String[] f99112h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final String[] f99113i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final String[] f99114j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String[] f99115k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final String[] f99116l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String[] f99117m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String[] f99118n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String[] f99119o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String[] f99120p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final String[] f99121q = null;

        static {
            f99105a = new String[]{TtmlNode.RUBY_BASE, "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "title"};
            f99106b = new String[]{IntegrityManager.INTEGRITY_TYPE_ADDRESS, "article", "aside", "blockquote", "center", "details", "dir", "div", CmcdConfiguration.KEY_DEADLINE, "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};
            f99107c = new String[]{"h1", "h2", "h3", "h4", "h5", "h6"};
            f99108d = new String[]{"listing", "pre"};
            f99109e = new String[]{IntegrityManager.INTEGRITY_TYPE_ADDRESS, "div", "p"};
            f99110f = new String[]{"dd", "dt"};
            f99111g = new String[]{DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "big", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, UserDataStore.EMAIL, "font", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_SS, "small", "strike", "strong", "tt", "u"};
            f99112h = new String[]{"applet", "marquee", "object"};
            f99113i = new String[]{"area", "br", "embed", "img", "keygen", "wbr"};
            f99114j = new String[]{"param", "source", "track"};
            f99115k = new String[]{"action", "name", "prompt"};
            f99116l = new String[]{"optgroup", "option"};
            f99117m = new String[]{"rp", "rt"};
            f99118n = new String[]{MediaTrack.ROLE_CAPTION, "col", "colgroup", TypedValues.AttributesType.S_FRAME, "head", "tbody", "td", "tfoot", "th", "thead", "tr"};
            f99119o = new String[]{IntegrityManager.INTEGRITY_TYPE_ADDRESS, "article", "aside", "blockquote", "button", "center", "details", "dir", "div", CmcdConfiguration.KEY_DEADLINE, "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
            f99120p = new String[]{"a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "big", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, UserDataStore.EMAIL, "font", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "nobr", CmcdData.STREAMING_FORMAT_SS, "small", "strike", "strong", "tt", "u"};
            f99121q = new String[]{"table", "tbody", "tfoot", "thead", "tr"};
        }
    }

    static {
        final String r3 = "Initial";
        final int r4 = 0;
        HtmlTreeBuilderState r5 = new AnonymousClass1(r3, r4);
        f99079a = r5;
        final String r6 = "BeforeHtml";
        final int r7 = 1;
        HtmlTreeBuilderState r8 = new AnonymousClass2(r6, r7);
        f99080b = r8;
        final String r9 = "BeforeHead";
        final int r10 = 2;
        HtmlTreeBuilderState r11 = new AnonymousClass3(r9, r10);
        f99081c = r11;
        final String r12 = "InHead";
        final int r13 = 3;
        HtmlTreeBuilderState r14 = new AnonymousClass4(r12, r13);
        f99082d = r14;
        final String r15 = "InHeadNoscript";
        final int r16 = 4;
        HtmlTreeBuilderState r17 = new AnonymousClass5(r15, r16);
        f99083e = r17;
        final String r18 = "AfterHead";
        final int r19 = 5;
        HtmlTreeBuilderState r20 = new AnonymousClass6(r18, r19);
        f99084f = r20;
        final String r110 = "InBody";
        final int r111 = 6;
        HtmlTreeBuilderState r112 = new AnonymousClass7(r110, r111);
        f99085g = r112;
        final String r113 = DataTypes.OBJ_TEXT;
        final int r21 = 7;
        HtmlTreeBuilderState r114 = new AnonymousClass8(r113, r21);
        f99086h = r114;
        final String r22 = "InTable";
        final int r23 = 8;
        HtmlTreeBuilderState r115 = new AnonymousClass9(r22, r23);
        f99087i = r115;
        final String r24 = "InTableText";
        final int r25 = 9;
        HtmlTreeBuilderState r26 = new AnonymousClass10(r24, r25);
        f99088j = r26;
        final String r27 = "InCaption";
        final int r28 = 10;
        HtmlTreeBuilderState r29 = new AnonymousClass11(r27, r28);
        f99089k = r29;
        final String r30 = "InColumnGroup";
        final int r116 = 11;
        HtmlTreeBuilderState r31 = new AnonymousClass12(r30, r116);
        f99090l = r31;
        final String r117 = "InTableBody";
        final int r118 = 12;
        HtmlTreeBuilderState r32 = new AnonymousClass13(r117, r118);
        f99091m = r32;
        final String r119 = "InRow";
        final int r120 = 13;
        HtmlTreeBuilderState r121 = new AnonymousClass14(r119, r120);
        f99092n = r121;
        final String r122 = "InCell";
        final int r33 = 14;
        HtmlTreeBuilderState r123 = new AnonymousClass15(r122, r33);
        f99093o = r123;
        final String r34 = "InSelect";
        final int r35 = 15;
        HtmlTreeBuilderState r124 = new AnonymousClass16(r34, r35);
        f99094p = r124;
        final String r36 = "InSelectInTable";
        final int r37 = 16;
        HtmlTreeBuilderState r38 = new AnonymousClass17(r36, r37);
        f99095q = r38;
        final String r39 = "AfterBody";
        final int r40 = 17;
        HtmlTreeBuilderState r41 = new AnonymousClass18(r39, r40);
        f99096r = r41;
        final String r42 = "InFrameset";
        final int r43 = 18;
        HtmlTreeBuilderState r44 = new AnonymousClass19(r42, r43);
        f99097s = r44;
        final String r45 = "AfterFrameset";
        final int r46 = 19;
        HtmlTreeBuilderState r47 = new AnonymousClass20(r45, r46);
        f99098t = r47;
        final String r48 = "AfterAfterBody";
        final int r49 = 20;
        HtmlTreeBuilderState r50 = new AnonymousClass21(r48, r49);
        f99099u = r50;
        final String r51 = "AfterAfterFrameset";
        final int r52 = 21;
        HtmlTreeBuilderState r53 = new AnonymousClass22(r51, r52);
        f99100v = r53;
        final String r54 = "ForeignContent";
        final int r55 = 22;
        HtmlTreeBuilderState r56 = new AnonymousClass23(r54, r55);
        f99101w = r56;
        f99103y = new HtmlTreeBuilderState[]{r5, r8, r11, r14, r17, r20, r112, r114, r115, r26, r29, r31, r32, r121, r123, r124, r38, r41, r44, r47, r50, r53, r56};
        f99102x = String.valueOf(0);
    }

    private HtmlTreeBuilderState(String r3, int r4) {
        super(r3, r4);
    }

    public static HtmlTreeBuilderState valueOf(String r3) {
        return (HtmlTreeBuilderState) Enum.valueOf(HtmlTreeBuilderState.class, r3);
    }

    public static HtmlTreeBuilderState[] values() {
        return (HtmlTreeBuilderState[]) f99103y.clone();
    }

    /* synthetic */ HtmlTreeBuilderState(String r3, int r4, AnonymousClass1 r5) {
        this(r3, r4);
    }
}
