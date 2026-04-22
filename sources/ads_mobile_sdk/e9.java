package ads_mobile_sdk;

import defpackage.yc2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e9 extends defpackage.ge0 {
    public n9 a;
    public Object b;
    public Collection c;
    public Iterator d;
    public Map.Entry e;
    public yc2 f;
    public Collection g;
    public /* synthetic */ Object h;
    public final /* synthetic */ n9 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(n9 n9Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.i = n9Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return n9.a(this.i, (Set) null, this);
    }
}
