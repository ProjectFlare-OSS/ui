package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class do0 implements zn0 {
    public final od4 d;
    public int f;
    public int g;
    public od4 a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public dp0 i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public do0(od4 od4Var) {
        this.d = od4Var;
    }

    @Override // defpackage.zn0
    public final void a(zn0 zn0Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!((do0) obj).j) {
                return;
            }
        }
        this.c = true;
        od4 od4Var = this.a;
        if (od4Var != null) {
            od4Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        int size2 = arrayList.size();
        do0 do0Var = null;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            do0 do0Var2 = (do0) obj2;
            if (!(do0Var2 instanceof dp0)) {
                i++;
                do0Var = do0Var2;
            }
        }
        if (do0Var != null && i == 1 && do0Var.j) {
            dp0 dp0Var = this.i;
            if (dp0Var != null) {
                if (!dp0Var.j) {
                    return;
                } else {
                    this.f = this.h * dp0Var.g;
                }
            }
            d(do0Var.g + this.f);
        }
        od4 od4Var2 = this.a;
        if (od4Var2 != null) {
            od4Var2.a(this);
        }
    }

    public final void b(od4 od4Var) {
        this.k.add(od4Var);
        if (this.j) {
            od4Var.a(od4Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zn0 zn0Var = (zn0) obj;
            zn0Var.a(zn0Var);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.g0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
