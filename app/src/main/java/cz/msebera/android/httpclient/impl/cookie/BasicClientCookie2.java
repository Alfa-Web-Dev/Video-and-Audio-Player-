package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.cookie.SetCookie2;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public class BasicClientCookie2 extends BasicClientCookie implements SetCookie2 {
    private static final long serialVersionUID = -7744598295706617057L;
    private String commentURL;
    private boolean discard;
    private int[] ports;

    public BasicClientCookie2(String r3, String r4) {
        super(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicClientCookie
    public Object clone() throws CloneNotSupportedException {
        BasicClientCookie2 r3 = (BasicClientCookie2) super.clone();
        int[] r4 = this.ports;
        if (r4 == null) goto L5;
        r3.ports = (int[]) r4.clone();
    L5:
        return r3;
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicClientCookie, cz.msebera.android.httpclient.cookie.Cookie
    public String getCommentURL() {
        return this.commentURL;
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicClientCookie, cz.msebera.android.httpclient.cookie.Cookie
    public int[] getPorts() {
        return this.ports;
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicClientCookie, cz.msebera.android.httpclient.cookie.Cookie
    public boolean isExpired(Date r3) {
        if (this.discard == false) goto L5;
        return true;
    L5:
        if (super.isExpired(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicClientCookie, cz.msebera.android.httpclient.cookie.Cookie
    public boolean isPersistent() {
        if (this.discard == false) goto L5;
        return false;
    L5:
        if (super.isPersistent() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie2
    public void setCommentURL(String r3) {
        this.commentURL = r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie2
    public void setDiscard(boolean r3) {
        this.discard = r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.SetCookie2
    public void setPorts(int[] r3) {
        this.ports = r3;
    }
}
