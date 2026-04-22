package ads_mobile_sdk;

import defpackage.bv4;
import defpackage.ei4;
import defpackage.em4;
import defpackage.sr4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vg1 {
    public final bv4 a;

    public vg1(bv4 bv4Var) {
        this.a = bv4Var;
    }

    public final void a(rf0 rf0Var, ArrayList arrayList) {
        rf0Var.getClass();
        arrayList.getClass();
        bv4 bv4Var = this.a;
        bv4Var.b();
        tg1 tg1Var = (tg1) bv4Var.b;
        sr4 sr4Var = tg1Var.adNetworkInfo_;
        if (!((j) sr4Var).a) {
            tg1Var.adNetworkInfo_ = ei4.c(sr4Var);
        }
        em4.a(arrayList, tg1Var.adNetworkInfo_);
    }

    public final rf0 b() {
        List listUnmodifiableList = Collections.unmodifiableList(((tg1) this.a.b).adNetworkInfo_);
        listUnmodifiableList.getClass();
        return new rf0(listUnmodifiableList);
    }

    public final /* synthetic */ tg1 a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (tg1) ro0VarA;
    }
}
