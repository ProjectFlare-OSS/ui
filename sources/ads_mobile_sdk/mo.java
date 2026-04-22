package ads_mobile_sdk;

import defpackage.v33;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mo extends defpackage.ge0 {
    public Object a;
    public Object b;
    public v33 c;
    public yc2 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ qo f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo(qo qoVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = qoVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return qo.a(this.f, (defpackage.ee0) this);
    }
}
