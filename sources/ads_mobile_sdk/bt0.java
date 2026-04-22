package ads_mobile_sdk;

import defpackage.oo4;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bt0 extends defpackage.ge0 {
    public oo4 a;
    public Iterator b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ct0 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt0(ct0 ct0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = ct0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a((oo4) null, this);
    }
}
