package com.github.kittinunf.fuel.core;

import com.github.kittinunf.fuel.core.requests.RepeatableBody;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/github/kittinunf/fuel/core/Body;", "", "", "toByteArray", "()[B", "Ljava/io/InputStream;", "a", "()Ljava/io/InputStream;", "Ljava/io/OutputStream;", "outputStream", "", "writeTo", "(Ljava/io/OutputStream;)J", "", "isEmpty", "()Z", "d", "Lcom/github/kittinunf/fuel/core/requests/RepeatableBody;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/github/kittinunf/fuel/core/requests/RepeatableBody;", "", DataTypes.OBJ_CONTENT_TYPE, "c", "(Ljava/lang/String;)Ljava/lang/String;", "getLength", "()Ljava/lang/Long;", "length", "fuel"}, k = 1, mv = {1, 4, 0})
public interface Body {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static final class DefaultImpls {
        public static RepeatableBody a(Body r3) {
            return new RepeatableBody(r3);
        }
    }

    InputStream a();

    RepeatableBody b();

    String c(String r3);

    boolean d();

    Long getLength();

    boolean isEmpty();

    byte[] toByteArray();

    long writeTo(OutputStream r3);
}
