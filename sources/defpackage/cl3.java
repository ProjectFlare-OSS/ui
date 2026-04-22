package defpackage;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cl3 {
    public final LinkedList a;
    public int b;
    public final int c;
    public float d;
    public int e;
    public int f;
    public final ut3 g;
    public final s42 h;
    public final so2 i;
    public final el3 j;
    public final float k;

    public cl3(LinkedList linkedList, int i, int i2, float f, ut3 ut3Var, s42 s42Var, so2 so2Var, el3 el3Var, float f2) {
        ut3Var.getClass();
        this.a = linkedList;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = 0;
        this.f = 0;
        this.g = ut3Var;
        this.h = s42Var;
        this.i = so2Var;
        this.j = el3Var;
        this.k = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cl3) {
            cl3 cl3Var = (cl3) obj;
            if (this.a.equals(cl3Var.a) && this.b == cl3Var.b && this.c == cl3Var.c && Float.compare(this.d, cl3Var.d) == 0 && this.e == cl3Var.e && this.f == cl3Var.f && this.g == cl3Var.g && this.h == cl3Var.h && um1.d(this.i, cl3Var.i) && um1.d(this.j, cl3Var.j) && Float.compare(this.k, cl3Var.k) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.h.hashCode() + ((this.g.hashCode() + pk4.e(this.f, pk4.e(this.e, s82.j(pk4.e(this.c, pk4.e(this.b, this.a.hashCode() * 31, 31), 31), this.d, 31), 31), 31)) * 31)) * 31;
        so2 so2Var = this.i;
        int iHashCode2 = (iHashCode + (so2Var == null ? 0 : so2Var.hashCode())) * 31;
        el3 el3Var = this.j;
        return Float.hashCode(this.k) + ((iHashCode2 + (el3Var != null ? el3Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AdapterData(itemDatas=" + this.a + ", itemSize=" + this.b + ", itemSpacing=" + this.c + ", itemCornerRadius=" + this.d + ", itemIconColor=" + this.e + ", itemBackgroundColor=" + this.f + ", style=" + this.g + ", shortcutClickListener=" + this.h + ", itemTouchListener=" + this.i + ", shortcutCreatedListener=" + this.j + ", elevation=" + this.k + ")";
    }
}
