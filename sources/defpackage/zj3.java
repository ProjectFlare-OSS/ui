package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zj3 extends dv3 implements f91 {
    public /* synthetic */ ck3 t;
    public /* synthetic */ hc2 u;

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        zj3 zj3Var = new zj3(3, (ee0) obj3);
        zj3Var.t = (ck3) obj;
        zj3Var.u = (hc2) obj2;
        return zj3Var.invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        ck3 ck3Var = this.t;
        hc2 hc2Var = this.u;
        Set setKeySet = hc2Var.a().keySet();
        ArrayList arrayList = new ArrayList(m50.E(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((pv2) it.next()).a);
        }
        Map<String, ?> all = ck3Var.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            Set set = ck3Var.b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(y32.L(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = l50.h0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        hc2 hc2Var2 = new hc2(new LinkedHashMap(hc2Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                hc2Var2.d(new pv2(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                hc2Var2.d(new pv2(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                hc2Var2.d(new pv2(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                hc2Var2.d(new pv2(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                hc2Var2.d(new pv2(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                hc2Var2.d(new pv2(str), (Set) value2);
            }
        }
        return new hc2(new LinkedHashMap(hc2Var2.a()), true);
    }
}
