package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j92 implements nd3 {
    public final y1 a;
    public final e54 b;
    public final oy0 c;

    public j92(e54 e54Var, oy0 oy0Var, y1 y1Var) {
        this.b = e54Var;
        oy0Var.getClass();
        this.c = oy0Var;
        this.a = y1Var;
    }

    @Override // defpackage.nd3
    public final void a(Object obj, Object obj2) {
        sd3.k(this.b, obj, obj2);
    }

    @Override // defpackage.nd3
    public final void b(Object obj) {
        this.b.getClass();
        b54 b54Var = ((la1) obj).unknownFields;
        if (b54Var.e) {
            b54Var.e = false;
        }
        this.c.getClass();
        nm4.m(obj);
        throw null;
    }

    @Override // defpackage.nd3
    public final boolean c(Object obj) {
        this.c.getClass();
        nm4.m(obj);
        throw null;
    }

    @Override // defpackage.nd3
    public final la1 d() {
        y1 y1Var = this.a;
        return y1Var instanceof la1 ? ((la1) y1Var).i() : ((fa1) ((la1) y1Var).c(5)).c();
    }

    @Override // defpackage.nd3
    public final void e(Object obj, y40 y40Var, ly0 ly0Var) {
        this.b.getClass();
        e54.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.nd3
    public final boolean f(la1 la1Var, la1 la1Var2) {
        this.b.getClass();
        return la1Var.unknownFields.equals(la1Var2.unknownFields);
    }

    @Override // defpackage.nd3
    public final int g(la1 la1Var) {
        this.b.getClass();
        return la1Var.unknownFields.hashCode();
    }

    @Override // defpackage.nd3
    public final int h(la1 la1Var) {
        this.b.getClass();
        b54 b54Var = la1Var.unknownFields;
        int i = b54Var.d;
        if (i != -1) {
            return i;
        }
        int iF = 0;
        for (int i2 = 0; i2 < b54Var.a; i2++) {
            int i3 = b54Var.b[i2] >>> 3;
            iF += c50.f(3, (jy) b54Var.c[i2]) + c50.i(i3) + c50.h(2) + (c50.h(1) * 2);
        }
        b54Var.d = iF;
        return iF;
    }

    @Override // defpackage.nd3
    public final void i(Object obj, te2 te2Var) {
        this.c.getClass();
        nm4.m(obj);
        throw null;
    }
}
