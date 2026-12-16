package ads_mobile_sdk;

import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes.dex */
public final class az0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ az0 f811a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonObject f812b = null;

    static {
        Double r3 = Double.valueOf(0.5d);
        f811a = new az0();
        JsonObject r4 = new JsonObject();
        int r5 = Build.VERSION.SDK_INT;
        if (r5 < 30) goto L11;
        r4.addProperty("4", 1);
        r4.addProperty(CampaignEx.CLICKMODE_ON, 1);
        r4.addProperty("6", r3);
        r4.addProperty("9", r3);
        r4.addProperty("0", 0);
        r4.addProperty("2", 0);
        r4.addProperty(ExifInterface.GPS_MEASUREMENT_3D, 0);
        r4.addProperty("7", 0);
        r4.addProperty("12", -1);
        r4.addProperty("1", -1);
        if (r5 < 33) goto L7;
        r4.addProperty("14", -1);
    L7:
        r4.addProperty("13", -1);
        if (r5 < 35) goto L10;
        r4.addProperty("15", -1);
        r4.addProperty("16", -1);
    L10:
        r4.addProperty("8", -1);
        r4.addProperty("10", -1);
        r4.addProperty("11", -1);
    L11:
        f812b = r4;
    }

    public az0() {
    }
}
