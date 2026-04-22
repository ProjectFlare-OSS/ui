package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w11 extends ge0 {
    public final /* synthetic */ x11 A;
    public int B;
    public Map t;
    public Iterator u;
    public th3 v;
    public ad2 w;
    public Map x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w11(x11 x11Var, ge0 ge0Var) {
        super(ge0Var);
        this.A = x11Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.b(this);
    }
}
