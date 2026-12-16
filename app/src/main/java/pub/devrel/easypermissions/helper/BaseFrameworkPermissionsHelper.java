package pub.devrel.easypermissions.helper;

import android.app.FragmentManager;
import android.util.Log;
import pub.devrel.easypermissions.RationaleDialogFragment;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseFrameworkPermissionsHelper<T> extends PermissionHelper<T> {
    public BaseFrameworkPermissionsHelper(Object r3) {
        super(r3);
    }

    @Override // pub.devrel.easypermissions.helper.PermissionHelper
    public void k(String r9, String r10, String r11, int r12, int r13, String... r14) {
        FragmentManager r3 = m();
        if ((r3.findFragmentByTag("RationaleDialogFragment") instanceof RationaleDialogFragment) == false) goto L6;
        Log.d("BFPermissionsHelper", "Found existing fragment, not showing rationale.");
        return;
    L6:
        RationaleDialogFragment.a(r10, r11, r9, r12, r13, r14).b(r3, "RationaleDialogFragment");
    }

    public abstract FragmentManager m();
}
