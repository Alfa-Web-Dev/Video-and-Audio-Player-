package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.cookie.ClientCookie;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.util.Args;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class BasicClientCookie implements SetCookie, ClientCookie, Cloneable, Serializable {
    private static final long serialVersionUID = -3869795591041535538L;
    private Map<String, String> attribs;
    private String cookieComment;
    private String cookieDomain;
    private Date cookieExpiryDate;
    private String cookiePath;
    private int cookieVersion;
    private Date creationDate;
    private boolean isSecure;
    private final String name;
    private String value;

    public BasicClientCookie(String r3, String r4) {
        Args.notNull(r3, "Name");
        this.name = r3;
        this.attribs = new HashMap();
        this.value = r4;
    }

    public Object clone() throws CloneNotSupportedException {
        BasicClientCookie r3 = (BasicClientCookie) super.clone();
        r3.attribs = new HashMap(this.attribs);
        return r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.ClientCookie
    public boolean containsAttribute(String r3) {
        return this.attribs.containsKey(r3);
    }

    @Override // cz.msebera.android.httpclient.cookie.ClientCookie
    public String getAttribute(String r3) {
        return this.attribs.get(r3);
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public String getComment() {
        return this.cookieComment;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public String getCommentURL() {
        return null;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public String getDomain() {
        return this.cookieDomain;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public Date getExpiryDate() {
        return this.cookieExpiryDate;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public String getName() {
        return this.name;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public String getPath() {
        return this.cookiePath;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public int[] getPorts() {
        return null;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public String getValue() {
        return this.value;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public int getVersion() {
        return this.cookieVersion;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public boolean isExpired(Date r5) {
        Args.notNull(r5, "Date");
        Date r3 = this.cookieExpiryDate;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.getTime() > r5.getTime()) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public boolean isPersistent() {
        if (this.cookieExpiryDate == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // cz.msebera.android.httpclient.cookie.Cookie
    public boolean isSecure() {
        return this.isSecure;
    }

    public boolean removeAttribute(String r3) {
        if (this.attribs.remove(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void setAttribute(String r3, String r4) {
        this.attribs.put(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie
    public void setComment(String r3) {
        this.cookieComment = r3;
    }

    public void setCreationDate(Date r3) {
        this.creationDate = r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie
    public void setDomain(String r3) {
        if (r3 == null) goto L5;
        this.cookieDomain = r3.toLowerCase(Locale.ROOT);
        return;
    L5:
        this.cookieDomain = null;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie
    public void setExpiryDate(Date r3) {
        this.cookieExpiryDate = r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie
    public void setPath(String r3) {
        this.cookiePath = r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie
    public void setSecure(boolean r3) {
        this.isSecure = r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie
    public void setValue(String r3) {
        this.value = r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie
    public void setVersion(int r3) {
        this.cookieVersion = r3;
    }

    public String toString() {
        return "[version: " + Integer.toString(this.cookieVersion) + "][name: " + this.name + "][value: " + this.value + "][domain: " + this.cookieDomain + "][path: " + this.cookiePath + "][expiry: " + this.cookieExpiryDate + "]";
    }
}
