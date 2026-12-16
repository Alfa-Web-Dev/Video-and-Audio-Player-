package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.NameValuePair;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.LangUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class BasicNameValuePair implements NameValuePair, Cloneable, Serializable {
    private static final long serialVersionUID = -6437800749411518984L;
    private final String name;
    private final String value;

    public BasicNameValuePair(String r3, String r4) {
        this.name = (String) Args.notNull(r3, "Name");
        this.value = r4;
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

    @Override // cz.msebera.android.httpclient.NameValuePair
    public String getName() {
        return this.name;
    }

    @Override // cz.msebera.android.httpclient.NameValuePair
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(17, this.name), this.value);
    }

    public String toString() {
        if (this.value == null) goto L5;
        StringBuilder r3 = new StringBuilder((this.name.length() + 1) + this.value.length());
        r3.append(this.name);
        r3.append("=");
        r3.append(this.value);
        return r3.toString();
    L5:
        return this.name;
    }
}
