package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tk0 extends ge0 {
    public /* synthetic */ Object t;
    public int u;
    public final /* synthetic */ jt v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk0(jt jtVar, ee0 ee0Var) {
        super(ee0Var);
        this.v = jtVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.u |= Integer.MIN_VALUE;
        return this.v.emit(null, this);
    }
}
