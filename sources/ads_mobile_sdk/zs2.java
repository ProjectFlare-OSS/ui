package ads_mobile_sdk;

import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zs2 extends defpackage.ge0 {
    public p23 a;
    public p23 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ zi4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs2(zi4 zi4Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = zi4Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return zi4.a(this.d, this);
    }
}
