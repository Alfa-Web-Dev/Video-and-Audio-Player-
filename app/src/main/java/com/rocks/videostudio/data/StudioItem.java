package com.rocks.videostudio.data;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.videostudio.engine.VideoTemplate;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\u0018\u0000 12\u00020\u0001:\u00014Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b%\u0010(R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0011\u0010/\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0011\u00100\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b-\u0010,R\u0011\u00102\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b1\u0010,R\u0011\u00103\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b)\u0010,¨\u00065"}, d2 = {"Lcom/rocks/videostudio/data/StudioItem;", "", "", "id", "Lcom/rocks/videostudio/data/ItemType;", "type", "name", "categoryId", "", "order", "", "badges", "thumbUrl", "previewUrl", "Lcom/rocks/videostudio/engine/VideoTemplate;", "template", "", "premium", "bannerUrl", "<init>", "(Ljava/lang/String;Lcom/rocks/videostudio/data/ItemType;Ljava/lang/String;Ljava/lang/String;ILjava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/rocks/videostudio/engine/VideoTemplate;ZLjava/lang/String;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/rocks/videostudio/data/ItemType;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/rocks/videostudio/data/ItemType;", "d", "e", "I", "()I", "f", "Ljava/util/Set;", "getBadges", "()Ljava/util/Set;", "g", CmcdData.STREAMING_FORMAT_HLS, "Lcom/rocks/videostudio/engine/VideoTemplate;", "()Lcom/rocks/videostudio/engine/VideoTemplate;", "j", "Z", "getPremium", "()Z", CampaignEx.JSON_KEY_AD_K, CmcdData.OBJECT_TYPE_MANIFEST, "isTrending", "isNew", CmcdData.STREAM_TYPE_LIVE, "isPhoto", "isMixed", "Companion", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudioItem {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Companion f77235l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ItemType f77237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f77238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f77239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f77240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f77241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f77242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f77243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final VideoTemplate f77244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f77245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f77246k;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/rocks/videostudio/data/StudioItem$Companion;", "", "<init>", "()V", "BADGE_TRENDING", "", "BADGE_NEW", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f77235l = new Companion(null);
    }

    public StudioItem(String r3, ItemType r4, String r5, String r6, int r7, Set r8, String r9, String r10, VideoTemplate r11, boolean r12, String r13) {
        Intrinsics.h(r3, "id");
        Intrinsics.h(r4, "type");
        Intrinsics.h(r5, "name");
        Intrinsics.h(r6, "categoryId");
        Intrinsics.h(r8, "badges");
        Intrinsics.h(r11, "template");
        this.f77236a = r3;
        this.f77237b = r4;
        this.f77238c = r5;
        this.f77239d = r6;
        this.f77240e = r7;
        this.f77241f = r8;
        this.f77242g = r9;
        this.f77243h = r10;
        this.f77244i = r11;
        this.f77245j = r12;
        this.f77246k = r13;
    }

    public final String a() {
        return this.f77246k;
    }

    public final String b() {
        return this.f77239d;
    }

    public final String c() {
        return this.f77236a;
    }

    public final String d() {
        return this.f77238c;
    }

    public final int e() {
        return this.f77240e;
    }

    public final String f() {
        return this.f77243h;
    }

    public final VideoTemplate g() {
        return this.f77244i;
    }

    public final String h() {
        return this.f77242g;
    }

    public final ItemType i() {
        return this.f77237b;
    }

    public final boolean j() {
        return this.f77244i.isMixed();
    }

    public final boolean k() {
        return this.f77241f.contains("new");
    }

    public final boolean l() {
        return this.f77244i.isPhoto();
    }

    public final boolean m() {
        return this.f77241f.contains("trending");
    }
}
