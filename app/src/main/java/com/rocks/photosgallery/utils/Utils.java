package com.rocks.photosgallery.utils;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.text.format.DateFormat;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import com.example.asd_cleaner.cleaner.data.send_receive.a0;
import com.example.asd_cleaner.whatsapphub.move.g;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.rocks.themelibrary.MyLogsKt;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.RemotConfigUtils;
import com.rocks.themelibrary.ThemeUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class Utils {
    public static void A(Context r7, String r8) {
        Uri r9 = v(r7, new File(r8));     // Catch: Exception -> L4
        PendingIntent r10 = g.a(r7.getContentResolver(), new ArrayList(Collections.singletonList(r9)));     // Catch: Exception -> L4
        ((Activity) r7).startIntentSenderForResult(r10.getIntentSender(), 20119, null, 0, 0, 0);     // Catch: Exception -> L4
        r7.getContentResolver().notifyChange(Uri.parse("content://media"), null);     // Catch: Exception -> L4
        return;
    }

    public static void B(Activity r7, String r8) {
        Uri r9 = x(r7, new File(r8), true);     // Catch: Exception -> L4
        r7.startIntentSenderForResult(g.a(r7.getContentResolver(), new ArrayList(Collections.singletonList(r9))).getIntentSender(), 20119, null, 0, 0, 0);     // Catch: Exception -> L4
        r7.getContentResolver().notifyChange(Uri.parse("content://media"), null);     // Catch: Exception -> L4
        return;
    }

    public static void C(AppCompatActivity r3, String r4) {
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().build());
        if (r4 != null) goto L5;
        return;
    L5:
        Uri r5 = Uri.fromFile(new File(r4));
        Intent r6 = new Intent("android.intent.action.ATTACH_DATA");
        r6.setDataAndType(r5, "image/png");
        r6.putExtra("mimeType", "image/png");
        r3.startActivityForResult(Intent.createChooser(r6, r3.getString(R.string.set_as_title)), 200);
    }

    public static void D(Activity r4, ArrayList r5, String r6) {
        if (ThemeUtils.W(r4) == false) goto L38;
        Intent r3 = new Intent();
        r3.setAction("android.intent.action.SEND_MULTIPLE");
        r3.putExtra("android.intent.extra.SUBJECT", r4.getString(R.string.photo_shared_from_rocks_player));
        RemotConfigUtils.o4(r3);
        r3.setType(r6);
        ArrayList<? extends Parcelable> r7 = new ArrayList();
        Iterator r8 = r5.iterator();
    L6:
        if (r8.hasNext() == false) goto L24;
        String r9 = (String) r8.next();
        if (r9 == null) goto L6;
        if (r9.equals("") == true) goto L6;
        if (r9.startsWith("content://") == false) goto L16;
        Uri r10 = Uri.parse(r9);     // Catch: Exception -> L14
    L20:
        if (r10 == null) goto L6;
        r7.add(r10);     // Catch: Exception -> L14
        goto L6
    L16:
        File r11 = new File(r9);     // Catch: Exception -> L14
        if (ThemeUtils.L0() == false) goto L19;
        r10 = FileProvider.getUriForFile(r4, "com.rocks.music.videoplayer.provider", r11);     // Catch: Exception -> L14
        goto L20
    L19:
        r10 = Uri.fromFile(r11);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        MyLogsKt.a(new Throwable("FileProvider URI issue ", e));
        goto L6
    L24:
        r3.putParcelableArrayListExtra("android.intent.extra.STREAM", r7);
        r3.addFlags(1);
        r4.startActivity(Intent.createChooser(r3, r4.getString(R.string.share)));
        return;
    }

    public static void E(Activity r3, ArrayList r4, String r5) {
        if (ThemeUtils.W(r3) == false) goto L6;
        Intent r6 = new Intent();
        r6.setAction("android.intent.action.SEND_MULTIPLE");
        r6.putExtra("android.intent.extra.SUBJECT", r3.getString(R.string.photo_shared_from_rocks_player));
        RemotConfigUtils.o4(r6);
        r6.setType(r5);
        r6.putParcelableArrayListExtra("android.intent.extra.STREAM", r4);
        r6.addFlags(1);
        r3.startActivity(Intent.createChooser(r6, r3.getString(R.string.share)));
        return;
    }

    public static /* synthetic */ void a(boolean r3, Activity r4) {
        if (r3 == false) goto L6;
        Toast.makeText(r4, R.string.file_cant_rename, 0).show();
        return;
    L6:
        Toast.makeText(r4, R.string.file_cant_delete, 0).show();
    }

    public static /* synthetic */ void b(boolean r3, Activity r4) {
        if (r3 == false) goto L6;
        Toast.makeText(r4, R.string.file_cant_rename, 0).show();
        return;
    L6:
        Toast.makeText(r4, R.string.file_cant_delete, 0).show();
    }

    public static String c(long r5) {
        Calendar r3 = Calendar.getInstance();
        r3.setTimeInMillis(r5);
        Calendar r6 = Calendar.getInstance();
        if (r6.get(5) != r3.get(5)) goto L11;
        if (r6.get(2) != r3.get(2)) goto L11;
        if (r6.get(1) != r3.get(1)) goto L11;
        return "Today ";
    L11:
        if ((r6.get(5) - r3.get(5)) != 1) goto L19;
        if (r6.get(2) != r3.get(2)) goto L19;
        if (r6.get(1) != r3.get(1)) goto L19;
        return "Yesterday";
    L19:
        if ((r6.get(5) - r3.get(5)) <= 1) goto L27;
        if ((r6.get(5) - r3.get(5)) >= 5) goto L27;
        if (r6.get(2) != r3.get(2)) goto L27;
        return DateFormat.format("EEEE", r3).toString();
    L27:
        if (r6.get(1) != r3.get(1)) goto L31;
        return DateFormat.format("EEEE, dd MMM", r3).toString();
    L31:
        return DateFormat.format("EEEE, dd MMM yyyy", r3).toString();
    }

    public static String d(long r8) {
        if (r8 > 0) goto L6;
        return "";
    L6:
        Calendar r3 = Calendar.getInstance();
        r3.setTimeInMillis(r8);
        Calendar r9 = (Calendar) r3.clone();
        r9.set(11, 0);
        r9.set(12, 0);
        r9.set(13, 0);
        r9.set(14, 0);
        Calendar r7 = Calendar.getInstance();
        r7.set(11, 0);
        r7.set(12, 0);
        r7.set(13, 0);
        r7.set(14, 0);
        long r4 = (r7.getTimeInMillis() - r9.getTimeInMillis()) / 86400000;
        if (r4 != 0) goto L11;
        return "Today";
    L11:
        if (r4 != 1) goto L14;
        return "Yesterday";
    L14:
        if (r4 <= 1) goto L20;
        if (r4 >= 7) goto L20;
        return DateFormat.format("EEE", r3).toString();
    L20:
        return DateFormat.format("EEE, dd MMM yyyy", r3).toString();
    }

    public static String e(Bitmap r3, String r4) {
        File r5 = new File(r4);     // Catch: Exception -> L4
        r5.createNewFile();     // Catch: Exception -> L4
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();     // Catch: Exception -> L4
        r3.compress(Bitmap.CompressFormat.PNG, 0, r6);     // Catch: Exception -> L4
        byte[] r7 = r6.toByteArray();     // Catch: Exception -> L4
        FileOutputStream r8 = new FileOutputStream(r5);     // Catch: Exception -> L4
        r8.write(r7);     // Catch: Exception -> L4
        r8.flush();     // Catch: Exception -> L4
        r8.close();     // Catch: Exception -> L4
        return r5.getAbsolutePath();
    L4:
        return null;
    }

    public static void f(Context r5, ArrayList r6) {
        ContentResolver r3 = r5.getContentResolver();
        if (ThemeUtils.Q0() == false) goto L10;
        ArrayList r4 = new ArrayList();
        Iterator r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        Object r8 = r7.next();
        r4.add(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, ((Long) r8).longValue()));
        goto L6
    L8:
        i(r5, r4);
        return;
    L10:
        Iterator r9 = r6.iterator();
    L12:
        if (r9.hasNext() == false) goto L14;
        Object r10 = r9.next();
        r3.delete(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, ((Long) r10).longValue()), null, null);
        goto L12
    }

    public static void g(final Context r3, final ArrayList r4) {
        final ArrayList r5 = new ArrayList();
        new AnonymousClass2(r4, r3, r5).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public static void h(final Context r3, final ArrayList r4) {
        final ArrayList r5 = new ArrayList();
        new AnonymousClass1(r4, r3, r5).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public static void i(Context r8, ArrayList r9) {
        PendingIntent r10 = a0.a(r8.getContentResolver(), r9);     // Catch: Exception -> L4
        ((Activity) r8).startIntentSenderForResult(r10.getIntentSender(), 20108, null, 0, 0, 0, null);     // Catch: Exception -> L4
        r8.getContentResolver().notifyChange(Uri.parse("content://media"), null);     // Catch: Exception -> L4
        return;
    }

    public static void j(Context r8, long[] r9) {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L4:
        if (r4 >= r9.length) goto L9;
        r3.add(Uri.withAppendedPath(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "" + r9[r4]));
        r4 = r4 + 1;
        goto L4
    L9:
        ((Activity) r8).startIntentSenderForResult(a0.a(r8.getContentResolver(), r3).getIntentSender(), 20108, null, 0, 0, 0, null);     // Catch: Exception -> L8
        r8.getContentResolver().notifyChange(Uri.parse("content://media"), null);     // Catch: Exception -> L8
        return;
    }

    public static void k(final Activity r3, final ArrayList r4) {
        final ArrayList r5 = new ArrayList();
        new AnonymousClass3(r4, r3, r5).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public static void l(Context r8, Uri r9) {
        PendingIntent r10 = a0.a(r8.getContentResolver(), new ArrayList(Collections.singletonList(r9)));     // Catch: Exception -> L4
        ((Activity) r8).startIntentSenderForResult(r10.getIntentSender(), 20103, null, 0, 0, 0, null);     // Catch: Exception -> L4
        r8.getContentResolver().notifyChange(Uri.parse("content://media"), null);     // Catch: Exception -> L4
        return;
    }

    public static void m(Context r3, long r4) {
        ContentResolver r5 = r3.getContentResolver();     // Catch: Throwable -> L8
        Uri r6 = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, r4);     // Catch: Throwable -> L8
        if (ThemeUtils.Q0() == false) goto L6;
        l(r3, r6);     // Catch: Throwable -> L8
        return;
    L6:
        r5.delete(r6, null, null);     // Catch: Throwable -> L8
        return;
    }

    public static boolean n(Context r3, String r4, boolean r5) {
        File r6 = new File(r4);
        if (ThemeUtils.Q0() == false) goto L7;
        if (r5 == true) goto L7;
        l(r3, v(r3, r6));
        return false;
    L7:
        if (r6.exists() == true) goto L9;
        return false;
    L9:
        return r6.delete();
    }

    public static void o(Context r3, long r4) {
        ContentResolver r5 = r3.getContentResolver();     // Catch: Exception -> L8
        Uri r6 = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, r4);     // Catch: Exception -> L8
        if (ThemeUtils.Q0() == false) goto L6;
        l(r3, r6);     // Catch: Exception -> L8
        return;
    L6:
        r5.delete(r6, null, null);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        MyLogsKt.a(new Throwable("delete files failed", e));
    }

    public static void p(Activity r8, File r9) {
        Uri r10 = x(r8, r9, false);
        r8.startIntentSenderForResult(a0.a(r8.getContentResolver(), new ArrayList(Collections.singletonList(r10))).getIntentSender(), 20103, null, 0, 0, 0, null);     // Catch: Exception -> L5
        r8.getContentResolver().notifyChange(Uri.parse("content://media"), null);     // Catch: Exception -> L5
        return;
    }

    public static File q(Context r3, Uri r4) {
        FileInputStream r5 = null;
        if (r4 != null) goto L28;
        return null;
    L28:
        ParcelFileDescriptor r6 = r3.getContentResolver().openFileDescriptor(r4, "w");     // Catch: Throwable -> L19 Exception -> L21
        if (r6 != null) goto L9;
        CommonUtils.g(null);
        return null;
    L9:
        FileInputStream r7 = new FileInputStream(r6.getFileDescriptor());     // Catch: Throwable -> L19 Exception -> L21
    L26:
        byte[] r8 = new byte[4096];     // Catch: Throwable -> L16 Exception -> L25
    L13:
        if (r7.read(r8) == (-1)) goto L18;
        r7.reset();     // Catch: Throwable -> L16 Exception -> L25
    L16:
        th = th;
        r5 = r7;
    L22:
        CommonUtils.g(r5);
        throw th;
    L18:
        CommonUtils.g(r7);
        return null;
    L21:
        r7 = null;
    L19:
        th = th;
        goto L22
    }

    public static Uri r(Context r9, File r10) {
        String r3 = r10.getAbsolutePath();     // Catch: Exception -> L14
        ContentResolver r4 = r9.getContentResolver();     // Catch: Exception -> L14
        Uri r5 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;     // Catch: Exception -> L14
        Cursor r6 = r4.query(r5, new String[]{"_id"}, "_data=? ", new String[]{r3}, null);     // Catch: Exception -> L14
        if (r6 == null) goto L10;
        if (r6.moveToFirst() == false) goto L10;
        int r11 = r6.getInt(r6.getColumnIndex("_id"));     // Catch: Exception -> L14
        r6.close();     // Catch: Exception -> L14
        return Uri.withAppendedPath(r5, "" + r11);
    L10:
        if (r10.exists() == false) goto L13;
        ContentValues r12 = new ContentValues();     // Catch: Exception -> L14
        r12.put("_data", r3);     // Catch: Exception -> L14
        return r9.getContentResolver().insert(r5, r12);
    L13:
        return null;
    }

    public static int s(Context r3) {
        int[] r4 = r3.getResources().getIntArray(com.rocks.photosgallery.R.array.androidcolors);
        return r4[new Random().nextInt(r4.length)];
    }

    public static String t(Context r8, Uri r9) {
        String r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        Cursor r4 = null;
        r3 = null;
        if (r9 == null) goto L51;
        String r5 = r9.getScheme();
        if (r5 != null) goto L7;
    L10:
        if (r5 != null) goto L12;
    L9:
        Uri r6 = r9;
    L35:
        if (r3 != null) goto L52;
        String r7 = r6.getPath();
        if (r7 == null) goto L53;
        int r10 = r7.lastIndexOf(47);
        if (r10 != (-1)) goto L41;
        return r7;
    L41:
        return r7.substring(r10 + 1);
    L53:
        return r7;
    L52:
        return r3;
    L12:
        if (r5.equals(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT) == false) goto L9;
        r6 = r9;
        Cursor r11 = r8.getContentResolver().query(r6, null, null, null, null);     // Catch: Throwable -> L26 Exception -> L43
        if (r11 != null) goto L48;
    L24:
        if (r11 == null) goto L35;
    L25:
        r11.close();
        goto L35
    L48:
        int r12 = r11.getColumnIndex("_display_name");     // Catch: Throwable -> L22 Exception -> L42
        if (r11.moveToFirst() == false) goto L24;
        if (r12 < 0) goto L24;
        r3 = r11.getString(r12);     // Catch: Throwable -> L22 Exception -> L42
    L22:
        th = move-exception;
        Throwable r13 = th;
        r4 = r11;
    L29:
        if (r4 == null) goto L50;
        r4.close();
        throw r13;
    L50:
        throw r13;
    L33:
        if (r11 == null) goto L35;
    L28:
        r11 = null;
    L32:
        r6 = r9;
    L26:
        th = move-exception;
        r13 = th;
        goto L29
    L7:
        if (r5.equals("file") == false) goto L10;
        r3 = r9.getLastPathSegment();
        goto L9
    L51:
        return null;
    }

    public static long u(Context r9, Uri r10) {
        Cursor r3 = null;
        String r11 = t(r9, r10);     // Catch: Throwable -> L6
        r3 = r9.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"bucket_id"}, "_data like ? ", new String[]{"%" + r11 + "%"}, null);     // Catch: Throwable -> L6
        int r12 = r3.getColumnIndexOrThrow("bucket_id");     // Catch: Throwable -> L6
        r3.moveToFirst();     // Catch: Throwable -> L6
        long r13 = r3.getLong(r12);     // Catch: Throwable -> L6
        r3.close();
        return r13;
    L6:
        th = move-exception;
        if (r3 == null) goto L13;
        r3.close();
        throw th;
    L13:
        throw th;
    }

    public static Uri v(Context r10, File r11) {
        String r3 = r11.getAbsolutePath();     // Catch: Exception -> L15
        ContentResolver r4 = r10.getContentResolver();     // Catch: Exception -> L15
        Uri r5 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;     // Catch: Exception -> L15
        Cursor r6 = r4.query(r5, new String[]{"_id"}, "_data=? ", new String[]{r3}, null);     // Catch: Exception -> L15
        if (r6 == null) goto L10;
        if (r6.moveToFirst() == false) goto L10;
        int r12 = r6.getInt(r6.getColumnIndex("_id"));     // Catch: Exception -> L15
        r6.close();     // Catch: Exception -> L15
        return Uri.withAppendedPath(r5, "" + r12);
    L10:
        if (r11.exists() == false) goto L13;
        ContentValues r13 = new ContentValues();     // Catch: Exception -> L15
        r13.put("_data", r3);     // Catch: Exception -> L15
        return r10.getContentResolver().insert(r5, r13);
    L13:
        Toast.makeText(r10, R.string.file_cant_delete, 0).show();     // Catch: Exception -> L15
        return null;
    L15:
        Toast.makeText(r10, R.string.file_cant_delete, 0).show();     // Catch: Throwable -> L17
    L16:
        return null;
    }

    public static String w(long r4) {
        if (r4 >= 1) goto L5;
        return "";
    L5:
        DecimalFormat r3 = new DecimalFormat("0.00");
        float r5 = r4;
        if (r5 >= 1048576.0f) goto L10;
        return r3.format(r5 / 1024.0f) + " Kb";
    L10:
        if (r5 >= 1.0737418E9f) goto L14;
        return r3.format(r5 / 1048576.0f) + " MB";
    L14:
        if (r5 < 1.0995116E12f) goto L16;
        return "";
    L16:
        return r3.format(r5 / 1.0737418E9f) + " GB";
    }

    public static Uri x(final Activity r9, File r10, final boolean r11) {
        String r3 = r10.getAbsolutePath();     // Catch: Exception -> L15
        ContentResolver r4 = r9.getContentResolver();     // Catch: Exception -> L15
        Uri r5 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;     // Catch: Exception -> L15
        Cursor r6 = r4.query(r5, new String[]{"_id"}, "_data=? ", new String[]{r3}, null);     // Catch: Exception -> L15
        if (r6 == null) goto L10;
        if (r6.moveToFirst() == false) goto L10;
        int r12 = r6.getInt(r6.getColumnIndex("_id"));     // Catch: Exception -> L15
        r6.close();     // Catch: Exception -> L15
        return Uri.withAppendedPath(r5, "" + r12);
    L10:
        if (r10.exists() == false) goto L13;
        ContentValues r13 = new ContentValues();     // Catch: Exception -> L15
        r13.put("_data", r3);     // Catch: Exception -> L15
        return r9.getContentResolver().insert(r5, r13);
    L13:
        r9.runOnUiThread(new a(r11, r9));     // Catch: Exception -> L15
        return null;
    L15:
        r9.runOnUiThread(new b(r11, r9));
        return null;
    }

    public static void y(final Context r3, final ArrayList r4) {
        final ArrayList r5 = new ArrayList();
        new AnonymousClass5(r4, r3, r5).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public static void z(final Activity r3, final ArrayList r4) {
        final ArrayList r5 = new ArrayList();
        new AnonymousClass4(r4, r3, r5).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }
}
