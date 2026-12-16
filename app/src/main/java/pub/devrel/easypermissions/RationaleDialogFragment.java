package pub.devrel.easypermissions;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RationaleDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EasyPermissions.PermissionCallbacks f99781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EasyPermissions.RationaleCallbacks f99782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f99783c;

    public RationaleDialogFragment() {
        this.f99783c = false;
    }

    public static RationaleDialogFragment a(String r8, String r9, String r10, int r11, int r12, String[] r13) {
        RationaleDialogFragment r3 = new RationaleDialogFragment();
        r3.setArguments(new RationaleDialogConfig(r8, r9, r10, r11, r12, r13).c());
        return r3;
    }

    public void b(FragmentManager r3, String r4) {
        if (Build.VERSION.SDK_INT < 26) goto L8;
        if (a.a(r3) == false) goto L8;
        return;
    L8:
        if (this.f99783c == false) goto L10;
        return;
    L10:
        show(r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context r3) {
        super.onAttach(r3);
        if (getParentFragment() == null) goto L11;
        if ((getParentFragment() instanceof EasyPermissions.PermissionCallbacks) == false) goto L8;
        this.f99781a = (EasyPermissions.PermissionCallbacks) getParentFragment();
    L8:
        if ((getParentFragment() instanceof EasyPermissions.RationaleCallbacks) == false) goto L11;
        this.f99782b = (EasyPermissions.RationaleCallbacks) getParentFragment();
    L11:
        if ((r3 instanceof EasyPermissions.PermissionCallbacks) == false) goto L14;
        this.f99781a = (EasyPermissions.PermissionCallbacks) r3;
    L14:
        if ((r3 instanceof EasyPermissions.RationaleCallbacks) == false) goto L17;
        this.f99782b = (EasyPermissions.RationaleCallbacks) r3;
        return;
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle r4) {
        setCancelable(false);
        RationaleDialogConfig r5 = new RationaleDialogConfig(getArguments());
        RationaleDialogClickListener r3 = new RationaleDialogClickListener(this, r5, this.f99781a, this.f99782b);
        return r5.a(getActivity(), r3);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f99781a = null;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle r3) {
        this.f99783c = true;
        super.onSaveInstanceState(r3);
    }
}
