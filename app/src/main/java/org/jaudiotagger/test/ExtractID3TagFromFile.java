package org.jaudiotagger.test;

import java.io.File;
import javax.swing.filechooser.FileFilter;
import org.jaudiotagger.audio.mp3.MP3File;

/* JADX INFO: loaded from: classes6.dex */
public class ExtractID3TagFromFile {
    public static final String IDENT = "$Id$";

    final class MP3FileFilter extends FileFilter implements java.io.FileFilter {
        private final boolean allowDirectories;
        final /* synthetic */ ExtractID3TagFromFile this$0;

        public MP3FileFilter(ExtractID3TagFromFile r3) {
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

        private MP3FileFilter(ExtractID3TagFromFile r3, boolean r4) {
            this.this$0 = r3;
            this.allowDirectories = r4;
        }
    }

    public ExtractID3TagFromFile() {
    }

    public static void main(String[] r7) {
        new ExtractID3TagFromFile();
        if (r7.length == 2) goto L5;
        System.err.println("usage ExtractID3TagFromFile Filename FilenameOut");
        System.err.println("      You must enter the file to extract the tag from and where to extract to");
        System.exit(1);
    L5:
        File r3 = new File(r7[0]);
        File r4 = new File(r7[1]);
        if (r3.isFile() == true) goto L12;
        System.err.println("usage ExtractID3TagFromFile Filename FilenameOut");
        System.err.println("      File " + r7[0] + " could not be found");
        System.exit(1);
    L12:
        new MP3File(r3).extractID3v2TagDataIntoFile(r4);     // Catch: Exception -> L10
        return;
    L10:
        System.err.println("Unable to extract tag");
        System.exit(1);
    }
}
