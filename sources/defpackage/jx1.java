package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jx1 extends AbstractMap implements Serializable {
    public static final w41 i = new w41(15);
    public final boolean b;
    public ix1 c;
    public final ix1 f;
    public hx1 g;
    public hx1 h;
    public int d = 0;
    public int e = 0;
    public final Comparator a = i;

    public jx1(boolean z) {
        this.b = z;
        this.f = new ix1(z);
    }

    public final ix1 a(Object obj, boolean z) {
        int iCompareTo;
        ix1 ix1Var;
        ix1 ix1Var2 = this.c;
        w41 w41Var = i;
        Comparator comparator = this.a;
        if (ix1Var2 != null) {
            Comparable comparable = comparator == w41Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = ix1Var2.f;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return ix1Var2;
                }
                ix1 ix1Var3 = iCompareTo < 0 ? ix1Var2.b : ix1Var2.c;
                if (ix1Var3 == null) {
                    break;
                }
                ix1Var2 = ix1Var3;
            }
        } else {
            iCompareTo = 0;
        }
        ix1 ix1Var4 = ix1Var2;
        if (!z) {
            return null;
        }
        ix1 ix1Var5 = this.f;
        if (ix1Var4 != null) {
            ix1Var = new ix1(this.b, ix1Var4, obj, ix1Var5, ix1Var5.e);
            if (iCompareTo < 0) {
                ix1Var4.b = ix1Var;
            } else {
                ix1Var4.c = ix1Var;
            }
            b(ix1Var4, true);
        } else {
            if (comparator == w41Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            ix1Var = new ix1(this.b, ix1Var4, obj, ix1Var5, ix1Var5.e);
            this.c = ix1Var;
        }
        this.d++;
        this.e++;
        return ix1Var;
    }

    public final void b(ix1 ix1Var, boolean z) {
        while (ix1Var != null) {
            ix1 ix1Var2 = ix1Var.b;
            ix1 ix1Var3 = ix1Var.c;
            int i2 = ix1Var2 != null ? ix1Var2.i : 0;
            int i3 = ix1Var3 != null ? ix1Var3.i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                ix1 ix1Var4 = ix1Var3.b;
                ix1 ix1Var5 = ix1Var3.c;
                int i5 = (ix1Var4 != null ? ix1Var4.i : 0) - (ix1Var5 != null ? ix1Var5.i : 0);
                if (i5 == -1 || (i5 == 0 && !z)) {
                    f(ix1Var);
                } else {
                    g(ix1Var3);
                    f(ix1Var);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                ix1 ix1Var6 = ix1Var2.b;
                ix1 ix1Var7 = ix1Var2.c;
                int i6 = (ix1Var6 != null ? ix1Var6.i : 0) - (ix1Var7 != null ? ix1Var7.i : 0);
                if (i6 == 1 || (i6 == 0 && !z)) {
                    g(ix1Var);
                } else {
                    f(ix1Var2);
                    g(ix1Var);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                ix1Var.i = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                ix1Var.i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            ix1Var = ix1Var.a;
        }
    }

    public final void c(ix1 ix1Var, boolean z) {
        ix1 ix1Var2;
        ix1 ix1Var3;
        int i2;
        if (z) {
            ix1 ix1Var4 = ix1Var.e;
            ix1Var4.d = ix1Var.d;
            ix1Var.d.e = ix1Var4;
        }
        ix1 ix1Var5 = ix1Var.b;
        ix1 ix1Var6 = ix1Var.c;
        ix1 ix1Var7 = ix1Var.a;
        int i3 = 0;
        if (ix1Var5 == null || ix1Var6 == null) {
            if (ix1Var5 != null) {
                d(ix1Var, ix1Var5);
                ix1Var.b = null;
            } else if (ix1Var6 != null) {
                d(ix1Var, ix1Var6);
                ix1Var.c = null;
            } else {
                d(ix1Var, null);
            }
            b(ix1Var7, false);
            this.d--;
            this.e++;
            return;
        }
        if (ix1Var5.i > ix1Var6.i) {
            ix1 ix1Var8 = ix1Var5.c;
            while (true) {
                ix1 ix1Var9 = ix1Var8;
                ix1Var3 = ix1Var5;
                ix1Var5 = ix1Var9;
                if (ix1Var5 == null) {
                    break;
                } else {
                    ix1Var8 = ix1Var5.c;
                }
            }
        } else {
            ix1 ix1Var10 = ix1Var6.b;
            while (true) {
                ix1Var2 = ix1Var6;
                ix1Var6 = ix1Var10;
                if (ix1Var6 == null) {
                    break;
                } else {
                    ix1Var10 = ix1Var6.b;
                }
            }
            ix1Var3 = ix1Var2;
        }
        c(ix1Var3, false);
        ix1 ix1Var11 = ix1Var.b;
        if (ix1Var11 != null) {
            i2 = ix1Var11.i;
            ix1Var3.b = ix1Var11;
            ix1Var11.a = ix1Var3;
            ix1Var.b = null;
        } else {
            i2 = 0;
        }
        ix1 ix1Var12 = ix1Var.c;
        if (ix1Var12 != null) {
            i3 = ix1Var12.i;
            ix1Var3.c = ix1Var12;
            ix1Var12.a = ix1Var3;
            ix1Var.c = null;
        }
        ix1Var3.i = Math.max(i2, i3) + 1;
        d(ix1Var, ix1Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.c = null;
        this.d = 0;
        this.e++;
        ix1 ix1Var = this.f;
        ix1Var.e = ix1Var;
        ix1Var.d = ix1Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        ix1 ix1VarA = null;
        if (obj != null) {
            try {
                ix1VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return ix1VarA != null;
    }

    public final void d(ix1 ix1Var, ix1 ix1Var2) {
        ix1 ix1Var3 = ix1Var.a;
        ix1Var.a = null;
        if (ix1Var2 != null) {
            ix1Var2.a = ix1Var3;
        }
        if (ix1Var3 == null) {
            this.c = ix1Var2;
        } else if (ix1Var3.b == ix1Var) {
            ix1Var3.b = ix1Var2;
        } else {
            ix1Var3.c = ix1Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        hx1 hx1Var = this.g;
        if (hx1Var != null) {
            return hx1Var;
        }
        hx1 hx1Var2 = new hx1(this, 0);
        this.g = hx1Var2;
        return hx1Var2;
    }

    public final void f(ix1 ix1Var) {
        ix1 ix1Var2 = ix1Var.b;
        ix1 ix1Var3 = ix1Var.c;
        ix1 ix1Var4 = ix1Var3.b;
        ix1 ix1Var5 = ix1Var3.c;
        ix1Var.c = ix1Var4;
        if (ix1Var4 != null) {
            ix1Var4.a = ix1Var;
        }
        d(ix1Var, ix1Var3);
        ix1Var3.b = ix1Var;
        ix1Var.a = ix1Var3;
        int iMax = Math.max(ix1Var2 != null ? ix1Var2.i : 0, ix1Var4 != null ? ix1Var4.i : 0) + 1;
        ix1Var.i = iMax;
        ix1Var3.i = Math.max(iMax, ix1Var5 != null ? ix1Var5.i : 0) + 1;
    }

    public final void g(ix1 ix1Var) {
        ix1 ix1Var2 = ix1Var.b;
        ix1 ix1Var3 = ix1Var.c;
        ix1 ix1Var4 = ix1Var2.b;
        ix1 ix1Var5 = ix1Var2.c;
        ix1Var.b = ix1Var5;
        if (ix1Var5 != null) {
            ix1Var5.a = ix1Var;
        }
        d(ix1Var, ix1Var2);
        ix1Var2.c = ix1Var;
        ix1Var.a = ix1Var2;
        int iMax = Math.max(ix1Var3 != null ? ix1Var3.i : 0, ix1Var5 != null ? ix1Var5.i : 0) + 1;
        ix1Var.i = iMax;
        ix1Var2.i = Math.max(iMax, ix1Var4 != null ? ix1Var4.i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        ix1 ix1VarA;
        if (obj != null) {
            try {
                ix1VarA = a(obj, false);
            } catch (ClassCastException unused) {
                ix1VarA = null;
            }
        } else {
            ix1VarA = null;
        }
        if (ix1VarA != null) {
            return ix1VarA.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        hx1 hx1Var = this.h;
        if (hx1Var != null) {
            return hx1Var;
        }
        hx1 hx1Var2 = new hx1(this, 1);
        this.h = hx1Var2;
        return hx1Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            ki4.q("key == null");
            return null;
        }
        if (obj2 == null && !this.b) {
            ki4.q("value == null");
            return null;
        }
        ix1 ix1VarA = a(obj, true);
        Object obj3 = ix1VarA.h;
        ix1VarA.h = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        ix1 ix1VarA;
        if (obj != null) {
            try {
                ix1VarA = a(obj, false);
            } catch (ClassCastException unused) {
                ix1VarA = null;
            }
        } else {
            ix1VarA = null;
        }
        if (ix1VarA != null) {
            c(ix1VarA, true);
        }
        if (ix1VarA != null) {
            return ix1VarA.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.d;
    }
}
