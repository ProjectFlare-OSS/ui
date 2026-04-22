package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cw2 implements Iterable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public cw2(List list, List list2) {
        this.b = list;
        this.c = list2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                return new dw2(((List) obj).iterator(), ((List) obj2).iterator());
            default:
                sp3 sp3Var = (sp3) obj2;
                return sp3Var.c.r(sp3Var, (CharSequence) obj);
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append('[');
                try {
                    qp3 qp3Var = (qp3) iterator();
                    if (qp3Var.hasNext()) {
                        Object next = qp3Var.next();
                        Objects.requireNonNull(next);
                        sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                        while (qp3Var.hasNext()) {
                            sb.append((CharSequence) ", ");
                            Object next2 = qp3Var.next();
                            Objects.requireNonNull(next2);
                            sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                            break;
                        }
                    }
                    sb.append(']');
                    return sb.toString();
                } catch (IOException e) {
                    xw.i(e);
                    return null;
                }
            default:
                return super.toString();
        }
    }

    public cw2(sp3 sp3Var, CharSequence charSequence) {
        this.c = sp3Var;
        this.b = charSequence;
    }
}
