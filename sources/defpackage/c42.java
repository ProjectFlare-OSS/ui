package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c42 extends s1 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public c42(List list) {
        list.getClass();
        this.b = list;
    }

    @Override // defpackage.g0
    public final int a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((Matcher) ((xg0) obj).b).groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.a) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                String strGroup = ((Matcher) ((xg0) obj).b).group(i);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) obj).get(l50.J(i, this));
        }
    }

    @Override // defpackage.s1, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.a) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.s1, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.a) {
            case 1:
                return new v73(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.s1, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.a) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.s1, java.util.List
    public ListIterator listIterator() {
        switch (this.a) {
            case 1:
                return new v73(this, 0);
            default:
                return super.listIterator();
        }
    }

    public c42(xg0 xg0Var) {
        this.b = xg0Var;
    }

    @Override // defpackage.s1, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.a) {
            case 1:
                return new v73(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
