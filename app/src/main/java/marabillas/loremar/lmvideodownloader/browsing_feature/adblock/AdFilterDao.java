package marabillas.loremar.lmvideodownloader.browsing_feature.adblock;

import androidx.room.Dao;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Dao
public interface AdFilterDao {
    void a(List r3);

    void deleteAll();

    List getAll();
}
