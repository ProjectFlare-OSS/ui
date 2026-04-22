package ads_mobile_sdk;

import android.app.Activity;
import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i02 extends defpackage.ge0 {
    public o02 a;
    public Map b;
    public bs0 c;
    public String d;
    public Activity e;
    public Uri f;
    public String g;
    public boolean h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ o02 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i02(o02 o02Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.k = o02Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.a((Map) null, false, false, (bs0) null, (defpackage.ee0) this);
    }
}
