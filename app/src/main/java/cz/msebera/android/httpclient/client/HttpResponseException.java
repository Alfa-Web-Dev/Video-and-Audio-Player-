package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.util.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class HttpResponseException extends ClientProtocolException {
    private static final long serialVersionUID = -7186627969477257933L;
    private final String reasonPhrase;
    private final int statusCode;

    public HttpResponseException(int r3, String r4) {
        StringBuilder r5 = new StringBuilder();
        r5.append("status code: %d");
        if (TextUtils.isBlank(r4) == false) goto L5;
        String r6 = "";
    L6:
        r5.append(r6);
        super(String.format(r5.toString(), new Object[]{Integer.valueOf(r3), r4}));
        this.statusCode = r3;
        this.reasonPhrase = r4;
        return;
    L5:
        r6 = ", reason phrase: %s";
        goto L6
    }

    public String getReasonPhrase() {
        return this.reasonPhrase;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
