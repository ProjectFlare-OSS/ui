package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s64 implements zv3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qb3 b;

    public /* synthetic */ s64(qb3 qb3Var, int i) {
        this.a = i;
        this.b = qb3Var;
    }

    @Override // defpackage.zv3
    public final Object c() {
        SQLiteDatabase sQLiteDatabaseB;
        int i = this.a;
        qb3 qb3Var = this.b;
        boolean z = false;
        switch (i) {
            case 0:
                qb3Var.getClass();
                int i2 = f40.e;
                o14 o14Var = new o14(7, z);
                o14Var.b = null;
                o14Var.c = new ArrayList();
                o14Var.d = null;
                o14Var.e = "";
                HashMap map = new HashMap();
                sQLiteDatabaseB = qb3Var.b();
                sQLiteDatabaseB.beginTransaction();
                try {
                    f40 f40Var = (f40) qb3.q(sQLiteDatabaseB.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new j(qb3Var, map, o14Var, 16));
                    sQLiteDatabaseB.setTransactionSuccessful();
                    return f40Var;
                } finally {
                }
            default:
                long jB = qb3Var.b.b() - qb3Var.d.d;
                sQLiteDatabaseB = qb3Var.b();
                sQLiteDatabaseB.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jB)};
                    Cursor cursorRawQuery = sQLiteDatabaseB.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            qb3Var.h(cursorRawQuery.getInt(0), a02.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseB.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseB.setTransactionSuccessful();
                    sQLiteDatabaseB.endTransaction();
                    return Integer.valueOf(iDelete);
                } finally {
                }
        }
    }
}
