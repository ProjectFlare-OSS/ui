package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aa0 implements al2, we0 {
    public static final ul5 b = new ul5(20);
    public final q90 a;

    public aa0(q90 q90Var) {
        this.a = q90Var;
    }

    @Override // defpackage.al2
    public final List f(Integer num) {
        return this.a.x();
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        return e91Var.invoke(obj, this);
    }

    @Override // defpackage.ye0
    public final /* bridge */ we0 get(xe0 xe0Var) {
        return z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public final xe0 getKey() {
        return b;
    }

    @Override // defpackage.ye0
    public final /* bridge */ ye0 minusKey(xe0 xe0Var) {
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ye0
    public final /* bridge */ ye0 plus(ye0 ye0Var) {
        return z34.J(this, ye0Var);
    }
}
