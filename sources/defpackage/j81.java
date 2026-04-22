package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j81 implements wu3 {
    public final Context a;
    public final String b;
    public final qn1 c;
    public final boolean d;
    public final aw3 e;
    public boolean f;

    public j81(Context context, String str, qn1 qn1Var, boolean z) {
        context.getClass();
        qn1Var.getClass();
        this.a = context;
        this.b = str;
        this.c = qn1Var;
        this.d = z;
        this.e = new aw3(new b7(4, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        aw3 aw3Var = this.e;
        if (aw3Var.a()) {
            ((i81) aw3Var.getValue()).close();
        }
    }

    @Override // defpackage.wu3
    public final String getDatabaseName() {
        return this.b;
    }

    @Override // defpackage.wu3
    public final void setWriteAheadLoggingEnabled(boolean z) {
        aw3 aw3Var = this.e;
        if (aw3Var.a()) {
            ((i81) aw3Var.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.f = z;
    }

    @Override // defpackage.wu3
    public final e81 y() {
        return ((i81) this.e.getValue()).b(true);
    }
}
