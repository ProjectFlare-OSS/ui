package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y14 implements Iterator, zq1 {
    public final /* synthetic */ int a;
    public Iterator b;
    public final Object c;

    public y14(i01 i01Var) {
        this.a = 0;
        this.c = i01Var;
        this.b = ((r50) i01Var.c).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                return ((gh0) ((i01) obj).b).invoke(this.b.next());
            default:
                Object next = this.b.next();
                ArrayList arrayList = (ArrayList) obj;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                p1 p1Var = viewGroup != null ? new p1(3, viewGroup) : null;
                if (p1Var == null || !p1Var.hasNext()) {
                    while (!this.b.hasNext() && !arrayList.isEmpty()) {
                        this.b = (Iterator) l50.U(arrayList);
                        q50.H(arrayList);
                    }
                } else {
                    arrayList.add(this.b);
                    this.b = p1Var;
                }
                return next;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public y14(p1 p1Var) {
        this.a = 1;
        this.c = new ArrayList();
        this.b = p1Var;
    }
}
