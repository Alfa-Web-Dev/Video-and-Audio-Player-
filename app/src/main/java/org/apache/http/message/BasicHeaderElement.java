package org.apache.http.message;

import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHeaderElement implements HeaderElement, Cloneable {
    private final String name;
    private final NameValuePair[] parameters;
    private final String value;

    public BasicHeaderElement(String r3, String r4, NameValuePair[] r5) {
        if (r3 == null) goto L11;
        this.name = r3;
        this.value = r4;
        if (r5 == null) goto L8;
        this.parameters = r5;
        return;
    L8:
        this.parameters = new NameValuePair[0];
        return;
    L11:
        throw new IllegalArgumentException("Name may not be null");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HeaderElement) == false) goto L14;
        BasicHeaderElement r6 = (BasicHeaderElement) r5;
        if (this.name.equals(r6.name) == false) goto L14;
        if (LangUtils.equals(this.value, r6.value) == false) goto L14;
        if (LangUtils.equals(this.parameters, r6.parameters) == false) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // org.apache.http.HeaderElement
    public String getName() {
        return this.name;
    }

    @Override // org.apache.http.HeaderElement
    public NameValuePair getParameter(int r3) {
        return this.parameters[r3];
    }

    @Override // org.apache.http.HeaderElement
    public NameValuePair getParameterByName(String r4) {
        if (r4 == null) goto L13;
        int r3 = 0;
    L4:
        NameValuePair[] r5 = this.parameters;
        if (r3 >= r5.length) goto L10;
        NameValuePair r6 = r5[r3];
        if (r6.getName().equalsIgnoreCase(r4) == true) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r6;
    L10:
        return null;
    L13:
        throw new IllegalArgumentException("Name may not be null");
    }

    @Override // org.apache.http.HeaderElement
    public int getParameterCount() {
        return this.parameters.length;
    }

    @Override // org.apache.http.HeaderElement
    public NameValuePair[] getParameters() {
        return (NameValuePair[]) this.parameters.clone();
    }

    @Override // org.apache.http.HeaderElement
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        int r3 = LangUtils.hashCode(LangUtils.hashCode(17, this.name), this.value);
        int r4 = 0;
    L3:
        NameValuePair[] r5 = this.parameters;
        if (r4 >= r5.length) goto L6;
        r3 = LangUtils.hashCode(r3, r5[r4]);
        r4 = r4 + 1;
        goto L3
    L6:
        return r3;
    }

    public String toString() {
        CharArrayBuffer r3 = new CharArrayBuffer(64);
        r3.append(this.name);
        if (this.value == null) goto L5;
        r3.append("=");
        r3.append(this.value);
    L5:
        int r4 = 0;
    L7:
        if (r4 >= this.parameters.length) goto L10;
        r3.append("; ");
        r3.append(this.parameters[r4]);
        r4 = r4 + 1;
        goto L7
    L10:
        return r3.toString();
    }

    public BasicHeaderElement(String r3, String r4) {
        this(r3, r4, null);
    }
}
