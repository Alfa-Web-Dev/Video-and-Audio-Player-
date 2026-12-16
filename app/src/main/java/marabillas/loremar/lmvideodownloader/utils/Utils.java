package marabillas.loremar.lmvideodownloader.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.DividerItemDecoration;
import com.rocks.themelibrary.ThemeUtils;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509TrustManager;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public final class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f96049a = "https://www.instagram.com/reel/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f96050b = "https://www.instagram.com/tv/";

    /* JADX INFO: renamed from: marabillas.loremar.lmvideodownloader.utils.Utils$1, reason: invalid class name */
    class AnonymousClass1 implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] r3, String r4) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] r3, String r4) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    /* JADX INFO: renamed from: marabillas.loremar.lmvideodownloader.utils.Utils$2, reason: invalid class name */
    class AnonymousClass2 implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String r3, SSLSession r4) {
            return true;
        }
    }

    static {
    }

    public static /* synthetic */ void a(DialogInterface r3, int r4) {
        r3.dismiss();
    }

    public static /* synthetic */ void b(View.OnClickListener r3, DialogInterface r4, int r5) {
        r3.onClick(null);
    }

    public static DividerItemDecoration c(final Context r3) {
        final int r4 = 1;
        DividerItemDecoration r5 = new AnonymousClass3(r3, r4, r3);
        r5.setDrawable(r3.getResources().getDrawable(R.drawable.greydivider));
        return r5;
    }

    public static String d(long r13) {
        TimeUnit r3 = TimeUnit.MILLISECONDS;
        long r4 = r3.toHours(r13);
        long r5 = TimeUnit.HOURS.toMinutes(r4);
        long r6 = r3.toMinutes(r13);
        long r7 = r6 - r5;
        long r8 = TimeUnit.MINUTES.toSeconds(r6);
        long r14 = r3.toSeconds(r13);
        long r9 = r14 - r8;
        if (r4 <= 0) goto L7;
        return r4 + "h " + r7 + "m " + r9 + CmcdData.STREAMING_FORMAT_SS;
    L7:
        if (r6 <= 0) goto L11;
        return r6 + "m " + r9 + CmcdData.STREAMING_FORMAT_SS;
    L11:
        return r14 + CmcdData.STREAMING_FORMAT_SS;
    }

    public static void e(Activity r3, IBinder r4) {
        if (ThemeUtils.W(r3) == false) goto L9;
        InputMethodManager r5 = (InputMethodManager) r3.getSystemService("input_method");
        if (r5 == null) goto L10;
        if (r4 == null) goto L11;
        r5.hideSoftInputFromWindow(r4, 0);
        return;
    L11:
        return;
    L10:
        return;
    }

    public static boolean f(Class r3, Context r4) {
        if (r4 == null) goto L12;
        ActivityManager r5 = (ActivityManager) r4.getSystemService("activity");
        if (r5 == null) goto L17;
        Iterator<ActivityManager.RunningServiceInfo> r6 = r5.getRunningServices(Integer.MAX_VALUE).iterator();
    L7:
        if (r6.hasNext() == false) goto L18;
        ActivityManager.RunningServiceInfo r7 = r6.next();
        if (r3.getName().equals(r7.service.getClassName()) == false) goto L7;
        return true;
    L18:
        return false;
    L17:
        return false;
    L12:
        return false;
    }

    public static void g(Context r3, String r4, final View.OnClickListener r5) {
        AlertDialog.Builder r6 = new AlertDialog.Builder(r3, com.rocks.themelibrary.R.style.CustomAlertDialogTheme);
        r6.setMessage(r4);
        r6.setPositiveButton(com.rocks.themelibrary.R.string.yes_lowercase, new a(r5));
        r6.setNegativeButton(com.rocks.themelibrary.R.string.no1, new b());
        r6.create().show();
    }
}
