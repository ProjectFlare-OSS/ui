package ads_mobile_sdk;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qd extends defpackage.ge0 {
    public ud a;
    public Map b;
    public Iterator c;
    public /* synthetic */ Object d;
    public final /* synthetic */ ud e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(ud udVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = udVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return ud.b(this.e, this);
    }
}
