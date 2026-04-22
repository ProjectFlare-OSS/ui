package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h92 implements ld3 {
    public final x1 a;
    public final c54 b;
    public final my0 c;

    public h92(c54 c54Var, my0 my0Var, x1 x1Var) {
        this.b = c54Var;
        my0Var.getClass();
        this.c = my0Var;
        this.a = x1Var;
    }

    @Override // defpackage.ld3
    public final void a(Object obj, Object obj2) {
        qd3.k(this.b, obj, obj2);
    }

    @Override // defpackage.ld3
    public final void b(Object obj) {
        this.b.getClass();
        z44 z44Var = ((ja1) obj).unknownFields;
        if (z44Var.e) {
            z44Var.e = false;
        }
        this.c.getClass();
        nm4.m(obj);
        throw null;
    }

    @Override // defpackage.ld3
    public final boolean c(Object obj) {
        this.c.getClass();
        nm4.m(obj);
        throw null;
    }

    @Override // defpackage.ld3
    public final Object d() {
        x1 x1Var = this.a;
        return x1Var instanceof ja1 ? ((ja1) x1Var).r() : x1Var.d().e();
    }

    @Override // defpackage.ld3
    public final int e(ja1 ja1Var) {
        this.b.getClass();
        z44 z44Var = ja1Var.unknownFields;
        int i = z44Var.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < z44Var.a; i2++) {
            int i3 = z44Var.b[i2] >>> 3;
            iA += d50.a(3, (ky) z44Var.c[i2]) + d50.f(i3) + d50.e(2) + (d50.e(1) * 2);
        }
        z44Var.d = iA;
        return iA;
    }

    @Override // defpackage.ld3
    public final int f(ja1 ja1Var) {
        this.b.getClass();
        return ja1Var.unknownFields.hashCode();
    }

    @Override // defpackage.ld3
    public final void g(Object obj, y40 y40Var, jy0 jy0Var) {
        this.b.getClass();
        c54.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.ld3
    public final void h(Object obj, byte[] bArr, int i, int i2, pl plVar) {
        ja1 ja1Var = (ja1) obj;
        if (ja1Var.unknownFields == z44.f) {
            ja1Var.unknownFields = z44.c();
        }
        throw s82.n(obj);
    }

    @Override // defpackage.ld3
    public final void i(Object obj, wa1 wa1Var) {
        this.c.getClass();
        nm4.m(obj);
        throw null;
    }

    @Override // defpackage.ld3
    public final boolean j(ja1 ja1Var, ja1 ja1Var2) {
        this.b.getClass();
        return ja1Var.unknownFields.equals(ja1Var2.unknownFields);
    }
}
