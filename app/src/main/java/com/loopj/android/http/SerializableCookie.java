package com.loopj.android.http;

import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.impl.cookie.BasicClientCookie;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class SerializableCookie implements Serializable {
    private static final long serialVersionUID = 6374381828722046732L;
    private transient BasicClientCookie clientCookie;
    private final transient Cookie cookie;

    public SerializableCookie(Cookie r3) {
        this.cookie = r3;
    }

    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        BasicClientCookie r3 = new BasicClientCookie((String) r4.readObject(), (String) r4.readObject());
        this.clientCookie = r3;
        r3.setComment((String) r4.readObject());
        this.clientCookie.setDomain((String) r4.readObject());
        this.clientCookie.setExpiryDate((Date) r4.readObject());
        this.clientCookie.setPath((String) r4.readObject());
        this.clientCookie.setVersion(r4.readInt());
        this.clientCookie.setSecure(r4.readBoolean());
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.writeObject(this.cookie.getName());
        r3.writeObject(this.cookie.getValue());
        r3.writeObject(this.cookie.getComment());
        r3.writeObject(this.cookie.getDomain());
        r3.writeObject(this.cookie.getExpiryDate());
        r3.writeObject(this.cookie.getPath());
        r3.writeInt(this.cookie.getVersion());
        r3.writeBoolean(this.cookie.isSecure());
    }

    public Cookie getCookie() {
        Cookie r3 = this.cookie;
        BasicClientCookie r4 = this.clientCookie;
        if (r4 == null) goto L5;
        return r4;
    L5:
        return r3;
    }
}
