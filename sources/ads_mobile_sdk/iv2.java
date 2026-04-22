package ads_mobile_sdk;

import defpackage.gi4;
import defpackage.pl3;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iv2 extends defpackage.ge0 {
    public Object a;
    public Object b;
    public pl3 c;
    public List d;
    public Iterator e;
    public ro f;
    public /* synthetic */ Object g;
    public final /* synthetic */ gi4 h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv2(gi4 gi4Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.h = gi4Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return gi4.a(this.h, this);
    }
}
