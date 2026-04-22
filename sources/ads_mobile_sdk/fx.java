package ads_mobile_sdk;

import defpackage.pv4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fx extends defpackage.ge0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ gx b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx(gx gxVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.b = gxVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a((pv4) null, this);
    }
}
