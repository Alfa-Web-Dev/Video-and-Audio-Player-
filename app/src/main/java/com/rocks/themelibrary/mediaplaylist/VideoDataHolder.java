package com.rocks.themelibrary.mediaplaylist;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/rocks/themelibrary/mediaplaylist/VideoDataHolder;", "", "<init>", "(Ljava/lang/String;I)V", "a", "Companion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum VideoDataHolder extends Enum<VideoDataHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f76290a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final VideoDataHolder f76291b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ VideoDataHolder[] f76292c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f76293d = null;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/themelibrary/mediaplaylist/VideoDataHolder$Companion;", "", "<init>", "()V", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f76291b = new VideoDataHolder("INSTANCE", 0);
        VideoDataHolder[] r3 = d();
        f76292c = r3;
        f76293d = EnumEntriesKt.a(r3);
        f76290a = new Companion(null);
    }

    private VideoDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ VideoDataHolder[] d() {
        return new VideoDataHolder[]{f76291b};
    }

    public static VideoDataHolder valueOf(String r3) {
        return (VideoDataHolder) Enum.valueOf(VideoDataHolder.class, r3);
    }

    public static VideoDataHolder[] values() {
        return (VideoDataHolder[]) f76292c.clone();
    }
}
