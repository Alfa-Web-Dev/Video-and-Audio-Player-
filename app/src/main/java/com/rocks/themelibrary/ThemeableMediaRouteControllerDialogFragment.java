package com.rocks.themelibrary;

import android.content.Context;
import android.os.Bundle;
import androidx.mediarouter.app.MediaRouteControllerDialog;
import androidx.mediarouter.app.MediaRouteControllerDialogFragment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/rocks/themelibrary/ThemeableMediaRouteControllerDialogFragment;", "Landroidx/mediarouter/app/MediaRouteControllerDialogFragment;", "Lcom/rocks/themelibrary/CastListener;", "mCastListener", "", "isFromPlayer", "<init>", "(Lcom/rocks/themelibrary/CastListener;Z)V", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/mediarouter/app/MediaRouteControllerDialog;", "onCreateControllerDialog", "(Landroid/content/Context;Landroid/os/Bundle;)Landroidx/mediarouter/app/MediaRouteControllerDialog;", "a", "Lcom/rocks/themelibrary/CastListener;", "getMCastListener", "()Lcom/rocks/themelibrary/CastListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeableMediaRouteControllerDialogFragment extends MediaRouteControllerDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CastListener f75183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f75184b;

    public ThemeableMediaRouteControllerDialogFragment(CastListener r3, boolean r4) {
        this.f75183a = r3;
        this.f75184b = r4;
    }

    @Override // androidx.mediarouter.app.MediaRouteControllerDialogFragment
    public MediaRouteControllerDialog onCreateControllerDialog(Context r3, Bundle r4) {
        Intrinsics.h(r3, "context");
        return new CastControllerDialog(r3, this.f75183a, this.f75184b);
    }
}
