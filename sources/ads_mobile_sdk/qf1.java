package ads_mobile_sdk;

import defpackage.ei4;
import defpackage.em4;
import defpackage.fr4;
import defpackage.sr4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qf1 {
    public final fr4 a;

    public qf1(fr4 fr4Var) {
        this.a = fr4Var;
    }

    public final void a(rf0 rf0Var, ArrayList arrayList) {
        rf0Var.getClass();
        arrayList.getClass();
        fr4 fr4Var = this.a;
        fr4Var.b();
        of1 of1Var = (of1) fr4Var.b;
        sr4 sr4Var = of1Var.adapters_;
        if (!((j) sr4Var).a) {
            of1Var.adapters_ = ei4.c(sr4Var);
        }
        em4.a(arrayList, of1Var.adapters_);
    }

    public final void b(rf0 rf0Var, ArrayList arrayList) {
        rf0Var.getClass();
        arrayList.getClass();
        fr4 fr4Var = this.a;
        fr4Var.b();
        of1 of1Var = (of1) fr4Var.b;
        sr4 sr4Var = of1Var.waterfallAdapters_;
        if (!((j) sr4Var).a) {
            of1Var.waterfallAdapters_ = ei4.c(sr4Var);
        }
        em4.a(arrayList, of1Var.waterfallAdapters_);
    }

    public final sf0 c() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((of1) this.a.b).data_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final rf0 d() {
        List listUnmodifiableList = Collections.unmodifiableList(((of1) this.a.b).waterfallAdapters_);
        listUnmodifiableList.getClass();
        return new rf0(listUnmodifiableList);
    }

    public final /* synthetic */ of1 a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (of1) ro0VarA;
    }

    public final rf0 b() {
        List listUnmodifiableList = Collections.unmodifiableList(((of1) this.a.b).adapters_);
        listUnmodifiableList.getClass();
        return new rf0(listUnmodifiableList);
    }

    public final void a(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        fr4 fr4Var = this.a;
        fr4Var.b();
        of1 of1Var = (of1) fr4Var.b;
        xe1 xe1Var = of1Var.data_;
        if (!xe1Var.a) {
            of1Var.data_ = xe1Var.b();
        }
        of1Var.data_.putAll(linkedHashMap);
    }
}
