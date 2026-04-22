package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bu2 implements rb3 {
    public final rb3 a;
    public final long b;
    public final /* synthetic */ hu2 c;

    public bu2(hu2 hu2Var, rb3 rb3Var) {
        rb3Var.getClass();
        this.c = hu2Var;
        this.a = rb3Var;
        this.b = w22.i();
    }

    @Override // defpackage.rb3
    public final String C(int i) {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            return this.a.C(i);
        }
        sg0.e0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rb3
    public final boolean N() {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            return this.a.N();
        }
        sg0.e0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rb3
    public final void a(int i, long j) {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            this.a.a(i, j);
        } else {
            sg0.e0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            this.a.close();
        } else {
            sg0.e0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rb3
    public final int getColumnCount() {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            return this.a.getColumnCount();
        }
        sg0.e0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rb3
    public final String getColumnName(int i) {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            return this.a.getColumnName(i);
        }
        sg0.e0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rb3
    public final long getLong(int i) {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            return this.a.getLong(i);
        }
        sg0.e0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rb3
    public final boolean isNull(int i) {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            return this.a.isNull(i);
        }
        sg0.e0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.rb3
    public final void k() {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            this.a.k();
        } else {
            sg0.e0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rb3
    public final void r(int i, String str) {
        str.getClass();
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            this.a.r(i, str);
        } else {
            sg0.e0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.rb3
    public final void reset() {
        if (this.c.e) {
            sg0.e0(21, "Statement is recycled");
            throw null;
        }
        if (this.b == w22.i()) {
            this.a.reset();
        } else {
            sg0.e0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
