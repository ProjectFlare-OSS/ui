package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class av3 extends cv3 {
    public final /* synthetic */ int d = 1;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av3(e81 e81Var, String str) {
        super(e81Var, str);
        e81Var.getClass();
        str.getClass();
        this.e = e81Var.d(str);
    }

    @Override // defpackage.rb3
    public final String C(int i) {
        switch (this.d) {
            case 0:
                return ((bv3) this.e).C(i);
            case 1:
                b();
                sg0.e0(21, "no row");
                throw null;
            default:
                b();
                sg0.e0(21, "no row");
                throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    @Override // defpackage.rb3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean N() throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            r6 = this;
            int r0 = r6.d
            e81 r1 = r6.a
            java.lang.Object r2 = r6.e
            r3 = 0
            switch(r0) {
                case 0: goto L85;
                case 1: goto L7a;
                default: goto La;
            }
        La:
            zu3 r2 = (defpackage.zu3) r2
            int r6 = r2.ordinal()
            if (r6 == 0) goto L73
            r0 = 1
            if (r6 == r0) goto L6f
            r0 = 2
            if (r6 == r0) goto L6b
            r0 = 3
            if (r6 == r0) goto L67
            r0 = 4
            if (r6 != r0) goto L63
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            android.database.sqlite.SQLiteDatabase r0 = r1.a
            ku1 r2 = defpackage.e81.d
            java.lang.Object r4 = r2.getValue()
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4
            if (r4 == 0) goto L5f
            ku1 r4 = defpackage.e81.c
            java.lang.Object r5 = r4.getValue()
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5
            if (r5 == 0) goto L5f
            java.lang.Object r1 = r2.getValue()
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
            r1.getClass()
            java.lang.Object r2 = r4.getValue()
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2
            r2.getClass()
            r4 = 0
            java.lang.Object r0 = r2.invoke(r0, r4)
            if (r0 == 0) goto L59
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r4, r6, r4}
            r1.invoke(r0, r6)
            goto L79
        L59:
            java.lang.String r6 = "Required value was null."
            defpackage.xw.p(r6)
            goto L79
        L5f:
            r1.b()
            goto L79
        L63:
            defpackage.ki4.a()
            goto L79
        L67:
            r1.c()
            goto L79
        L6b:
            r1.b()
            goto L79
        L6f:
            r1.e()
            goto L79
        L73:
            r1.q()
            r1.e()
        L79:
            return r3
        L7a:
            r6.b()
            l81 r2 = (defpackage.l81) r2
            android.database.sqlite.SQLiteStatement r6 = r2.b
            r6.execute()
            return r3
        L85:
            bv3 r2 = (defpackage.bv3) r2
            boolean r6 = r2.N()
            java.lang.String r0 = r2.C(r3)
            java.lang.String r2 = "wal"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L9d
            android.database.sqlite.SQLiteDatabase r0 = r1.a
            r0.enableWriteAheadLogging()
            goto La2
        L9d:
            android.database.sqlite.SQLiteDatabase r0 = r1.a
            r0.disableWriteAheadLogging()
        La2:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av3.N():boolean");
    }

    @Override // defpackage.rb3
    public final void a(int i, long j) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                ((bv3) obj).a(i, j);
                return;
            case 1:
                b();
                ((l81) obj).a(i, j);
                return;
            default:
                b();
                sg0.e0(25, "column index out of range");
                throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                ((bv3) obj).close();
                break;
            case 1:
                ((l81) obj).close();
                this.c = true;
                break;
            default:
                this.c = true;
                break;
        }
    }

    @Override // defpackage.rb3
    public final int getColumnCount() {
        switch (this.d) {
            case 0:
                break;
            case 1:
                b();
                break;
            default:
                b();
                break;
        }
        return 0;
    }

    @Override // defpackage.rb3
    public final String getColumnName(int i) {
        switch (this.d) {
            case 0:
                return ((bv3) this.e).getColumnName(i);
            case 1:
                b();
                sg0.e0(21, "no row");
                throw null;
            default:
                b();
                sg0.e0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.rb3
    public final long getLong(int i) {
        switch (this.d) {
            case 0:
                return ((bv3) this.e).getLong(i);
            case 1:
                b();
                sg0.e0(21, "no row");
                throw null;
            default:
                b();
                sg0.e0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.rb3
    public final boolean isNull(int i) {
        switch (this.d) {
            case 0:
                return ((bv3) this.e).isNull(i);
            case 1:
                b();
                sg0.e0(21, "no row");
                throw null;
            default:
                b();
                sg0.e0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.cv3, defpackage.rb3
    public void k() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                ((bv3) obj).k();
                break;
            case 1:
                b();
                ((l81) obj).k();
                break;
            default:
                super.k();
                break;
        }
    }

    @Override // defpackage.rb3
    public final void r(int i, String str) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                str.getClass();
                ((bv3) obj).r(i, str);
                return;
            case 1:
                str.getClass();
                b();
                ((l81) obj).g(i, str);
                return;
            default:
                str.getClass();
                b();
                sg0.e0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.cv3, defpackage.rb3
    public void reset() {
        switch (this.d) {
            case 0:
                ((bv3) this.e).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    @Override // defpackage.rb3
    public boolean t() {
        switch (this.d) {
            case 0:
                return ((bv3) this.e).t();
            default:
                return super.t();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av3(e81 e81Var, String str, bv3 bv3Var) {
        super(e81Var, str);
        e81Var.getClass();
        str.getClass();
        this.e = bv3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av3(e81 e81Var, String str, zu3 zu3Var) {
        super(e81Var, str);
        e81Var.getClass();
        str.getClass();
        this.e = zu3Var;
    }
}
