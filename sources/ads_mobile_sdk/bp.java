package ads_mobile_sdk;

import android.content.Intent;
import defpackage.q81;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bp extends defpackage.nt1 implements q81 {
    public final /* synthetic */ cp a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp(cp cpVar) {
        super(1);
        this.a = cpVar;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        try {
            return Intent.parseUri(str, 0);
        } catch (Exception e) {
            ((w23) this.a.b).a("Invalid intent Uri for canOpenIntents gmsg", e);
            return null;
        }
    }
}
