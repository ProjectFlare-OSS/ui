package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ub0 implements rb3 {
    public final rb3 a;

    public ub0(rb3 rb3Var) {
        this.a = rb3Var;
    }

    @Override // defpackage.rb3
    public final String C(int i) {
        return this.a.C(i);
    }

    @Override // defpackage.rb3
    public final boolean N() {
        return this.a.N();
    }

    @Override // defpackage.rb3
    public final void a(int i, long j) {
        this.a.a(i, j);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        rb3 rb3Var = this.a;
        rb3Var.reset();
        rb3Var.k();
    }

    @Override // defpackage.rb3
    public final int getColumnCount() {
        return this.a.getColumnCount();
    }

    @Override // defpackage.rb3
    public final String getColumnName(int i) {
        return this.a.getColumnName(i);
    }

    @Override // defpackage.rb3
    public final long getLong(int i) {
        return this.a.getLong(i);
    }

    @Override // defpackage.rb3
    public final boolean isNull(int i) {
        return this.a.isNull(i);
    }

    @Override // defpackage.rb3
    public final void k() {
        this.a.k();
    }

    @Override // defpackage.rb3
    public final void r(int i, String str) {
        str.getClass();
        this.a.r(i, str);
    }

    @Override // defpackage.rb3
    public final void reset() {
        this.a.reset();
    }

    @Override // defpackage.rb3
    public final boolean t() {
        return this.a.t();
    }
}
