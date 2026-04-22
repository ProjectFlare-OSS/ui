package ads_mobile_sdk;

import defpackage.a73;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class su0 extends defpackage.ge0 {
    public dv0 a;
    public a73 b;
    public UUID c;
    public /* synthetic */ Object d;
    public final /* synthetic */ dv0 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su0(dv0 dv0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = dv0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a((a73) null, (UUID) null, this);
    }
}
