package com.mbridge.msdk.thrid.okhttp;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f56752a = null;

    static class a implements n {
        a() {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.n
        public List<InetAddress> a(String r5) throws UnknownHostException {
            if (r5 == null) goto L9;
            return Arrays.asList(InetAddress.getAllByName(r5));
        L5:
            e = move-exception;
            UnknownHostException r3 = new UnknownHostException("Broken system behaviour for dns lookup of " + r5);
            r3.initCause(e);
            throw r3;
        L9:
            throw new UnknownHostException("hostname == null");
        }
    }

    static {
        f56752a = new a();
    }

    List<InetAddress> a(String r3) throws UnknownHostException;
}
