package org.jaudiotagger.audio.generic;

import java.io.File;
import java.util.Iterator;
import java.util.Vector;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.ModifyVetoException;

/* JADX INFO: loaded from: classes7.dex */
public class ModificationHandler implements AudioFileModificationListener {
    private Vector<AudioFileModificationListener> listeners;

    public ModificationHandler() {
        this.listeners = new Vector();
    }

    public void addAudioFileModificationListener(AudioFileModificationListener r3) {
        if (this.listeners.contains(r3) == true) goto L6;
        this.listeners.add(r3);
        return;
    }

    @Override // org.jaudiotagger.audio.generic.AudioFileModificationListener
    public void fileModified(AudioFile r3, File r4) throws ModifyVetoException {
        Iterator<AudioFileModificationListener> r5 = this.listeners.iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        AudioFileModificationListener r6 = r5.next();
        r6.fileModified(r3, r4);     // Catch: ModifyVetoException -> L8
    L8:
        e = move-exception;
        vetoThrown(r6, r3, e);
        throw e;
    }

    @Override // org.jaudiotagger.audio.generic.AudioFileModificationListener
    public void fileOperationFinished(File r3) {
        Iterator<AudioFileModificationListener> r4 = this.listeners.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().fileOperationFinished(r3);
        goto L4
    }

    @Override // org.jaudiotagger.audio.generic.AudioFileModificationListener
    public void fileWillBeModified(AudioFile r3, boolean r4) throws ModifyVetoException {
        Iterator<AudioFileModificationListener> r5 = this.listeners.iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        AudioFileModificationListener r6 = r5.next();
        r6.fileWillBeModified(r3, r4);     // Catch: ModifyVetoException -> L8
    L8:
        e = move-exception;
        vetoThrown(r6, r3, e);
        throw e;
    }

    public void removeAudioFileModificationListener(AudioFileModificationListener r3) {
        if (this.listeners.contains(r3) == false) goto L6;
        this.listeners.remove(r3);
        return;
    }

    @Override // org.jaudiotagger.audio.generic.AudioFileModificationListener
    public void vetoThrown(AudioFileModificationListener r3, AudioFile r4, ModifyVetoException r5) {
        Iterator<AudioFileModificationListener> r6 = this.listeners.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().vetoThrown(r3, r4, r5);
        goto L4
    }
}
