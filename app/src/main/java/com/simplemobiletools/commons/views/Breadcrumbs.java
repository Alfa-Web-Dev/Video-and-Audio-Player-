package com.simplemobiletools.commons.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.simplemobiletools.commons.R;
import com.simplemobiletools.commons.extensions.Context_storageKt;
import com.simplemobiletools.commons.extensions.StringKt;
import com.simplemobiletools.commons.extensions.ViewKt;
import com.simplemobiletools.commons.models.FileDirItem;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x1.a;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001:B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0016\u00102\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00101R$\u00109\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/simplemobiletools/commons/views/Breadcrumbs;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/simplemobiletools/commons/models/FileDirItem;", "item", "", "addPrefix", "", "c", "(Lcom/simplemobiletools/commons/models/FileDirItem;Z)V", "changed", "", CmcdData.STREAM_TYPE_LIVE, "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "fullPath", "e", "(Ljava/lang/String;)Ljava/lang/String;", "d", "()V", "getLastItem", "()Lcom/simplemobiletools/commons/models/FileDirItem;", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "a", "I", "availableWidth", "Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "inflater", "", "F", "fontSize", "Ljava/lang/String;", "lastPath", "Lcom/simplemobiletools/commons/views/Breadcrumbs$BreadcrumbsListener;", "Lcom/simplemobiletools/commons/views/Breadcrumbs$BreadcrumbsListener;", "getListener", "()Lcom/simplemobiletools/commons/views/Breadcrumbs$BreadcrumbsListener;", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lcom/simplemobiletools/commons/views/Breadcrumbs$BreadcrumbsListener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "BreadcrumbsListener", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class Breadcrumbs extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f78832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutInflater f78833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f78834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f78835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BreadcrumbsListener f78836e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/simplemobiletools/commons/views/Breadcrumbs$BreadcrumbsListener;", "", "", "id", "", "a", "(I)V", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface BreadcrumbsListener {
        void a(int r3);
    }

    public Breadcrumbs(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "attrs");
        super(r3, r4);
        Object r5 = r3.getSystemService("layout_inflater");
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.f78833b = (LayoutInflater) r5;
        this.f78834c = getResources().getDimension(R.dimen.bigger_text_size);
        this.f78835d = "";
        ViewKt.e(this, new a(this));
    }

    public static /* synthetic */ Unit a(Breadcrumbs r3) {
        return b(r3);
    }

    private static final Unit b(Breadcrumbs r3) {
        r3.f78832a = r3.getWidth();
        return Unit.f86163a;
    }

    private final void c(FileDirItem r5, boolean r6) {
        View r3 = this.f78833b.inflate(R.layout.breadcrumb_item, null, false);
        String r4 = r5.p();
        if (r6 == false) goto L6;
        r4 = "-> " + r4;
    L6:
        if (getChildCount() != 0) goto L8;
        int r7 = (int) r3.getResources().getDimension(R.dimen.medium_margin);
        r3.setPadding(r7, r7, r7, r7);
    L8:
        TextView r8 = (TextView) r3.findViewById(R.id.breadcrumb_text);
        r8.setText(r4);
        r8.setTextSize(0, this.f78834c);
        addView(r3);
        r3.setOnClickListener(this);
        r3.setTag(r5);
    }

    public final void d() {
        removeView(getChildAt(getChildCount() - 1));
    }

    public final String e(String r20) {
        Intrinsics.h(r20, "fullPath");
        this.f78835d = r20;
        Context r3 = getContext();
        Intrinsics.g(r3, "getContext(...)");
        String r4 = StringKt.c(r20, r3);
        Context r5 = getContext();
        Intrinsics.g(r5, "getContext(...)");
        String r6 = Context_storageKt.w(r5, r20);
        removeAllViewsInLayout();
        List r7 = StringsKt.Z0(r6, new String[]{"/"}, false, 0, 6, null);
        if (r7.isEmpty() == true) goto L11;
        ListIterator r8 = r7.listIterator(r7.size());
    L6:
        if (r8.hasPrevious() == false) goto L11;
        if (((String) r8.previous()).length() == 0) goto L6;
        List r9 = CollectionsKt.b1(r7, r8.nextIndex() + 1);
    L12:
        int r10 = r9.size();
        String r11 = "";
        int r12 = 0;
    L13:
        if (r12 >= r10) goto L26;
        String r13 = (String) r9.get(r12);
        if (r12 <= 0) goto L18;
        r4 = r4 + r13 + "/";
    L18:
        if (r13.length() == 0) goto L25;
        String r14 = StringsKt.A1(r4, new char[]{'/'}) + "/";
        FileDirItem r15 = new FileDirItem(r14, r13, true, 0, 0, 0);
        String r16 = r15.p();
        if (r12 <= 0) goto L23;
        boolean r17 = true;
    L24:
        c(r15, r17);
        r11 = r16;
        r4 = r14;
        goto L25
    L23:
        r17 = false;
    L25:
        r12 = r12 + 1;
        goto L13
    L26:
        return r11;
    L11:
        r9 = CollectionsKt.n();
        goto L12
    }

    @NotNull
    public final FileDirItem getLastItem() {
        Object r3 = getChildAt(getChildCount() - 1).getTag();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.simplemobiletools.commons.models.FileDirItem");
        return (FileDirItem) r3;
    }

    @Nullable
    public final BreadcrumbsListener getListener() {
        return this.f78836e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        Intrinsics.h(r4, "v");
        int r3 = getChildCount();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L12;
        if (getChildAt(r5) == null) goto L11;
        if (Intrinsics.c(getChildAt(r5), r4) == false) goto L11;
        BreadcrumbsListener r6 = this.f78836e;
        if (r6 == null) goto L11;
        r6.a(r5);
    L11:
        r5 = r5 + 1;
        goto L3
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        int r14 = getMeasuredWidth() - getPaddingRight();
        int r15 = (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop();
        int r16 = (this.f78832a - getPaddingLeft()) - getPaddingRight();
        int r17 = getPaddingLeft();
        int r18 = getPaddingTop();
        int r3 = getChildCount();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L11;
        View r6 = getChildAt(r4);
        r6.measure(View.MeasureSpec.makeMeasureSpec(r16, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(r15, Integer.MIN_VALUE));
        int r7 = r6.getMeasuredWidth();
        int r8 = r6.getMeasuredHeight();
        if ((r17 + r7) < r14) goto L7;
        r17 = getPaddingLeft();
        r18 = r18 + r5;
        r5 = 0;
    L7:
        int r19 = r7 + r17;
        r6.layout(r17, r18, r19, r18 + r8);
        if (r5 >= r8) goto L10;
        r5 = r8;
    L10:
        r4 = r4 + 1;
        r17 = r19;
        goto L3
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r9, int r10) {
        int r3 = (this.f78832a - getPaddingLeft()) - getPaddingRight();
        int r4 = getChildCount();
        int r5 = 0;
        int r6 = 0;
        int r7 = 1;
        int r8 = 0;
    L3:
        if (r5 >= r4) goto L8;
        View r11 = getChildAt(r5);
        measureChild(r11, r9, r10);
        r6 = r6 + r11.getMeasuredWidth();
        int r12 = r11.getMeasuredHeight();
        if ((r6 / r3) <= 0) goto L7;
        r7 = r7 + 1;
        r6 = r11.getMeasuredWidth();
    L7:
        r5 = r5 + 1;
        r8 = r12;
        goto L3
    L8:
        setMeasuredDimension(View.MeasureSpec.getSize(r9), (getPaddingTop() + getPaddingBottom()) + (r8 * r7));
    }

    public final void setListener(@Nullable BreadcrumbsListener r3) {
        this.f78836e = r3;
    }
}
