package ads_mobile_sdk;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jz extends defpackage.ge0 {
    public p23 a;
    public p23 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ xz d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(xz xzVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.d = xzVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a((AtomicReference) null, (defpackage.t70) null, (Long) null, this);
    }
}
