package com.rocks.themelibrary.crosspromotion.retrofit;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Lcom/rocks/themelibrary/crosspromotion/retrofit/GetAppData;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", TypedValues.AttributesType.S_TARGET, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Ljava/lang/String;)Z", "Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse;", "model", "Ljava/util/ArrayList;", "Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse$AppInfoData;", "Lkotlin/collections/ArrayList;", "a", "(Lcom/rocks/themelibrary/crosspromotion/retrofit/AppDataResponse;)Ljava/util/ArrayList;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class GetAppData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f75444a;

    public GetAppData(Context r3) {
        Intrinsics.h(r3, "context");
        this.f75444a = r3;
    }

    private final boolean b(Context r4, String r5) {
        List<ApplicationInfo> r6 = r4.getPackageManager().getInstalledApplications(0);     // Catch: Exception -> L14
        Intrinsics.g(r6, "getInstalledApplications(...)");     // Catch: Exception -> L14
        Iterator<T> r7 = r6.iterator();     // Catch: Exception -> L14
    L5:
        if (r7.hasNext() == false) goto L9;
        Object r3 = r7.next();     // Catch: Exception -> L14
        if (Intrinsics.c(((ApplicationInfo) r3).packageName, r5) == false) goto L5;
    L10:
        if (r3 == null) goto L13;
        return true;
    L9:
        r3 = null;
    L13:
        return false;
    }

    public final ArrayList a(AppDataResponse r5) {
        Intrinsics.h(r5, "model");
        List r6 = r5.d();
        ArrayList r3 = new ArrayList();
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L12;
        AppDataResponse.AppInfoData r4 = (AppDataResponse.AppInfoData) r7.next();
        String r8 = r4.f();
        if (r8 == null) goto L8;
        Boolean r9 = Boolean.valueOf(b(this.f75444a, r8));
    L9:
        Intrinsics.e(r9);
        if (r9.booleanValue() == true) goto L4;
        r3.add(r4);
        goto L4
    L8:
        r9 = null;
        goto L9
    L12:
        AppDataHolder.f75437b.b(r3);
        return r3;
    }
}
