package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n45 {
    public final String a;
    public long b;
    public final /* synthetic */ s45 c;

    public n45(s45 s45Var, String str, long j) {
        this.c = s45Var;
        n95.g(str);
        this.a = str;
        this.b = s45Var.a0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)}, -1L);
    }

    public final List a() {
        List list;
        s45 s45Var = this.c;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(this.b);
        String str = this.a;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = s45Var.e0().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, strValueOf}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(3);
                        boolean z = cursorQuery.getLong(5) == 1;
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j > this.b) {
                            this.b = j;
                        }
                        try {
                            nh5 nh5Var = (nh5) xf5.c0(oh5.y(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            nh5Var.c();
                            ((oh5) nh5Var.b).E(string);
                            long j3 = cursorQuery.getLong(2);
                            nh5Var.c();
                            ((oh5) nh5Var.b).F(j3);
                            arrayList.add(new l45(j, j2, z, (oh5) nh5Var.f()));
                        } catch (IOException e) {
                            if5 if5Var = ((ji5) s45Var.b).f;
                            ji5.l(if5Var);
                            if5Var.g.d(if5.x(str), e, "Data loss. Failed to merge raw event. appId");
                        }
                    } while (cursorQuery.moveToNext());
                } else {
                    list = Collections.EMPTY_LIST;
                }
            } catch (SQLiteException e2) {
                if5 if5Var2 = ((ji5) s45Var.b).f;
                ji5.l(if5Var2);
                if5Var2.g.d(if5.x(str), e2, "Data loss. Error querying raw events batch. appId");
                list = arrayList;
            }
            return list;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public n45(s45 s45Var, String str) {
        this.c = s45Var;
        n95.g(str);
        this.a = str;
        this.b = -1L;
    }
}
