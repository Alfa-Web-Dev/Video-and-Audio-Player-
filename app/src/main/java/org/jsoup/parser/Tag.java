package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.UserDataStore;
import com.facebook.appevents.integrity.IntegrityManager;
import com.google.android.gms.cast.MediaTrack;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.HashMap;
import java.util.Map;
import org.jsoup.helper.Validate;

/* JADX INFO: loaded from: classes6.dex */
public class Tag {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map f99128j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f99129k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f99130l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f99131m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String[] f99132n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String[] f99133o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String[] f99134p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String[] f99135q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f99136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f99137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f99138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f99139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f99140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f99141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f99142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f99143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f99144i;

    static {
        f99128j = new HashMap();
        String[] r3 = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", TypedValues.AttributesType.S_FRAME, "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", IntegrityManager.INTEGRITY_TYPE_ADDRESS, "figure", "figcaption", "form", "fieldset", "ins", "del", CmcdConfiguration.KEY_DEADLINE, "dt", "dd", "li", "table", MediaTrack.ROLE_CAPTION, "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", MediaTrack.ROLE_MAIN, "svg", "math"};
        f99129k = r3;
        f99130l = new String[]{"object", TtmlNode.RUBY_BASE, "font", "tt", CmcdData.OBJECT_TYPE_INIT_SEGMENT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "u", "big", "small", UserDataStore.EMAIL, "strong", "dfn", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", TtmlNode.ATTR_TTS_RUBY, "rt", "rp", "a", "img", "br", "wbr", "map", CampaignEx.JSON_KEY_AD_Q, AuthenticationTokenClaims.JSON_KEY_SUB, "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", CmcdData.STREAMING_FORMAT_SS};
        f99131m = new String[]{"meta", "link", TtmlNode.RUBY_BASE, TypedValues.AttributesType.S_FRAME, "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        f99132n = new String[]{"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", IntegrityManager.INTEGRITY_TYPE_ADDRESS, "li", "th", "td", "script", "style", "ins", "del", CmcdData.STREAMING_FORMAT_SS};
        f99133o = new String[]{"pre", "plaintext", "title", "textarea"};
        f99134p = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        f99135q = new String[]{"input", "keygen", "object", "select", "textarea"};
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        g(new Tag(r3[r6]));
        r6 = r6 + 1;
        goto L3
    L5:
        String[] r7 = f99130l;
        int r8 = r7.length;
        int r9 = 0;
    L6:
        if (r9 >= r8) goto L8;
        Tag r10 = new Tag(r7[r9]);
        r10.f99137b = false;
        r10.f99138c = false;
        g(r10);
        r9 = r9 + 1;
        goto L6
    L8:
        String[] r11 = f99131m;
        int r12 = r11.length;
        int r13 = 0;
    L10:
        if (r13 >= r12) goto L12;
        Tag r14 = (Tag) f99128j.get(r11[r13]);
        Validate.e(r14);
        r14.f99139d = false;
        r14.f99140e = true;
        r13 = r13 + 1;
        goto L10
    L12:
        String[] r15 = f99132n;
        int r16 = r15.length;
        int r17 = 0;
    L13:
        if (r17 >= r16) goto L15;
        Tag r18 = (Tag) f99128j.get(r15[r17]);
        Validate.e(r18);
        r18.f99138c = false;
        r17 = r17 + 1;
        goto L13
    L15:
        String[] r19 = f99133o;
        int r20 = r19.length;
        int r21 = 0;
    L16:
        if (r21 >= r20) goto L18;
        Tag r22 = (Tag) f99128j.get(r19[r21]);
        Validate.e(r22);
        r22.f99142g = true;
        r21 = r21 + 1;
        goto L16
    L18:
        String[] r23 = f99134p;
        int r24 = r23.length;
        int r25 = 0;
    L19:
        if (r25 >= r24) goto L21;
        Tag r26 = (Tag) f99128j.get(r23[r25]);
        Validate.e(r26);
        r26.f99143h = true;
        r25 = r25 + 1;
        goto L19
    L21:
        String[] r27 = f99135q;
        int r28 = r27.length;
    L22:
        if (r5 >= r28) goto L24;
        Tag r29 = (Tag) f99128j.get(r27[r5]);
        Validate.e(r29);
        r29.f99144i = true;
        r5 = r5 + 1;
        goto L22
    }

    private Tag(String r3) {
        this.f99137b = true;
        this.f99138c = true;
        this.f99139d = true;
        this.f99140e = false;
        this.f99141f = false;
        this.f99142g = false;
        this.f99143h = false;
        this.f99144i = false;
        this.f99136a = r3;
    }

    private static void g(Tag r3) {
        f99128j.put(r3.f99136a, r3);
    }

    public static Tag h(String r3) {
        return i(r3, ParseSettings.f99125d);
    }

    public static Tag i(String r3, ParseSettings r4) {
        Validate.e(r3);
        Map r5 = f99128j;
        Tag r6 = (Tag) r5.get(r3);
        if (r6 != null) goto L8;
        String r7 = r4.a(r3);
        Validate.d(r7);
        Tag r8 = (Tag) r5.get(r7);
        if (r8 != null) goto L9;
        Tag r9 = new Tag(r7);
        r9.f99137b = false;
        return r9;
    L9:
        return r8;
    L8:
        return r6;
    }

    public boolean a() {
        return this.f99138c;
    }

    public String b() {
        return this.f99136a;
    }

    public boolean c() {
        return this.f99137b;
    }

    public boolean d() {
        return this.f99140e;
    }

    public boolean e() {
        if (this.f99140e == false) goto L5;
        return true;
    L5:
        if (this.f99141f == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Tag) == true) goto L8;
        return false;
    L8:
        Tag r6 = (Tag) r5;
        if (this.f99136a.equals(r6.f99136a) == true) goto L12;
        return false;
    L12:
        if (this.f99139d == r6.f99139d) goto L15;
        return false;
    L15:
        if (this.f99140e == r6.f99140e) goto L18;
        return false;
    L18:
        if (this.f99138c == r6.f99138c) goto L21;
        return false;
    L21:
        if (this.f99137b == r6.f99137b) goto L24;
        return false;
    L24:
        if (this.f99142g == r6.f99142g) goto L27;
        return false;
    L27:
        if (this.f99141f == r6.f99141f) goto L30;
        return false;
    L30:
        if (this.f99143h == r6.f99143h) goto L33;
        return false;
    L33:
        if (this.f99144i != r6.f99144i) goto L35;
        return true;
    L35:
        return false;
    }

    public boolean f() {
        return this.f99142g;
    }

    public int hashCode() {
        return (((((((((((((((this.f99136a.hashCode() * 31) + (this.f99137b ? 1 : 0)) * 31) + (this.f99138c ? 1 : 0)) * 31) + (this.f99139d ? 1 : 0)) * 31) + (this.f99140e ? 1 : 0)) * 31) + (this.f99141f ? 1 : 0)) * 31) + (this.f99142g ? 1 : 0)) * 31) + (this.f99143h ? 1 : 0)) * 31) + (this.f99144i ? 1 : 0);
    }

    public String toString() {
        return this.f99136a;
    }
}
