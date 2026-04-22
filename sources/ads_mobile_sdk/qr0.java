package ads_mobile_sdk;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qr0 extends defpackage.ge0 {
    public Object a;
    public Closeable b;
    public Object c;
    public defpackage.p70 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ bs0 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr0(bs0 bs0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = bs0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a((String) null, (String) null, (String) null, (String) null, false, (defpackage.ee0) this);
    }
}
