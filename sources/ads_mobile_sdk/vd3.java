package ads_mobile_sdk;

import defpackage.av4;
import defpackage.er4;
import defpackage.gu4;
import defpackage.jj4;
import defpackage.jp4;
import defpackage.k14;
import defpackage.k85;
import defpackage.ki4;
import defpackage.lk4;
import defpackage.si4;
import defpackage.un4;
import defpackage.yp4;
import defpackage.zm4;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vd3 implements er4 {
    public static final /* synthetic */ vd3 b;
    public static final /* synthetic */ vd3 c;
    public static final /* synthetic */ vd3 d;
    public static final /* synthetic */ vd3 e;
    public static final /* synthetic */ vd3 f;
    public static final /* synthetic */ vd3 g;
    public static final /* synthetic */ vd3 h;
    public static final /* synthetic */ vd3 i;
    public static final /* synthetic */ vd3 j;
    public static final /* synthetic */ vd3 k;
    public static final /* synthetic */ vd3 l;
    public static final /* synthetic */ vd3 m;
    public static final /* synthetic */ vd3 n;
    public static final /* synthetic */ vd3 o;
    public static final /* synthetic */ vd3 p;
    public static final /* synthetic */ vd3 q;
    public final /* synthetic */ int a;

    static {
        int iB = k85.b(((~1566288819) & 1018167620) | 793479703, (1566288819 & 284165456) | 1648575546, -1602978314, 292218004) ^ (846942590 % 524688209);
        q = new vd3(15);
        p = new vd3(14);
        o = new vd3(13);
        n = new vd3(12);
        m = new vd3(11);
        l = new vd3(10);
        k = new vd3(9);
        j = new vd3(8);
        i = new vd3(7);
        h = new vd3(6);
        g = new vd3(5);
        f = new vd3(4);
        e = new vd3(3);
        d = new vd3(iB);
        c = new vd3(1);
        b = new vd3(0);
    }

    public /* synthetic */ vd3(int i2) {
        this.a = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        r82 r82Var;
        r82 r82Var2;
        ue3 ue3VarA;
        yd3 yd3VarD;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        byte[] bArr2;
        r82 r82Var3;
        byte[] bArr3;
        byte[] bArr4;
        r82 r82Var4;
        r82 r82Var5;
        r82 r82Var6;
        r82 r82Var7;
        r82 r82Var8;
        r82 r82Var9;
        long jC;
        ue3 ue3VarA2;
        r82 r82Var10;
        long jC2;
        ue3 ue3VarA3;
        r82 r82Var11;
        long jD;
        ue3 ue3VarA4;
        r82 r82Var12;
        ue3 ue3VarA5;
        r82 r82Var13;
        r82 r82Var14;
        r82 r82Var15;
        int iB = k85.b(((~603123090) & 1079339320) | 204100681, (603123090 & 1131784560) | 52466888, 1421285553, 105108813) ^ (1216803069 % 33252481);
        switch (this.a) {
            case 0:
                return ((pe3) obj).a();
            case 1:
                try {
                    le3 le3Var = ((pe3) obj).a;
                    long jC3 = le3Var.a().c();
                    ue3 ue3VarA6 = le3Var.a();
                    List listE = ue3VarA6.e();
                    if (jC3 < 0) {
                        jC3 += (long) listE.size();
                    }
                    if (jC3 < 0 || jC3 >= listE.size()) {
                        throw new av4();
                    }
                    listE.remove((int) jC3);
                    le3Var.a(ue3VarA6);
                    return Optional.empty();
                } catch (av4 unused) {
                    r82Var = r82.J;
                    return Optional.of(r82Var);
                } catch (gu4 unused2) {
                    r82Var = r82.z;
                    return Optional.of(r82Var);
                } catch (jp4 unused3) {
                    r82Var = r82.y;
                    return Optional.of(r82Var);
                } catch (yp4 e2) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e2);
                    return null;
                }
            case 2:
                pe3 pe3Var = (pe3) obj;
                try {
                    le3 le3Var2 = pe3Var.a;
                    ue3VarA = le3Var2.a();
                    yd3VarD = le3Var2.a().d();
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (gu4 unused4) {
                    r82Var2 = r82.z;
                } catch (jp4 unused5) {
                    r82Var2 = r82.y;
                }
                try {
                    ue3VarA.a(byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    int length = byteArray.length;
                    if (length == 0) {
                        bArr = new byte[0];
                    } else {
                        byte[] bArr5 = new byte[length];
                        System.arraycopy(byteArray, 0, bArr5, 0, length);
                        bArr = bArr5;
                    }
                    byte[] bArr6 = yd3VarD.a;
                    int length2 = bArr6.length + bArr.length;
                    byte[] bArr7 = new byte[length2];
                    System.arraycopy(bArr6, 0, bArr7, 0, bArr6.length);
                    System.arraycopy(bArr, 0, bArr7, yd3VarD.a.length, bArr.length);
                    if (length2 == 0) {
                        bArr2 = new byte[0];
                    } else {
                        bArr2 = new byte[length2];
                        System.arraycopy(bArr7, 0, bArr2, 0, length2);
                    }
                    try {
                        pe3Var.a.a(ue3.a(new yd3(bArr2)));
                        return Optional.empty();
                    } catch (yp4 e3) {
                        ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e3);
                        return null;
                    }
                } catch (gu4 unused6) {
                    r82Var2 = r82.l;
                    return Optional.of(r82Var2);
                } catch (IOException e4) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e4);
                    return null;
                }
            case 3:
                pe3 pe3Var2 = (pe3) obj;
                try {
                    le3 le3Var3 = pe3Var2.a;
                    ue3 ue3VarA7 = le3Var3.a();
                    yd3 yd3VarD2 = le3Var3.a().d();
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        k14.g(ue3VarA7.c(), new te3(byteArrayOutputStream2, iB), false);
                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                        int length3 = byteArray2.length;
                        if (length3 == 0) {
                            bArr3 = new byte[0];
                        } else {
                            byte[] bArr8 = new byte[length3];
                            System.arraycopy(byteArray2, 0, bArr8, 0, length3);
                            bArr3 = bArr8;
                        }
                        byte[] bArr9 = yd3VarD2.a;
                        int length4 = bArr9.length + bArr3.length;
                        byte[] bArr10 = new byte[length4];
                        System.arraycopy(bArr9, 0, bArr10, 0, bArr9.length);
                        System.arraycopy(bArr3, 0, bArr10, yd3VarD2.a.length, bArr3.length);
                        if (length4 == 0) {
                            bArr4 = new byte[0];
                        } else {
                            bArr4 = new byte[length4];
                            System.arraycopy(bArr10, 0, bArr4, 0, length4);
                        }
                        try {
                            pe3Var2.a.a(ue3.a(new yd3(bArr4)));
                            return Optional.empty();
                        } catch (yp4 e5) {
                            ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e5);
                            return null;
                        }
                    } catch (gu4 unused7) {
                        r82Var3 = r82.l;
                        return Optional.of(r82Var3);
                    } catch (IOException e6) {
                        ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e6);
                        return null;
                    }
                } catch (gu4 unused8) {
                    r82Var3 = r82.z;
                } catch (jp4 unused9) {
                    r82Var3 = r82.y;
                }
                break;
            case 4:
                pe3 pe3Var3 = (pe3) obj;
                try {
                    long jD2 = pe3Var3.b.a().b + pe3Var3.c.d();
                    ue3 ue3VarA8 = pe3Var3.a.a();
                    try {
                        le3 le3Var4 = pe3Var3.a;
                        le3Var4.a.set(le3Var4.a(-jD2), ue3VarA8);
                        return Optional.empty();
                    } catch (jp4 unused10) {
                        r82Var4 = r82.i;
                        return Optional.of(r82Var4);
                    }
                } catch (jp4 | un4 unused11) {
                    r82Var4 = r82.y;
                } catch (lk4 | si4 unused12) {
                    r82Var4 = r82.z;
                }
                break;
            case 5:
                try {
                    le3 le3Var5 = ((pe3) obj).a;
                    le3Var5.a(ue3.a(le3Var5.a().c() << ((int) le3Var5.a().c())));
                    return Optional.empty();
                } catch (gu4 unused13) {
                    r82Var5 = r82.z;
                    return Optional.of(r82Var5);
                } catch (jp4 unused14) {
                    r82Var5 = r82.y;
                    return Optional.of(r82Var5);
                } catch (yp4 e7) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e7);
                    return null;
                }
            case 6:
                try {
                    le3 le3Var6 = ((pe3) obj).a;
                    le3Var6.a(ue3.a(le3Var6.a().c() >>> ((int) le3Var6.a().c())));
                    return Optional.empty();
                } catch (gu4 unused15) {
                    r82Var6 = r82.z;
                    return Optional.of(r82Var6);
                } catch (jp4 unused16) {
                    r82Var6 = r82.y;
                    return Optional.of(r82Var6);
                } catch (yp4 e8) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e8);
                    return null;
                }
            case 7:
                try {
                    le3 le3Var7 = ((pe3) obj).a;
                    le3Var7.a(ue3.a(le3Var7.a().g() - le3Var7.a().g()));
                    return Optional.empty();
                } catch (gu4 unused17) {
                    r82Var7 = r82.z;
                    return Optional.of(r82Var7);
                } catch (jp4 unused18) {
                    r82Var7 = r82.y;
                    return Optional.of(r82Var7);
                } catch (yp4 e9) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e9);
                    return null;
                }
            case 8:
                try {
                    le3 le3Var8 = ((pe3) obj).a;
                    le3Var8.a(ue3.a(le3Var8.a().c() - le3Var8.a().c()));
                    return Optional.empty();
                } catch (gu4 unused19) {
                    r82Var8 = r82.z;
                    return Optional.of(r82Var8);
                } catch (jp4 unused20) {
                    r82Var8 = r82.y;
                    return Optional.of(r82Var8);
                } catch (yp4 e10) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e10);
                    return null;
                }
            case 9:
                pe3 pe3Var4 = (pe3) obj;
                try {
                    le3 le3Var9 = pe3Var4.a;
                    jC = le3Var9.a().c();
                    ue3VarA2 = le3Var9.a();
                } catch (gu4 unused21) {
                    r82Var9 = r82.z;
                } catch (jp4 unused22) {
                    r82Var9 = r82.y;
                }
                try {
                    le3 le3Var10 = pe3Var4.a;
                    ue3 ue3Var = (ue3) le3Var10.a.get(le3Var10.a(jC));
                    le3Var10.a.set(le3Var10.a(jC), ue3VarA2);
                    le3Var10.a(ue3Var);
                    return Optional.empty();
                } catch (jp4 unused23) {
                    r82Var9 = r82.i;
                    return Optional.of(r82Var9);
                } catch (yp4 e11) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e11);
                    return null;
                }
            case 10:
                pe3 pe3Var5 = (pe3) obj;
                try {
                    le3 le3Var11 = pe3Var5.a;
                    jC2 = pe3Var5.b.a().b + le3Var11.a().c();
                    ue3VarA3 = le3Var11.a();
                } catch (gu4 unused24) {
                    r82Var10 = r82.z;
                } catch (jp4 | un4 unused25) {
                    r82Var10 = r82.y;
                }
                try {
                    le3 le3Var12 = pe3Var5.a;
                    long j2 = -jC2;
                    ue3 ue3Var2 = (ue3) le3Var12.a.get(le3Var12.a(j2));
                    le3Var12.a.set(le3Var12.a(j2), ue3VarA3);
                    le3Var12.a(ue3Var2);
                    return Optional.empty();
                } catch (jp4 unused26) {
                    r82Var10 = r82.i;
                    return Optional.of(r82Var10);
                } catch (yp4 e12) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e12);
                    return null;
                }
            case 11:
                pe3 pe3Var6 = (pe3) obj;
                try {
                    jD = pe3Var6.b.a().b + pe3Var6.c.d();
                    ue3VarA4 = pe3Var6.a.a();
                } catch (jp4 | un4 unused27) {
                    r82Var11 = r82.y;
                } catch (lk4 | si4 unused28) {
                    r82Var11 = r82.z;
                }
                try {
                    le3 le3Var13 = pe3Var6.a;
                    long j3 = -jD;
                    ue3 ue3Var3 = (ue3) le3Var13.a.get(le3Var13.a(j3));
                    le3Var13.a.set(le3Var13.a(j3), ue3VarA4);
                    le3Var13.a(ue3Var3);
                    return Optional.empty();
                } catch (jp4 unused29) {
                    r82Var11 = r82.i;
                    return Optional.of(r82Var11);
                } catch (yp4 e13) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e13);
                    return null;
                }
            case 12:
                pe3 pe3Var7 = (pe3) obj;
                try {
                    long jC4 = pe3Var7.a.a().c();
                    try {
                        le3 le3Var14 = pe3Var7.a;
                        if (jC4 == 0) {
                            ue3VarA5 = le3Var14.a();
                        } else {
                            le3Var14.b--;
                            ue3VarA5 = (ue3) le3Var14.a.remove(le3Var14.a(jC4));
                        }
                        le3Var14.a(ue3VarA5);
                        return Optional.empty();
                    } catch (jp4 unused30) {
                        r82Var12 = r82.h;
                        return Optional.of(r82Var12);
                    } catch (yp4 e14) {
                        ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e14);
                        return null;
                    }
                } catch (gu4 unused31) {
                    r82Var12 = r82.z;
                } catch (jp4 unused32) {
                    r82Var12 = r82.y;
                }
                break;
            case 13:
                pe3 pe3Var8 = (pe3) obj;
                try {
                    le3 le3Var15 = pe3Var8.a;
                    long jC5 = le3Var15.a().c();
                    long jC6 = le3Var15.a().c();
                    ie3 ie3Var = pe3Var8.b;
                    ie3Var.a(pe3Var8.c.a(), jC6, ie3Var.a().b);
                    pe3Var8.c.a(jC5);
                    return Optional.empty();
                } catch (gu4 unused33) {
                    r82Var13 = r82.z;
                    return Optional.of(r82Var13);
                } catch (jj4 | lk4 unused34) {
                    r82Var13 = r82.s;
                    return Optional.of(r82Var13);
                } catch (jp4 unused35) {
                    r82Var13 = r82.y;
                    return Optional.of(r82Var13);
                } catch (un4 unused36) {
                    r82Var13 = r82.x;
                    return Optional.of(r82Var13);
                } catch (zm4 unused37) {
                    r82Var13 = r82.C;
                    return Optional.of(r82Var13);
                }
            case 14:
                pe3 pe3Var9 = (pe3) obj;
                try {
                } catch (jp4 unused38) {
                    r82Var14 = r82.y;
                }
                try {
                    pe3Var9.a.a(ue3.b(pe3Var9.a.a().b()));
                    return Optional.empty();
                } catch (gu4 unused39) {
                    r82Var14 = r82.q;
                    return Optional.of(r82Var14);
                } catch (yp4 e15) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e15);
                    return null;
                }
            default:
                try {
                    le3 le3Var16 = ((pe3) obj).a;
                    Iterator it = le3Var16.a().e().iterator();
                    while (it.hasNext()) {
                        le3Var16.a((ue3) it.next());
                        break;
                    }
                    return Optional.empty();
                } catch (gu4 unused40) {
                    r82Var15 = r82.z;
                    return Optional.of(r82Var15);
                } catch (jp4 unused41) {
                    r82Var15 = r82.y;
                    return Optional.of(r82Var15);
                } catch (yp4 unused42) {
                    r82Var15 = r82.b;
                    return Optional.of(r82Var15);
                }
        }
    }
}
