package ads_mobile_sdk;

import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ch2 {
    public static JSONObject a() {
        JSONObject r3 = new JSONObject();
        yh2.a(r3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        yh2.a(r3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        yh2.a(r3, "os", "Android");
        return r3;
    }
}
