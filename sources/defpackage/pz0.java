package defpackage;

import java.io.FileInputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pz0 extends ge0 {
    public Object t;
    public FileInputStream u;
    public /* synthetic */ Object v;
    public final /* synthetic */ qz0 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz0(qz0 qz0Var, ge0 ge0Var) {
        super(ge0Var);
        this.w = qz0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return qz0.a(this.w, this);
    }
}
