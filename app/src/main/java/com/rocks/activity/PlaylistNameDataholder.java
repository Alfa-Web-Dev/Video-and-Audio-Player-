package com.rocks.activity;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/rocks/activity/PlaylistNameDataholder;", "", "<init>", "()V", "Ljava/util/ArrayList;", "", "objectList", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/ArrayList;)V", "a", "()Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "mObjectList", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistNameDataholder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PlaylistNameDataholder f60261a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList f60262b;

    static {
        f60261a = new PlaylistNameDataholder();
    }

    private PlaylistNameDataholder() {
    }

    public final ArrayList a() {
        ArrayList r3 = f60262b;
        Intrinsics.e(r3);
        return r3;
    }

    public final void b(ArrayList r3) {
        Intrinsics.h(r3, "objectList");
        f60262b = r3;
    }
}
