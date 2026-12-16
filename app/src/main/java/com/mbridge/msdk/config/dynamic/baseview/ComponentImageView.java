package com.mbridge.msdk.config.dynamic.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.mbridge.msdk.config.dynamic.baseview.cusview.XMLView;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ComponentImageView extends ImageView implements com.mbridge.msdk.config.dynamic.baseview.inter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52522b;
    public XMLView xmlView;

    public ComponentImageView(Context r3, AttributeSet r4) {
        super(r3);
    }

    public static /* synthetic */ void a(ComponentImageView r3, View r4) {
        r3.a(r4);
    }

    private void setEffectImage(Bitmap r6) {
        String[] r3 = this.f52521a.split("\\|");
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L14;
        String r7 = r3[r5];
        if (r7.equals("blur") == false) goto L8;
        com.mbridge.msdk.config.dynamic.utils.image.b.a(this, r6);
    L13:
        r5 = r5 + 1;
        goto L3
    L8:
        if (r7.contains("corner") == false) goto L11;
        com.mbridge.msdk.config.dynamic.utils.image.b.a(this, r6, this.f52522b, r7);
        goto L13
    L11:
        if (r7.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE) == false) goto L13;
        com.mbridge.msdk.config.dynamic.utils.image.b.b(this, r6);
        goto L13
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.xmlView = com.mbridge.msdk.config.dynamic.utils.d.a(this);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("MBImageView", "onAttachedToWindow异常: " + e.getMessage());
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setBitmap(Bitmap r3) {
        if (TextUtils.isEmpty(this.f52521a) == false) goto L6;
        setImageBitmap(r3);
        return;
    L6:
        setEffectImage(r3);
    }

    public void setImages(Bitmap... r3) {
        com.mbridge.msdk.config.dynamic.utils.image.b.a(this, r3);
    }

    public void setViewClickListener() {
        setOnClickListener(new e(this));
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> r4) {
        if (r4 == null) goto L32;
        String r3 = String.valueOf(r4.get("data"));     // Catch: Exception -> L9
        String r5 = String.valueOf(r4.get("clickable"));     // Catch: Exception -> L9
        if (TextUtils.isEmpty(r5) == false) goto L7;
    L11:
        Object r6 = r4.get("effect");     // Catch: Exception -> L9
        if ((r6 instanceof String) == false) goto L14;
        this.f52521a = r6.toString();     // Catch: Exception -> L9
    L14:
        Object r7 = r4.get("radius");     // Catch: Exception -> L9
        if ((r7 instanceof String) == false) goto L18;
        this.f52522b = Integer.parseInt(r7.toString());     // Catch: Exception -> L9
    L18:
        if (TextUtils.isEmpty(r3) == false) goto L20;
        return;
    L20:
        if (r3.startsWith("http") == false) goto L23;
        com.mbridge.msdk.config.dynamic.utils.image.b.a(r3, this);     // Catch: Exception -> L9
        return;
    L23:
        BitmapDrawable r8 = v0.n(r3);     // Catch: Exception -> L9
        if (r8 == null) goto L31;
        setBackground(r8);     // Catch: Exception -> L9
        return;
    L31:
        return;
    L7:
        if (r5.equals("true") == false) goto L11;
        setViewClickListener();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        q0.b("MBImageView", "setXmlData异常: " + e.getMessage());
        return;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String r3, Object r4) {
    L6:
        e = move-exception;
        q0.b("MBImageView", "updateBindData异常: " + e.getMessage());
        return;
    L3:
        if ((r4 instanceof String) == false) goto L8;
        com.mbridge.msdk.config.dynamic.utils.image.b.a((String) r4, this);     // Catch: Exception -> L6
        return;
    }

    private /* synthetic */ void a(View r3) {
        XMLView r4 = this.xmlView;
        if (r4 == null) goto L5;
        r4.updateTouchView(r3);
    L5:
        com.mbridge.msdk.config.dynamic.utils.f.a(this.xmlView, r3.getTag(), null);
    }
}
