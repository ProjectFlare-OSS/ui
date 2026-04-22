package ads_mobile_sdk;

import defpackage.gi4;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kv2 extends defpackage.ge0 {
    public bt2 a;
    public pl3 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ gi4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv2(gi4 gi4Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = gi4Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, null, this);
    }
}
