package com.malmstein.fenster.bookmark;

import android.app.AlertDialog;
import android.content.Context;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import com.malmstein.fenster.databinding.RenameBookmarkBinding;
import com.rocks.themelibrary.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/malmstein/fenster/bookmark/BookmarkRenameDialog;", "", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "", "", "onRename", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "f", "()V", "Landroid/app/AlertDialog;", "a", "Landroid/app/AlertDialog;", "e", "()Landroid/app/AlertDialog;", "setDialog", "(Landroid/app/AlertDialog;)V", "dialog", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookmarkRenameDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AlertDialog f50389a;

    public BookmarkRenameDialog(Context r3, final Function1 r4) {
        Intrinsics.h(r4, "onRename");
        if (r3 == null) goto L14;
        this.f50389a = new AlertDialog.Builder(r3).create();
        final RenameBookmarkBinding r5 = RenameBookmarkBinding.c(LayoutInflater.from(r3));
        Intrinsics.g(r5, "inflate(...)");
        AlertDialog r6 = this.f50389a;
        if (r6 == null) goto L7;
        r6.setView(r5.b());
    L7:
        AlertDialog r7 = this.f50389a;
        if (r7 == null) goto L12;
        Window r8 = r7.getWindow();
        if (r8 == null) goto L12;
        r8.setBackgroundDrawableResource(R.drawable.rectangle_border_semitranparent_bg_corner);
    L12:
        r5.f50537c.setOnClickListener(new c(this));
        r5.f50538d.setOnClickListener(new d(r4, r5, this));
        return;
    }

    public static /* synthetic */ void a(BookmarkRenameDialog r3, View r4) {
        c(r3, r4);
    }

    public static /* synthetic */ void b(Function1 r3, RenameBookmarkBinding r4, BookmarkRenameDialog r5, View r6) {
        d(r3, r4, r5, r6);
    }

    private static final void c(BookmarkRenameDialog r3, View r4) {
        AlertDialog r5 = r3.f50389a;
        if (r5 == null) goto L6;
        r5.dismiss();
        return;
    }

    private static final void d(Function1 r3, RenameBookmarkBinding r4, BookmarkRenameDialog r5, View r6) {
        Editable r7 = r4.f50536b.getText();
        if (r7 == null) goto L5;
        String r8 = r7.toString();
    L6:
        r3.invoke(r8);
        AlertDialog r9 = r5.f50389a;
        if (r9 == null) goto L10;
        r9.dismiss();
        return;
    L10:
        return;
    L5:
        r8 = null;
        goto L6
    }

    public final AlertDialog e() {
        return this.f50389a;
    }

    public final void f() {
        AlertDialog r3 = this.f50389a;
        if (r3 == null) goto L6;
        r3.show();
        return;
    }
}
