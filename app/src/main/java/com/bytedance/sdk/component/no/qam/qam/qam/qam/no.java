package com.bytedance.sdk.component.no.qam.qam.qam.qam;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class no extends lej {
    private com.bytedance.sdk.component.no.qam.sh.nf.qam lej;
    protected List<String> qam;

    public no(Context r3, com.bytedance.sdk.component.no.qam.sh.nf.qam r4) {
        super(r3);
        this.qam = new ArrayList();
        this.lej = r4;
        if (r4 != null) goto L6;
        this.lej = com.bytedance.sdk.component.no.qam.sh.nf.qam.lej();
        return;
    }

    public byte lej() {
        return 2;
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.lej
    public String nf() {
        return com.bytedance.sdk.component.no.qam.no.wc().lej().sh();
    }

    public byte qam() {
        return 1;
    }

    public int sh() {
        int r3 = 0;
        Cursor r4 = com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), nf(), new String[]{"count(1)"}, null, null, null, null, null);     // Catch: Throwable -> L9
        if (r4 != null) goto L19;
    L6:
        if (r4 != null) goto L15;
    L12:
        return r3;
    L15:
        r4.close();     // Catch: Exception -> L13
        goto L12
    L19:
        r4.moveToFirst();     // Catch: Throwable -> L14
        r3 = r4.getInt(0);     // Catch: Throwable -> L14
    L10:
        if (r4 == null) goto L12;
    L9:
        r4 = null;
        goto L10
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.lej
    protected long wc() {
        return com.bytedance.sdk.component.no.qam.no.qam.nf();
    }

    private void wc(List<com.bytedance.sdk.component.no.qam.sh.qam> r5) {
        LinkedList r3 = new LinkedList();
        Iterator<com.bytedance.sdk.component.no.qam.sh.qam> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r3.add(r6.next().lej());
        goto L4
    L6:
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), "UPDATE " + nf() + " SET retry = retry+1 WHERE " + qam("id", r3, 1000, true));
    }

    public void lej(List<com.bytedance.sdk.component.no.qam.sh.qam> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() == 0) goto L12;
        wc(r3);     // Catch: Exception -> L8
        return;
    L13:
        return;
    }

    public List<com.bytedance.sdk.component.no.qam.sh.qam> nf(String r3) {
        com.bytedance.sdk.component.no.qam.sh.nf.qam r4 = this.lej;
        if (r4 != null) goto L7;
        return new ArrayList();
    L7:
        return qam(r4.nf(), r3);
    }

    public List<com.bytedance.sdk.component.no.qam.sh.qam> qam(int r11, String r12) {
        long r3 = com.bytedance.sdk.component.no.qam.nf.qam.qam(r11, jdl());
        if (r3 > 0) goto L5;
        r3 = 1;
    L8:
        ArrayList r13 = new ArrayList();
        this.qam.clear();
        Cursor r4 = com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), nf(), new String[]{"id", "value", "encrypt"}, null, null, null, null, r12 + " DESC limit " + r3);
        if (r4 != null) goto L43;
    L33:
        return r13;
    L43:
        if (r4.moveToNext() == true) goto L39;
    L37:
        r4.close();     // Catch: Exception -> L36
        if (this.qam.isEmpty() == true) goto L33;
        qam(this.qam);     // Catch: Exception -> L36
        this.qam.clear();     // Catch: Exception -> L36
        goto L33
    L39:
        String r5 = r4.getString(r4.getColumnIndex("id"));     // Catch: Throwable -> L34
        String r6 = r4.getString(r4.getColumnIndex("value"));     // Catch: Throwable -> L34
        if (r4.getInt(r4.getColumnIndex("encrypt")) != 1) goto L16;
        r6 = com.bytedance.sdk.component.no.qam.no.wc().qi().qam(r6);     // Catch: Throwable -> L34
    L16:
        if (TextUtils.isEmpty(r6) == true) goto L17;
        if (r13.size() > 100) goto L37;
        com.bytedance.sdk.component.no.qam.sh.qam.qam r7 = new com.bytedance.sdk.component.no.qam.sh.qam.qam(r5, new JSONObject(r6));     // Catch: Throwable -> L34
        r7.lej(lej());     // Catch: Throwable -> L34
        r7.nf(qam());     // Catch: Throwable -> L34
        r13.add(r7);     // Catch: Throwable -> L34
        goto L43
    L17:
        this.qam.add(r5);     // Catch: Throwable -> L34
    L27:
        th = move-exception;
        r4.close();     // Catch: Exception -> L35
        if (this.qam.isEmpty() == true) goto L52;
        qam(this.qam);     // Catch: Exception -> L35
        this.qam.clear();     // Catch: Exception -> L35
        throw th;
    L52:
        throw th;
    L53:
        throw th;
    L5:
        if (r3 <= 100) goto L8;
        r3 = 100;
        goto L8
    }

    public static String lej(String r3) {
        return "CREATE TABLE IF NOT EXISTS " + r3 + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public void nf(List<com.bytedance.sdk.component.no.qam.sh.qam> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.size() == 0) goto L14;
        LinkedList r3 = new LinkedList();
        Iterator<com.bytedance.sdk.component.no.qam.sh.qam> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        com.bytedance.sdk.component.no.qam.sh.qam r4 = r6.next();
        r3.add(r4.lej());
        com.bytedance.sdk.component.no.qam.lej.qam.nih(r4);
        goto L8
    L10:
        nf();
        r3.size();
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), "DELETE FROM " + nf() + " WHERE " + qam("id", r3, 1000, true));
        sh(r3);
        return;
    }

    private void nf(int r3, long r4) {
        long r5 = System.currentTimeMillis() - r4;
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), nf(), "gen_time <? AND retry >?", new String[]{String.valueOf(r5), String.valueOf(r3)});
    }

    protected void qam(List<String> r5) {
        nf();
        r5.size();
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), "DELETE FROM " + nf() + " WHERE " + qam("id", r5, 1000, true));
        com.bytedance.sdk.component.no.qam.lej.nf.qam(com.bytedance.sdk.component.no.qam.nf.sh.sh.hg(), r5.size());
        sh(r5);
    }

    public void qam(int r3, long r4) {
        nf(r3, r4);
    }

    public boolean qam(int r3) {
        if (this.lej != null) goto L6;
        return false;
    L6:
        if (sh() < this.lej.qam()) goto L9;
        return true;
    L9:
        return false;
    }

    private static String qam(String r8, List<?> r9, int r10, boolean r11) {
        if (r11 == false) goto L4;
        String r3 = " IN ";
    L5:
        if (r11 == false) goto L7;
        String r12 = " OR ";
    L8:
        int r13 = Math.min(r10, 1000);
        int r4 = r9.size();
        if ((r4 % r13) != 0) goto L11;
        int r5 = r4 / r13;
    L12:
        StringBuilder r6 = new StringBuilder();
        int r7 = 0;
    L13:
        if (r7 >= r5) goto L19;
        int r14 = r7 * r13;
        String r15 = qam(TextUtils.join("','", r9.subList(r14, Math.min(r14 + r13, r4))), "");
        if (r7 == 0) goto L17;
        r6.append(r12);
    L17:
        r6.append(r8);
        r6.append(r3);
        r6.append("('");
        r6.append(r15);
        r6.append("')");
        r7 = r7 + 1;
        goto L13
    L19:
        return qam(r6.toString(), r8 + r3 + "('')");
    L11:
        r5 = (r4 / r13) + 1;
        goto L12
    L7:
        r12 = " AND ";
        goto L8
    L4:
        r3 = " NOT IN ";
        goto L5
    }

    private static String qam(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        return r3;
    L5:
        return r4;
    }
}
