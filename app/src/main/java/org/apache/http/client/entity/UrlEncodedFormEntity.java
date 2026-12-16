package org.apache.http.client.entity;

import java.io.UnsupportedEncodingException;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.entity.StringEntity;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class UrlEncodedFormEntity extends StringEntity {
    public UrlEncodedFormEntity(List<? extends NameValuePair> r3, String r4) throws UnsupportedEncodingException {
        super(URLEncodedUtils.format(r3, r4), r4);
        StringBuilder r5 = new StringBuilder();
        r5.append("application/x-www-form-urlencoded; charset=");
        if (r4 != null) goto L6;
        r4 = "ISO-8859-1";
    L6:
        r5.append(r4);
        setContentType(r5.toString());
    }

    public UrlEncodedFormEntity(List<? extends NameValuePair> r3) throws UnsupportedEncodingException {
        this(r3, "ISO-8859-1");
    }
}
