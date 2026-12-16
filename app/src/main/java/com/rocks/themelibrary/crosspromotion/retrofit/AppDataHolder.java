package com.rocks.themelibrary.crosspromotion.retrofit;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataHolder;", "", "<init>", "(Ljava/lang/String;I)V", "Ljava/util/ArrayList;", "Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mFinalList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AppDataHolder extends Enum<AppDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f75437b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AppDataHolder f75438c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AppDataHolder[] f75439d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f75440e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f75441a;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003RL\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataHolder$Companion;", "", "<init>", "()V", "Ljava/util/ArrayList;", "Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;", "Lkotlin/collections/ArrayList;", "objectList", "a", "()Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/ArrayList;)V", "finalDataList", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final ArrayList a() {
            return AppDataHolder.f(AppDataHolder.f75438c);
        }

        public final void b(ArrayList r3) {
            AppDataHolder.h(AppDataHolder.f75438c, r3);
        }

        private Companion() {
        }
    }

    static {
        f75438c = new AppDataHolder("INSTANCE", 0);
        AppDataHolder[] r3 = d();
        f75439d = r3;
        f75440e = EnumEntriesKt.a(r3);
        f75437b = new Companion(null);
    }

    private AppDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ AppDataHolder[] d() {
        return new AppDataHolder[]{f75438c};
    }

    public static final /* synthetic */ ArrayList f(AppDataHolder r3) {
        return r3.f75441a;
    }

    public static final /* synthetic */ void h(AppDataHolder r3, ArrayList r4) {
        r3.f75441a = r4;
    }

    public static AppDataHolder valueOf(String r3) {
        return (AppDataHolder) Enum.valueOf(AppDataHolder.class, r3);
    }

    public static AppDataHolder[] values() {
        return (AppDataHolder[]) f75439d.clone();
    }
}
