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
public class qam extends lej {
    private final Context lej;
    protected List<String> qam;
    private com.bytedance.sdk.component.no.qam.sh.nf.qam sh;

    public qam(Context r3, com.bytedance.sdk.component.no.qam.sh.nf.qam r4) {
        super(r3);
        this.qam = new ArrayList();
        this.lej = r3;
        this.sh = r4;
        if (r4 != null) goto L6;
        this.sh = com.bytedance.sdk.component.no.qam.sh.nf.qam.lej();
        return;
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

    public byte lej() {
        return 2;
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.qam.lej
    public String nf() {
        com.bytedance.sdk.component.no.qam.qam.jdl r3 = com.bytedance.sdk.component.no.qam.no.wc().lej();
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.nf();
    }

    public int qam() {
        Cursor r3 = null;
        int r4 = 0;
        r3 = com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), nf(), new String[]{"count(1)"}, null, null, null, null, null);     // Catch: Throwable -> L7 Exception -> L15
        if (r3 == null) goto L9;
        r3.moveToFirst();     // Catch: Throwable -> L7 Exception -> L15
        r4 = r3.getInt(0);     // Catch: Throwable -> L7 Exception -> L15
    L9:
        if (r3 != null) goto L22;
    L17:
        return r4;
    L22:
        r3.close();     // Catch: Exception -> L18
    L15:
        if (r3 == null) goto L17;
    L7:
        th = move-exception;
        if (r3 != null) goto L20;
    L14:
        throw th;
    L20:
        r3.close();     // Catch: Exception -> L19
        goto L14
    }

    public byte sh() {
        return 0;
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

    public List<com.bytedance.sdk.component.no.qam.sh.qam> qam(int r19, String r20) {
        long r3 = com.bytedance.sdk.component.no.qam.nf.qam.qam(r19, jdl());
        nf();
        if (r3 > 0) goto L5;
        r3 = 1;
    L8:
        String r14 = r20 + " DESC limit " + r3;
        ArrayList r4 = new ArrayList();
        this.qam.clear();
        long r6 = com.bytedance.sdk.component.no.qam.no.wc().rmk();
        if (r6 <= 0) goto L11;
        String[] r11 = {String.valueOf(System.currentTimeMillis() - r6)};
        String r10 = "gen_time>?";
    L13:
        if (com.bytedance.sdk.component.no.qam.lej.qam.sh() == true) goto L15;
    L18:
        String r5 = "value";
        String r7 = "id";
        byte r8 = 3;
        Cursor r9 = com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), nf(), new String[]{r7, r5, "encrypt", "retry"}, r10, r11, null, null, r14);
    L17:
        Cursor r12 = r9;
        if (r12 != null) goto L77;
        ArrayList r13 = r4;
    L65:
        nf();
        r13.size();
        return r13;
    L77:
        com.bytedance.sdk.component.no.qam.jdl r15 = com.bytedance.sdk.component.no.qam.no.wc().qi();     // Catch: Throwable -> L54
    L22:
        if (r12.moveToNext() == false) goto L41;
        String r16 = r12.getString(r12.getColumnIndex(r7));     // Catch: Throwable -> L29
        String r17 = r12.getString(r12.getColumnIndex(r5));     // Catch: Throwable -> L29
        int r18 = r12.getInt(r12.getColumnIndex("encrypt"));     // Catch: Throwable -> L29
        if (com.bytedance.sdk.component.no.qam.lej.qam.sh() == true) goto L26;
    L31:
        int r110 = 0;
    L32:
        if (r18 != 1) goto L37;
        r17 = r15.qam(r17);     // Catch: Throwable -> L34
    L34:
        th = th;
        ArrayList r111 = r4;
    L52:
        th.getMessage();     // Catch: Throwable -> L54
    L50:
        r4 = r111;
    L37:
        if (TextUtils.isEmpty(r17) == true) goto L38;
        if (r4.size() > 100) goto L41;
        int r112 = r12.getInt(r12.getColumnIndex("retry"));     // Catch: Throwable -> L34
        JSONObject r113 = new JSONObject(r17);     // Catch: Throwable -> L34
        com.bytedance.sdk.component.no.qam.sh.qam.qam r21 = new com.bytedance.sdk.component.no.qam.sh.qam.qam(r16, r113);     // Catch: Throwable -> L34
        r21.nf(sh());     // Catch: Throwable -> L34
        r21.lej(lej());     // Catch: Throwable -> L34
        r21.qam(r112);     // Catch: Throwable -> L34
        if (com.bytedance.sdk.component.no.qam.lej.qam.sh() == true) goto L45;
    L47:
        com.bytedance.sdk.component.no.qam.lej.qam.qam(r113, r21);     // Catch: Throwable -> L34
        r111 = r4;
        r111.add(r21);     // Catch: Throwable -> L51
    L51:
        th = th;
        goto L52
    L45:
        if (sh() != r8) goto L47;
        r21.nf(r110);     // Catch: Throwable -> L34
        goto L47
    L38:
        this.qam.add(r16);     // Catch: Throwable -> L34
        goto L22
    L26:
        if (sh() != r8) goto L31;
        r110 = r12.getInt(r12.getColumnIndex("channel"));     // Catch: Throwable -> L29
    L29:
        th = th;
        r111 = r4;
    L41:
        r13 = r4;
        r12.close();     // Catch: Exception -> L67
        if (this.qam.isEmpty() == true) goto L65;
        qam(this.qam);     // Catch: Exception -> L67
        this.qam.clear();     // Catch: Exception -> L67
    L54:
        th = move-exception;
        r12.close();     // Catch: Exception -> L68
        if (this.qam.isEmpty() == true) goto L63;
        qam(this.qam);     // Catch: Exception -> L68
        this.qam.clear();     // Catch: Exception -> L68
    L63:
        throw th;
    L15:
        if (sh() != 3) goto L18;
        r5 = "value";
        r7 = "id";
        r8 = 3;
        r9 = com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), nf(), new String[]{"id", "value", "encrypt", "channel", "retry"}, r10, r11, null, null, r14);
        goto L17
    L11:
        r10 = null;
        r11 = null;
        goto L13
    L5:
        if (r3 <= 100) goto L8;
        r3 = 100;
        goto L8
    }

    private void nf(int r3, long r4) {
        if (r4 > 0) goto L6;
        if (r3 > 0) goto L6;
        return;
    L6:
        long r5 = System.currentTimeMillis() - r4;
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), nf(), "gen_time <? OR retry >?", new String[]{String.valueOf(r5), String.valueOf(r3)});
        nf();
    }

    public static String nf(String r3) {
        return "CREATE TABLE IF NOT EXISTS " + r3 + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.no.qam.sh.qam> qam(String r3) {
        com.bytedance.sdk.component.no.qam.sh.nf.qam r4 = this.sh;
        if (r4 != null) goto L7;
        return new ArrayList();
    L7:
        return qam(r4.nf(), r3);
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

    public boolean qam(int r6) {
        if (this.sh != null) goto L5;
        return false;
    L5:
        int r3 = qam();
        int r4 = this.sh.qam();
        nf();
        if (com.bytedance.sdk.component.no.qam.lej.qam.lej() == false) goto L13;
        if (r6 != 1) goto L9;
    L10:
        if (r3 <= 0) goto L12;
        return true;
    L12:
        return false;
    L9:
        if (r6 == 2) goto L10;
    L13:
        if (r3 < r4) goto L15;
        return true;
    L15:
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
