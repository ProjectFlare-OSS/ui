package ads_mobile_sdk;

import defpackage.m81;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d02 extends defpackage.ge0 {
    public f02 a;
    public m81 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ f02 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d02(f02 f02Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = f02Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return f02.a(this.d, (m81) null, this);
    }
}
