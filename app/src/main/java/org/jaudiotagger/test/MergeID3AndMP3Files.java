package org.jaudiotagger.test;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public class MergeID3AndMP3Files {
    private static int count;
    private static int failed;

    public final class DirFilter implements FileFilter {
        public static final String IDENT = "$Id$";
        final /* synthetic */ MergeID3AndMP3Files this$0;

        public DirFilter(MergeID3AndMP3Files r3) {
            this.this$0 = r3;
        }

        @Override // java.io.FileFilter
        public final boolean accept(File r3) {
            return r3.isDirectory();
        }
    }

    final class MP3FileFilter extends javax.swing.filechooser.FileFilter implements FileFilter {
        private final boolean allowDirectories;
        final /* synthetic */ MergeID3AndMP3Files this$0;

        public MP3FileFilter(MergeID3AndMP3Files r3) {
            this(r3, false);
        }

        @Override // java.io.FileFilter
        public final boolean accept(File r3) {
            if (r3.getName().toLowerCase().endsWith(".mp3") == false) goto L5;
            return true;
        L5:
            if (r3.isDirectory() == true) goto L7;
            return false;
        L7:
            if (this.allowDirectories == true) goto L14;
            return false;
        L14:
            return true;
        }

        public final String getDescription() {
            return ".mp3 Files";
        }

        private MP3FileFilter(MergeID3AndMP3Files r3, boolean r4) {
            this.this$0 = r3;
            this.allowDirectories = r4;
        }
    }

    static {
    }

    public MergeID3AndMP3Files() {
    }

    private static boolean append(File r9, File r10, File r11) {
        FileInputStream r3 = new FileInputStream(r9);     // Catch: IOException -> L7
        FileInputStream r4 = new FileInputStream(r10);     // Catch: IOException -> L7
        r11.getParentFile().mkdirs();     // Catch: IOException -> L7
        FileOutputStream r5 = new FileOutputStream(r11);     // Catch: IOException -> L7
        BufferedInputStream r6 = new BufferedInputStream(r3);     // Catch: IOException -> L7
        BufferedInputStream r7 = new BufferedInputStream(r4);     // Catch: IOException -> L7
        BufferedOutputStream r8 = new BufferedOutputStream(r5);     // Catch: IOException -> L7
    L4:
        int r12 = r6.read();     // Catch: IOException -> L7
        if (r12 <= (-1)) goto L9;
        r8.write(r12);     // Catch: IOException -> L7
    L9:
        int r13 = r7.read();     // Catch: IOException -> L7
        if (r13 <= (-1)) goto L12;
        r8.write(r13);     // Catch: IOException -> L7
        goto L9
    L12:
        r8.close();     // Catch: IOException -> L7
        r6.close();     // Catch: IOException -> L7
        r7.close();     // Catch: IOException -> L7
        r5.close();     // Catch: IOException -> L7
        r3.close();     // Catch: IOException -> L7
        r4.close();     // Catch: IOException -> L7
        if ((r9.length() + r10.length()) == r11.length()) goto L16;
        r11.delete();     // Catch: IOException -> L7
        return false;
    L16:
        return true;
    L7:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static File copyAudioToTmp(File r3, File r4, File r5) {
        File r6 = new File(r3.getPath(), r4.getName());
        append(r4, r5, r6);
        return r6;
    }

    public static void main(String[] r10) {
        MergeID3AndMP3Files r3 = new MergeID3AndMP3Files();
        if (r10.length != 0) goto L6;
        System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
        System.err.println("      You must enter the from dir,outputdir and the mp3file to append");
        System.exit(1);
    L8:
        File r4 = new File(r10[0]);
        if (r4.isDirectory() == true) goto L11;
        System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
        System.err.println("      Directory " + r10[0] + " could not be found");
        System.exit(1);
    L11:
        File r5 = new File(r10[1]);
        if (r4.isDirectory() == true) goto L14;
        System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
        System.err.println("      Directory " + r10[1] + " could not be found");
        System.exit(1);
    L14:
        File r6 = new File(r10[2]);
        if (r6.isFile() == true) goto L17;
        System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
        System.err.println("      Mp3File " + r10[2] + " could not be found");
        System.exit(1);
    L17:
        Date r11 = new Date();
        System.out.println("Started to merge from:" + r4.getPath() + " at " + DateFormat.getTimeInstance().format(r11));
        r3.scanSingleDir(r4, r5, r6);
        Date r12 = new Date();
        System.out.println("Finished to merge from:" + r4.getPath() + DateFormat.getTimeInstance().format(r12));
        System.out.println("Attempted  to merge:" + count);
        System.out.println("Successful to merge:" + (count - failed));
        System.out.println("Failed     to merge:" + failed);
        return;
    L6:
        if (r10.length == 3) goto L8;
        System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
        System.err.println("      Only three parameters accepted");
        System.exit(1);
        goto L8
    }

    private void scanSingleDir(File r9, File r10, File r11) {
        File[] r3 = r9.listFiles(new MP3FileFilter(this));
        int r4 = 0;
        if (r3.length <= 0) goto L12;
        int r5 = r3.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L12;
        File r7 = r3[r6];
        count++;
        copyAudioToTmp(r10, r7, r11);     // Catch: Throwable -> L9
    L11:
        r6 = r6 + 1;
    L9:
        th = move-exception;
        System.err.println("Unable to merge record:" + count + ":" + r11.getPath());
        failed = failed + 1;
        th.printStackTrace();
    L12:
        File[] r12 = r9.listFiles(new DirFilter(this));
        if (r12.length <= 0) goto L17;
        int r8 = r12.length;
    L15:
        if (r4 >= r8) goto L24;
        File r13 = r12[r4];
        scanSingleDir(r13, new File(r10, r13.getName()), r11);
        r4 = r4 + 1;
        goto L15
    L24:
        return;
    }
}
