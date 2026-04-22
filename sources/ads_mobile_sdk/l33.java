package ads_mobile_sdk;

import defpackage.sp4;
import defpackage.we0;
import defpackage.ye0;
import defpackage.z34;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l33 implements defpackage.te0 {
    public static final sp4 b = new sp4();
    public final a33 a = new a33();

    @Override // defpackage.te0
    public final defpackage.te0 copyForChild() {
        return new l33();
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, defpackage.e91 e91Var) {
        return z34.t(this, obj, e91Var);
    }

    @Override // defpackage.ye0
    public final we0 get(defpackage.xe0 xe0Var) {
        return z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public final defpackage.xe0 getKey() {
        return b;
    }

    @Override // defpackage.te0
    public final ye0 mergeForChild(we0 we0Var) {
        we0Var.getClass();
        return new l33();
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(defpackage.xe0 xe0Var) {
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        return z34.J(this, ye0Var);
    }

    @Override // defpackage.hz3
    public final void restoreThreadContext(ye0 ye0Var, Object obj) {
        z23 z23Var = (z23) obj;
        ye0Var.getClass();
        z23Var.getClass();
        this.a.getClass();
        b33 b33VarB = c33.b();
        b33VarB.c = null;
        c33.a(b33VarB, z23Var.a);
        b33VarB.c = z23Var.b;
    }

    @Override // defpackage.hz3
    public final Object updateThreadContext(ye0 ye0Var) {
        ye0Var.getClass();
        a33 a33Var = this.a;
        a33Var.getClass();
        b33 b33VarB = c33.b();
        z23 z23Var = new z23(c33.a(b33VarB, a33Var.a), b33VarB.c);
        b33VarB.c = a33Var;
        return z23Var;
    }
}
