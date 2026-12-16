package com.malmstein.fenster.cromecast;

import android.content.Context;
import android.os.Bundle;
import androidx.mediarouter.app.MediaRouteChooserDialog;
import androidx.mediarouter.app.MediaRouteChooserDialogFragment;
import com.malmstein.fenster.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/malmstein/fenster/cromecast/ThemeableMediaRouterChooserDialogFragment;", "Landroidx/mediarouter/app/MediaRouteChooserDialogFragment;", "<init>", "()V", "onCreateChooserDialog", "Landroidx/mediarouter/app/MediaRouteChooserDialog;", "context", "Landroid/content/Context;", "savedInstanceState", "Landroid/os/Bundle;", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeableMediaRouterChooserDialogFragment extends MediaRouteChooserDialogFragment {
    public ThemeableMediaRouterChooserDialogFragment() {
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialogFragment
    public MediaRouteChooserDialog onCreateChooserDialog(Context r3, Bundle r4) {
        Intrinsics.h(r3, "context");
        return new MediaRouteChooserDialog(r3, R.style.CastChooserDialogTheme);
    }
}
