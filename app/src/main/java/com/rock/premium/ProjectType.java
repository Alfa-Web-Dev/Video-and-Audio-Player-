package com.rock.premium;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/rock/premium/ProjectType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "premium_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ProjectType extends Enum<ProjectType> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ProjectType f59803b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ProjectType f59804c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ ProjectType[] f59805d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f59806e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59807a;

    static {
        f59803b = new ProjectType("VIDEO_PLAYER", 0, "Video Player");
        f59804c = new ProjectType("FILE_MANGER", 1, "File Manager");
        ProjectType[] r3 = d();
        f59805d = r3;
        f59806e = EnumEntriesKt.a(r3);
    }

    private ProjectType(String r3, int r4, String r5) {
        super(r3, r4);
        this.f59807a = r5;
    }

    private static final /* synthetic */ ProjectType[] d() {
        return new ProjectType[]{f59803b, f59804c};
    }

    public static ProjectType valueOf(String r3) {
        return (ProjectType) Enum.valueOf(ProjectType.class, r3);
    }

    public static ProjectType[] values() {
        return (ProjectType[]) f59805d.clone();
    }
}
