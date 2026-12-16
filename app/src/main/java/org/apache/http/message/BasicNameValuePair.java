package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.NameValuePair;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
public class BasicNameValuePair implements NameValuePair, Cloneable, Serializable {
    private static final long serialVersionUID = -6437800749411518984L;
    private final String name;
    private final String value;

    public BasicNameValuePair(String r3, String r4) {
        if (r3 == null) goto L7;
        this.name = r3;
        this.value = r4;
        return;
    L7:
        throw new IllegalArgumentException("Name may not be null");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NameValuePair) == false) goto L12;
        BasicNameValuePair r6 = (BasicNameValuePair) r5;
        if (this.name.equals(r6.name) == false) goto L12;
        if (LangUtils.equals(this.value, r6.value) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // org.apache.http.NameValuePair
    public String getName() {
        return this.name;
    }

    @Override // org.apache.http.NameValuePair
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(17, this.name), this.value);
    }

    public String toString() {
        if (this.value == null) goto L5;
        CharArrayBuffer r3 = new CharArrayBuffer((this.name.length() + 1) + this.value.length());
        r3.append(this.name);
        r3.append("=");
        r3.append(this.value);
        return r3.toString();
    L5:
        return this.name;
    }
}
