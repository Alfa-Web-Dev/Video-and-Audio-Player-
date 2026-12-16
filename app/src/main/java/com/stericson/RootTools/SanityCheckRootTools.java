package com.stericson.RootTools;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.StrictMode;
import android.widget.ScrollView;
import android.widget.TextView;
import com.stericson.RootShell.exceptions.RootDeniedException;
import com.stericson.RootShell.execution.Shell;
import com.stericson.RootTools.containers.Permissions;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public class SanityCheckRootTools extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScrollView f79679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f79680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressDialog f79681c;

    private class SanityCheckThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f79683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SanityCheckRootTools f79684b;

        public SanityCheckThread(SanityCheckRootTools r3, Context r4, Handler r5) {
            this.f79684b = r3;
            this.f79683a = r5;
        }

        static /* synthetic */ void a(SanityCheckThread r3, int r4, String r5) {
            r3.b(r4, r5);
        }

        private void b(int r4, String r5) {
            Message r3 = this.f79683a.obtainMessage();
            Bundle r6 = new Bundle();
            r6.putInt("action", r4);
            r6.putString("text", r5);
            r3.setData(r6);
            this.f79683a.sendMessage(r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            b(1, null);
            b(4, "Testing getPath");
            b(3, "[ getPath ]\n");
            Iterator r3 = RootTools.l().iterator();     // Catch: Exception -> L8
        L5:
            if (r3.hasNext() == false) goto L10;
            b(3, ((String) r3.next()) + " k\n\n");     // Catch: Exception -> L8
        L10:
            b(4, "Testing A ton of commands");
            b(3, "[ Ton of Commands ]\n");
            final int r6 = 0;
            Object[] r7 = 0;
            Object[] r8 = 0;
            Object[] r9 = 0;
            Object[] r10 = 0;
            Object[] r11 = 0;
            Object[] r12 = 0;
            int r4 = 0;
        L12:
            if (r4 >= 100) goto L14;
            RootTools.c("/system/xbin/busybox");
            r4 = r4 + 1;
            goto L12
        L14:
            b(4, "Testing Find Binary");
            boolean r5 = RootTools.t();
            b(3, "[ Checking Root ]\n");
            b(3, r5 + " k\n\n");
            b(4, "Testing file exists");
            b(3, "[ Checking Exists() ]\n");
            b(3, RootTools.c("/system/sbin/[") + " k\n\n");
            b(4, "Testing Is Access Given");
            boolean r13 = RootTools.s();
            b(3, "[ Checking for Access to Root ]\n");
            b(3, r13 + " k\n\n");
            b(4, "Testing Remount");
            boolean r14 = RootTools.x("/system", "rw");
            b(3, "[ Remounting System as RW ]\n");
            b(3, r14 + " k\n\n");
            b(4, "Testing CheckUtil");
            b(3, "[ Checking busybox is setup ]\n");
            b(3, RootTools.a("busybox") + " k\n\n");
            b(4, "Testing getBusyBoxVersion");
            b(3, "[ Checking busybox version ]\n");
            b(3, RootTools.g("/system/xbin/") + " k\n\n");
            b(4, "Testing fixUtils");     // Catch: Exception -> L17
            b(3, "[ Checking Utils ]\n");     // Catch: Exception -> L17
            b(3, RootTools.e(new String[]{"ls", "rm", "ln", "dd", "chmod", "mount"}) + " k\n\n");     // Catch: Exception -> L17
        L67:
            b(4, "Testing getSymlink");     // Catch: Exception -> L21
            b(3, "[ Checking [[ for symlink ]\n");     // Catch: Exception -> L21
            b(3, RootTools.r("/system/bin/[[") + " k\n\n");     // Catch: Exception -> L21
        L23:
            b(4, "Testing getInode");
            b(3, "[ Checking Inodes ]\n");
            b(3, RootTools.i("/system/bin/busybox") + " k\n\n");
            b(4, "Testing GetBusyBoxapplets");
            b(3, "[ Getting all available Busybox applets ]\n");     // Catch: Exception -> L29
            Iterator r15 = RootTools.f("/data/data/stericson.busybox/files/bb/busybox").iterator();     // Catch: Exception -> L29
        L26:
            if (r15.hasNext() == false) goto L31;
            b(3, ((String) r15.next()) + " k\n\n");     // Catch: Exception -> L29
        L31:
            b(4, "Testing GetBusyBox version in a special directory!");
            b(3, "[ Testing GetBusyBox version in a special directory! ]\n");     // Catch: Exception -> L34
            b(3, RootTools.g("/data/data/stericson.busybox/files/bb/") + " k\n\n");     // Catch: Exception -> L34
        L36:
            b(4, "Testing getFilePermissionsSymlinks");
            Permissions r16 = RootTools.h("/system/xbin/busybox");
            b(3, "[ Checking busybox permissions and symlink ]\n");
            if (r16 == null) goto L39;
            b(3, "Symlink: " + r16.d() + " k\n\n");
            b(3, "Group Permissions: " + r16.a() + " k\n\n");
            b(3, "Owner Permissions: " + r16.b() + " k\n\n");
            b(3, "Permissions: " + r16.c() + " k\n\n");
            b(3, "Type: " + r16.e() + " k\n\n");
            b(3, "User Permissions: " + r16.f() + " k\n\n");
        L40:
            b(4, "Testing output capture");
            b(3, "[ busybox ash --help ]\n");
            Shell r17 = RootTools.m(true);     // Catch: Exception -> L43
            final String[] r18 = {"busybox ash --help"};     // Catch: Exception -> L43
            r17.w(new AnonymousClass1(this, r6, r18));     // Catch: Exception -> L43
            b(4, "getevent - /dev/input/event0");     // Catch: Exception -> L43
            b(3, "[ getevent - /dev/input/event0 ]\n");     // Catch: Exception -> L43
            final String[] r19 = {"getevent /dev/input/event0"};     // Catch: Exception -> L43
            final Object[] r20 = r12 == true ? 1 : 0;
            final Object[] r21 = r11 == true ? 1 : 0;
            r17.w(new AnonymousClass2(this, r20, r21, r19));     // Catch: Exception -> L43
        L45:
            b(4, "Switching RootContext - SYSTEM_APP");
            b(3, "[ Switching Root Context - SYSTEM_APP ]\n");
            Shell r22 = RootTools.p(true, Shell.ShellContext.f79664e);     // Catch: Exception -> L48
            final String[] r23 = {"id"};     // Catch: Exception -> L48
            final Object[] r24 = r10 == true ? 1 : 0;
            r22.w(new AnonymousClass3(this, r24, r23));     // Catch: Exception -> L48
            b(4, "Testing PM");     // Catch: Exception -> L48
            b(3, "[ Testing pm list packages -d ]\n");     // Catch: Exception -> L48
            final String[] r25 = {"sh /system/bin/pm list packages -d"};     // Catch: Exception -> L48
            final Object[] r26 = r9 == true ? 1 : 0;
            r22.w(new AnonymousClass4(this, r26, r25));     // Catch: Exception -> L48
        L50:
            b(4, "Switching RootContext - UNTRUSTED");
            b(3, "[ Switching Root Context - UNTRUSTED ]\n");
            Shell r27 = RootTools.p(true, Shell.ShellContext.f79666g);     // Catch: Exception -> L53
            final String[] r28 = {"id"};     // Catch: Exception -> L53
            final Object[] r29 = r8 == true ? 1 : 0;
            r27.w(new AnonymousClass5(this, r29, r28));     // Catch: Exception -> L53
        L55:
            b(4, "Testing df");
            long r30 = RootTools.q("/data");
            b(3, "[ Checking /data partition size]\n");
            b(3, r30 + "k\n\n");
            Shell r31 = RootTools.m(true);     // Catch: Exception -> L58
            final String[] r32 = {"echo done"};     // Catch: Exception -> L58
            final int r33 = 42;
            final Object[] r34 = r7 == true ? 1 : 0;
            r31.w(new AnonymousClass6(this, r33, r34, r32));     // Catch: Exception -> L58
            return;
        L58:
            e = move-exception;
            e.printStackTrace();
            return;
        L53:
            e = move-exception;
            e.printStackTrace();
        L48:
            e = move-exception;
            e.printStackTrace();
        L43:
            e = move-exception;
            e.printStackTrace();
            goto L45
        L39:
            b(3, "Permissions == null k\n\n");
        L34:
            e = move-exception;
            e.printStackTrace();
        L29:
            e = move-exception;
            e.printStackTrace();
        L21:
            e = move-exception;
            e.printStackTrace();
        L17:
            e = move-exception;
            e.printStackTrace();
        L8:
            e = move-exception;
            e.printStackTrace();
            goto L10
        }
    }

    private class TestHandler extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SanityCheckRootTools f79692a;

        private TestHandler(SanityCheckRootTools r3) {
            this.f79692a = r3;
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            int r4 = r3.getData().getInt("action");
            String r5 = r3.getData().getString("text");
            if (r4 != 1) goto L5;
            SanityCheckRootTools.b(this.f79692a).show();
            SanityCheckRootTools.b(this.f79692a).setMessage("Running Root Library Tests...");
            return;
        L5:
            if (r4 != 2) goto L7;
            if (r5 == null) goto L17;
            this.f79692a.c(r5);
        L17:
            SanityCheckRootTools.b(this.f79692a).hide();
            return;
        L7:
            if (r4 != 3) goto L9;
            this.f79692a.c(r5);
            return;
        L9:
            if (r4 == 4) goto L11;
            return;
        L11:
            SanityCheckRootTools.b(this.f79692a).setMessage(r5);
        }

        /* synthetic */ TestHandler(SanityCheckRootTools r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    static /* synthetic */ ScrollView a(SanityCheckRootTools r3) {
        return r3.f79679a;
    }

    static /* synthetic */ ProgressDialog b(SanityCheckRootTools r3) {
        return r3.f79681c;
    }

    protected void c(CharSequence r3) {
        this.f79680b.append(r3);
        this.f79679a.post(new AnonymousClass1(this));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r3) {
        super.onCreate(r3);
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectDiskReads().detectDiskWrites().detectNetwork().penaltyLog().build());
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().detectLeakedSqlLiteObjects().detectLeakedClosableObjects().penaltyLog().penaltyDeath().build());
        RootTools.f79677b = true;
        TextView r4 = new TextView(this);
        this.f79680b = r4;
        r4.setText("");
        ScrollView r5 = new ScrollView(this);
        this.f79679a = r5;
        r5.addView(this.f79680b);
        setContentView(this.f79679a);
        c("SanityCheckRootTools \n\n");
        if (RootTools.t() == false) goto L5;
        c("Root found.\n");
    L24:
        Shell.L();     // Catch: RootDeniedException -> L8 TimeoutException -> L10 IOException -> L12
    L22:
    L20:
        c("ERROR: could not determine root access to this device.\n");
        return;
    L15:
        if (RootTools.s() == true) goto L18;
        c("ERROR: No root access to this device.\n");     // Catch: Exception -> L20
        return;
    L18:
        ProgressDialog r6 = new ProgressDialog(this);
        this.f79681c = r6;
        r6.setCancelable(false);
        this.f79681c.setProgressStyle(0);
        new SanityCheckThread(this, this, new TestHandler(this, null)).start();
        return;
    L8:
        e = move-exception;
        c("[ ROOT DENIED EXCEPTION! ]\n");
        e.printStackTrace();
    L12:
        e = move-exception;
        e.printStackTrace();
    L10:
        e = move-exception;
        c("[ TIMEOUT EXCEPTION! ]\n");
        e.printStackTrace();
        goto L22
    L5:
        c("Root not found");
        goto L24
    }
}
