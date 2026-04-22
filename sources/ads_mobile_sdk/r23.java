package ads_mobile_sdk;

import defpackage.tu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r23 extends defpackage.ge0 {
    public tu4 a;
    public String b;
    public /* synthetic */ Object c;
    public final /* synthetic */ tu4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r23(tu4 tu4Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = tu4Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return tu4.a(this.d, null, null, this);
    }
}
