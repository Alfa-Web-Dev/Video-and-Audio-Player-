package org.apache.http.cookie;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public interface SetCookie extends Cookie {
    void setComment(String r3);

    void setDomain(String r3);

    void setExpiryDate(Date r3);

    void setPath(String r3);

    void setSecure(boolean r3);

    void setValue(String r3);

    void setVersion(int r3);
}
