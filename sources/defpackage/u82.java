package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u82 implements yq2, vc1 {
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final t82 e;

    public u82(t82 t82Var) {
        this.e = t82Var;
    }

    public final void a(Path.Op op) {
        Path path = this.b;
        path.reset();
        Path path2 = this.a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            yq2 yq2Var = (yq2) arrayList.get(size);
            if (yq2Var instanceof qd0) {
                qd0 qd0Var = (qd0) yq2Var;
                ArrayList arrayList2 = (ArrayList) qd0Var.f();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathG = ((yq2) arrayList2.get(size2)).g();
                    Matrix matrixE = qd0Var.d;
                    v14 v14Var = qd0Var.l;
                    if (v14Var != null) {
                        matrixE = v14Var.e();
                    } else {
                        matrixE.reset();
                    }
                    pathG.transform(matrixE);
                    path.addPath(pathG);
                }
            } else {
                path.addPath(yq2Var.g());
            }
        }
        int i = 0;
        yq2 yq2Var2 = (yq2) arrayList.get(0);
        if (yq2Var2 instanceof qd0) {
            qd0 qd0Var2 = (qd0) yq2Var2;
            List listF = qd0Var2.f();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listF;
                if (i >= arrayList3.size()) {
                    break;
                }
                Path pathG2 = ((yq2) arrayList3.get(i)).g();
                Matrix matrixE2 = qd0Var2.d;
                v14 v14Var2 = qd0Var2.l;
                if (v14Var2 != null) {
                    matrixE2 = v14Var2.e();
                } else {
                    matrixE2.reset();
                }
                pathG2.transform(matrixE2);
                path2.addPath(pathG2);
                i++;
            }
        } else {
            path2.set(yq2Var2.g());
        }
        this.c.op(path2, path, op);
    }

    @Override // defpackage.md0
    public final void b(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((yq2) arrayList.get(i)).b(list, list2);
            i++;
        }
    }

    @Override // defpackage.vc1
    public final void f(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            md0 md0Var = (md0) listIterator.previous();
            if (md0Var instanceof yq2) {
                this.d.add((yq2) md0Var);
                listIterator.remove();
            }
        }
    }

    @Override // defpackage.yq2
    public final Path g() {
        Path path = this.c;
        path.reset();
        t82 t82Var = this.e;
        if (!t82Var.b) {
            int iQ = nm4.q(t82Var.a);
            if (iQ == 0) {
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((yq2) arrayList.get(i)).g());
                    i++;
                }
            } else {
                if (iQ == 1) {
                    a(Path.Op.UNION);
                    return path;
                }
                if (iQ == 2) {
                    a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (iQ == 3) {
                    a(Path.Op.INTERSECT);
                    return path;
                }
                if (iQ == 4) {
                    a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
