package pub.devrel.easypermissions.helper;

import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
class FrameworkFragmentPermissionHelper extends BaseFrameworkPermissionsHelper<Fragment> {
    public FrameworkFragmentPermissionHelper(Fragment r3) {
        super(r3);
    }

    @Override // pub.devrel.easypermissions.helper.PermissionHelper
    public void a(int r3, String... r4) {
        ((Fragment) c()).requestPermissions(r4, r3);
    }

    @Override // pub.devrel.easypermissions.helper.PermissionHelper
    public Context b() {
        return ((Fragment) c()).getActivity();
    }

    @Override // pub.devrel.easypermissions.helper.PermissionHelper
    public boolean j(String r3) {
        return ((Fragment) c()).shouldShowRequestPermissionRationale(r3);
    }

    @Override // pub.devrel.easypermissions.helper.BaseFrameworkPermissionsHelper
    public FragmentManager m() {
        return ((Fragment) c()).getChildFragmentManager();
    }
}
