package cz.msebera.android.httpclient;

/* JADX INFO: loaded from: classes6.dex */
public class TruncatedChunkException extends MalformedChunkCodingException {
    private static final long serialVersionUID = -23506263930279460L;

    public TruncatedChunkException(String r3) {
        super(r3);
    }

    public TruncatedChunkException(String r3, Object... r4) {
        super(HttpException.clean(String.format(r3, r4)));
    }
}
