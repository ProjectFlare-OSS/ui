package defpackage;

import ads_mobile_sdk.o41;
import ads_mobile_sdk.s92;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class em4 implements Cloneable {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Iterable iterable, sr4 sr4Var) {
        o41.a(iterable);
        if (iterable instanceof nn4) {
            sr4Var.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (sr4Var instanceof ArrayList) {
                ((ArrayList) sr4Var).ensureCapacity(sr4Var.size() + size);
            } else if (sr4Var instanceof s92) {
                ((s92) sr4Var).b(sr4Var.size() + size);
            }
        }
        int size2 = sr4Var.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    a(size2, sr4Var);
                    throw null;
                }
                sr4Var.add(obj);
            }
            return;
        }
        List list = (List) iterable;
        int size3 = list.size();
        for (int i = 0; i < size3; i++) {
            Object obj2 = list.get(i);
            if (obj2 == null) {
                a(size2, sr4Var);
                throw null;
            }
            sr4Var.add(obj2);
        }
    }

    public static void a(int i, sr4 sr4Var) {
        String strL = pk4.l(sr4Var.size() - i, "Element at index ", " is null.");
        for (int size = sr4Var.size() - 1; size >= i; size--) {
            sr4Var.remove(size);
        }
        throw new NullPointerException(strL);
    }
}
