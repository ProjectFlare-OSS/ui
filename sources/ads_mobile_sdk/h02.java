package ads_mobile_sdk;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h02 extends defpackage.ge0 {
    public o02 a;
    public Map b;
    public bs0 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ o02 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h02(o02 o02Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = o02Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.b(null, null, this);
    }
}
