package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ho0 extends ir3 implements wq3 {
    public final o81 b;
    public go0 c = new go0(fo3.j().g());

    public ho0(o81 o81Var) {
        this.b = o81Var;
    }

    @Override // defpackage.hr3
    public final void B(jr3 jr3Var) {
        jr3Var.getClass();
        this.c = (go0) jr3Var;
    }

    @Override // defpackage.hr3
    public final jr3 a() {
        return this.c;
    }

    @Override // defpackage.wq3
    public final Object getValue() {
        q81 q81VarE = fo3.j().e();
        if (q81VarE != null) {
            q81VarE.invoke(this);
        }
        zn3 zn3VarJ = fo3.j();
        return h((go0) fo3.i(this.c, zn3VarJ), zn3VarJ, true, this.b).f;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /* JADX WARN: Type inference failed for: r5v2, types: [fo0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.go0 h(defpackage.go0 r21, defpackage.zn3 r22, boolean r23, defpackage.o81 r24) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho0.h(go0, zn3, boolean, o81):go0");
    }

    public final go0 i() {
        zn3 zn3VarJ = fo3.j();
        return h((go0) fo3.i(this.c, zn3VarJ), zn3VarJ, false, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        go0 go0Var = (go0) fo3.h(this.c);
        sb.append(go0Var.c(this, fo3.j()) ? String.valueOf(go0Var.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
