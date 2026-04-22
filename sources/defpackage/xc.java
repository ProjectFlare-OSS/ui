package defpackage;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xc extends q91 implements f91 {
    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        if (obj != null) {
            ki4.p();
            return null;
        }
        ((em3) obj2).getClass();
        ed edVar = (ed) this.receiver;
        Resources resources = edVar.getContext().getResources();
        return Boolean.valueOf(nd.a.a(edVar, null, new c90(new vn0(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), 0L, (q81) obj3)));
    }
}
