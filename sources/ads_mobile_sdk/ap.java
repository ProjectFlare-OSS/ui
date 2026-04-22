package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.Intent;
import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ap extends defpackage.nt1 implements q81 {
    public final /* synthetic */ Intent a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(Intent intent) {
        super(1);
        this.a = intent;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        String[] strArr = (String[]) new defpackage.e43("/").b(2, str).toArray(new String[0]);
        if (strArr.length == 2) {
            this.a.setComponent(new ComponentName(strArr[0], strArr[1]));
        }
        return y44.a;
    }
}
