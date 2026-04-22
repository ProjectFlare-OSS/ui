package ads_mobile_sdk;

import defpackage.m81;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z33 extends defpackage.ge0 {
    public f43 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ f43 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z33(f43 f43Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.c = f43Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a((m81) null, this);
    }
}
