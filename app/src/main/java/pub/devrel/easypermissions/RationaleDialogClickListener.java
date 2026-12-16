package pub.devrel.easypermissions;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import java.util.Arrays;
import pub.devrel.easypermissions.helper.PermissionHelper;

/* JADX INFO: loaded from: classes5.dex */
class RationaleDialogClickListener implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f99771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RationaleDialogConfig f99772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EasyPermissions.PermissionCallbacks f99773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EasyPermissions.RationaleCallbacks f99774d;

    RationaleDialogClickListener(RationaleDialogFragmentCompat r3, RationaleDialogConfig r4, EasyPermissions.PermissionCallbacks r5, EasyPermissions.RationaleCallbacks r6) {
        if (r3.getParentFragment() == null) goto L5;
        Object r7 = r3.getParentFragment();
    L6:
        this.f99771a = r7;
        this.f99772b = r4;
        this.f99773c = r5;
        this.f99774d = r6;
        return;
    L5:
        r7 = r3.getActivity();
        goto L6
    }

    private void a() {
        EasyPermissions.PermissionCallbacks r3 = this.f99773c;
        if (r3 == null) goto L6;
        RationaleDialogConfig r4 = this.f99772b;
        r3.onPermissionsDenied(r4.f99778d, Arrays.asList(r4.f99780f));
        return;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface r3, int r4) {
        RationaleDialogConfig r5 = this.f99772b;
        int r6 = r5.f99778d;
        if (r4 != (-1)) goto L21;
        String[] r7 = r5.f99780f;
        EasyPermissions.RationaleCallbacks r8 = this.f99774d;
        if (r8 == null) goto L7;
        r8.b(r6);
    L7:
        Object r9 = this.f99771a;
        if ((r9 instanceof Fragment) == false) goto L12;
        PermissionHelper.f((Fragment) r9).a(r6, r7);
        return;
    L12:
        if ((r9 instanceof android.app.Fragment) == false) goto L16;
        PermissionHelper.e((android.app.Fragment) r9).a(r6, r7);
        return;
    L16:
        if ((r9 instanceof Activity) == false) goto L20;
        PermissionHelper.d((Activity) r9).a(r6, r7);
        return;
    L20:
        throw new RuntimeException("Host must be an Activity or Fragment!");
    L21:
        EasyPermissions.RationaleCallbacks r10 = this.f99774d;
        if (r10 == null) goto L24;
        r10.a(r6);
    L24:
        a();
    }

    RationaleDialogClickListener(RationaleDialogFragment r3, RationaleDialogConfig r4, EasyPermissions.PermissionCallbacks r5, EasyPermissions.RationaleCallbacks r6) {
        if (r3.getParentFragment() == null) goto L5;
        Object r7 = r3.getParentFragment();
    L6:
        this.f99771a = r7;
        this.f99772b = r4;
        this.f99773c = r5;
        this.f99774d = r6;
        return;
    L5:
        r7 = r3.getActivity();
        goto L6
    }
}
