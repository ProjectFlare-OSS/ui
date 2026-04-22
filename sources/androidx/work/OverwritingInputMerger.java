package androidx.work;

import defpackage.ak0;
import defpackage.xk1;
import defpackage.zj0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends xk1 {
    @Override // defpackage.xk1
    public final ak0 a(ArrayList arrayList) throws Throwable {
        zj0 zj0Var = new zj0();
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            map.putAll(Collections.unmodifiableMap(((ak0) obj).a));
        }
        zj0Var.a(map);
        ak0 ak0Var = new ak0(zj0Var.a);
        ak0.b(ak0Var);
        return ak0Var;
    }
}
