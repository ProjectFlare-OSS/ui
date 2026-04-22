package ads_mobile_sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.os.SystemClock;
import defpackage.bs3;
import defpackage.mr4;
import defpackage.s82;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vv1 extends SQLiteOpenHelper {
    public static final String f = bs3.i0("\n      CREATE TABLE offline_buffered_pings (timestamp INTEGER PRIMARY_KEY, gws_query_id TEXT, url TEXT, event_state INTEGER)\n      ").toString();
    public final defpackage.kf0 a;
    public final mr4 b;
    public final fw1 c;
    public final u73 d;
    public final yc2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv1(Context context, defpackage.kf0 kf0Var, int i, mr4 mr4Var, fw1 fw1Var, u73 u73Var) {
        super(context, "AdMobOfflineBufferedPings.db", (SQLiteDatabase.CursorFactory) null, i);
        context.getClass();
        kf0Var.getClass();
        mr4Var.getClass();
        fw1Var.getClass();
        u73Var.getClass();
        this.a = kf0Var;
        this.b = mr4Var;
        this.c = fw1Var;
        this.d = u73Var;
        this.e = defpackage.ll0.a();
    }

    public final String[] a(SQLiteDatabase sQLiteDatabase) {
        nv1 nv1Var = nv1.READY_TO_PING;
        Cursor cursorQuery = sQLiteDatabase.query("offline_buffered_pings", new String[]{"timestamp", "url"}, "event_state = 1", null, null, null, "timestamp ASC", null);
        cursorQuery.getClass();
        String[] strArr = new String[cursorQuery.getCount()];
        int i = 0;
        while (cursorQuery.moveToNext()) {
            int columnIndex = cursorQuery.getColumnIndex("timestamp");
            int columnIndex2 = cursorQuery.getColumnIndex("url");
            if (columnIndex2 != -1) {
                long j = cursorQuery.getLong(columnIndex);
                String string = cursorQuery.getString(columnIndex2);
                string.getClass();
                strArr[i] = a(j, string);
            }
            i++;
        }
        cursorQuery.close();
        return strArr;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL(f);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    public static final void a(vv1 vv1Var, SQLiteDatabase sQLiteDatabase) {
        vv1Var.getClass();
        sQLiteDatabase.beginTransaction();
        try {
            String[] strArrA = vv1Var.a(sQLiteDatabase);
            nv1 nv1Var = nv1.READY_TO_PING;
            sQLiteDatabase.delete("offline_buffered_pings", "event_state = ?", new String[]{String.valueOf(1)});
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            for (String str : strArrA) {
                if (str != null) {
                    u73 u73Var = vv1Var.d;
                    Uri uri = Uri.parse(str);
                    uri.getClass();
                    u73Var.getClass();
                    u73Var.e.l(new defpackage.gm2(uri, null));
                }
            }
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    public final String a(long j, String str) {
        if (str == null) {
            return "";
        }
        Uri uri = Uri.parse(str);
        this.b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        String encodedQuery = uri.getEncodedQuery();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        builderClearQuery.appendQueryParameter("bd", String.valueOf(jElapsedRealtime));
        return s82.y(builderClearQuery.build().toString(), "&", encodedQuery);
    }
}
