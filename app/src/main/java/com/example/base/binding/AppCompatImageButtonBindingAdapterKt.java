package com.example.base.binding;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/appcompat/widget/AppCompatImageButton;", "appCompatImageButton", "", "changeSrc", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/appcompat/widget/AppCompatImageButton;I)V", "Landroid/widget/LinearLayout;", "layout", "height", "a", "(Landroid/widget/LinearLayout;I)V", "Landroid/widget/TextView;", "textView", "", "text", "d", "(Landroid/widget/TextView;Ljava/lang/String;)V", ViewHierarchyConstants.TAG_KEY, "c", "(Landroidx/appcompat/widget/AppCompatImageButton;Ljava/lang/String;)V", "base_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppCompatImageButtonBindingAdapterKt {
    public static final void a(LinearLayout r3, int r4) {
        Intrinsics.h(r3, "layout");
        ViewGroup.LayoutParams r5 = r3.getLayoutParams();
        r5.height = r4;
        r3.setLayoutParams(r5);
    }

    public static final void b(AppCompatImageButton r3, int r4) {
        Intrinsics.h(r3, "appCompatImageButton");
        r3.setImageResource(r4);
    }

    public static final void c(AppCompatImageButton r3, String r4) {
        Intrinsics.h(r3, "appCompatImageButton");
        r3.setTag(r4);
    }

    public static final void d(TextView r3, String r4) {
        Intrinsics.h(r3, "textView");
        r3.setText(r4);
    }
}
