package ads_mobile_sdk;

import android.view.View;
import defpackage.yc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class by1 extends defpackage.ge0 {
    public dy1 a;
    public View b;
    public yc2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ dy1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by1(dy1 dy1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.e = dy1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return dy1.a(this.e, (View) null, this);
    }
}
