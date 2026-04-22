package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class jg3 extends kg3 {
    public static String B(hg3 hg3Var, String str) {
        hg3Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : hg3Var) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            yi1.f(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static List C(hg3 hg3Var) {
        Iterator it = hg3Var.iterator();
        if (!it.hasNext()) {
            return cw0.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return ei4.r(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
