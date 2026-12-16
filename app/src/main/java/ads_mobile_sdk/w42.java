package ads_mobile_sdk;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.gson.JsonObject;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class w42 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f17372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f17373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f17374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f17375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference f17376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f17377f;

    public w42() {
        this.f17372a = new AtomicBoolean(false);
        this.f17373b = new AtomicBoolean(false);
        this.f17374c = new WeakReference(null);
        this.f17375d = new WeakReference(null);
        this.f17376e = new WeakReference(null);
        this.f17377f = new WeakReference(null);
    }

    public abstract JsonObject a(FrameLayout r3, ImageView.ScaleType r4, LinkedHashMap r5);

    public abstract void a();

    public abstract void a(View r3, int r4);

    public abstract void a(View r3, FrameLayout r4, LinkedHashMap r5, ImageView.ScaleType r6);

    public abstract void a(FrameLayout r3, MotionEvent r4);

    public abstract void a(FrameLayout r3, ImageView.ScaleType r4, Map r5);

    public abstract void a(FrameLayout r3, LinkedHashMap r4);

    public abstract void a(String r3);

    public abstract void a(WeakReference r3, FrameLayout r4, LinkedHashMap r5, View.OnTouchListener r6, View.OnClickListener r7);

    public abstract JsonObject b(FrameLayout r3, ImageView.ScaleType r4, LinkedHashMap r5);

    public abstract void b(FrameLayout r3, ImageView.ScaleType r4, Map r5);

    public abstract void c();

    public abstract boolean d();

    public abstract int e();

    public final WeakReference g() {
        return this.f17374c;
    }

    public final WeakReference h() {
        return this.f17376e;
    }

    public final WeakReference i() {
        return this.f17375d;
    }

    public abstract boolean k();
}
