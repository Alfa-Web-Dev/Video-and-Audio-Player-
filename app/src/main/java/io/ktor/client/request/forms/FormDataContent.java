package io.ktor.client.request.forms;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.ktor.http.ContentType;
import io.ktor.http.content.OutgoingContent;
import kotlin.Metadata;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lio/ktor/client/request/forms/FormDataContent;", "Lio/ktor/http/content/OutgoingContent$ByteArrayContent;", "", "e", "()[B", "a", "[B", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "()Ljava/lang/Long;", "contentLength", "Lio/ktor/http/ContentType;", "c", "Lio/ktor/http/ContentType;", "()Lio/ktor/http/ContentType;", DataTypes.OBJ_CONTENT_TYPE, "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FormDataContent extends OutgoingContent.ByteArrayContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f83226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f83227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentType f83228c;

    @Override // io.ktor.http.content.OutgoingContent
    public Long a() {
        return Long.valueOf(this.f83227b);
    }

    @Override // io.ktor.http.content.OutgoingContent
    public ContentType b() {
        return this.f83228c;
    }

    @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
    public byte[] e() {
        return this.f83226a;
    }
}
