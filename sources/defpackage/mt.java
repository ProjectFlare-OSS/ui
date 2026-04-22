package defpackage;

import com.android.billingclient.api.Purchase;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mt extends ge0 {
    public Purchase t;
    public /* synthetic */ Object u;
    public final /* synthetic */ st v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt(st stVar, ge0 ge0Var) {
        super(ge0Var);
        this.v = stVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return st.a(this.v, null, this);
    }
}
