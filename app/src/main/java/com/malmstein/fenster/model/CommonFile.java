package com.malmstein.fenster.model;

/* JADX INFO: loaded from: classes5.dex */
public class CommonFile extends BaseFile {
    private static final String TAG = "CommonFile";
    private static final long serialVersionUID = 1;
    long date;
    boolean isDirectory;
    boolean isFindDuplicate;
    String name;
    String path;
    String permisson;

    public CommonFile(String r3, String r4, String r5, long r6, boolean r7, boolean r8) {
        this.name = r3;
        this.date = r6;
        this.isDirectory = r7;
        this.path = r4;
        this.permisson = r5;
    }

    public boolean equals(Object r3) {
        if (this.isFindDuplicate == false) goto L7;
        return ((CommonFile) r3).getFileInfo().equals(getFileInfo());
    L7:
        return this.path.equalsIgnoreCase(((CommonFile) r3).getPath());
    }

    public long getDate() {
        return this.date;
    }

    public String getName() {
        return this.name;
    }

    public String getPath() {
        return this.path;
    }

    public String getPermisson() {
        return this.permisson;
    }

    public int hashCode() {
        if (this.isFindDuplicate == false) goto L7;
        return getFileInfo().hashCode();
    L7:
        return this.path.hashCode();
    }

    public boolean isDirectory() {
        return this.isDirectory;
    }

    @Override // com.malmstein.fenster.model.BaseFile
    public void setFindDuplicate(boolean r3) {
        this.isFindDuplicate = r3;
    }

    @Override // com.malmstein.fenster.model.BaseFile
    public String toString() {
        return "CommonFile{date=" + this.date + ", isDirectory=" + this.isDirectory + ", permisson='" + this.permisson + "', name='" + this.name + "', path='" + this.path + "'count " + this.count + '}';
    }
}
