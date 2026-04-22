package defpackage;

import android.content.Intent;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivityV2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class la5 implements o5, fe0 {
    public final Object a;

    public la5(List list) {
        this.a = list;
    }

    public static la5 a(String str) {
        return new la5((TextUtils.isEmpty(str) || str.length() > 1) ? ok5.b : tk5.e(str.charAt(0)));
    }

    @Override // defpackage.fe0
    public /* bridge */ /* synthetic */ Object b(gx3 gx3Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((List) this.a);
        return wx4.A(arrayList);
    }

    @Override // defpackage.o5
    public void e(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        n5 n5Var = (n5) obj;
        Intent intent = n5Var.b;
        int i = z65.e(intent, "ProxyBillingActivityV2").a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.y;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = n5Var.a;
        if (i2 != -1 || i != 0) {
            z65.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public /* synthetic */ la5(Object obj) {
        this.a = obj;
    }
}
