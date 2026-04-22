package ads_mobile_sdk;

import android.net.Uri;
import defpackage.v33;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lc1 extends defpackage.ge0 {
    public tc1 a;
    public bs0 b;
    public Uri c;
    public String d;
    public String e;
    public v33 f;
    public yc2 g;
    public /* synthetic */ Object h;
    public final /* synthetic */ tc1 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc1(tc1 tc1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.i = tc1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return tc1.a(this.i, (bs0) null, (Uri) null, this);
    }
}
