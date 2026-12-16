package com.example.base.binding;

import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/widget/TextView;", "textView", "", "text", "", "a", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "base_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TextViewBindingAdapterKt {
    public static final void a(TextView r3, CharSequence r4) {
        Intrinsics.h(r3, "textView");
        r3.setText(r4);
    }
}
