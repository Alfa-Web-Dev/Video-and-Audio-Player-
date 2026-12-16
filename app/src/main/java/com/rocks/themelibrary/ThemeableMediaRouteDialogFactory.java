package com.rocks.themelibrary;

import androidx.mediarouter.app.MediaRouteControllerDialogFragment;
import androidx.mediarouter.app.MediaRouteDialogFactory;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/rocks/themelibrary/ThemeableMediaRouteDialogFactory;", "Landroidx/mediarouter/app/MediaRouteDialogFactory;", "Lcom/rocks/themelibrary/CastListener;", "mCastListener", "", "isFromPlayer", "<init>", "(Lcom/rocks/themelibrary/CastListener;Z)V", "Landroidx/mediarouter/app/MediaRouteControllerDialogFragment;", "onCreateControllerDialogFragment", "()Landroidx/mediarouter/app/MediaRouteControllerDialogFragment;", "a", "Lcom/rocks/themelibrary/CastListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeableMediaRouteDialogFactory extends MediaRouteDialogFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CastListener f75185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f75186b;

    public ThemeableMediaRouteDialogFactory(CastListener r3, boolean r4) {
        this.f75185a = r3;
        this.f75186b = r4;
    }

    @Override // androidx.mediarouter.app.MediaRouteDialogFactory
    public MediaRouteControllerDialogFragment onCreateControllerDialogFragment() {
        return new ThemeableMediaRouteControllerDialogFragment(this.f75185a, this.f75186b);
    }
}
