package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cl0 extends ge0 {
    public final /* synthetic */ gl0 A;
    public int B;
    public Object t;
    public Object u;
    public Serializable v;
    public v33 w;
    public boolean x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl0(gl0 gl0Var, ge0 ge0Var) {
        super(ge0Var);
        this.A = gl0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return gl0.f(this.A, false, this);
    }
}
