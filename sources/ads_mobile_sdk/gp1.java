package ads_mobile_sdk;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gp1 extends defpackage.ge0 {
    public hp1 a;
    public Map b;
    public /* synthetic */ Object c;
    public final /* synthetic */ hp1 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp1(hp1 hp1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = hp1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a(null, null, this);
    }
}
