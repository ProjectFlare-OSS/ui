package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class k81 implements xu3 {
    public final SQLiteProgram a;

    public k81(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.a = sQLiteProgram;
    }

    @Override // defpackage.xu3
    public final void G(int i) {
        this.a.bindNull(i);
    }

    @Override // defpackage.xu3
    public final void a(int i, long j) {
        this.a.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.xu3
    public final void g(int i, String str) {
        str.getClass();
        this.a.bindString(i, str);
    }

    @Override // defpackage.xu3
    public final void k() {
        this.a.clearBindings();
    }

    @Override // defpackage.xu3
    public final void l(int i, double d) {
        this.a.bindDouble(i, d);
    }

    @Override // defpackage.xu3
    public final void v(int i, byte[] bArr) {
        this.a.bindBlob(i, bArr);
    }
}
