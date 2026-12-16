package org.apache.http.impl.cookie;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class BasicClientCookie implements SetCookie, ClientCookie, Cloneable, Serializable {
    private static final long serialVersionUID = -3869795591041535538L;
    private Map<String, String> attribs;
    private String cookieComment;
    private String cookieDomain;
    private Date cookieExpiryDate;
    private String cookiePath;
    private int cookieVersion;
    private boolean isSecure;
    private final String name;
    private String value;

    public BasicClientCookie(String r3, String r4) {
        if (r3 == null) goto L7;
        this.name = r3;
        this.attribs = new HashMap();
        this.value = r4;
        return;
    L7:
        throw new IllegalArgumentException("Name may not be null");
    }

    public Object clone() throws CloneNotSupportedException {
        BasicClientCookie r3 = (BasicClientCookie) super.clone();
        r3.attribs = new HashMap(this.attribs);
        return r3;
    }

    @Override // org.apache.http.cookie.ClientCookie
    public boolean containsAttribute(String r3) {
        if (this.attribs.get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.apache.http.cookie.ClientCookie
    public String getAttribute(String r3) {
        return this.attribs.get(r3);
    }

    @Override // org.apache.http.cookie.Cookie
    public String getComment() {
        return this.cookieComment;
    }

    @Override // org.apache.http.cookie.Cookie
    public String getCommentURL() {
        return null;
    }

    @Override // org.apache.http.cookie.Cookie
    public String getDomain() {
        return this.cookieDomain;
    }

    @Override // org.apache.http.cookie.Cookie
    public Date getExpiryDate() {
        return this.cookieExpiryDate;
    }

    @Override // org.apache.http.cookie.Cookie
    public String getName() {
        return this.name;
    }

    @Override // org.apache.http.cookie.Cookie
    public String getPath() {
        return this.cookiePath;
    }

    @Override // org.apache.http.cookie.Cookie
    public int[] getPorts() {
        return null;
    }

    @Override // org.apache.http.cookie.Cookie
    public String getValue() {
        return this.value;
    }

    @Override // org.apache.http.cookie.Cookie
    public int getVersion() {
        return this.cookieVersion;
    }

    @Override // org.apache.http.cookie.Cookie
    public boolean isExpired(Date r5) {
        if (r5 == null) goto L12;
        Date r3 = this.cookieExpiryDate;
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.getTime() > r5.getTime()) goto L13;
        return true;
    L13:
        return false;
    L12:
        throw new IllegalArgumentException("Date may not be null");
    }

    @Override // org.apache.http.cookie.Cookie
    public boolean isPersistent() {
        if (this.cookieExpiryDate == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.apache.http.cookie.Cookie
    public boolean isSecure() {
        return this.isSecure;
    }

    public void setAttribute(String r3, String r4) {
        this.attribs.put(r3, r4);
    }

    @Override // org.apache.http.cookie.SetCookie
    public void setComment(String r3) {
        this.cookieComment = r3;
    }

    @Override // org.apache.http.cookie.SetCookie
    public void setDomain(String r3) {
        if (r3 == null) goto L5;
        this.cookieDomain = r3.toLowerCase(Locale.ENGLISH);
        return;
    L5:
        this.cookieDomain = null;
    }

    @Override // org.apache.http.cookie.SetCookie
    public void setExpiryDate(Date r3) {
        this.cookieExpiryDate = r3;
    }

    @Override // org.apache.http.cookie.SetCookie
    public void setPath(String r3) {
        this.cookiePath = r3;
    }

    @Override // org.apache.http.cookie.SetCookie
    public void setSecure(boolean r3) {
        this.isSecure = r3;
    }

    @Override // org.apache.http.cookie.SetCookie
    public void setValue(String r3) {
        this.value = r3;
    }

    @Override // org.apache.http.cookie.SetCookie
    public void setVersion(int r3) {
        this.cookieVersion = r3;
    }

    public String toString() {
        return "[version: " + Integer.toString(this.cookieVersion) + "][name: " + this.name + "][value: " + this.value + "][domain: " + this.cookieDomain + "][path: " + this.cookiePath + "][expiry: " + this.cookieExpiryDate + "]";
    }
}
