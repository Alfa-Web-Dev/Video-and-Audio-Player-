package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.DialogFragment;
import androidx.mediarouter.media.MediaRouteSelector;

/* JADX INFO: loaded from: classes2.dex */
public class MediaRouteControllerDialogFragment extends DialogFragment {
    private static final String ARGUMENT_SELECTOR = "selector";
    private Dialog mDialog;
    private MediaRouteSelector mSelector;
    private boolean mUseDynamicGroup;

    public MediaRouteControllerDialogFragment() {
        this.mUseDynamicGroup = false;
        setCancelable(true);
    }

    private void ensureRouteSelector() {
        if (this.mSelector != null) goto L11;
        Bundle r3 = getArguments();
        if (r3 == null) goto L8;
        this.mSelector = MediaRouteSelector.fromBundle(r3.getBundle(ARGUMENT_SELECTOR));
    L8:
        if (this.mSelector != null) goto L12;
        this.mSelector = MediaRouteSelector.EMPTY;
        return;
    L12:
        return;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public MediaRouteSelector getRouteSelector() {
        ensureRouteSelector();
        return this.mSelector;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration r3) {
        super.onConfigurationChanged(r3);
        Dialog r4 = this.mDialog;
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.mUseDynamicGroup == false) goto L8;
        ((MediaRouteDynamicControllerDialog) r4).updateLayout();
        return;
    L8:
        ((MediaRouteControllerDialog) r4).updateLayout();
    }

    @NonNull
    public MediaRouteControllerDialog onCreateControllerDialog(@NonNull Context r3, @Nullable Bundle r4) {
        return new MediaRouteControllerDialog(r3);
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle r3) {
        if (this.mUseDynamicGroup == false) goto L5;
        MediaRouteDynamicControllerDialog r4 = onCreateDynamicControllerDialog(getContext());
        this.mDialog = r4;
        r4.setRouteSelector(this.mSelector);
    L7:
        return this.mDialog;
    L5:
        this.mDialog = onCreateControllerDialog(getContext(), r3);
        goto L7
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public MediaRouteDynamicControllerDialog onCreateDynamicControllerDialog(@NonNull Context r3) {
        return new MediaRouteDynamicControllerDialog(r3);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog r3 = this.mDialog;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.mUseDynamicGroup == true) goto L9;
        ((MediaRouteControllerDialog) r3).clearGroupListAnimation(false);
        return;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setRouteSelector(@NonNull MediaRouteSelector r4) {
        if (r4 == null) goto L15;
        ensureRouteSelector();
        if (this.mSelector.equals(r4) == true) goto L16;
        this.mSelector = r4;
        Bundle r3 = getArguments();
        if (r3 != null) goto L8;
        r3 = new Bundle();
    L8:
        r3.putBundle(ARGUMENT_SELECTOR, r4.asBundle());
        setArguments(r3);
        Dialog r5 = this.mDialog;
        if (r5 != null) goto L11;
        return;
    L11:
        if (this.mUseDynamicGroup == false) goto L18;
        ((MediaRouteDynamicControllerDialog) r5).setRouteSelector(r4);
        return;
    L18:
        return;
    L16:
        return;
    L15:
        throw new IllegalArgumentException("selector must not be null");
    }

    void setUseDynamicGroup(boolean r3) {
        if (this.mDialog != null) goto L7;
        this.mUseDynamicGroup = r3;
        return;
    L7:
        throw new IllegalStateException("This must be called before creating dialog");
    }
}
