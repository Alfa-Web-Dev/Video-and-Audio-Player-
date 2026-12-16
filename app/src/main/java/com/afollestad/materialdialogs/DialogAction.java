package com.afollestad.materialdialogs;

/* JADX INFO: loaded from: classes2.dex */
public final enum DialogAction extends Enum<DialogAction> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DialogAction f22199a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DialogAction f22200b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DialogAction f22201c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ DialogAction[] f22202d = null;

    static {
        DialogAction r3 = new DialogAction("POSITIVE", 0);
        f22199a = r3;
        DialogAction r4 = new DialogAction("NEUTRAL", 1);
        f22200b = r4;
        DialogAction r5 = new DialogAction("NEGATIVE", 2);
        f22201c = r5;
        f22202d = new DialogAction[]{r3, r4, r5};
    }

    private DialogAction(String r3, int r4) {
        super(r3, r4);
    }

    public static DialogAction valueOf(String r3) {
        return (DialogAction) Enum.valueOf(DialogAction.class, r3);
    }

    public static DialogAction[] values() {
        return (DialogAction[]) f22202d.clone();
    }
}
