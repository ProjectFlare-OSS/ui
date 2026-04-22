package ads_mobile_sdk;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ti0 extends defpackage.ge0 {
    public ui0 a;
    public mi0 b;
    public Bundle c;
    public Uri.Builder d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ui0 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti0(ui0 ui0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = ui0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a(null, null, null, this);
    }
}
