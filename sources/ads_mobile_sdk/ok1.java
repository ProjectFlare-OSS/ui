package ads_mobile_sdk;

import defpackage.ko4;
import defpackage.q81;
import defpackage.ry4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ok1 implements ry4 {
    public final ry4 a;
    public final ry4 b;
    public final q81 c;

    public ok1(ry4 ry4Var, ry4 ry4Var2, q81 q81Var) {
        ry4Var.getClass();
        ry4Var2.getClass();
        q81Var.getClass();
        this.a = ry4Var;
        this.b = ry4Var2;
        this.c = q81Var;
    }

    @Override // defpackage.ry4
    public final ko4 a(String str) {
        str.getClass();
        ko4 ko4VarA = this.b.a(str);
        if (ko4VarA != null) {
            return new nk1(ko4VarA, this);
        }
        if (this.a.a(str) != null) {
            return this.a.a(str);
        }
        return null;
    }
}
