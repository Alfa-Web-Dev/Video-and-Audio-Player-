package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.NameValuePair;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.LangUtils;

/* JADX INFO: loaded from: classes6.dex */
public class BasicHeaderElement implements HeaderElement, Cloneable {
    private final String name;
    private final NameValuePair[] parameters;
    private final String value;

    public BasicHeaderElement(String r3, String r4, NameValuePair[] r5) {
        this.name = (String) Args.notNull(r3, "Name");
        this.value = r4;
        if (r5 == null) goto L6;
        this.parameters = r5;
        return;
    L6:
        this.parameters = new NameValuePair[0];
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

    @Override // cz.msebera.android.httpclient.HeaderElement
    public String getName() {
        return this.name;
    }

    @Override // cz.msebera.android.httpclient.HeaderElement
    public NameValuePair getParameter(int r3) {
        return this.parameters[r3];
    }

    @Override // cz.msebera.android.httpclient.HeaderElement
    public NameValuePair getParameterByName(String r6) {
        Args.notNull(r6, "Name");
        NameValuePair[] r3 = this.parameters;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        NameValuePair r7 = r3[r5];
        if (r7.getName().equalsIgnoreCase(r6) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    @Override // cz.msebera.android.httpclient.HeaderElement
    public int getParameterCount() {
        return this.parameters.length;
    }

    @Override // cz.msebera.android.httpclient.HeaderElement
    public NameValuePair[] getParameters() {
        return (NameValuePair[]) this.parameters.clone();
    }

    @Override // cz.msebera.android.httpclient.HeaderElement
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        int r3 = LangUtils.hashCode(LangUtils.hashCode(17, this.name), this.value);
        NameValuePair[] r4 = this.parameters;
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3 = LangUtils.hashCode(r3, r4[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.name);
        if (this.value == null) goto L5;
        r3.append("=");
        r3.append(this.value);
    L5:
        NameValuePair[] r4 = this.parameters;
        int r5 = r4.length;
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L9;
        NameValuePair r7 = r4[r6];
        r3.append("; ");
        r3.append(r7);
        r6 = r6 + 1;
        goto L6
    L9:
        return r3.toString();
    }

    public BasicHeaderElement(String r3, String r4) {
        this(r3, r4, null);
    }
}
