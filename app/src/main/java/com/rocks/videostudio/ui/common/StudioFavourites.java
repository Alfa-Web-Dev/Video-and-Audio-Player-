package com.rocks.videostudio.ui.common;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0014\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0016\u0010\u0015R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R0\u0010\u001c\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0019j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/rocks/videostudio/ui/common/StudioFavourites;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "d", "(Landroid/content/Context;)Ljava/util/List;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "id", "", "c", "(Landroid/content/Context;Ljava/lang/String;)Z", "f", "Lkotlin/Function0;", "", CmcdData.STREAM_TYPE_LIVE, "a", "(Lkotlin/jvm/functions/Function0;)V", "e", "Ljava/util/List;", "cache", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "listeners", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class StudioFavourites {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StudioFavourites f77404a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f77405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LinkedHashSet f77406c = null;

    static {
        f77404a = new StudioFavourites();
        f77406c = new LinkedHashSet();
    }

    private StudioFavourites() {
    }

    private final List d(Context r6) {
        List r3 = f77405b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        ArrayList r4 = new ArrayList();
        int r5 = 0;
        JSONArray r7 = new JSONArray(r6.getApplicationContext().getSharedPreferences("video_studio_prefs", 0).getString("favourites", "[]"));     // Catch: Exception -> L17
        int r8 = r7.length();     // Catch: Exception -> L17
    L7:
        if (r5 >= r8) goto L15;
        String r9 = r7.optString(r5);     // Catch: Exception -> L17
        Intrinsics.e(r9);     // Catch: Exception -> L17
        if (r9.length() > 0) goto L12;
        r9 = null;
    L12:
        if (r9 == null) goto L14;
        r4.add(r9);     // Catch: Exception -> L17
    L14:
        r5 = r5 + 1;
    L15:
        f77405b = r4;
        return r4;
    }

    public final void a(Function0 r3) {
        Intrinsics.h(r3, CmcdData.STREAM_TYPE_LIVE);
        f77406c.add(r3);
    }

    public final List b(Context r3) {
        Intrinsics.h(r3, "context");
        return new ArrayList(d(r3));
    }

    public final boolean c(Context r3, String r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "id");
        return d(r3).contains(r4);
    }

    public final void e(Function0 r3) {
        Intrinsics.h(r3, CmcdData.STREAM_TYPE_LIVE);
        f77406c.remove(r3);
    }

    public final boolean f(Context r4, String r5) {
        Intrinsics.h(r4, "context");
        Intrinsics.h(r5, "id");
        List r3 = d(r4);
        if (r3.remove(r5) == false) goto L5;
        boolean r6 = false;
    L6:
        r4.getApplicationContext().getSharedPreferences("video_studio_prefs", 0).edit().putString("favourites", new JSONArray(r3).toString()).apply();
        Iterator r7 = new ArrayList(f77406c).iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        ((Function0) r7.next()).invoke();
        goto L8
    L10:
        return r6;
    L5:
        r3.add(0, r5);
        r6 = true;
        goto L6
    }
}
