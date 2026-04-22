package ads_mobile_sdk;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y33 extends defpackage.ge0 {
    public f43 a;
    public String b;
    public Collection c;
    public Iterator d;
    public Collection e;
    public /* synthetic */ Object f;
    public final /* synthetic */ f43 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y33(f43 f43Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.g = f43Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.n(this);
    }
}
