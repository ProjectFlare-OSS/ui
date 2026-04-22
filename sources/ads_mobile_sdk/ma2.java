package ads_mobile_sdk;

import defpackage.e73;
import defpackage.ev4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ma2 extends defpackage.ge0 {
    public /* synthetic */ Object a;
    public int b;
    public defpackage.j31 c;
    public final /* synthetic */ na2 d;
    public Object e;
    public ev4 f;
    public e73 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma2(na2 na2Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = na2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.d.emit(null, this);
    }
}
