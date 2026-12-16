package marabillas.loremar.lmvideodownloader.browsing_feature;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes7.dex */
public class TouchableWebView extends WebView implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f94333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f94334b;

    public TouchableWebView(Context r3) {
        super(r3);
        setOnTouchListener(this);
    }

    public float getClickX() {
        return this.f94333a;
    }

    public float getClickY() {
        return this.f94334b;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        if (r4.getAction() != 0) goto L7;
        this.f94333a = r4.getX();
        this.f94334b = r4.getY();
        return false;
    L7:
        return false;
    }
}
