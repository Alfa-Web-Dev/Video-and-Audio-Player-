package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.appevents.integrity.IntegrityManager;
import com.google.android.gms.cast.MediaTrack;

/* JADX INFO: loaded from: classes6.dex */
public class HtmlTreeBuilder extends TreeBuilder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String[] f99071d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String[] f99072e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String[] f99073f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String[] f99074g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String[] f99075h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String[] f99076i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String[] f99077j = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HtmlTreeBuilderState f99078c;

    static {
        f99071d = new String[]{"applet", MediaTrack.ROLE_CAPTION, "html", "marquee", "object", "table", "td", "th"};
        f99072e = new String[]{"ol", "ul"};
        f99073f = new String[]{"button"};
        f99074g = new String[]{"html", "table"};
        f99075h = new String[]{"optgroup", "option"};
        f99076i = new String[]{"dd", "dt", "li", "optgroup", "option", "p", "rp", "rt"};
        f99077j = new String[]{IntegrityManager.INTEGRITY_TYPE_ADDRESS, "applet", "area", "article", "aside", TtmlNode.RUBY_BASE, "basefont", "bgsound", "blockquote", "body", "br", "button", MediaTrack.ROLE_CAPTION, "center", "col", "colgroup", "command", "dd", "details", "dir", "div", CmcdConfiguration.KEY_DEADLINE, "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", TypedValues.AttributesType.S_FRAME, "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.f99208b + ", state=" + this.f99078c + ", currentElement=" + a() + '}';
    }
}
