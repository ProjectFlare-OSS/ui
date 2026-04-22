package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l93 implements kr, md0 {
    public final u12 a;
    public final or b;
    public si3 c;

    public l93(u12 u12Var, pr prVar, k93 k93Var) {
        this.a = u12Var;
        or orVarG = k93Var.a.g();
        this.b = orVarG;
        prVar.f(orVarG);
        orVarG.a(this);
    }

    public static int c(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // defpackage.kr
    public final void a() {
        this.a.invalidateSelf();
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
    }
}
