package com.rocks.music.chromecast.photos;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/rocks/music/chromecast/photos/PhotoDataHolder;", "", "<init>", "(Ljava/lang/String;I)V", "", "a", "I", CmcdData.STREAMING_FORMAT_HLS, "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)V", "currentPhotoItem", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum PhotoDataHolder extends Enum<PhotoDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f62316b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PhotoDataHolder f62317c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ PhotoDataHolder[] f62318d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f62319e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f62320a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/music/chromecast/photos/PhotoDataHolder$Companion;", "", "<init>", "()V", "", "objectList", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "a", "()I", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final int a() {
            return PhotoDataHolder.f62317c.h();
        }

        public final void b(int r3) {
            PhotoDataHolder.f62317c.i(r3);
        }

        private Companion() {
        }
    }

    static {
        f62317c = new PhotoDataHolder("INSTANCE", 0);
        PhotoDataHolder[] r3 = d();
        f62318d = r3;
        f62319e = EnumEntriesKt.a(r3);
        f62316b = new Companion(null);
    }

    private PhotoDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ PhotoDataHolder[] d() {
        return new PhotoDataHolder[]{f62317c};
    }

    public static PhotoDataHolder valueOf(String r3) {
        return (PhotoDataHolder) Enum.valueOf(PhotoDataHolder.class, r3);
    }

    public static PhotoDataHolder[] values() {
        return (PhotoDataHolder[]) f62318d.clone();
    }

    public final int h() {
        return this.f62320a;
    }

    public final void i(int r3) {
        this.f62320a = r3;
    }
}
