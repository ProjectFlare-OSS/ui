package ads_mobile_sdk;

import defpackage.hg4;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dw1 extends defpackage.ge0 {
    public fw1 a;
    public yc2 b;
    public hg4 c;
    public Class d;
    public defpackage.cd0 e;
    public String f;
    public defpackage.zj0 g;
    public /* synthetic */ Object h;
    public final /* synthetic */ fw1 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw1(fw1 fw1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.i = fw1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return fw1.a(this.i, this);
    }
}
