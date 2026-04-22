package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e81 implements Closeable {
    public static final String[] b = new String[0];
    public static final ku1 c;
    public static final ku1 d;
    public final SQLiteDatabase a;

    static {
        r5 r5Var = new r5(6);
        su1 su1Var = su1.a;
        c = n52.v(su1Var, r5Var);
        d = n52.v(su1Var, new r5(7));
    }

    public e81(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    public final boolean I() {
        return this.a.inTransaction();
    }

    public final void b() {
        this.a.beginTransaction();
    }

    public final void c() {
        this.a.beginTransactionNonExclusive();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final l81 d(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.a.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new l81(sQLiteStatementCompileStatement);
    }

    public final void e() {
        this.a.endTransaction();
    }

    public final void h(String str) {
        this.a.execSQL(str);
    }

    public final boolean isOpen() {
        return this.a.isOpen();
    }

    public final void n(Object[] objArr) {
        this.a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final Cursor p(yu3 yu3Var) {
        final c81 c81Var = new c81(yu3Var);
        Cursor cursorRawQueryWithFactory = this.a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: d81
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) c81Var.a(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, yu3Var.q(), b, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    public final void q() {
        this.a.setTransactionSuccessful();
    }
}
