package ads_mobile_sdk;

import defpackage.yc2;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f62 extends defpackage.ge0 {
    public p72 a;
    public yc2 b;
    public f62 c;
    public Iterator d;
    public Iterator e;
    public long f;
    public /* synthetic */ Object g;
    public final /* synthetic */ p72 h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(p72 p72Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.h = p72Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return this.h.a(0L, this);
    }
}
