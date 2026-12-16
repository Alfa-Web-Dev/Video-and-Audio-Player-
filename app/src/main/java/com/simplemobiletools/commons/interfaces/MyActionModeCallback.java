package com.simplemobiletools.commons.interfaces;

import androidx.appcompat.view.ActionMode;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/simplemobiletools/commons/interfaces/MyActionModeCallback;", "Landroidx/appcompat/view/ActionMode$Callback;", "<init>", "()V", "", "a", "Z", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Z)V", "isSelectable", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MyActionModeCallback implements ActionMode.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f78812a;

    public MyActionModeCallback() {
    }

    public final boolean a() {
        return this.f78812a;
    }

    public final void b(boolean r3) {
        this.f78812a = r3;
    }
}
