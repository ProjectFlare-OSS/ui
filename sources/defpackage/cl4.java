package defpackage;

import ads_mobile_sdk.cu;
import ads_mobile_sdk.eu;
import ads_mobile_sdk.g41;
import ads_mobile_sdk.j;
import ads_mobile_sdk.l41;
import ads_mobile_sdk.po0;
import java.util.ArrayList;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cl4 extends po0 {
    public final void e(cu cuVar) {
        b();
        eu euVar = (eu) this.b;
        euVar.getClass();
        RandomAccess randomAccess = euVar.allowedApis_;
        if (!((j) randomAccess).a) {
            g41 g41Var = (g41) randomAccess;
            euVar.allowedApis_ = g41Var.a(g41Var.c * 2);
        }
        ((g41) euVar.allowedApis_).b(cuVar.getNumber());
    }

    public final void f(ArrayList arrayList) {
        b();
        eu euVar = (eu) this.b;
        RandomAccess randomAccess = euVar.allowedApis_;
        if (!((j) randomAccess).a) {
            g41 g41Var = (g41) randomAccess;
            euVar.allowedApis_ = g41Var.a(g41Var.c * 2);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g41) euVar.allowedApis_).b(((cu) obj).getNumber());
        }
    }

    public final l41 g() {
        eu euVar = (eu) this.b;
        euVar.getClass();
        return new l41(euVar.allowedApis_, eu.allowedApis_converter_);
    }
}
