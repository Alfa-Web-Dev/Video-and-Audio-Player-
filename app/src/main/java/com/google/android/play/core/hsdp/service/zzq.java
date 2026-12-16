package com.google.android.play.core.hsdp.service;

import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzq {
    public static Intent a(String r4, String r5, Map r6) {
        Uri.Builder r7 = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").appendQueryParameter("id", r4).appendQueryParameter("referrer", r5);
        if (r6 == null) goto L12;
        Iterator r8 = r6.entrySet().iterator();
    L6:
        if (r8.hasNext() == false) goto L12;
        Map.Entry r9 = (Map.Entry) r8.next();
        String r3 = (String) r9.getKey();
        if (r3.equals("id") == true) goto L6;
        if (r3.equals("referrer") == true) goto L6;
        r7.appendQueryParameter(r3, (String) r9.getValue());
    L12:
        Intent r10 = new Intent("android.intent.action.VIEW", r7.build());
        r10.setPackage("com.android.vending");
        return r10;
    }

    public static Intent b(String r3, String r4, String r5, Map r6) {
        Intent r7 = new Intent("android.intent.action.VIEW", c(r3, r4, r6));
        r7.setPackage("com.android.vending");
        r7.putExtra("overlay", true);
        r7.putExtra("callerId", r5);
        if (r6 == null) goto L7;
        String r8 = (String) r6.get("catalog_token");
        if (r8 == null) goto L7;
        r7.putExtra("catalog_token", r8);
    L7:
        r7.putExtra("hsdp_caller_source", "hpoa");
        return r7;
    }

    public static Uri c(String r4, String r5, Map r6) {
        Uri.Builder r7 = new Uri.Builder().scheme("https").authority("play.google.com").path("d").appendQueryParameter("id", r4).appendQueryParameter("referrer", r5);
        if (r6 == null) goto L13;
        Iterator r8 = r6.entrySet().iterator();
    L6:
        if (r8.hasNext() == false) goto L13;
        Map.Entry r9 = (Map.Entry) r8.next();
        String r3 = (String) r9.getKey();
        if (r3.equals("id") == true) goto L6;
        if (r3.equals("referrer") == true) goto L6;
        r7.appendQueryParameter(r3, (String) r9.getValue());
    L13:
        return r7.build();
    }
}
