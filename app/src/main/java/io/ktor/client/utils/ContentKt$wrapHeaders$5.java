package io.ktor.client.utils;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.content.OutgoingContent;
import kotlin.Metadata;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"io/ktor/client/utils/ContentKt$wrapHeaders$5", "Lio/ktor/http/content/OutgoingContent$ProtocolUpgrade;", "Lio/ktor/http/Headers;", "a", "Lio/ktor/http/Headers;", "c", "()Lio/ktor/http/Headers;", "headers", "", "()Ljava/lang/Long;", "contentLength", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/http/ContentType;", DataTypes.OBJ_CONTENT_TYPE, "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ContentKt$wrapHeaders$5 extends OutgoingContent.ProtocolUpgrade {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Headers f83333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ OutgoingContent f83334b;

    @Override // io.ktor.http.content.OutgoingContent
    public Long a() {
        return this.f83334b.a();
    }

    @Override // io.ktor.http.content.OutgoingContent
    public ContentType b() {
        return this.f83334b.b();
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Headers c() {
        return this.f83333a;
    }
}
