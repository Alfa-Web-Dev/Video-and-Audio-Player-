package com.rocks.utils;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/rocks/utils/LyricsDbHolder;", "", "<init>", "(Ljava/lang/String;I)V", "Ljava/util/HashMap;", "", "", "a", "Ljava/util/HashMap;", "mObjectList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum LyricsDbHolder extends Enum<LyricsDbHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f76772b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LyricsDbHolder f76773c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ LyricsDbHolder[] f76774d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f76775e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f76776a;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Rz\u0010\u000e\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u00072.\u0010\b\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u00078F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/rocks/utils/LyricsDbHolder$Companion;", "", "<init>", "()V", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "objectList", "a", "()Ljava/util/HashMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/HashMap;)V", "getData$annotations", "data", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final HashMap a() {
            LyricsDbHolder r3 = LyricsDbHolder.f76773c;
            if (r3.f76776a != null) goto L6;
            r3.f76776a = new HashMap();
        L6:
            return r3.f76776a;
        }

        public final void b(HashMap r3) {
            LyricsDbHolder.f76773c.f76776a = r3;
        }

        private Companion() {
        }
    }

    static {
        f76773c = new LyricsDbHolder("INSTANCE", 0);
        LyricsDbHolder[] r3 = d();
        f76774d = r3;
        f76775e = EnumEntriesKt.a(r3);
        f76772b = new Companion(null);
    }

    private LyricsDbHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ LyricsDbHolder[] d() {
        return new LyricsDbHolder[]{f76773c};
    }

    public static LyricsDbHolder valueOf(String r3) {
        return (LyricsDbHolder) Enum.valueOf(LyricsDbHolder.class, r3);
    }

    public static LyricsDbHolder[] values() {
        return (LyricsDbHolder[]) f76774d.clone();
    }
}
