package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class py implements hm1 {
    public static final py b = new py(1);
    public final /* synthetic */ int a;

    public /* synthetic */ py(int i) {
        this.a = i;
    }

    @Override // defpackage.hm1
    public final a73 intercept(gm1 gm1Var) throws IOException {
        ge1 ge1Var;
        y63 y63VarJ;
        IOException iOException;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                v13 v13Var = (v13) gm1Var;
                System.currentTimeMillis();
                s53 s53Var = v13Var.e;
                s53Var.getClass();
                int i = 23;
                ly2 ly2Var = new ly2(i, s53Var, (Object) null, z2);
                oy oyVarR = s53Var.f;
                if (oyVarR == null) {
                    int i2 = oy.n;
                    oyVarR = rd.r(s53Var.c);
                    s53Var.f = oyVarR;
                }
                if (oyVarR.j) {
                    Object obj = null;
                    ly2Var = new ly2(i, obj, obj, z2);
                }
                s53 s53Var2 = (s53) ly2Var.b;
                a73 a73Var = (a73) ly2Var.c;
                if (s53Var2 == null && a73Var == null) {
                    return new a73(s53Var, wy2.c, "Unsatisfiable Request (only-if-cached)", 504, null, new ge1((String[]) new ArrayList(20).toArray(new String[0])), k74.c, null, null, null, -1L, System.currentTimeMillis(), null);
                }
                if (s53Var2 == null) {
                    a73Var.getClass();
                    y63 y63VarD = a73Var.d();
                    a73 a73VarF = uk5.f(a73Var);
                    y63.b(a73VarF, "cacheResponse");
                    y63VarD.i = a73VarF;
                    return y63VarD.a();
                }
                a73 a73VarB = v13Var.b(s53Var2);
                if (a73Var != null) {
                    if (a73VarB.d == 304) {
                        y63 y63VarD2 = a73Var.d();
                        ge1 ge1Var2 = a73Var.f;
                        ge1 ge1Var3 = a73VarB.f;
                        ArrayList arrayList = new ArrayList(20);
                        int size = ge1Var2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            String strB = ge1Var2.b(i3);
                            String strD = ge1Var2.d(i3);
                            if ("Warning".equalsIgnoreCase(strB)) {
                                ge1Var = ge1Var2;
                                if (is3.K(strD, "1", false)) {
                                }
                                i3++;
                                ge1Var2 = ge1Var;
                            } else {
                                ge1Var = ge1Var2;
                            }
                            if ("Content-Length".equalsIgnoreCase(strB) || "Content-Encoding".equalsIgnoreCase(strB) || "Content-Type".equalsIgnoreCase(strB) || !uk5.i(strB) || ge1Var3.a(strB) == null) {
                                strB.getClass();
                                strD.getClass();
                                arrayList.add(strB);
                                arrayList.add(bs3.i0(strD).toString());
                            }
                            i3++;
                            ge1Var2 = ge1Var;
                        }
                        int size2 = ge1Var3.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            String strB2 = ge1Var3.b(i4);
                            if (!"Content-Length".equalsIgnoreCase(strB2) && !"Content-Encoding".equalsIgnoreCase(strB2) && !"Content-Type".equalsIgnoreCase(strB2) && uk5.i(strB2)) {
                                String strD2 = ge1Var3.d(i4);
                                strB2.getClass();
                                strD2.getClass();
                                arrayList.add(strB2);
                                arrayList.add(bs3.i0(strD2).toString());
                            }
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        te2 te2Var = new te2(25);
                        ArrayList arrayList2 = (ArrayList) te2Var.b;
                        arrayList2.getClass();
                        strArr.getClass();
                        List listAsList = Arrays.asList(strArr);
                        listAsList.getClass();
                        arrayList2.addAll(listAsList);
                        y63VarD2.f = te2Var;
                        y63VarD2.k = a73VarB.k;
                        y63VarD2.l = a73VarB.l;
                        a73 a73VarF2 = uk5.f(a73Var);
                        y63.b(a73VarF2, "cacheResponse");
                        y63VarD2.i = a73VarF2;
                        a73 a73VarF3 = uk5.f(a73VarB);
                        y63.b(a73VarF3, "networkResponse");
                        y63VarD2.h = a73VarF3;
                        y63VarD2.a();
                        c73 c73Var = a73VarB.g;
                        c73Var.getClass();
                        c73Var.close();
                        throw null;
                    }
                    c73 c73Var2 = a73Var.g;
                    if (c73Var2 != null) {
                        k74.c(c73Var2);
                    }
                }
                y63 y63VarD3 = a73VarB.d();
                a73 a73VarF4 = uk5.f(a73Var);
                y63.b(a73VarF4, "cacheResponse");
                y63VarD3.i = a73VarF4;
                a73 a73VarF5 = uk5.f(a73VarB);
                y63.b(a73VarF5, "networkResponse");
                y63VarD3.h = a73VarF5;
                return y63VarD3.a();
            case 1:
                v13 v13Var2 = (v13) gm1Var;
                q13 q13Var = v13Var2.a;
                synchronized (q13Var) {
                    try {
                        if (!q13Var.l) {
                            throw new IllegalStateException("released");
                        }
                        if (q13Var.k) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (q13Var.j) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ux0 ux0Var = q13Var.g;
                ux0Var.getClass();
                sh2 sh2Var = q13Var.a;
                sh2Var.getClass();
                try {
                    tx0 tx0VarJ = ux0Var.a(v13Var2.f, v13Var2.g, v13Var2.h, sh2Var.f, !um1.d(v13Var2.e.b, "GET")).j(sh2Var, v13Var2);
                    ux0Var.getClass();
                    oe oeVar = new oe();
                    oeVar.b = q13Var;
                    oeVar.c = ux0Var;
                    oeVar.d = tx0VarJ;
                    oeVar.e = tx0VarJ.f();
                    q13Var.i = oeVar;
                    q13Var.n = oeVar;
                    synchronized (q13Var) {
                        q13Var.j = true;
                        q13Var.k = true;
                    }
                    if (!q13Var.m) {
                        return v13.a(v13Var2, 0, oeVar, null, 61).b(v13Var2.e);
                    }
                    zz0.j("Canceled");
                    return null;
                } catch (IOException e) {
                    ux0Var.b(e);
                    throw new o93(e);
                } catch (o93 e2) {
                    ux0Var.b(e2.b);
                    throw e2;
                }
            default:
                v13 v13Var3 = (v13) gm1Var;
                oe oeVar2 = v13Var3.d;
                oeVar2.getClass();
                q13 q13Var2 = (q13) oeVar2.b;
                tx0 tx0Var = (tx0) oeVar2.d;
                t13 t13Var = (t13) oeVar2.e;
                s53 s53Var3 = v13Var3.e;
                v53 v53Var = s53Var3.d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        tx0Var.g(s53Var3);
                        try {
                            if (!rx.G(s53Var3.b) || v53Var == null) {
                                q13Var2.i(oeVar2, true, false, null);
                                y63VarJ = null;
                            } else {
                                if ("100-continue".equalsIgnoreCase(s53Var3.c.a("Expect"))) {
                                    try {
                                        tx0Var.h();
                                        y63VarJ = oeVar2.j(true);
                                    } catch (IOException e3) {
                                        oeVar2.l(e3);
                                        throw e3;
                                    }
                                } else {
                                    y63VarJ = null;
                                }
                                if (y63VarJ == null) {
                                    v53 v53Var2 = s53Var3.d;
                                    v53Var2.getClass();
                                    long jA = v53Var2.a();
                                    l13 l13Var = new l13(new rx0(oeVar2, tx0Var.c(s53Var3, jA), jA));
                                    v53Var.c(l13Var);
                                    l13Var.close();
                                } else {
                                    q13Var2.i(oeVar2, true, false, null);
                                    if (t13Var.g == null) {
                                        z = false;
                                    }
                                    if (!z) {
                                        tx0Var.f().k();
                                    }
                                }
                            }
                            try {
                                tx0Var.b();
                                iOException = null;
                            } catch (IOException e4) {
                                oeVar2.l(e4);
                                throw e4;
                            }
                        } catch (IOException e5) {
                            e = e5;
                            if (!(e instanceof qb0) || !oeVar2.a) {
                                throw e;
                            }
                            iOException = e;
                        }
                    } catch (IOException e6) {
                        e = e6;
                        y63VarJ = null;
                        if (!(e instanceof qb0)) {
                            throw e;
                        }
                        throw e;
                    }
                    if (y63VarJ == null) {
                        try {
                            y63VarJ = oeVar2.j(false);
                            y63VarJ.getClass();
                        } catch (IOException e7) {
                            if (iOException == null) {
                                throw e7;
                            }
                            sg0.f(iOException, e7);
                            throw iOException;
                        }
                    }
                    y63VarJ.a = s53Var3;
                    y63VarJ.e = t13Var.e;
                    y63VarJ.k = jCurrentTimeMillis;
                    y63VarJ.l = System.currentTimeMillis();
                    a73 a73VarA = y63VarJ.a();
                    int i5 = a73VarA.d;
                    if (i5 == 100 || (102 <= i5 && i5 < 200)) {
                        y63 y63VarJ2 = oeVar2.j(false);
                        y63VarJ2.getClass();
                        y63VarJ2.a = s53Var3;
                        y63VarJ2.e = t13Var.e;
                        y63VarJ2.k = jCurrentTimeMillis;
                        y63VarJ2.l = System.currentTimeMillis();
                        a73VarA = y63VarJ2.a();
                        i5 = a73VarA.d;
                    }
                    y63 y63VarD4 = a73VarA.d();
                    try {
                        String strB3 = a73.b(a73VarA, "Content-Type");
                        long jD = tx0Var.d(a73VarA);
                        y63VarD4.g = new w13(strB3, jD, new m13(new sx0(oeVar2, tx0Var.a(a73VarA), jD)), 0);
                        a73 a73VarA2 = y63VarD4.a();
                        s53 s53Var4 = a73VarA2.a;
                        s53Var4.getClass();
                        if ("close".equalsIgnoreCase(s53Var4.c.a("Connection")) || "close".equalsIgnoreCase(a73.b(a73VarA2, "Connection"))) {
                            tx0Var.f().k();
                        }
                        if (i5 == 204 || i5 == 205) {
                            c73 c73Var3 = a73VarA2.g;
                            if ((c73Var3 != null ? c73Var3.d() : -1L) > 0) {
                                StringBuilder sb = new StringBuilder("HTTP ");
                                sb.append(i5);
                                sb.append(" had non-zero Content-Length: ");
                                c73 c73Var4 = a73VarA2.g;
                                sb.append(c73Var4 != null ? Long.valueOf(c73Var4.d()) : null);
                                throw new ProtocolException(sb.toString());
                            }
                        }
                        return a73VarA2;
                    } catch (IOException e8) {
                        oeVar2.l(e8);
                        throw e8;
                    }
                } catch (IOException e9) {
                    oeVar2.l(e9);
                    throw e9;
                }
        }
    }
}
