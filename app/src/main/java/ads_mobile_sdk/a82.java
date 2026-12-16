package ads_mobile_sdk;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class a82 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z21 f198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f202e;

    public a82(z21 r3, String r4, double r5, int r6, int r7) {
        this.f198a = r3;
        this.f199b = r4;
        this.f200c = r5;
        this.f201d = r6;
        this.f202e = r7;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new lp1(new BitmapDrawable(Resources.getSystem(), (Bitmap) ((u21) this.f198a).f15767b), Uri.parse(this.f199b), this.f200c, this.f201d, this.f202e);
    }
}
