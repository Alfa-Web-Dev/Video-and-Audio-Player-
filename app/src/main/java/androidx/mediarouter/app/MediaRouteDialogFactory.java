package androidx.mediarouter.app;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class MediaRouteDialogFactory {
    private static final MediaRouteDialogFactory sDefault = null;

    static {
        sDefault = new MediaRouteDialogFactory();
    }

    public MediaRouteDialogFactory() {
    }

    @NonNull
    public static MediaRouteDialogFactory getDefault() {
        return sDefault;
    }

    @NonNull
    public MediaRouteChooserDialogFragment onCreateChooserDialogFragment() {
        return new MediaRouteChooserDialogFragment();
    }

    @NonNull
    public MediaRouteControllerDialogFragment onCreateControllerDialogFragment() {
        return new MediaRouteControllerDialogFragment();
    }
}
