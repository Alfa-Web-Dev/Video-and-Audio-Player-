package com.github.kittinunf.fuel.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00062\u00020\u0001:\u0001\u000fJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/github/kittinunf/fuel/core/DataPart;", "", "Ljava/io/InputStream;", "d", "()Ljava/io/InputStream;", "", "a", "()Ljava/lang/String;", "contentDisposition", "c", DataTypes.OBJ_CONTENT_TYPE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Long;", "contentLength", "Companion", "Lcom/github/kittinunf/fuel/core/InlineDataPart;", "Lcom/github/kittinunf/fuel/core/FileDataPart;", "Lcom/github/kittinunf/fuel/core/BlobDataPart;", "fuel"}, k = 1, mv = {1, 4, 0})
public abstract class DataPart {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f32167a = null;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/github/kittinunf/fuel/core/DataPart$Companion;", "", "()V", "GENERIC_BYTE_CONTENT", "", "GENERIC_CONTENT", "fuel"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }
    }

    static {
        f32167a = new Companion(null);
    }

    public abstract String a();

    public abstract Long b();

    public abstract String c();

    public abstract InputStream d();
}
