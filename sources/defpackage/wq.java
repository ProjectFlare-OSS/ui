package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wq implements mg, lk5 {
    public final /* synthetic */ int a;
    public final Object b;

    public wq(int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.b = new uk3();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    @Override // defpackage.lk5
    public if5 a() {
        throw null;
    }

    @Override // defpackage.lk5
    public ci5 b() {
        throw null;
    }

    @Override // defpackage.lk5
    public p14 c() {
        throw null;
    }

    @Override // defpackage.lk5
    public Context e() {
        throw null;
    }

    @Override // defpackage.lk5
    public ke1 f() {
        throw null;
    }

    @Override // defpackage.mg
    public List h() {
        return (List) this.b;
    }

    @Override // defpackage.mg
    public boolean i() {
        List list = (List) this.b;
        return list.isEmpty() || (list.size() == 1 && ((ds1) list.get(0)).c());
    }

    public boolean j(int i, ad1 ad1Var, Object obj) {
        ArrayList arrayList = ad1Var.a;
        if (arrayList == null) {
            k(i, ad1Var, null);
            return true;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof pb)) {
                if (!(obj2 instanceof ad1)) {
                    zz0.r(obj2, "Unexpected child source info ");
                    break;
                }
                if (j(i, (ad1) obj2, obj)) {
                    k(0, ad1Var, obj2);
                    return true;
                }
            } else if (obj2 == obj) {
                k(0, ad1Var, obj2);
                return true;
            }
            i2++;
        }
        return false;
    }

    public void k(int i, ad1 ad1Var, Object obj) {
        ((ArrayList) this.b).add(new g90(i, null, null));
    }

    public uk3 l() {
        uk3 uk3Var = (uk3) this.b;
        int i = uk3Var.f;
        int[] iArr = uk3Var.b;
        if (i != 1) {
            int i2 = uk3Var.e;
            iArr[0] = i2;
            int i3 = uk3Var.d;
            iArr[1] = i3;
            iArr[2] = i3;
            iArr[3] = i2;
        } else {
            int i4 = uk3Var.d;
            iArr[0] = i4;
            iArr[1] = i4;
            int i5 = uk3Var.e;
            iArr[2] = i5;
            iArr[3] = i5;
        }
        float[] fArr = uk3Var.a;
        if (i != 1) {
            fArr[0] = Math.max(((1.0f - uk3Var.k) - uk3Var.l) / 2.0f, 0.0f);
            fArr[1] = Math.max(((1.0f - uk3Var.k) - 0.001f) / 2.0f, 0.0f);
            fArr[2] = Math.min(((uk3Var.k + 1.0f) + 0.001f) / 2.0f, 1.0f);
            fArr[3] = Math.min(((uk3Var.k + 1.0f) + uk3Var.l) / 2.0f, 1.0f);
            return uk3Var;
        }
        fArr[0] = 0.0f;
        fArr[1] = Math.min(uk3Var.k, 1.0f);
        fArr[2] = Math.min(uk3Var.k + uk3Var.l, 1.0f);
        fArr[3] = 1.0f;
        return uk3Var;
    }

    public wq m(TypedArray typedArray) {
        uk3 uk3Var = (uk3) this.b;
        if (typedArray.hasValue(3)) {
            uk3Var.n = typedArray.getBoolean(3, uk3Var.n);
        }
        if (typedArray.hasValue(0)) {
            uk3Var.o = typedArray.getBoolean(0, uk3Var.o);
        }
        if (typedArray.hasValue(1)) {
            uk3Var.e = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(1, 0.3f))) * 255.0f)) << 24) | (uk3Var.e & 16777215);
        }
        if (typedArray.hasValue(11)) {
            uk3Var.d = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(11, 1.0f))) * 255.0f)) << 24) | (16777215 & uk3Var.d);
        }
        if (typedArray.hasValue(7)) {
            long j = typedArray.getInt(7, (int) uk3Var.s);
            if (j < 0) {
                xw.l(pk4.m(j, "Given a negative duration: "));
                return null;
            }
            uk3Var.s = j;
        }
        if (typedArray.hasValue(14)) {
            uk3Var.q = typedArray.getInt(14, uk3Var.q);
        }
        if (typedArray.hasValue(15)) {
            long j2 = typedArray.getInt(15, (int) uk3Var.t);
            if (j2 < 0) {
                xw.l(pk4.m(j2, "Given a negative repeat delay: "));
                return null;
            }
            uk3Var.t = j2;
        }
        if (typedArray.hasValue(16)) {
            uk3Var.r = typedArray.getInt(16, uk3Var.r);
        }
        if (typedArray.hasValue(5)) {
            int i = typedArray.getInt(5, uk3Var.c);
            if (i == 1) {
                uk3Var.c = 1;
            } else if (i == 2) {
                uk3Var.c = 2;
            } else if (i != 3) {
                uk3Var.c = 0;
            } else {
                uk3Var.c = 3;
            }
        }
        if (typedArray.hasValue(17)) {
            if (typedArray.getInt(17, uk3Var.f) != 1) {
                uk3Var.f = 0;
            } else {
                uk3Var.f = 1;
            }
        }
        if (typedArray.hasValue(6)) {
            float f = typedArray.getFloat(6, uk3Var.l);
            if (f < 0.0f) {
                tk3.l("Given invalid dropoff value: ", f);
                return null;
            }
            uk3Var.l = f;
        }
        if (typedArray.hasValue(9)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(9, uk3Var.g);
            if (dimensionPixelSize < 0) {
                xw.l(pk4.k(dimensionPixelSize, "Given invalid width: "));
                return null;
            }
            uk3Var.g = dimensionPixelSize;
        }
        if (typedArray.hasValue(8)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, uk3Var.h);
            if (dimensionPixelSize2 < 0) {
                xw.l(pk4.k(dimensionPixelSize2, "Given invalid height: "));
                return null;
            }
            uk3Var.h = dimensionPixelSize2;
        }
        if (typedArray.hasValue(13)) {
            float f2 = typedArray.getFloat(13, uk3Var.k);
            if (f2 < 0.0f) {
                tk3.l("Given invalid intensity value: ", f2);
                return null;
            }
            uk3Var.k = f2;
        }
        if (typedArray.hasValue(19)) {
            float f3 = typedArray.getFloat(19, uk3Var.i);
            if (f3 < 0.0f) {
                tk3.l("Given invalid width ratio: ", f3);
                return null;
            }
            uk3Var.i = f3;
        }
        if (typedArray.hasValue(10)) {
            float f4 = typedArray.getFloat(10, uk3Var.j);
            if (f4 < 0.0f) {
                tk3.l("Given invalid height ratio: ", f4);
                return null;
            }
            uk3Var.j = f4;
        }
        if (typedArray.hasValue(18)) {
            uk3Var.m = typedArray.getFloat(18, uk3Var.m);
        }
        return n();
    }

    public abstract wq n();

    public void o(int i, Object obj, ad1 ad1Var, Object obj2) {
        if (um1.d(obj, l90.a)) {
            k(i, ad1Var, null);
        }
    }

    public void p() {
        ci5 ci5Var = ((ji5) this.b).g;
        ji5.l(ci5Var);
        ci5Var.p();
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public wq(List list) {
        this.a = 0;
        this.b = list;
    }

    public wq(ji5 ji5Var) {
        this.a = 3;
        n95.j(ji5Var);
        this.b = ji5Var;
    }
}
