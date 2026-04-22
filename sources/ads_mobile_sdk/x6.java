package ads_mobile_sdk;

import defpackage.aw4;
import defpackage.ei4;
import defpackage.em4;
import defpackage.sr4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x6 {
    public final aw4 a;

    public x6(aw4 aw4Var) {
        this.a = aw4Var;
    }

    public final void a(rf0 rf0Var, ArrayList arrayList) {
        rf0Var.getClass();
        arrayList.getClass();
        aw4 aw4Var = this.a;
        aw4Var.b();
        v6 v6Var = (v6) aw4Var.b;
        sr4 sr4Var = v6Var.excludingRegexes_;
        if (!((j) sr4Var).a) {
            v6Var.excludingRegexes_ = ei4.c(sr4Var);
        }
        em4.a(arrayList, v6Var.excludingRegexes_);
    }

    public final void b(rf0 rf0Var, ArrayList arrayList) {
        rf0Var.getClass();
        arrayList.getClass();
        aw4 aw4Var = this.a;
        aw4Var.b();
        v6 v6Var = (v6) aw4Var.b;
        sr4 sr4Var = v6Var.includingRegexes_;
        if (!((j) sr4Var).a) {
            v6Var.includingRegexes_ = ei4.c(sr4Var);
        }
        em4.a(arrayList, v6Var.includingRegexes_);
    }

    public final rf0 c() {
        List listUnmodifiableList = Collections.unmodifiableList(((v6) this.a.b).includingRegexes_);
        listUnmodifiableList.getClass();
        return new rf0(listUnmodifiableList);
    }

    public final /* synthetic */ v6 a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (v6) ro0VarA;
    }

    public final rf0 b() {
        List listUnmodifiableList = Collections.unmodifiableList(((v6) this.a.b).excludingRegexes_);
        listUnmodifiableList.getClass();
        return new rf0(listUnmodifiableList);
    }

    public final void a(String str) {
        str.getClass();
        aw4 aw4Var = this.a;
        aw4Var.b();
        v6 v6Var = (v6) aw4Var.b;
        v6Var.getClass();
        v6Var.bitField0_ |= 1;
        v6Var.effectiveAdUnitId_ = str;
    }
}
