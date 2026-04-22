package ads_mobile_sdk;

import defpackage.e73;
import defpackage.ev4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b51 extends defpackage.ge0 {
    public /* synthetic */ Object a;
    public int b;
    public defpackage.j31 c;
    public final /* synthetic */ c51 d;
    public ev4 e;
    public e73 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b51(c51 c51Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = c51Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.d.emit(null, this);
    }
}
