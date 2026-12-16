package cz.msebera.android.httpclient.cookie;

import cz.msebera.android.httpclient.annotation.Obsolete;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public interface SetCookie extends Cookie {
    @Obsolete
    void setComment(String r3);

    void setDomain(String r3);

    void setExpiryDate(Date r3);

    void setPath(String r3);

    void setSecure(boolean r3);

    void setValue(String r3);

    @Obsolete
    void setVersion(int r3);
}
