package com.rocks.video.downloader.extractKit;

import com.google.android.gms.cast.HlsSegmentFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import tv.danmaku.ijk.media.player.misc.IjkMediaFormat;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/video/downloader/extractKit/MimeType;", "", "a", "Companion", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MimeType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f76821a = null;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/rocks/video/downloader/extractKit/MimeType$Companion;", "", "<init>", "()V", "", "codec", "defaultCodec", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "VIDEO_MP4", "Ljava/lang/String;", "VIDEO_WEBM", "AUDIO_MP4", "AUDIO_WEBM", "IMAGE_JPEG", "APPLICATION_X_MPEG_URL", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static /* synthetic */ String b(Companion r3, String r4, String r5, int r6, Object r7) {
            if ((r6 & 2) == 0) goto L6;
            r5 = "";
        L6:
            return r3.a(r4, r5);
        }

        public final String a(String r6, String r7) {
            Intrinsics.h(r6, "codec");
            Intrinsics.h(r7, "defaultCodec");
            if (StringsKt.e0(r6, "mp4a", true) == false) goto L5;
            return "audio/mp4";
        L5:
            if (StringsKt.g0(r6, HlsSegmentFormat.MP3, false, 2, null) == false) goto L8;
            return "audio/mp4";
        L8:
            if (StringsKt.e0(r6, "opus", true) == false) goto L12;
            return "audio/webm";
        L12:
            if (StringsKt.e0(r6, "avc", true) == false) goto L14;
            return "video/mp4";
        L14:
            if (StringsKt.g0(r6, "mp4", false, 2, null) == false) goto L16;
            return "video/mp4";
        L16:
            if (StringsKt.g0(r6, IjkMediaFormat.CODEC_NAME_H264, false, 2, null) == false) goto L19;
            return "video/mp4";
        L19:
            if (StringsKt.e0(r6, "vp8", true) == false) goto L21;
            return "video/webm";
        L21:
            if (StringsKt.e0(r6, "vp9", true) == true) goto L31;
            System.out.println("Unable to find mimetype from codec " + r6);
            return r7;
        L31:
            return "video/webm";
        }

        private Companion() {
        }
    }

    static {
        f76821a = new Companion(null);
    }
}
