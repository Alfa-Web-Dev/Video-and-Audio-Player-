package pub.devrel.easypermissions.helper;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import androidx.core.app.ActivityCompat;

/* JADX INFO: loaded from: classes6.dex */
class ActivityPermissionHelper extends BaseFrameworkPermissionsHelper<Activity> {
    public ActivityPermissionHelper(Activity r3) {
        super(r3);
    }

    @Override // pub.devrel.easypermissions.helper.PermissionHelper
    public void a(int r3, String... r4) {
        ActivityCompat.requestPermissions((Activity) c(), r4, r3);
    }

    @Override // pub.devrel.easypermissions.helper.PermissionHelper
    public Context b() {
        return (Context) c();
    }

    @Override // pub.devrel.easypermissions.helper.PermissionHelper
    public boolean j(String r3) {
        return ActivityCompat.shouldShowRequestPermissionRationale((Activity) c(), r3);
    }

    @Override // pub.devrel.easypermissions.helper.BaseFrameworkPermissionsHelper
    public FragmentManager m() {
        return ((Activity) c()).getFragmentManager();
    }
}
