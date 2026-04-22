package ads_mobile_sdk;

import defpackage.ei4;
import defpackage.em4;
import defpackage.sr4;
import defpackage.ty4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b7 {
    public final ty4 a;

    public b7(ty4 ty4Var) {
        this.a = ty4Var;
    }

    public final void a(rf0 rf0Var, ArrayList arrayList) {
        rf0Var.getClass();
        arrayList.getClass();
        ty4 ty4Var = this.a;
        ty4Var.b();
        z6 z6Var = (z6) ty4Var.b;
        sr4 sr4Var = z6Var.adUnitPatterns_;
        if (!((j) sr4Var).a) {
            z6Var.adUnitPatterns_ = ei4.c(sr4Var);
        }
        em4.a(arrayList, z6Var.adUnitPatterns_);
    }

    public final rf0 b() {
        List listUnmodifiableList = Collections.unmodifiableList(((z6) this.a.b).adUnitPatterns_);
        listUnmodifiableList.getClass();
        return new rf0(listUnmodifiableList);
    }

    public final /* synthetic */ z6 a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (z6) ro0VarA;
    }
}
