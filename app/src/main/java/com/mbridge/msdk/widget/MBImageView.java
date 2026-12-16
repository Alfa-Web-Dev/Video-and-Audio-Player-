package com.mbridge.msdk.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.same.image.b;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"AppCompatCustomView"})
public class MBImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f58491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58492b;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MBImageView f58493a;

        a(MBImageView r3) {
            this.f58493a = r3;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String r3, String r4) {
            q0.b("mb-widget-imageview", r4 + " load failed:" + r3);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap r3, String r4) {
            this.f58493a.setImageBitmap(r3);
        }
    }

    public MBImageView(Context r3) {
        super(r3);
        this.f58491a = null;
    }

    private void a() {
        if (getContext() == null) goto L6;
        b.a(getContext()).a(this.f58492b, new a(this));
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        Bitmap r4 = this.f58491a;
        if (r4 != null) goto L5;
    L8:
        super.onDraw(r3);
        return;
    L5:
        if (r4.isRecycled() == false) goto L8;
        q0.b("mb-widget-imageview", "onDraw bitmap recycled");
        a();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r3) {
        this.f58491a = r3;
        if (r3 != null) goto L5;
        super.setImageBitmap(r3);
        return;
    L5:
        if (r3.isRecycled() == true) goto L8;
        super.setImageBitmap(r3);
        return;
    L8:
        this.f58491a = null;
        super.setImageBitmap(null);
        q0.b("mb-widget-imageview", "setImageBitmap recycled");
    }

    public void setImageUrl(String r3) {
        this.f58492b = r3;
    }

    public MBImageView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.f58491a = null;
    }

    public MBImageView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f58491a = null;
    }
}
