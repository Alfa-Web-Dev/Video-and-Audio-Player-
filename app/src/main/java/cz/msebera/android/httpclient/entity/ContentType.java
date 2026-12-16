package cz.msebera.android.httpclient.entity;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.common.MimeTypes;
import com.loopj.android.http.RequestParams;
import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.NameValuePair;
import cz.msebera.android.httpclient.ParseException;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.message.BasicHeaderValueFormatter;
import cz.msebera.android.httpclient.message.BasicHeaderValueParser;
import cz.msebera.android.httpclient.message.BasicNameValuePair;
import cz.msebera.android.httpclient.message.ParserCursor;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import cz.msebera.android.httpclient.util.TextUtils;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public final class ContentType implements Serializable {
    public static final ContentType APPLICATION_ATOM_XML = null;
    public static final ContentType APPLICATION_FORM_URLENCODED = null;
    public static final ContentType APPLICATION_JSON = null;
    public static final ContentType APPLICATION_OCTET_STREAM = null;
    public static final ContentType APPLICATION_SVG_XML = null;
    public static final ContentType APPLICATION_XHTML_XML = null;
    public static final ContentType APPLICATION_XML = null;
    private static final Map<String, ContentType> CONTENT_TYPE_MAP = null;
    public static final ContentType DEFAULT_BINARY = null;
    public static final ContentType DEFAULT_TEXT = null;
    public static final ContentType IMAGE_BMP = null;
    public static final ContentType IMAGE_GIF = null;
    public static final ContentType IMAGE_JPEG = null;
    public static final ContentType IMAGE_PNG = null;
    public static final ContentType IMAGE_SVG = null;
    public static final ContentType IMAGE_TIFF = null;
    public static final ContentType IMAGE_WEBP = null;
    public static final ContentType MULTIPART_FORM_DATA = null;
    public static final ContentType TEXT_HTML = null;
    public static final ContentType TEXT_PLAIN = null;
    public static final ContentType TEXT_XML = null;
    public static final ContentType WILDCARD = null;
    private static final long serialVersionUID = -7768694718232371896L;
    private final Charset charset;
    private final String mimeType;
    private final NameValuePair[] params;

    static {
        Charset r3 = Consts.ISO_8859_1;
        ContentType r4 = create("application/atom+xml", r3);
        APPLICATION_ATOM_XML = r4;
        ContentType r5 = create("application/x-www-form-urlencoded", r3);
        APPLICATION_FORM_URLENCODED = r5;
        ContentType r6 = create(RequestParams.APPLICATION_JSON, Consts.UTF_8);
        APPLICATION_JSON = r6;
        APPLICATION_OCTET_STREAM = create("application/octet-stream", null);
        ContentType r7 = create("application/svg+xml", r3);
        APPLICATION_SVG_XML = r7;
        ContentType r8 = create("application/xhtml+xml", r3);
        APPLICATION_XHTML_XML = r8;
        ContentType r9 = create("application/xml", r3);
        APPLICATION_XML = r9;
        ContentType r10 = create("image/bmp");
        IMAGE_BMP = r10;
        ContentType r11 = create(ImageFormats.MIME_TYPE_GIF);
        IMAGE_GIF = r11;
        ContentType r12 = create("image/jpeg");
        IMAGE_JPEG = r12;
        ContentType r13 = create("image/png");
        IMAGE_PNG = r13;
        ContentType r14 = create("image/svg+xml");
        IMAGE_SVG = r14;
        ContentType r15 = create(ImageFormats.MIME_TYPE_TIFF);
        IMAGE_TIFF = r15;
        ContentType r16 = create(MimeTypes.IMAGE_WEBP);
        IMAGE_WEBP = r16;
        ContentType r17 = create(ShareTarget.ENCODING_TYPE_MULTIPART, r3);
        MULTIPART_FORM_DATA = r17;
        ContentType r18 = create("text/html", r3);
        TEXT_HTML = r18;
        ContentType r19 = create("text/plain", r3);
        TEXT_PLAIN = r19;
        ContentType r20 = create("text/xml", r3);
        TEXT_XML = r20;
        WILDCARD = create("*/*", null);
        ContentType[] r21 = {r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20};
        HashMap r22 = new HashMap();
        int r23 = 0;
    L4:
        if (r23 >= 17) goto L6;
        ContentType r24 = r21[r23];
        r22.put(r24.getMimeType(), r24);
        r23 = r23 + 1;
        goto L4
    L6:
        CONTENT_TYPE_MAP = Collections.unmodifiableMap(r22);
        DEFAULT_TEXT = TEXT_PLAIN;
        DEFAULT_BINARY = APPLICATION_OCTET_STREAM;
    }

    ContentType(String r3, Charset r4) {
        this.mimeType = r3;
        this.charset = r4;
        this.params = null;
    }

    public static ContentType create(String r3, Charset r4) {
        String r5 = ((String) Args.notBlank(r3, "MIME type")).toLowerCase(Locale.ROOT);
        Args.check(valid(r5), "MIME type may not contain reserved characters");
        return new ContentType(r5, r4);
    }

    public static ContentType get(HttpEntity r3) throws ParseException, UnsupportedCharsetException {
        if (r3 != null) goto L5;
        return null;
    L5:
        Header r4 = r3.getContentType();
        if (r4 == null) goto L11;
        HeaderElement[] r5 = r4.getElements();
        if (r5.length <= 0) goto L11;
        return create(r5[0], true);
    L11:
        return null;
    }

    public static ContentType getByMimeType(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return CONTENT_TYPE_MAP.get(r3);
    }

    public static ContentType getLenient(HttpEntity r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Header r4 = r3.getContentType();
        if (r4 != null) goto L13;
    L11:
        return null;
    L13:
        HeaderElement[] r5 = r4.getElements();     // Catch: ParseException -> L12
        if (r5.length <= 0) goto L11;
        return create(r5[0], false);
    }

    public static ContentType getLenientOrDefault(HttpEntity r3) throws ParseException, UnsupportedCharsetException {
        ContentType r4 = get(r3);
        if (r4 == null) goto L6;
        return r4;
    L6:
        return DEFAULT_TEXT;
    }

    public static ContentType getOrDefault(HttpEntity r3) throws ParseException, UnsupportedCharsetException {
        ContentType r4 = get(r3);
        if (r4 == null) goto L6;
        return r4;
    L6:
        return DEFAULT_TEXT;
    }

    public static ContentType parse(String r4) throws ParseException, UnsupportedCharsetException {
        Args.notNull(r4, "Content type");
        CharArrayBuffer r3 = new CharArrayBuffer(r4.length());
        r3.append(r4);
        HeaderElement[] r5 = BasicHeaderValueParser.INSTANCE.parseElements(r3, new ParserCursor(0, r4.length()));
        if (r5.length <= 0) goto L7;
        return create(r5[0], true);
    L7:
        throw new ParseException("Invalid content type: " + r4);
    }

    private static boolean valid(String r4) {
        int r3 = 0;
    L4:
        if (r3 >= r4.length()) goto L14;
        char r5 = r4.charAt(r3);
        if (r5 == '\"') goto L13;
        if (r5 == ',') goto L13;
        if (r5 == ';') goto L13;
        r3 = r3 + 1;
    L13:
        return false;
    L14:
        return true;
    }

    public Charset getCharset() {
        return this.charset;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getParameter(String r7) {
        Args.notEmpty(r7, "Parameter name");
        NameValuePair[] r3 = this.params;
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = r3.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L12;
        NameValuePair r6 = r3[r5];
        if (r6.getName().equalsIgnoreCase(r7) == true) goto L10;
        r5 = r5 + 1;
        goto L6
    L10:
        return r6.getValue();
    L12:
        return null;
    }

    public String toString() {
        CharArrayBuffer r3 = new CharArrayBuffer(64);
        r3.append(this.mimeType);
        if (this.params == null) goto L6;
        r3.append("; ");
        BasicHeaderValueFormatter.INSTANCE.formatParameters(r3, this.params, false);
    L9:
        return r3.toString();
    L6:
        if (this.charset == null) goto L9;
        r3.append("; charset=");
        r3.append(this.charset.name());
        goto L9
    }

    public ContentType withCharset(Charset r3) {
        return create(getMimeType(), r3);
    }

    public ContentType withParameters(NameValuePair... r8) throws UnsupportedCharsetException {
        if (r8.length != 0) goto L5;
        return this;
    L5:
        LinkedHashMap r3 = new LinkedHashMap();
        NameValuePair[] r4 = this.params;
        int r5 = 0;
        if (r4 == null) goto L10;
        int r6 = r4.length;
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L10;
        NameValuePair r9 = r4[r7];
        r3.put(r9.getName(), r9.getValue());
        r7 = r7 + 1;
    L10:
        int r10 = r8.length;
    L11:
        if (r5 >= r10) goto L13;
        NameValuePair r11 = r8[r5];
        r3.put(r11.getName(), r11.getValue());
        r5 = r5 + 1;
        goto L11
    L13:
        ArrayList r12 = new ArrayList(r3.size() + 1);
        if (this.charset != null) goto L16;
    L18:
        Iterator r13 = r3.entrySet().iterator();
    L20:
        if (r13.hasNext() == false) goto L23;
        Map.Entry r14 = (Map.Entry) r13.next();
        r12.add(new BasicNameValuePair((String) r14.getKey(), (String) r14.getValue()));
        goto L20
    L23:
        return create(getMimeType(), (NameValuePair[]) r12.toArray(new NameValuePair[r12.size()]), true);
    L16:
        if (r3.containsKey("charset") == true) goto L18;
        r12.add(new BasicNameValuePair("charset", this.charset.name()));
        goto L18
    }

    public ContentType withCharset(String r3) {
        return create(getMimeType(), r3);
    }

    public static ContentType create(String r3) {
        return create(r3, null);
    }

    ContentType(String r3, Charset r4, NameValuePair[] r5) {
        this.mimeType = r3;
        this.charset = r4;
        this.params = r5;
    }

    public static ContentType create(String r3, String r4) throws UnsupportedCharsetException {
        if (TextUtils.isBlank(r4) == true) goto L5;
        Charset r5 = Charset.forName(r4);
    L7:
        return create(r3, r5);
    L5:
        r5 = null;
        goto L7
    }

    private static ContentType create(HeaderElement r3, boolean r4) {
        return create(r3.getName(), r3.getParameters(), r4);
    }

    private static ContentType create(String r6, NameValuePair[] r7, boolean r8) {
        int r3 = r7.length;
        int r4 = 0;
    L4:
        if (r4 >= r3) goto L16;
        NameValuePair r5 = r7[r4];
        if (r5.getName().equalsIgnoreCase("charset") == true) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        String r9 = r5.getValue();
        if (TextUtils.isBlank(r9) == true) goto L16;
        Charset r10 = Charset.forName(r9);     // Catch: UnsupportedCharsetException -> L11
    L18:
        if (r7.length > 0) goto L22;
        r7 = null;
    L22:
        return new ContentType(r6, r10, r7);
    L11:
        e = move-exception;
        if (r8 == false) goto L16;
        throw e;
    L16:
        r10 = null;
        goto L18
    }

    public static ContentType create(String r3, NameValuePair... r4) throws UnsupportedCharsetException {
        Args.check(valid(((String) Args.notBlank(r3, "MIME type")).toLowerCase(Locale.ROOT)), "MIME type may not contain reserved characters");
        return create(r3, r4, true);
    }
}
