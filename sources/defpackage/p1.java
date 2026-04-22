package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class p1 implements Iterator, zq1 {
    public final /* synthetic */ int a;
    public int b;
    public final Object c;

    public p1(vr0 vr0Var) {
        this.a = 2;
        this.c = vr0Var.a.iterator();
        this.b = vr0Var.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                return this.b < ((s1) obj).a();
            case 1:
                return this.b < ((Object[]) obj).length;
            case 2:
                Iterator it = (Iterator) obj;
                while (this.b > 0 && it.hasNext()) {
                    it.next();
                    this.b--;
                }
                return it.hasNext();
            default:
                return this.b < ((ViewGroup) obj).getChildCount();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    tk3.h();
                    return null;
                }
                int i2 = this.b;
                this.b = i2 + 1;
                return ((s1) obj).get(i2);
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                Iterator it = (Iterator) obj;
                while (this.b > 0 && it.hasNext()) {
                    it.next();
                    this.b--;
                }
                return it.next();
            default:
                int i4 = this.b;
                this.b = i4 + 1;
                View childAt = ((ViewGroup) obj).getChildAt(i4);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ViewGroup viewGroup = (ViewGroup) this.c;
                int i = this.b - 1;
                this.b = i;
                viewGroup.removeViewAt(i);
                return;
        }
    }

    public p1(Object[] objArr) {
        this.a = 1;
        objArr.getClass();
        this.c = objArr;
    }

    public /* synthetic */ p1(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }
}
