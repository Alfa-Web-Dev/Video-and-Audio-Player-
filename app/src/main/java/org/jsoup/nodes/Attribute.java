package org.jsoup.nodes;

import androidx.media3.extractor.text.ttml.TtmlNode;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;

/* JADX INFO: loaded from: classes6.dex */
public class Attribute implements Map.Entry<String, String>, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f98993d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f98994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f98995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Attributes f98996c;

    static {
        f98993d = new String[]{"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    }

    public Attribute(String r3, String r4) {
        this(r3, r4, null);
    }

    protected static void h(String r6, String r7, Appendable r8, Document.OutputSettings r9) {
        r8.append(r6);
        if (n(r6, r7, r9) == true) goto L6;
        r8.append("=\"");
        Entities.d(r8, Attributes.s(r7), r9, true, false, false);
        r8.append(TokenParser.DQUOTE);
        return;
    }

    protected static boolean i(String r3) {
        if (Arrays.binarySearch(f98993d, r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected static boolean l(String r3) {
        if (r3.startsWith("data-") == true) goto L5;
        return false;
    L5:
        if (r3.length() <= 5) goto L10;
        return true;
    L10:
        return false;
    }

    protected static boolean n(String r3, String r4, Document.OutputSettings r5) {
        if (r5.n() != Document.OutputSettings.Syntax.f99020a) goto L13;
        if (r4 != null) goto L6;
        return true;
    L6:
        if ("".equals(r4) == true) goto L10;
        if (r4.equalsIgnoreCase(r3) == true) goto L10;
        return false;
    L10:
        if (i(r3) == false) goto L17;
        return true;
    L17:
        return false;
    L13:
        return false;
    }

    public Attribute b() {
        return (Attribute) super.clone();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public String c() {
        return this.f98994a;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return b();
    }

    public String e() {
        return this.f98995b;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L24:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L24;
        Attribute r6 = (Attribute) r5;
        String r3 = this.f98994a;
        if (r3 == null) goto L16;
        if (r3.equals(r6.f98994a) == false) goto L17;
    L18:
        String r4 = this.f98995b;
        String r7 = r6.f98995b;
        if (r4 != null) goto L21;
        if (r7 != null) goto L24;
        return true;
    L21:
        return r4.equals(r7);
    L17:
        return false;
    L16:
        if (r6.f98994a == null) goto L18;
        goto L17
    }

    public String f() {
        StringBuilder r3 = new StringBuilder();
        g(r3, new Document("").w0());     // Catch: IOException -> L6
        return r3.toString();
    L6:
        e = move-exception;
        throw new SerializationException(e);
    }

    protected void g(Appendable r3, Document.OutputSettings r4) {
        h(this.f98994a, this.f98995b, r3, r4);
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ String getKey() {
        return c();
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ String getValue() {
        return e();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String r3 = this.f98994a;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * 31;
        String r7 = this.f98995b;
        if (r7 == null) goto L10;
        r4 = r7.hashCode();
    L10:
        return r6 + r4;
    L5:
        r5 = 0;
        goto L6
    }

    protected boolean j() {
        return l(this.f98994a);
    }

    public String m(String r4) {
        String r3 = this.f98996c.x(this.f98994a);
        Attributes r5 = this.f98996c;
        if (r5 == null) goto L7;
        int r6 = r5.F(this.f98994a);
        if (r6 == (-1)) goto L7;
        this.f98996c.f99000c[r6] = r4;
    L7:
        this.f98995b = r4;
        return r3;
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ String setValue(String r3) {
        return m(r3);
    }

    public String toString() {
        return f();
    }

    public Attribute(String r3, String r4, Attributes r5) {
        Validate.e(r3);
        this.f98994a = r3.trim();
        Validate.d(r3);
        this.f98995b = r4;
        this.f98996c = r5;
    }
}
