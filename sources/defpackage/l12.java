package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l12 {
    public static final xg0 a = xg0.M("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final xg0 b = xg0.M("id", "layers", "w", "h", "p", "u");
    public static final xg0 c = xg0.M("list");
    public static final xg0 d = xg0.M("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0045. Please report as an issue. */
    public static f12 a(rq1 rq1Var) {
        f12 f12Var;
        float f;
        f12 f12Var2;
        f12 f12Var3;
        int i;
        float f2;
        f12 f12Var4;
        float f3;
        float f4;
        int i2;
        float fC = r74.c();
        p02 p02Var = new p02((Object) null);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        jp3 jp3Var = new jp3(0);
        f12 f12Var5 = new f12();
        rq1Var.c();
        int iQ = 0;
        int iQ2 = 0;
        float fQ = 0.0f;
        float fQ2 = 0.0f;
        float fQ3 = 0.0f;
        while (rq1Var.n()) {
            switch (rq1Var.U(a)) {
                case 0:
                    f12Var = f12Var5;
                    iQ = (int) rq1Var.q();
                    f12Var5 = f12Var;
                    break;
                case 1:
                    f12Var = f12Var5;
                    iQ2 = (int) rq1Var.q();
                    f12Var5 = f12Var;
                    break;
                case 2:
                    f12Var = f12Var5;
                    fQ2 = (float) rq1Var.q();
                    f12Var5 = f12Var;
                    break;
                case 3:
                    f = fC;
                    f12Var2 = f12Var5;
                    fQ = ((float) rq1Var.q()) - 0.01f;
                    f12Var5 = f12Var2;
                    fC = f;
                    break;
                case 4:
                    f = fC;
                    f12Var2 = f12Var5;
                    fQ3 = (float) rq1Var.q();
                    f12Var5 = f12Var2;
                    fC = f;
                    break;
                case 5:
                    f = fC;
                    f12Var3 = f12Var5;
                    i = iQ2;
                    f2 = fQ2;
                    String[] strArrSplit = rq1Var.E().split("\\.");
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    int i4 = Integer.parseInt(strArrSplit[1]);
                    int i5 = Integer.parseInt(strArrSplit[2]);
                    if (i3 < 4 || (i3 <= 4 && (i4 < 4 || (i4 <= 4 && i5 < 0)))) {
                        f12Var3.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    f12Var5 = f12Var3;
                    iQ2 = i;
                    fQ2 = f2;
                    fC = f;
                    break;
                case 6:
                    f = fC;
                    f12 f12Var6 = f12Var5;
                    i = iQ2;
                    f2 = fQ2;
                    rq1Var.b();
                    int i6 = 0;
                    while (rq1Var.n()) {
                        f12 f12Var7 = f12Var6;
                        pt1 pt1VarA = qt1.a(rq1Var, f12Var7);
                        if (pt1VarA.e == 3) {
                            i6++;
                        }
                        arrayList.add(pt1VarA);
                        p02Var.h(pt1VarA, pt1VarA.d);
                        if (i6 > 4) {
                            h02.b("You have " + i6 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        f12Var6 = f12Var7;
                    }
                    f12Var3 = f12Var6;
                    rq1Var.d();
                    f12Var5 = f12Var3;
                    iQ2 = i;
                    fQ2 = f2;
                    fC = f;
                    break;
                case 7:
                    f = fC;
                    i = iQ2;
                    f2 = fQ2;
                    rq1Var.b();
                    while (rq1Var.n()) {
                        ArrayList arrayList3 = new ArrayList();
                        p02 p02Var2 = new p02((Object) null);
                        rq1Var.c();
                        String strE = null;
                        String strE2 = null;
                        String strE3 = null;
                        int iU = 0;
                        int iU2 = 0;
                        while (rq1Var.n()) {
                            int iU3 = rq1Var.U(b);
                            if (iU3 != 0) {
                                if (iU3 == 1) {
                                    rq1Var.b();
                                    while (rq1Var.n()) {
                                        pt1 pt1VarA2 = qt1.a(rq1Var, f12Var5);
                                        p02Var2.h(pt1VarA2, pt1VarA2.d);
                                        arrayList3.add(pt1VarA2);
                                        f12Var5 = f12Var5;
                                    }
                                    f12Var4 = f12Var5;
                                    rq1Var.d();
                                } else if (iU3 == 2) {
                                    iU = rq1Var.u();
                                } else if (iU3 == 3) {
                                    iU2 = rq1Var.u();
                                } else if (iU3 == 4) {
                                    strE2 = rq1Var.E();
                                } else if (iU3 != 5) {
                                    rq1Var.V();
                                    rq1Var.W();
                                    f12Var4 = f12Var5;
                                } else {
                                    strE3 = rq1Var.E();
                                }
                                f12Var5 = f12Var4;
                            } else {
                                strE = rq1Var.E();
                            }
                        }
                        f12 f12Var8 = f12Var5;
                        rq1Var.e();
                        if (strE2 != null) {
                            map2.put(strE, new x12(iU, iU2, strE, strE2, strE3));
                        } else {
                            map.put(strE, arrayList3);
                        }
                        f12Var5 = f12Var8;
                    }
                    rq1Var.d();
                    f12Var3 = f12Var5;
                    f12Var5 = f12Var3;
                    iQ2 = i;
                    fQ2 = f2;
                    fC = f;
                    break;
                case 8:
                    f = fC;
                    i = iQ2;
                    float f5 = fQ2;
                    rq1Var.c();
                    while (rq1Var.n()) {
                        if (rq1Var.U(c) != 0) {
                            rq1Var.V();
                            rq1Var.W();
                        } else {
                            rq1Var.b();
                            while (rq1Var.n()) {
                                xg0 xg0Var = i51.a;
                                rq1Var.c();
                                String strE4 = null;
                                String strE5 = null;
                                String strE6 = null;
                                while (rq1Var.n()) {
                                    int iU4 = rq1Var.U(i51.a);
                                    if (iU4 != 0) {
                                        float f6 = f5;
                                        if (iU4 == 1) {
                                            strE5 = rq1Var.E();
                                        } else if (iU4 == 2) {
                                            strE6 = rq1Var.E();
                                        } else if (iU4 != 3) {
                                            rq1Var.V();
                                            rq1Var.W();
                                        } else {
                                            rq1Var.q();
                                        }
                                        f5 = f6;
                                    } else {
                                        strE4 = rq1Var.E();
                                    }
                                }
                                rq1Var.e();
                                map3.put(strE5, new z41(strE4, strE5, strE6));
                                f5 = f5;
                            }
                            rq1Var.d();
                        }
                    }
                    f2 = f5;
                    rq1Var.e();
                    f12Var3 = f12Var5;
                    f12Var5 = f12Var3;
                    iQ2 = i;
                    fQ2 = f2;
                    fC = f;
                    break;
                case 9:
                    f = fC;
                    i = iQ2;
                    f3 = fQ2;
                    rq1Var.b();
                    while (rq1Var.n()) {
                        xg0 xg0Var2 = c51.a;
                        ArrayList arrayList4 = new ArrayList();
                        rq1Var.c();
                        double dQ = 0.0d;
                        char cCharAt = 0;
                        String strE7 = null;
                        String strE8 = null;
                        while (rq1Var.n()) {
                            int iU5 = rq1Var.U(c51.a);
                            if (iU5 == 0) {
                                cCharAt = rq1Var.E().charAt(0);
                            } else if (iU5 == 1) {
                                rq1Var.q();
                            } else if (iU5 == 2) {
                                dQ = rq1Var.q();
                            } else if (iU5 == 3) {
                                strE7 = rq1Var.E();
                            } else if (iU5 == 4) {
                                strE8 = rq1Var.E();
                            } else if (iU5 != 5) {
                                rq1Var.V();
                                rq1Var.W();
                            } else {
                                rq1Var.c();
                                while (rq1Var.n()) {
                                    if (rq1Var.U(c51.b) != 0) {
                                        rq1Var.V();
                                        rq1Var.W();
                                    } else {
                                        rq1Var.b();
                                        while (rq1Var.n()) {
                                            arrayList4.add((wi3) wd0.a(rq1Var, f12Var5));
                                        }
                                        rq1Var.d();
                                    }
                                }
                                rq1Var.e();
                            }
                        }
                        rq1Var.e();
                        b51 b51Var = new b51(arrayList4, cCharAt, dQ, strE7, strE8);
                        jp3Var.e(b51Var.hashCode(), b51Var);
                    }
                    rq1Var.d();
                    f2 = f3;
                    f12Var3 = f12Var5;
                    f12Var5 = f12Var3;
                    iQ2 = i;
                    fQ2 = f2;
                    fC = f;
                    break;
                case 10:
                    rq1Var.b();
                    while (rq1Var.n()) {
                        rq1Var.c();
                        String strE9 = null;
                        float fQ4 = 0.0f;
                        float fQ5 = 0.0f;
                        while (rq1Var.n()) {
                            int iU6 = rq1Var.U(d);
                            if (iU6 != 0) {
                                f4 = fC;
                                if (iU6 == 1) {
                                    i2 = iQ2;
                                    fQ2 = fQ2;
                                    fQ4 = (float) rq1Var.q();
                                } else if (iU6 != 2) {
                                    rq1Var.V();
                                    rq1Var.W();
                                } else {
                                    i2 = iQ2;
                                    fQ2 = fQ2;
                                    fQ5 = (float) rq1Var.q();
                                }
                                iQ2 = i2;
                            } else {
                                f4 = fC;
                                strE9 = rq1Var.E();
                            }
                            fC = f4;
                        }
                        rq1Var.e();
                        arrayList2.add(new z32(strE9, fQ4, fQ5));
                        fQ2 = fQ2;
                        iQ2 = iQ2;
                        fC = fC;
                    }
                    f = fC;
                    i = iQ2;
                    f3 = fQ2;
                    rq1Var.d();
                    f2 = f3;
                    f12Var3 = f12Var5;
                    f12Var5 = f12Var3;
                    iQ2 = i;
                    fQ2 = f2;
                    fC = f;
                    break;
                default:
                    rq1Var.V();
                    rq1Var.W();
                    f = fC;
                    f12Var3 = f12Var5;
                    i = iQ2;
                    f2 = fQ2;
                    f12Var5 = f12Var3;
                    iQ2 = i;
                    fQ2 = f2;
                    fC = f;
                    break;
            }
        }
        float f7 = fC;
        f12 f12Var9 = f12Var5;
        Rect rect = new Rect(0, 0, (int) (iQ * f7), (int) (iQ2 * f7));
        float fC2 = r74.c();
        f12Var9.k = rect;
        f12Var9.l = fQ2;
        f12Var9.m = fQ;
        f12Var9.n = fQ3;
        f12Var9.j = arrayList;
        f12Var9.i = p02Var;
        f12Var9.c = map;
        f12Var9.d = map2;
        f12Var9.e = fC2;
        f12Var9.h = jp3Var;
        f12Var9.f = map3;
        f12Var9.g = arrayList2;
        return f12Var9;
    }
}
