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
import defpackage.yp4;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sd3 implements er4 {
    public static final /* synthetic */ sd3 b;
    public static final /* synthetic */ sd3 c;
    public static final /* synthetic */ sd3 d;
    public static final /* synthetic */ sd3 e;
    public static final /* synthetic */ sd3 f;
    public static final /* synthetic */ sd3 g;
    public static final /* synthetic */ sd3 h;
    public static final /* synthetic */ sd3 i;
    public static final /* synthetic */ sd3 j;
    public static final /* synthetic */ sd3 k;
    public static final /* synthetic */ sd3 l;
    public static final /* synthetic */ sd3 m;
    public static final /* synthetic */ sd3 n;
    public static final /* synthetic */ sd3 o;
    public static final /* synthetic */ sd3 p;
    public static final /* synthetic */ sd3 q;
    public static final /* synthetic */ sd3 r;
    public static final /* synthetic */ sd3 s;
    public static final /* synthetic */ sd3 t;
    public static final /* synthetic */ sd3 u;
    public static final /* synthetic */ sd3 v;
    public final /* synthetic */ int a;

    static {
        int iB = k85.b(((~1281944976) & 1463473736) | 847256033, (1281944976 & 1698424328) | 948255187, -1554299394, 419914800) ^ (1727952741 % 1091714937);
        v = new sd3(20);
        u = new sd3(19);
        t = new sd3(18);
        s = new sd3(17);
        r = new sd3(16);
        q = new sd3(15);
        p = new sd3(14);
        o = new sd3(13);
        n = new sd3(12);
        m = new sd3(11);
        l = new sd3(10);
        k = new sd3(9);
        j = new sd3(8);
        i = new sd3(7);
        h = new sd3(6);
        g = new sd3(5);
        f = new sd3(4);
        e = new sd3(3);
        d = new sd3(iB);
        c = new sd3(1);
        b = new sd3(0);
    }

    public /* synthetic */ sd3(int i2) {
        this.a = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        r82 r82Var;
        r82 r82Var2;
        r82 r82Var3;
        r82 r82Var4;
        r82 r82Var5;
        r82 r82Var6;
        r82 r82Var7;
        r82 r82Var8;
        r82 r82Var9;
        r82 r82Var10;
        ue3 ue3VarA;
        int[] iArr;
        r82 r82Var11;
        r82 r82Var12;
        r82 r82Var13;
        r82 r82Var14;
        r82 r82Var15;
        r82 r82Var16;
        r82 r82Var17;
        r82 r82Var18;
        r82 r82Var19;
        r82 r82Var20;
        sd3 sd3Var = null;
        char c2 = 0;
        char c3 = 1;
        long j2 = 1;
        switch (this.a) {
            case 0:
                pe3 pe3Var = (pe3) obj;
                try {
                    le3 le3Var = pe3Var.a;
                    long jC = le3Var.a().c();
                    if (le3Var.a().c() != 0) {
                        pe3Var.c.a(jC);
                        break;
                    }
                    return Optional.empty();
                } catch (gu4 unused) {
                    r82Var = r82.z;
                    return Optional.of(r82Var);
                } catch (jj4 | lk4 unused2) {
                    r82Var = r82.j;
                    return Optional.of(r82Var);
                } catch (jp4 unused3) {
                    r82Var = r82.y;
                    return Optional.of(r82Var);
                }
            case 1:
                try {
                    le3 le3Var2 = ((pe3) obj).a;
                    long jC2 = le3Var2.a().c();
                    ue3 ue3VarA2 = le3Var2.a();
                    ue3 ue3VarA3 = le3Var2.a();
                    List listE = ue3VarA3.e();
                    if (jC2 < 0) {
                        jC2 += (long) (listE.size() + 1);
                    }
                    if (jC2 < 0 || jC2 >= listE.size() + 1) {
                        throw new av4();
                    }
                    listE.add((int) jC2, ue3VarA2);
                    le3Var2.a(ue3VarA3);
                    return Optional.empty();
                } catch (av4 unused4) {
                    r82Var2 = r82.J;
                    return Optional.of(r82Var2);
                } catch (gu4 unused5) {
                    r82Var2 = r82.z;
                    return Optional.of(r82Var2);
                } catch (jp4 unused6) {
                    r82Var2 = r82.y;
                    return Optional.of(r82Var2);
                } catch (yp4 e2) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e2);
                    return null;
                }
            case 2:
                pe3 pe3Var2 = (pe3) obj;
                try {
                    le3 le3Var3 = pe3Var2.a;
                    long jC3 = le3Var3.a().c();
                    if (le3Var3.a().c() == 0) {
                        pe3Var2.c.a(jC3);
                        break;
                    }
                    return Optional.empty();
                } catch (gu4 unused7) {
                    r82Var3 = r82.z;
                    return Optional.of(r82Var3);
                } catch (jj4 | lk4 unused8) {
                    r82Var3 = r82.j;
                    return Optional.of(r82Var3);
                } catch (jp4 unused9) {
                    r82Var3 = r82.y;
                    return Optional.of(r82Var3);
                }
            case 3:
                try {
                    ((pe3) obj).a.a(ue3.a(r0.a().e().size()));
                    return Optional.empty();
                } catch (gu4 unused10) {
                    r82Var4 = r82.z;
                    return Optional.of(r82Var4);
                } catch (jp4 unused11) {
                    r82Var4 = r82.y;
                    return Optional.of(r82Var4);
                } catch (yp4 e3) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e3);
                    return null;
                }
            case 4:
                try {
                    ((pe3) obj).a.a(ue3.a(r0.a().d().a.length));
                    return Optional.empty();
                } catch (gu4 unused12) {
                    r82Var5 = r82.z;
                    return Optional.of(r82Var5);
                } catch (jp4 unused13) {
                    r82Var5 = r82.y;
                    return Optional.of(r82Var5);
                } catch (yp4 e4) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e4);
                    return null;
                }
            case 5:
                try {
                    le3 le3Var4 = ((pe3) obj).a;
                    le3Var4.a(ue3.a(Math.log(le3Var4.a().g())));
                    return Optional.empty();
                } catch (gu4 unused14) {
                    r82Var6 = r82.z;
                    return Optional.of(r82Var6);
                } catch (jp4 unused15) {
                    r82Var6 = r82.y;
                    return Optional.of(r82Var6);
                } catch (yp4 e5) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e5);
                    return null;
                }
            case 6:
                try {
                    le3 le3Var5 = ((pe3) obj).a;
                    long jC4 = le3Var5.a().c();
                    long jC5 = le3Var5.a().c();
                    if (jC4 == 0 || jC5 == 0) {
                        j2 = 0;
                    }
                    le3Var5.a(ue3.a(j2));
                    return Optional.empty();
                } catch (gu4 unused16) {
                    r82Var7 = r82.z;
                    return Optional.of(r82Var7);
                } catch (jp4 unused17) {
                    r82Var7 = r82.y;
                    return Optional.of(r82Var7);
                } catch (yp4 e6) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e6);
                    return null;
                }
            case 7:
                try {
                    le3 le3Var6 = ((pe3) obj).a;
                    if (le3Var6.a().c() != 0) {
                        j2 = 0;
                    }
                    le3Var6.a(ue3.a(j2));
                    return Optional.empty();
                } catch (gu4 unused18) {
                    r82Var8 = r82.z;
                    return Optional.of(r82Var8);
                } catch (jp4 unused19) {
                    r82Var8 = r82.y;
                    return Optional.of(r82Var8);
                } catch (yp4 e7) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e7);
                    return null;
                }
            case 8:
                try {
                    le3 le3Var7 = ((pe3) obj).a;
                    long jC6 = le3Var7.a().c();
                    long jC7 = le3Var7.a().c();
                    if (jC6 == 0 && jC7 == 0) {
                        j2 = 0;
                    }
                    le3Var7.a(ue3.a(j2));
                    return Optional.empty();
                } catch (gu4 unused20) {
                    r82Var9 = r82.z;
                    return Optional.of(r82Var9);
                } catch (jp4 unused21) {
                    r82Var9 = r82.y;
                    return Optional.of(r82Var9);
                } catch (yp4 e8) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e8);
                    return null;
                }
            case 9:
                pe3 pe3Var3 = (pe3) obj;
                try {
                    le3 le3Var8 = pe3Var3.a;
                    try {
                        int iCompare = new qe3(false).compare(le3Var8.a(), le3Var8.a());
                        le3 le3Var9 = pe3Var3.a;
                        if (iCompare >= 0) {
                            j2 = 0;
                        }
                        le3Var9.a(ue3.a(j2));
                        return Optional.empty();
                    } catch (IllegalArgumentException unused22) {
                        return Optional.of(r82.e);
                    }
                } catch (jp4 unused23) {
                    return Optional.of(r82.y);
                } catch (yp4 e9) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e9);
                    return null;
                }
            case 10:
                pe3 pe3Var4 = (pe3) obj;
                try {
                    try {
                        try {
                            le3 le3Var10 = pe3Var4.a;
                            long jC8 = le3Var10.a().c();
                            int[] iArr2 = {1516266761, 1142957872, 446044582, 1147282962, 861635011, -1643766350, 500618996, 1941690360, 410409117};
                            char c4 = 7;
                            int i2 = iArr2[7] % iArr2[8];
                            ArrayList arrayList = new ArrayList();
                            int i3 = 0;
                            int i4 = 0;
                            while (i3 < le3Var10.b) {
                                try {
                                    try {
                                        ue3VarA = ue3.a((ue3) le3Var10.a.get(i3));
                                        iArr = new int[]{524133589, 740889625, 408955079, 621796408, 24562149, 1207357565, 297783268, 1066077375, 937558955};
                                        this = sd3Var;
                                    } catch (yp4 e10) {
                                        e = e10;
                                    }
                                    try {
                                        int i5 = iArr[c2];
                                        int i6 = iArr[c3];
                                        int i7 = iArr[2];
                                        int i8 = iArr[3];
                                        char c5 = c3;
                                        char c6 = c4;
                                        if (i4 >= (k85.b(((~i5) & i6) | i7, (i5 & i8) | iArr[4], iArr[5], iArr[6]) ^ (iArr[c6] % iArr[8]))) {
                                            throw new yp4();
                                        }
                                        if (i4 == arrayList.size()) {
                                            arrayList.add(ue3VarA);
                                        } else {
                                            arrayList.set(i4, ue3VarA);
                                        }
                                        i4++;
                                        i3++;
                                        sd3Var = this;
                                        c4 = c6;
                                        c3 = c5;
                                        c2 = 0;
                                    } catch (yp4 e11) {
                                        e = e11;
                                        throw new AssertionError(wd3.a("CEiv6BFfPnitUE+D"), e);
                                    }
                                } catch (yp4 e12) {
                                    e = e12;
                                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e);
                                    return this;
                                }
                            }
                            char c7 = c4;
                            de3 de3Var = pe3Var4.c;
                            de3 de3Var2 = new de3(de3Var.b, de3Var.a, de3Var.c.a(), de3Var.d);
                            int[] iArr3 = {343945053, 300943123, 276960570, 1098387973, 1376531620, 1545514151, 271059426, 857490000, 454333378};
                            int i9 = iArr3[c7] % iArr3[8];
                            new ie3();
                            de3Var2.a(jC8);
                            le3Var10.a(ue3.a(new k14(8)));
                            return Optional.empty();
                        } catch (jj4 | lk4 unused24) {
                            r82Var10 = r82.u;
                            return Optional.of(r82Var10);
                        }
                    } catch (yp4 e13) {
                        e = e13;
                        this = null;
                    }
                } catch (gu4 unused25) {
                    r82Var10 = r82.z;
                    return Optional.of(r82Var10);
                } catch (jp4 unused26) {
                    r82Var10 = r82.y;
                    return Optional.of(r82Var10);
                }
                break;
            case 11:
                try {
                    le3 le3Var11 = ((pe3) obj).a;
                    le3Var11.a(ue3.a(le3Var11.a().a((Class) le3Var11.a().b())));
                    return Optional.empty();
                } catch (gu4 unused27) {
                    r82Var11 = r82.q;
                    return Optional.of(r82Var11);
                } catch (jp4 unused28) {
                    r82Var11 = r82.y;
                    return Optional.of(r82Var11);
                } catch (yp4 e14) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e14);
                    return null;
                }
            case 12:
                try {
                    le3 le3Var12 = ((pe3) obj).a;
                    long jC9 = le3Var12.a().c();
                    long jC10 = le3Var12.a().c();
                    if (jC9 == 0) {
                        return Optional.of(r82.G);
                    }
                    le3Var12.a(ue3.a(jC10 % jC9));
                    return Optional.empty();
                } catch (gu4 unused29) {
                    r82Var12 = r82.z;
                    return Optional.of(r82Var12);
                } catch (jp4 unused30) {
                    r82Var12 = r82.y;
                    return Optional.of(r82Var12);
                } catch (yp4 e15) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e15);
                    return null;
                }
            case 13:
                try {
                    le3 le3Var13 = ((pe3) obj).a;
                    le3Var13.a(ue3.a(le3Var13.a().g() * le3Var13.a().g()));
                    return Optional.empty();
                } catch (gu4 unused31) {
                    r82Var13 = r82.z;
                    return Optional.of(r82Var13);
                } catch (jp4 unused32) {
                    r82Var13 = r82.y;
                    return Optional.of(r82Var13);
                } catch (yp4 e16) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e16);
                    return null;
                }
            case 14:
                try {
                    le3 le3Var14 = ((pe3) obj).a;
                    le3Var14.a(ue3.a(le3Var14.a().c() * le3Var14.a().c()));
                    return Optional.empty();
                } catch (gu4 unused33) {
                    r82Var14 = r82.z;
                    return Optional.of(r82Var14);
                } catch (jp4 unused34) {
                    r82Var14 = r82.y;
                    return Optional.of(r82Var14);
                } catch (yp4 e17) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e17);
                    return null;
                }
            case 15:
                try {
                    le3 le3Var15 = ((pe3) obj).a;
                    long jC11 = le3Var15.a().c();
                    ArrayList arrayList2 = new ArrayList();
                    for (long j3 = 0; j3 < jC11; j3++) {
                        arrayList2.add(le3Var15.a());
                    }
                    Collections.reverse(arrayList2);
                    le3Var15.a(ue3.a(arrayList2));
                    return Optional.empty();
                } catch (gu4 unused35) {
                    r82Var15 = r82.z;
                    return Optional.of(r82Var15);
                } catch (jp4 unused36) {
                    r82Var15 = r82.y;
                    return Optional.of(r82Var15);
                } catch (yp4 e18) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e18);
                    return null;
                }
            case 16:
                try {
                    le3 le3Var16 = ((pe3) obj).a;
                    le3Var16.a(ue3.a(Math.pow(le3Var16.a().g(), le3Var16.a().g())));
                    return Optional.empty();
                } catch (gu4 unused37) {
                    r82Var16 = r82.z;
                    return Optional.of(r82Var16);
                } catch (jp4 unused38) {
                    r82Var16 = r82.y;
                    return Optional.of(r82Var16);
                } catch (yp4 e19) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e19);
                    return null;
                }
            case 17:
                try {
                    ((pe3) obj).a.a(ue3.a((Object) null));
                    return Optional.empty();
                } catch (yp4 unused39) {
                    return Optional.of(r82.b);
                }
            case 18:
                pe3 pe3Var5 = (pe3) obj;
                try {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(pe3Var5.c.b(64L).a());
                    byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                    pe3Var5.a.a(ue3.a(Double.longBitsToDouble(byteBufferWrap.getLong())));
                    return Optional.empty();
                } catch (jj4 e20) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e20);
                    return null;
                } catch (lk4 unused40) {
                    r82Var17 = r82.A;
                    return Optional.of(r82Var17);
                } catch (yp4 unused41) {
                    r82Var17 = r82.b;
                    return Optional.of(r82Var17);
                }
            case 19:
                pe3 pe3Var6 = (pe3) obj;
                try {
                    pe3Var6.a.a(ue3.a(pe3Var6.c.d()));
                    return Optional.empty();
                } catch (lk4 unused42) {
                    r82Var18 = r82.A;
                    return Optional.of(r82Var18);
                } catch (si4 unused43) {
                    r82Var18 = r82.E;
                    return Optional.of(r82Var18);
                } catch (yp4 unused44) {
                    r82Var18 = r82.b;
                    return Optional.of(r82Var18);
                }
            default:
                pe3 pe3Var7 = (pe3) obj;
                try {
                    long jD = pe3Var7.c.d();
                    if (jD < 0 || jD > 2147483647L) {
                        r82Var20 = r82.A;
                    } else {
                        if ((7 & jD) == 0) {
                            pe3Var7.a.a(ue3.a(pe3Var7.c.b(jD)));
                            return Optional.empty();
                        }
                        r82Var20 = r82.f;
                    }
                    return Optional.of(r82Var20);
                } catch (jj4 e21) {
                    ki4.h(wd3.a("CEiv6BFfPnitUE+D"), e21);
                    return null;
                } catch (lk4 unused45) {
                    r82Var19 = r82.A;
                    return Optional.of(r82Var19);
                } catch (si4 unused46) {
                    r82Var19 = r82.E;
                    return Optional.of(r82Var19);
                } catch (yp4 unused47) {
                    r82Var19 = r82.b;
                    return Optional.of(r82Var19);
                }
        }
    }
}
