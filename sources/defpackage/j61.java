package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j61 extends v53 {
    public static final e72 c;
    public final List a;
    public final List b;

    static {
        Pattern pattern = e72.d;
        c = jw.o("application/x-www-form-urlencoded");
    }

    public j61(ArrayList arrayList, ArrayList arrayList2) {
        arrayList.getClass();
        arrayList2.getClass();
        this.a = k74.v(arrayList);
        this.b = k74.v(arrayList2);
    }

    @Override // defpackage.v53
    public final long a() {
        return d(null, true);
    }

    @Override // defpackage.v53
    public final e72 b() {
        return c;
    }

    @Override // defpackage.v53
    public final void c(ox oxVar) throws EOFException {
        oxVar.getClass();
        d(oxVar, false);
    }

    public final long d(ox oxVar, boolean z) throws EOFException {
        ex exVarI;
        if (z) {
            exVarI = new ex();
        } else {
            oxVar.getClass();
            exVarI = oxVar.i();
        }
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                exVarI.X(38);
            }
            exVarI.d0((String) list.get(i));
            exVarI.X(61);
            exVarI.d0((String) this.b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = exVarI.b;
        exVarI.c();
        return j;
    }
}
