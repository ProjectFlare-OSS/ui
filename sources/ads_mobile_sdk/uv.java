package ads_mobile_sdk;

import android.net.Uri;
import android.view.InputEvent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uv extends defpackage.ge0 {
    public fw a;
    public Uri b;
    public Object c;
    public cu d;
    public /* synthetic */ Object e;
    public final /* synthetic */ fw f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv(fw fwVar, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.f = fwVar;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return fw.a(this.f, (Uri) null, (InputEvent) null, this);
    }
}
