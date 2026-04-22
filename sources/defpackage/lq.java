package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lq extends h6 implements mq {
    public final k6 k;
    public final List l;
    public final a94 m;
    public final boolean n;

    public lq(String str, Set set, String str2, Map map, Bundle bundle, Set set2, Set set3, LinkedHashMap linkedHashMap, String str3, k6 k6Var, List list, a94 a94Var, boolean z) {
        super(str, set, str2, map, bundle, set2, set3, linkedHashMap, str3);
        this.k = k6Var;
        this.l = list;
        this.m = a94Var;
        this.n = z;
    }

    @Override // defpackage.mq
    public final List a() {
        return this.l;
    }

    @Override // defpackage.mq
    public final a94 b() {
        return this.m;
    }

    @Override // defpackage.mq
    public final k6 c() {
        return this.k;
    }

    @Override // defpackage.mq
    public final boolean d() {
        return this.n;
    }
}
