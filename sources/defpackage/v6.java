package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v6 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public v6() {
        this.b = new xf1[32];
        this.c = new float[32];
        this.d = new byte[32];
        int i = gd3.a;
        this.e = new mc2();
        this.f = new mc2();
    }

    public void A() {
        this.a = -1;
        F(null);
        a();
    }

    public void B(int i) {
        ColorStateList colorStateListG;
        this.a = i;
        ui uiVar = (ui) this.c;
        if (uiVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (uiVar) {
                colorStateListG = uiVar.a.g(context, i);
            }
        } else {
            colorStateListG = null;
        }
        F(colorStateListG);
        a();
    }

    public void C(u6 u6Var) {
        vm2 vm2Var = (vm2) this.e;
        ((ArrayList) this.d).add(u6Var);
        int i = u6Var.a;
        if (i == 1) {
            vm2Var.t(u6Var.b, u6Var.d);
            return;
        }
        if (i == 2) {
            int i2 = u6Var.b;
            int i3 = u6Var.d;
            RecyclerView recyclerView = (RecyclerView) vm2Var.b;
            recyclerView.U(i2, i3, false);
            recyclerView.l0 = true;
            return;
        }
        if (i == 4) {
            vm2Var.s(u6Var.b, u6Var.d, u6Var.c);
        } else if (i == 8) {
            vm2Var.v(u6Var.b, u6Var.d);
        } else {
            zz0.p(u6Var, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void D() {
        /*
            Method dump skipped, instruction units count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v6.D():void");
    }

    public void E(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            u6 u6Var = (u6) arrayList.get(i);
            u6Var.c = null;
            ((ju2) this.b).c(u6Var);
        }
        arrayList.clear();
    }

    public void F(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((du) this.d) == null) {
                this.d = new du();
            }
            du duVar = (du) this.d;
            duVar.c = colorStateList;
            duVar.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void G(ColorStateList colorStateList) {
        if (((du) this.e) == null) {
            this.e = new du();
        }
        du duVar = (du) this.e;
        duVar.c = colorStateList;
        duVar.b = true;
        a();
    }

    public void H(PorterDuff.Mode mode) {
        if (((du) this.e) == null) {
            this.e = new du();
        }
        du duVar = (du) this.e;
        duVar.d = mode;
        duVar.a = true;
        a();
    }

    public int I(int i, int i2) {
        int i3;
        int i4;
        ju2 ju2Var = (ju2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u6 u6Var = (u6) arrayList.get(size);
            int i5 = u6Var.a;
            int i6 = u6Var.b;
            if (i5 == 8) {
                int i7 = u6Var.d;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            u6Var.b = i6 + 1;
                            u6Var.d = i7 + 1;
                        } else if (i2 == 2) {
                            u6Var.b = i6 - 1;
                            u6Var.d = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        u6Var.d = i7 + 1;
                    } else if (i2 == 2) {
                        u6Var.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        u6Var.b = i6 + 1;
                    } else if (i2 == 2) {
                        u6Var.b = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= u6Var.d;
                } else if (i5 == 2) {
                    i += u6Var.d;
                }
            } else if (i2 == 1) {
                u6Var.b = i6 + 1;
            } else if (i2 == 2) {
                u6Var.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            u6 u6Var2 = (u6) arrayList.get(size2);
            int i8 = u6Var2.a;
            int i9 = u6Var2.d;
            if (i8 == 8) {
                if (i9 == u6Var2.b || i9 < 0) {
                    arrayList.remove(size2);
                    u6Var2.c = null;
                    ju2Var.c(u6Var2);
                }
            } else if (i9 <= 0) {
                arrayList.remove(size2);
                u6Var2.c = null;
                ju2Var.c(u6Var2);
            }
        }
        return i;
    }

    public void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((du) this.d) != null) {
                if (((du) this.f) == null) {
                    this.f = new du();
                }
                du duVar = (du) this.f;
                duVar.c = null;
                duVar.b = false;
                duVar.d = null;
                duVar.a = false;
                WeakHashMap weakHashMap = s94.a;
                ColorStateList colorStateListC = j94.c(view);
                if (colorStateListC != null) {
                    duVar.b = true;
                    duVar.c = colorStateListC;
                }
                PorterDuff.Mode modeD = j94.d(view);
                if (modeD != null) {
                    duVar.a = true;
                    duVar.d = modeD;
                }
                if (duVar.b || duVar.a) {
                    ui.e(background, duVar, view.getDrawableState());
                    return;
                }
            }
            du duVar2 = (du) this.e;
            if (duVar2 != null) {
                ui.e(background, duVar2, view.getDrawableState());
                return;
            }
            du duVar3 = (du) this.d;
            if (duVar3 != null) {
                ui.e(background, duVar3, view.getDrawableState());
            }
        }
    }

    public v6 b(ng3 ng3Var) {
        byte bJ;
        ng3Var.getClass();
        np1 np1Var = (np1) this.b;
        lh4 lh4VarD0 = sg0.d0(np1Var, ng3Var);
        s20 s20Var = (s20) this.d;
        ve veVar = (ve) s20Var.c;
        int i = veVar.b + 1;
        veVar.b = i;
        Object[] objArr = (Object[]) veVar.c;
        if (i == objArr.length) {
            int i2 = i * 2;
            veVar.c = Arrays.copyOf(objArr, i2);
            veVar.d = Arrays.copyOf((int[]) veVar.d, i2);
        }
        ((Object[]) veVar.c)[i] = ng3Var;
        s20Var.g(lh4VarD0.a);
        String str = (String) s20Var.f;
        int i3 = s20Var.b;
        while (true) {
            int iV = s20Var.v(i3);
            bJ = 10;
            if (iV == -1) {
                s20Var.b = iV;
                break;
            }
            char cCharAt = str.charAt(iV);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                s20Var.b = iV;
                bJ = jg0.j(cCharAt);
                break;
            }
            i3 = iV + 1;
        }
        if (bJ != 4) {
            int iOrdinal = lh4VarD0.ordinal();
            return (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) ? new v6(np1Var, lh4VarD0, s20Var, ng3Var) : (((lh4) this.c) == lh4VarD0 && np1Var.a.b) ? this : new v6(np1Var, lh4VarD0, s20Var, ng3Var);
        }
        s20.m(s20Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public boolean c(int i) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            u6 u6Var = (u6) arrayList.get(i2);
            int i3 = u6Var.a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = u6Var.b;
                    int i5 = u6Var.d + i4;
                    while (i4 < i5) {
                        if (t(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (t(u6Var.d, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void d() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((vm2) this.e).k((u6) arrayList.get(i));
        }
        E(arrayList);
        this.a = 0;
    }

    public void e() {
        vm2 vm2Var = (vm2) this.e;
        d();
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            u6 u6Var = (u6) arrayList.get(i);
            int i2 = u6Var.a;
            if (i2 == 1) {
                vm2Var.k(u6Var);
                vm2Var.t(u6Var.b, u6Var.d);
            } else if (i2 == 2) {
                vm2Var.k(u6Var);
                int i3 = u6Var.b;
                int i4 = u6Var.d;
                RecyclerView recyclerView = (RecyclerView) vm2Var.b;
                recyclerView.U(i3, i4, true);
                recyclerView.l0 = true;
                recyclerView.i0.c += i4;
            } else if (i2 == 4) {
                vm2Var.k(u6Var);
                vm2Var.s(u6Var.b, u6Var.d, u6Var.c);
            } else if (i2 == 8) {
                vm2Var.k(u6Var);
                vm2Var.v(u6Var.b, u6Var.d);
            }
        }
        E(arrayList);
        this.a = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int f(ng3 ng3Var) {
        np1 np1Var = (np1) this.b;
        j20 j20Var = np1Var.a;
        s20 s20Var = (s20) this.d;
        ng3Var.getClass();
        lh4 lh4Var = (lh4) this.c;
        int iOrdinal = lh4Var.ordinal();
        int i = 0;
        zY = false;
        boolean zY = false;
        int iU = -1;
        if (iOrdinal == 0) {
            zp1 zp1Var = (zp1) this.f;
            j20 j20Var2 = (j20) this.e;
            boolean zY2 = s20Var.y();
            if (s20Var.d()) {
                j20Var2.getClass();
                String strF = s20Var.f();
                s20Var.g(':');
                iU = ow.u(ng3Var, np1Var, strF);
                if (iU == -3) {
                    s20Var.l(bs3.W(6, ((String) s20Var.f).subSequence(0, s20Var.b).toString(), strF), s82.o('\'', "Encountered an unknown key '", strF), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
                if (zp1Var != null) {
                    pu0 pu0Var = zp1Var.a;
                    if (iU < 64) {
                        pu0Var.b |= 1 << iU;
                    } else {
                        int i2 = (iU >>> 6) - 1;
                        long[] jArr = (long[]) pu0Var.e;
                        jArr[i2] = jArr[i2] | (1 << (iU & 63));
                    }
                }
            } else {
                if (zY2) {
                    j20Var.getClass();
                    a74.r(s20Var, "object");
                    throw null;
                }
                if (zp1Var != null) {
                    pu0 pu0Var2 = zp1Var.a;
                    yp1 yp1Var = (yp1) pu0Var2.d;
                    ng3 ng3Var2 = (ng3) pu0Var2.c;
                    int iF = ng3Var2.f();
                    while (true) {
                        long j = pu0Var2.b;
                        long j2 = -1;
                        if (j != -1) {
                            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                            pu0Var2.b |= 1 << iNumberOfTrailingZeros;
                            if (((Boolean) yp1Var.invoke(ng3Var2, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue()) {
                                iU = iNumberOfTrailingZeros;
                                break;
                            }
                        } else if (iF > 64) {
                            long[] jArr2 = (long[]) pu0Var2.e;
                            int length = jArr2.length;
                            loop1: while (true) {
                                if (i >= length) {
                                    break;
                                }
                                int i3 = i + 1;
                                int i4 = i3 * 64;
                                long j3 = jArr2[i];
                                while (j3 != j2) {
                                    int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j3);
                                    j3 |= 1 << iNumberOfTrailingZeros2;
                                    int i5 = iNumberOfTrailingZeros2 + i4;
                                    if (((Boolean) yp1Var.invoke(ng3Var2, Integer.valueOf(i5))).booleanValue()) {
                                        jArr2[i] = j3;
                                        iU = i5;
                                        break loop1;
                                    }
                                    j2 = -1;
                                }
                                jArr2[i] = j3;
                                i = i3;
                                j2 = -1;
                            }
                        }
                    }
                }
            }
        } else if (iOrdinal != 2) {
            boolean zY3 = s20Var.y();
            if (s20Var.d()) {
                int i6 = this.a;
                if (i6 != -1 && !zY3) {
                    s20.m(s20Var, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                iU = i6 + 1;
                this.a = iU;
            } else if (zY3) {
                j20Var.getClass();
                a74.r(s20Var, "array");
                throw null;
            }
        } else {
            int i7 = this.a;
            Object[] objArr = i7 % 2 != 0;
            if (objArr != true) {
                s20Var.g(':');
            } else if (i7 != -1) {
                zY = s20Var.y();
            }
            if (s20Var.d()) {
                if (objArr != false) {
                    int i8 = this.a;
                    int i9 = s20Var.b;
                    if (i8 == -1) {
                        if (zY) {
                            s20.m(s20Var, "Unexpected leading comma", i9, 4);
                            throw null;
                        }
                    } else if (!zY) {
                        s20.m(s20Var, "Expected comma after the key-value pair", i9, 4);
                        throw null;
                    }
                }
                iU = this.a + 1;
                this.a = iU;
            } else if (zY) {
                j20Var.getClass();
                a74.r(s20Var, "object");
                throw null;
            }
        }
        if (lh4Var != lh4.e) {
            ve veVar = (ve) s20Var.c;
            ((int[]) veVar.d)[veVar.b] = iU;
        }
        return iU;
    }

    public int g() {
        s20 s20Var = (s20) this.d;
        long jH = s20Var.h();
        int i = (int) jH;
        if (jH == i) {
            return i;
        }
        s20.m(s20Var, "Failed to parse int for input '" + jH + '\'', 0, 6);
        throw null;
    }

    public int h(ng3 ng3Var, int i) {
        ng3Var.getClass();
        return g();
    }

    public long i() {
        return ((s20) this.d).h();
    }

    public long j(ng3 ng3Var, int i) {
        ng3Var.getClass();
        return i();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean k() {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f
            zp1 r0 = (defpackage.zp1) r0
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r0.b
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto L57
            java.lang.Object r9 = r9.d
            s20 r9 = (defpackage.s20) r9
            int r0 = r9.x()
            int r0 = r9.v(r0)
            java.lang.Object r2 = r9.f
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.length()
            int r3 = r3 - r0
            r4 = 1
            r5 = 4
            if (r3 < r5) goto L53
            r6 = -1
            if (r0 != r6) goto L2a
            goto L53
        L2a:
            r6 = r1
        L2b:
            if (r6 >= r5) goto L3f
            java.lang.String r7 = "null"
            char r7 = r7.charAt(r6)
            int r8 = r0 + r6
            char r8 = r2.charAt(r8)
            if (r7 == r8) goto L3c
            goto L53
        L3c:
            int r6 = r6 + 1
            goto L2b
        L3f:
            if (r3 <= r5) goto L4e
            int r3 = r0 + 4
            char r2 = r2.charAt(r3)
            byte r2 = defpackage.jg0.j(r2)
            if (r2 != 0) goto L4e
            goto L53
        L4e:
            int r0 = r0 + r5
            r9.b = r0
            r9 = r4
            goto L54
        L53:
            r9 = r1
        L54:
            if (r9 != 0) goto L57
            return r4
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v6.k():boolean");
    }

    public Object l(ng3 ng3Var, int i, er1 er1Var, Object obj) {
        ng3Var.getClass();
        er1Var.getClass();
        if (er1Var.d().c() || k()) {
            return n(er1Var);
        }
        return null;
    }

    public Object m(ng3 ng3Var, int i, er1 er1Var, Object obj) {
        ve veVar = (ve) ((s20) this.d).c;
        ng3Var.getClass();
        er1Var.getClass();
        boolean z = ((lh4) this.c) == lh4.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) veVar.d;
            int i2 = veVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) veVar.c)[i2] = ju0.m;
            }
        }
        Object objN = n(er1Var);
        if (z) {
            int[] iArr2 = (int[]) veVar.d;
            int i3 = veVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                veVar.b = i4;
                Object[] objArr = (Object[]) veVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    veVar.c = Arrays.copyOf(objArr, i5);
                    veVar.d = Arrays.copyOf((int[]) veVar.d, i5);
                }
            }
            Object[] objArr2 = (Object[]) veVar.c;
            int i6 = veVar.b;
            objArr2[i6] = objN;
            ((int[]) veVar.d)[i6] = -2;
        }
        return objN;
    }

    public Object n(er1 er1Var) {
        er1Var.getClass();
        try {
            return er1Var.a(this);
        } catch (s92 e) {
            String message = e.getMessage();
            message.getClass();
            if (bs3.N(message, "at path", false)) {
                throw e;
            }
            throw new s92(e.a, e.getMessage() + " at path: " + ((ve) ((s20) this.d).c).f(), e);
        }
    }

    public String o() {
        ((j20) this.e).getClass();
        return ((s20) this.d).i();
    }

    public String p(ng3 ng3Var, int i) {
        ng3Var.getClass();
        return o();
    }

    public void q(u6 u6Var) {
        int i;
        ju2 ju2Var = (ju2) this.b;
        int i2 = u6Var.a;
        if (i2 == 1 || i2 == 8) {
            xw.l("should not dispatch add or move for pre layout");
            return;
        }
        int I = I(u6Var.b, i2);
        int i3 = u6Var.b;
        int i4 = u6Var.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                zz0.p(u6Var, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < u6Var.d; i6++) {
            int I2 = I((i * i6) + u6Var.b, u6Var.a);
            int i7 = u6Var.a;
            if (i7 == 2 ? I2 != I : !(i7 == 4 && I2 == I + 1)) {
                u6 u6VarZ = z(u6Var.c, i7, I, i5);
                r(u6VarZ, i3);
                u6VarZ.c = null;
                ju2Var.c(u6VarZ);
                if (u6Var.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                I = I2;
            } else {
                i5++;
            }
        }
        Object obj = u6Var.c;
        u6Var.c = null;
        ju2Var.c(u6Var);
        if (i5 > 0) {
            u6 u6VarZ2 = z(obj, u6Var.a, I, i5);
            r(u6VarZ2, i3);
            u6VarZ2.c = null;
            ju2Var.c(u6VarZ2);
        }
    }

    public void r(u6 u6Var, int i) {
        vm2 vm2Var = (vm2) this.e;
        vm2Var.k(u6Var);
        int i2 = u6Var.a;
        if (i2 != 2) {
            if (i2 == 4) {
                vm2Var.s(i, u6Var.d, u6Var.c);
                return;
            } else {
                xw.l("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = u6Var.d;
        RecyclerView recyclerView = (RecyclerView) vm2Var.b;
        recyclerView.U(i, i3, true);
        recyclerView.l0 = true;
        recyclerView.i0.c += i3;
    }

    public void s(ng3 ng3Var) {
        s20 s20Var = (s20) this.d;
        ng3Var.getClass();
        j20 j20Var = ((np1) this.b).a;
        j20Var.getClass();
        if (s20Var.y()) {
            j20Var.getClass();
            a74.r(s20Var, "");
            throw null;
        }
        s20Var.g(((lh4) this.c).b);
        ve veVar = (ve) s20Var.c;
        int i = veVar.b;
        int[] iArr = (int[]) veVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            veVar.b = i - 1;
        }
        int i2 = veVar.b;
        if (i2 != -1) {
            veVar.b = i2 - 1;
        }
    }

    public int t(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (i2 < size) {
            u6 u6Var = (u6) arrayList.get(i2);
            int i3 = u6Var.a;
            int i4 = u6Var.b;
            if (i3 == 8) {
                if (i4 == i) {
                    i = u6Var.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (u6Var.d <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = u6Var.d;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += u6Var.d;
            }
            i2++;
        }
        return i;
    }

    public ColorStateList u() {
        du duVar = (du) this.e;
        if (duVar != null) {
            return (ColorStateList) duVar.c;
        }
        return null;
    }

    public PorterDuff.Mode v() {
        du duVar = (du) this.e;
        if (duVar != null) {
            return (PorterDuff.Mode) duVar.d;
        }
        return null;
    }

    public boolean w() {
        return this.a < ((List) this.e).size() || !((ArrayList) this.c).isEmpty();
    }

    public boolean x() {
        return ((ArrayList) this.c).size() > 0;
    }

    public void y(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListG;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = w03.A;
        jo2 jo2VarV = jo2.v(i, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) jo2VarV.b;
        View view2 = (View) this.b;
        s94.m(view2, view2.getContext(), iArr, attributeSet, (TypedArray) jo2VarV.b, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                ui uiVar = (ui) this.c;
                Context context2 = view.getContext();
                int i2 = this.a;
                synchronized (uiVar) {
                    colorStateListG = uiVar.a.g(context2, i2);
                }
                if (colorStateListG != null) {
                    F(colorStateListG);
                }
            }
            if (typedArray.hasValue(1)) {
                j94.i(view, jo2VarV.o(1));
            }
            if (typedArray.hasValue(2)) {
                j94.j(view, gr0.c(typedArray.getInt(2, -1), null));
            }
            jo2VarV.A();
        } catch (Throwable th) {
            jo2VarV.A();
            throw th;
        }
    }

    public u6 z(Object obj, int i, int i2, int i3) {
        u6 u6Var = (u6) ((ju2) this.b).a();
        if (u6Var != null) {
            u6Var.a = i;
            u6Var.b = i2;
            u6Var.d = i3;
            u6Var.c = obj;
            return u6Var;
        }
        u6 u6Var2 = new u6();
        u6Var2.a = i;
        u6Var2.b = i2;
        u6Var2.d = i3;
        u6Var2.c = obj;
        return u6Var2;
    }

    public v6(View view) {
        this.a = -1;
        this.b = view;
        this.c = ui.a();
    }

    public v6(np1 np1Var, lh4 lh4Var, s20 s20Var, ng3 ng3Var) {
        ng3Var.getClass();
        this.b = np1Var;
        this.c = lh4Var;
        this.d = s20Var;
        this.a = -1;
        j20 j20Var = np1Var.a;
        this.e = j20Var;
        this.f = j20Var.b ? null : new zp1(ng3Var);
    }
}
