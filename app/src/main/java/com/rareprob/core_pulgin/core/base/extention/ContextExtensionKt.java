package com.rareprob.core_pulgin.core.base.extention;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.widget.Toast;
import com.rareprob.core_pulgin.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/app/Activity;", "", "text", "", "a", "(Landroid/app/Activity;Ljava/lang/String;)V", "core-plugin-framework_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ContextExtensionKt {
    public static final void a(Activity r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "text");
        ClipData r5 = ClipData.newPlainText(r3.getString(R.string.app_name), r4);
        Object r6 = r3.getSystemService("clipboard");
        Intrinsics.f(r6, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) r6).setPrimaryClip(r5);
        String r7 = r3.getString(R.string.code_copied_to_clipboard);
        Intrinsics.g(r7, "getString(...)");
        Toast.makeText(r3, r7, 1).show();
    }
}
