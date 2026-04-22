package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y32 extends d55 {
    public static Object J(Object obj, Map map) {
        map.getClass();
        if (map instanceof w32) {
            return ((w32) map).e();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap K(gm2... gm2VarArr) {
        HashMap map = new HashMap(L(gm2VarArr.length));
        N(map, gm2VarArr);
        return map;
    }

    public static int L(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map M(gm2... gm2VarArr) {
        if (gm2VarArr.length <= 0) {
            return dw0.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(L(gm2VarArr.length));
        N(linkedHashMap, gm2VarArr);
        return linkedHashMap;
    }

    public static final void N(HashMap map, gm2[] gm2VarArr) {
        for (gm2 gm2Var : gm2VarArr) {
            map.put(gm2Var.a, gm2Var.b);
        }
    }

    public static Map O(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    gm2 gm2Var = (gm2) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                    gm2Var.getClass();
                    Map mapSingletonMap = Collections.singletonMap(gm2Var.a, gm2Var.b);
                    mapSingletonMap.getClass();
                    return mapSingletonMap;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(L(collection.size()));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    gm2 gm2Var2 = (gm2) it.next();
                    linkedHashMap.put(gm2Var2.a, gm2Var2.b);
                }
                return linkedHashMap;
            }
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                gm2 gm2Var3 = (gm2) it2.next();
                linkedHashMap2.put(gm2Var3.a, gm2Var3.b);
            }
            int size2 = linkedHashMap2.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    return linkedHashMap2;
                }
                Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                Map mapSingletonMap2 = Collections.singletonMap(entry.getKey(), entry.getValue());
                mapSingletonMap2.getClass();
                return mapSingletonMap2;
            }
        }
        return dw0.a;
    }

    public static Map P(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return dw0.a;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap Q(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
