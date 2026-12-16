package com.mbridge.msdk.config.component.database.file;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f52015a;

    public a() {
        this.f52015a = "FileOperate";
    }

    public void a(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return;
    L6:
        if (r6.startsWith("DELETE") == false) goto L9;
        String r7 = r6.replaceFirst("DELETE", "SELECT");
    L12:
        Map<String, Object> r8 = com.mbridge.msdk.config.component.database.a.a().d(r7);
        if (r8 != null) goto L15;
        return;
    L15:
        if (r8.isEmpty() == false) goto L18;
        return;
    L18:
        if ((r8.get("data") instanceof List) == false) goto L48;
        ArrayList r9 = (ArrayList) r8.get("data");
        if (r9 != null) goto L22;
        return;
    L22:
        if (r9.isEmpty() == true) goto L52;
        ArrayList r3 = new ArrayList();
        Iterator r10 = r9.iterator();
    L26:
        if (r10.hasNext() == false) goto L34;
        Iterator r4 = ((Map) r10.next()).entrySet().iterator();
    L29:
        if (r4.hasNext() == false) goto L26;
        Map.Entry r5 = (Map.Entry) r4.next();
        if (((String) r5.getKey()).equals("filePath") == false) goto L29;
        r3.add(String.valueOf(r5.getValue()));
        goto L29
    L34:
        if (r3.isEmpty() == true) goto L53;
        Iterator r11 = r3.iterator();
    L38:
        if (r11.hasNext() == false) goto L54;
        a(new File((String) r11.next()));
        goto L38
    L54:
        return;
    L53:
        return;
    L52:
        return;
    L48:
        return;
    L9:
        if (r6.startsWith("delete") == false) goto L11;
        r7 = r6.replaceFirst("delete", "SELECT");
        goto L12
    L11:
        r7 = "";
        goto L12
    }

    public void a(File r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.exists() == true) goto L7;
        return;
    L7:
        if (r6.isFile() == false) goto L10;
        r6.delete();
        return;
    L10:
        File[] r3 = r6.listFiles();
        if (r3 == null) goto L15;
        int r4 = r3.length;
        int r5 = 0;
    L13:
        if (r5 >= r4) goto L15;
        a(new File(r3[r5].getAbsolutePath()));
        r5 = r5 + 1;
    L15:
        r6.delete();
    }
}
