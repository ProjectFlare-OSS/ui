package defpackage;

import com.tombayley.preferences.IconPreference;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dj0 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dj0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) throws Throwable {
        ArrayList arrayList;
        float f;
        float f2;
        float f3;
        long j;
        ArrayList arrayList2;
        float f4;
        float f5;
        Object obj2;
        switch (this.a) {
            case 0:
                fj0 fj0Var = (fj0) this.b;
                String str = (String) this.e;
                ut3 ut3Var = (ut3) this.c;
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) this.d;
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                ji0 customStyleData = panelCustom.getCustomStyleData();
                str.getClass();
                ut3 ut3Var2 = xt3.a;
                fj0.g0(fj0Var, customStyleData, str, xt3.m(ut3Var), styleCreatorActivity);
                panelCustom.l0();
                ji0 customStyleData2 = panelCustom.getCustomStyleData();
                ArrayList arrayList3 = fj0Var.f0;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    fj0Var.h0((IconPreference) obj3, customStyleData2);
                }
                return y44.a;
            case 1:
                fj0 fj0Var2 = (fj0) this.b;
                IconPreference iconPreference = (IconPreference) this.e;
                ut3 ut3Var3 = (ut3) this.c;
                StyleCreatorActivity styleCreatorActivity2 = (StyleCreatorActivity) this.d;
                PanelCustom panelCustom2 = (PanelCustom) obj;
                panelCustom2.getClass();
                ji0 customStyleData3 = panelCustom2.getCustomStyleData();
                String str2 = iconPreference.k;
                str2.getClass();
                ut3 ut3Var4 = xt3.a;
                fj0.g0(fj0Var2, customStyleData3, str2, xt3.m(ut3Var3), styleCreatorActivity2);
                panelCustom2.l0();
                fj0Var2.h0(iconPreference, panelCustom2.getCustomStyleData());
                return y44.a;
            case 2:
                q01 q01Var = (q01) this.b;
                mq2 mq2Var = (mq2) this.e;
                xp2 xp2Var = (xp2) this.c;
                xp2 xp2Var2 = (xp2) this.d;
                ar0 ar0Var = (ar0) obj;
                ar0Var.getClass();
                float fH = xp2Var.h();
                float fH2 = xp2Var2.h();
                ArrayList arrayList4 = mq2Var.b;
                q01Var.getClass();
                arrayList4.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ar0Var.A() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ar0Var.A() & 4294967295L));
                k01 k01Var = q01Var.a;
                long j2 = k01Var.I;
                float f6 = k01Var.y;
                float f7 = k01Var.Z;
                boolean z = k01Var.c0;
                float f8 = fIntBitsToFloat2;
                ar0.I(ar0Var, uk5.j(ei4.s(new s50(j2), new s50(k01Var.J)), 0.0f, fIntBitsToFloat2), 0L, 0L, 0.0f, null, 126);
                float fN = ll0.n(1.0f - (fH / 0.05f), 0.0f, 1.0f);
                if (fN <= 0.0f) {
                    arrayList = arrayList4;
                    f3 = f8;
                    f = fIntBitsToFloat;
                    f2 = fH;
                } else {
                    float f9 = k01Var.v;
                    int i2 = k01Var.u;
                    float f10 = f8 * f9;
                    float f11 = f8 - f10;
                    long jB = s50.b(k01Var.K, fN);
                    arrayList = arrayList4;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
                    long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                    f = fIntBitsToFloat;
                    float f12 = 1.0f;
                    ar0.x(ar0Var, jB, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (jFloatToRawIntBits2 << 32), 0.0f, 120);
                    float fN2 = ll0.n(0.2f + fH, 0.0f, 1.0f) * ll0.n((((float) Math.sin(fH2 / 550.0f)) * 0.3f) + 0.45f, 0.0f, 1.0f) * fN;
                    int i3 = 0;
                    while (i3 < i2) {
                        float f13 = i3;
                        float f14 = 41.3f * f13;
                        float fSin = (((float) Math.sin((fH2 / 120.0f) + f14)) * 0.15f) + 0.85f;
                        float fSin2 = (((float) Math.sin((fH2 / 1100.0f) + f14)) * 3.0f) + (((f13 + 0.5f) / i2) * f);
                        float f15 = (((q01Var.c[i3] * 0.65f) + 0.25f) * f10) + f11;
                        float f16 = fSin * fN2;
                        float f17 = f12;
                        List listS = ei4.s(new s50(s50.b(k01Var.L, f16)), new s50(s50.b(k01Var.M, f16 * 0.5f)), new s50(s50.e));
                        float f18 = fH;
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f15)) & 4294967295L) | (Float.floatToRawIntBits(fSin2) << 32);
                        float f19 = 0.14f * f;
                        ar0Var = ar0Var;
                        ar0Var.C(new x03(listS, jFloatToRawIntBits3, f19), f19, (((long) Float.floatToRawIntBits(fSin2)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), 3);
                        i3++;
                        fH = f18;
                        f12 = f17;
                    }
                    float f20 = f12;
                    f2 = fH;
                    float f21 = k01Var.a0;
                    if (f2 < f21) {
                        int i4 = k01Var.x;
                        int i5 = k01Var.w;
                        float fN3 = ll0.n(f20 - (f2 / f21), 0.0f, f20) * fN;
                        int i6 = i5;
                        ar0.I(ar0Var, uk5.j(ei4.s(new s50(s50.b(k01Var.N, fN3 * 0.7f)), new s50(s50.b(k01Var.O, 0.9f * fN3)), new s50(s50.b(k01Var.P, 0.95f * fN3))), f11, f8), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), 0.0f, null, 120);
                        int i7 = 0;
                        while (i7 < i6) {
                            float f22 = i7;
                            float f23 = 73.5f * f22;
                            float fSin3 = (((float) Math.sin((fH2 / 2000.0f) + f23)) * 8.0f) + (((f22 + 0.5f) / i6) * f);
                            float f24 = q01Var.d[i7];
                            float f25 = (((f24 * 0.5f) + 0.3f) * f10) + f11;
                            float f26 = ((0.06f * f24) + 0.08f) * f;
                            float f27 = (f24 * 0.12f) + 0.12f;
                            float f28 = ((f24 * 0.4f) + 0.4f) * fN3;
                            int i8 = i6;
                            s50 s50Var = new s50(s50.b(wx4.d(f27, f27, f27, 0.0f, 24), f28));
                            float f29 = f27 * 0.6f;
                            ar0Var.C(new x03(ei4.s(s50Var, new s50(s50.b(wx4.d(f29, f29, f29, 0.0f, 24), f28 * 0.5f)), new s50(s50.e)), (((long) Float.floatToRawIntBits(f25)) & 4294967295L) | (Float.floatToRawIntBits(fSin3) << 32), f26), f26, (((long) Float.floatToRawIntBits(fSin3)) << 32) | (((long) Float.floatToRawIntBits(f25)) & 4294967295L), 3);
                            i7++;
                            fN3 = fN3;
                            i6 = i8;
                            f8 = f8;
                        }
                        float f30 = fN3;
                        f3 = f8;
                        for (int i9 = 0; i9 < i4; i9++) {
                            float f31 = i9;
                            float f32 = 29.7f * f31;
                            float fSin4 = (((float) Math.sin((fH2 / 1500.0f) + f32)) * 5.0f) + (((f31 + 0.7f) / i4) * f);
                            float f33 = q01Var.e[i9];
                            long jB2 = s50.b(k01Var.Q, 0.8f * f30);
                            ar0.K(ar0Var, jB2, ((f33 * 0.05f) + 0.04f) * f, (((long) Float.floatToRawIntBits(fSin4)) << 32) | (((long) Float.floatToRawIntBits((((f33 * 0.4f) + 0.4f) * f10) + f11)) & 4294967295L), 120);
                        }
                    } else {
                        f3 = f8;
                    }
                }
                s15 s15VarZ = ar0Var.z();
                long jR = s15VarZ.r();
                s15VarZ.p().d();
                try {
                    float f34 = f;
                    float f35 = f3;
                    j = jR;
                    try {
                        ((s15) ((ye2) s15VarZ.b).b).p().g(0.0f, 0.0f, f34, f35, 1);
                        if (z) {
                            arrayList2 = arrayList;
                            q01Var.d(ar0Var, arrayList2, f34, f35);
                        } else {
                            arrayList2 = arrayList;
                        }
                        if (f2 > f7) {
                            f4 = f35;
                            ar0 ar0Var2 = ar0Var;
                            q01Var.c(ar0Var2, f34, f4, f2, fH2);
                            f5 = f34;
                            ar0Var = ar0Var2;
                        } else {
                            f4 = f35;
                            f5 = f34;
                        }
                        if (z) {
                            q01Var.b(ar0Var, arrayList2, f5, f4);
                            q01Var.a(ar0Var, arrayList2, f5, f4);
                            break;
                        }
                        s15VarZ.p().i();
                        s15VarZ.D(j);
                        if (f2 > f7) {
                            float f36 = (1.0f - f2) * f4;
                            float f37 = k01Var.A;
                            long j3 = k01Var.T;
                            float f38 = f6 / 2.0f;
                            long j4 = s50.e;
                            float f39 = f36 - f38;
                            ar0.I(ar0Var, uk5.j(ei4.s(new s50(j4), new s50(k01Var.R), new s50(j4)), f39, f38 + f36), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f39)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32), 0.0f, null, 56);
                            ar0Var.D(new rw1(ei4.s(new s50(j4), new s50(j3), new s50(k01Var.S), new s50(j3), new s50(j4)), null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f36)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f36)) & 4294967295L), k01Var.z);
                            ar0Var.m(k01Var.U, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f36)) & 4294967295L), (((long) Float.floatToRawIntBits(f37)) << 32) | (((long) Float.floatToRawIntBits(f36)) & 4294967295L), k01Var.B);
                            ar0Var.m(k01Var.U, (((long) Float.floatToRawIntBits(f5 - f37)) << 32) | (((long) Float.floatToRawIntBits(f36)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f36)) & 4294967295L), k01Var.B);
                        }
                        return y44.a;
                    } catch (Throwable th) {
                        th = th;
                        s15VarZ.p().i();
                        s15VarZ.D(j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jR;
                }
                break;
            default:
                ne1 ne1Var = (ne1) this.b;
                String str3 = (String) this.e;
                String str4 = (String) this.c;
                pv2 pv2Var = (pv2) this.d;
                hc2 hc2Var = (hc2) obj;
                if (((String) mk5.J(hc2Var, ne1.d, "")).equals(str3)) {
                    pv2 pv2VarC = ne1Var.c(hc2Var, str3);
                    if (pv2VarC != null && !pv2VarC.a.equals(str4)) {
                        synchronized (ne1Var) {
                            ne1Var.d(hc2Var, str3);
                            HashSet hashSet = new HashSet((Collection) mk5.J(hc2Var, pv2Var, new HashSet()));
                            hashSet.add(str3);
                            hc2Var.d(pv2Var, hashSet);
                        }
                    }
                    return null;
                }
                pv2 pv2Var2 = ne1.c;
                long jLongValue = ((Long) mk5.J(hc2Var, pv2Var2, 0L)).longValue();
                if (jLongValue + 1 == 30) {
                    synchronized (ne1Var) {
                        try {
                            long jLongValue2 = ((Long) mk5.J(hc2Var, pv2Var2, 0L)).longValue();
                            String str5 = "";
                            Set hashSet2 = new HashSet();
                            String str6 = null;
                            for (Map.Entry entry : hc2Var.a().entrySet()) {
                                if (entry.getValue() instanceof Set) {
                                    Set<String> set = (Set) entry.getValue();
                                    for (String str7 : set) {
                                        if (str6 == null || str6.compareTo(str7) > 0) {
                                            str5 = ((pv2) entry.getKey()).a;
                                            str6 = str7;
                                            hashSet2 = set;
                                        }
                                    }
                                }
                            }
                            obj2 = null;
                            HashSet hashSet3 = new HashSet(hashSet2);
                            hashSet3.remove(str6);
                            str5.getClass();
                            hc2Var.d(new pv2(str5), hashSet3);
                            jLongValue = jLongValue2 - 1;
                            hc2Var.c(ne1.c, Long.valueOf(jLongValue));
                        } finally {
                        }
                    }
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) mk5.J(hc2Var, pv2Var, new HashSet()));
                hashSet4.add(str3);
                hc2Var.d(pv2Var, hashSet4);
                hc2Var.c(ne1.c, Long.valueOf(jLongValue + 1));
                hc2Var.c(ne1.d, str3);
                return obj2;
        }
    }
}
