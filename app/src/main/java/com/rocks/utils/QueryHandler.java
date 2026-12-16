package com.rocks.utils;

import android.app.Activity;
import android.content.AsyncQueryHandler;
import android.content.ComponentCallbacks2;
import android.database.Cursor;
import android.net.Uri;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0013J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/rocks/utils/QueryHandler;", "Landroid/content/AsyncQueryHandler;", "", BidResponsed.KEY_TOKEN, "", "cookie", "Landroid/database/Cursor;", "cursor", "", "onQueryComplete", "(ILjava/lang/Object;Landroid/database/Cursor;)V", "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "getContext", "()Landroid/app/Activity;", "setContext", "(Landroid/app/Activity;)V", "context", "QueryArgs", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QueryHandler extends AsyncQueryHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f76805a;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0080\u0004\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R$\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0003\u0010\u0014\"\u0004\b\u001b\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/rocks/utils/QueryHandler$QueryArgs;", "", "Landroid/net/Uri;", "a", "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "uri", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/String;", "()[Ljava/lang/String;", "setProjection", "([Ljava/lang/String;)V", "projection", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "setSelection", "(Ljava/lang/String;)V", "selection", "d", "setSelectionArgs", "selectionArgs", "setOrderBy", "orderBy", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class QueryArgs {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f76806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f76807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f76808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String[] f76809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f76810e;

        public final String a() {
            return this.f76810e;
        }

        public final String[] b() {
            return this.f76807b;
        }

        public final String c() {
            return this.f76808c;
        }

        public final String[] d() {
            return this.f76809d;
        }

        public final Uri e() {
            return this.f76806a;
        }
    }

    @Override // android.content.AsyncQueryHandler
    protected void onQueryComplete(int r9, Object r10, Cursor r11) {
        ComponentCallbacks2 r3 = this.f76805a;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.rocks.utils.IQueryHandler");
        IQueryHandler r4 = (IQueryHandler) r3;
        if (r10 == null) goto L5;
        boolean r5 = true;
    L6:
        r4.a(r11, r5);
        if (r9 != 0) goto L14;
        if (r10 == null) goto L15;
        if (r11 != null) goto L11;
        return;
    L11:
        if (r11.getCount() < 100) goto L17;
        QueryArgs r12 = (QueryArgs) r10;
        startQuery(1, this.f76805a, r12.e(), r12.b(), r12.c(), r12.d(), r12.a());
        return;
    L17:
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r5 = false;
        goto L6
    }
}
