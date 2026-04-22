package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import com.android.billingclient.api.Purchase;
import com.tombayley.volumepanel.VolumeApp;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class st implements yv1 {
    public static final uk5 s = new uk5(15);
    public static final Handler t = new Handler(Looper.getMainLooper());
    public static volatile st u;
    public final VolumeApp a;
    public final List b;
    public final HashSet c;
    public final u11 o;
    public final ye2 p;
    public boolean d = true;
    public long e = 1000;
    public long f = -14400000;
    public final HashMap g = new HashMap();
    public final HashMap h = new HashMap();
    public final HashSet i = new HashSet();
    public final uj3 j = vl5.d(0, 7);
    public final zq3 k = rd.b(Boolean.FALSE);
    public final uj3 l = vl5.d(1, 5);
    public final uj3 m = vl5.d(0, 7);
    public final uj3 n = vl5.d(0, 7);
    public final te2 q = new te2(9, this);
    public ut r = h();

    public st(VolumeApp volumeApp, List list, HashSet hashSet) {
        this.a = volumeApp;
        this.b = list;
        this.c = hashSet;
        int i = 0;
        int i2 = 5;
        int i3 = 8;
        this.o = new u11(i3);
        this.p = new ye2(i3, this);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dt dtVar = (dt) it.next();
                zq3 zq3VarB = rd.b(et.a);
                zq3 zq3VarB2 = rd.b(null);
                mk5.T(cb1.a, null, new sq(new pt(ow.n(new kt(i, zq3VarB2.h())), new gt(this, null), i2), (ee0) null, 3), 3);
                this.g.put(dtVar.a, zq3VarB);
                this.h.put(dtVar.a, zq3VarB2);
            }
        }
        this.r.g(this.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.st r9, com.android.billingclient.api.Purchase r10, defpackage.ge0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.a(st, com.android.billingclient.api.Purchase, ge0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(defpackage.st r12, defpackage.ge0 r13) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.f(st, ge0):java.lang.Object");
    }

    public static final void g(st stVar) {
        t.postDelayed(new d5(8, stVar), stVar.e);
        stVar.e = Math.min(stVar.e * 2, 900000L);
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        int i = ft.a[rv1Var.ordinal()];
        zq3 zq3Var = this.k;
        int i2 = 1;
        switch (i) {
            case 1:
            case 4:
            case 7:
                break;
            case 2:
                Log.d("st", "Application ON_START");
                if (this.r.d() != 2 && this.r.d() != 1) {
                    Log.d("st", "Starting billing client connection...");
                    ut utVarH = h();
                    this.r = utVarH;
                    utVarH.g(this.q);
                    break;
                }
                break;
            case 3:
                Log.d("st", "Application ON_RESUME");
                if (!((Boolean) zq3Var.getValue()).booleanValue()) {
                    ut utVar = this.r;
                    if (utVar.y ? true : utVar.A()) {
                        Log.d("st", "Refreshing purchases...");
                        mk5.T(cb1.a, null, new lt(this, null, i2), 3);
                    }
                }
                break;
            case 5:
                Log.d("st", "Application ON_STOP");
                if (!((Boolean) zq3Var.getValue()).booleanValue()) {
                    if (this.r.d() == 2 || this.r.d() == 1) {
                        Log.d("st", "Ending billing connection...");
                        this.r.c();
                    }
                }
                break;
            case 6:
                Log.d("st", "Application ON_DESTROY");
                if (this.r.d() == 2 || this.r.d() == 1) {
                    Log.d("st", "Ending billing connection...");
                    this.r.c();
                }
                break;
            default:
                ki4.a();
                break;
        }
    }

    public final ut h() {
        VolumeApp volumeApp = this.a;
        tt ttVar = new tt(volumeApp);
        ttVar.c = this.p;
        ttVar.a = new z51(15);
        ttVar.d = true;
        if (ttVar.c == null) {
            xw.l("Please provide a valid listener for purchases updates.");
            return null;
        }
        if (ttVar.a == null) {
            xw.l("Pending purchases for one-time products must be supported.");
            return null;
        }
        ttVar.a.getClass();
        ye2 ye2Var = ttVar.c;
        z51 z51Var = ttVar.a;
        if (ye2Var == null) {
            return ttVar.a() ? new r85(z51Var, volumeApp, ttVar) : new ut(z51Var, volumeApp, ttVar);
        }
        ye2 ye2Var2 = ttVar.c;
        return ttVar.a() ? new r85(z51Var, volumeApp, ye2Var2, ttVar) : new ut(z51Var, volumeApp, ye2Var2, ttVar);
    }

    public final void i(List list, List list2) {
        st stVar;
        HashSet hashSet = new HashSet();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Purchase purchase = (Purchase) it.next();
                ArrayList arrayListA = purchase.a();
                int size = arrayListA.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListA.get(i);
                    i++;
                    String str = (String) obj;
                    if (((zq3) this.g.get(str)) == null) {
                        Log.e("st", "Unknown product " + str + ". Check to make sure SKU matches SKUS in the Play developer console.");
                    } else {
                        hashSet.add(str);
                    }
                }
                if (purchase.c.optInt("purchaseState", 1) != 4) {
                    String str2 = purchase.a;
                    String str3 = purchase.b;
                    if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
                        stVar = this;
                        Log.w("IABUtil/Security", "Purchase verification failed: missing data.");
                    } else {
                        try {
                            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAj/m/8xw+gbQrODairc0UaYeWe+yujKS771byIDrM36y96KWMqxNrG2IC5PO6PPz6wBedI7n/F3hjoZay3a2ASBM/Ph2Mg5DzZ8XrcJ5BVm9PU9PXvBJaYjIUfuuBNnRSIACbWumZPX/m5obK6aD9KzE2ptqolLPMLOxUsNsCENYUJNO7JfwA1Yg2vq0o966INPrvCJzWkoJze61lKJx4TiAhXn1KXJk3i8aOfA2GURdO0DcNh3nDrgj8iAJ/zmBk2XjXW5YSv8Tk5K2gFob3LIE5fHg+An1rgwkUL/UP4kg05Bvhggt68g16JZj1icfgG0EF1UXmmaZ3dzezRjTLOwIDAQAB", 0)));
                            publicKeyGeneratePublic.getClass();
                            try {
                                byte[] bArrDecode = Base64.decode(str3, 0);
                                try {
                                    Signature signature = Signature.getInstance("SHA1withRSA");
                                    signature.initVerify(publicKeyGeneratePublic);
                                    byte[] bytes = str2.getBytes(e20.a);
                                    bytes.getClass();
                                    signature.update(bytes);
                                    if (signature.verify(bArrDecode)) {
                                        this.l(purchase);
                                        stVar = this;
                                        mk5.T(cb1.a, null, new c0(purchase, stVar, new r33(), null, 3), 3);
                                    } else {
                                        Log.w("IABUtil/Security", "Signature verification failed...");
                                        stVar = this;
                                    }
                                } catch (InvalidKeyException unused) {
                                    stVar = this;
                                    Log.w("IABUtil/Security", "Invalid key specification.");
                                } catch (NoSuchAlgorithmException e) {
                                    zz0.m(e);
                                    return;
                                } catch (SignatureException unused2) {
                                    stVar = this;
                                    Log.w("IABUtil/Security", "Signature exception.");
                                }
                            } catch (IllegalArgumentException unused3) {
                                stVar = this;
                                Log.w("IABUtil/Security", "Base64 decoding failed.");
                            }
                        } catch (NoSuchAlgorithmException e2) {
                            zz0.m(e2);
                            return;
                        } catch (InvalidKeySpecException e3) {
                            String str4 = "Invalid key specification: " + e3;
                            Log.w("IABUtil/Security", str4);
                            zz0.j(str4);
                            return;
                        }
                    }
                    Log.e("st", "Invalid signature. Check to make sure your public key is correct.");
                } else {
                    stVar = this;
                    stVar.l(purchase);
                }
                this = stVar;
            }
        }
        st stVar2 = this;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                dt dtVar = (dt) it2.next();
                if (!hashSet.contains(dtVar.a)) {
                    stVar2.k(dtVar.a, et.b);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.ge0 r13) throws java.lang.Throwable {
        /*
            r12 = this;
            boolean r0 = r13 instanceof defpackage.rt
            if (r0 == 0) goto L13
            r0 = r13
            rt r0 = (defpackage.rt) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            rt r0 = new rt
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.t
            int r1 = r0.v
            java.lang.String r2 = "st"
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L27
            defpackage.wx4.L(r13)
            goto L81
        L27:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r12)
            r12 = 0
            return r12
        L2e:
            defpackage.wx4.L(r13)
            java.lang.String r13 = "Refreshing purchases."
            android.util.Log.d(r2, r13)
            ut r13 = r12.r
            r0.v = r3
            q70 r1 = new q70
            r1.<init>()
            ye2 r3 = new ye2
            r4 = 0
            r5 = 9
            r3.<init>(r5, r4)
            r3.b = r1
            r13.getClass()
            v55 r6 = new v55
            r6.<init>(r13, r3)
            t91 r9 = new t91
            r4 = 17
            r9.<init>(r4, r13, r3)
            android.os.Handler r10 = r13.o()
            java.util.concurrent.ExecutorService r11 = r13.h()
            r7 = 30000(0x7530, double:1.4822E-319)
            java.util.concurrent.Future r4 = defpackage.ut.i(r6, r7, r9, r10, r11)
            if (r4 != 0) goto L78
            zt r4 = r13.r()
            r6 = 25
            r13.D(r6, r5, r4)
            h65 r13 = defpackage.k65.b
            c75 r13 = defpackage.c75.e
            r3.q(r4, r13)
        L78:
            java.lang.Object r13 = r1.s(r0)
            lf0 r0 = defpackage.lf0.a
            if (r13 != r0) goto L81
            return r0
        L81:
            hz2 r13 = (defpackage.hz2) r13
            zt r0 = r13.a
            int r1 = r0.a
            if (r1 != 0) goto L91
            java.util.List r13 = r13.b
            java.util.List r0 = r12.b
            r12.i(r13, r0)
            goto La8
        L91:
            java.lang.String r12 = r0.c
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Problem getting purchases: "
            r13.<init>(r0)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            int r12 = android.util.Log.e(r2, r12)
            defpackage.n95.c(r12)
        La8:
            java.lang.String r12 = "Refreshing purchases finished."
            android.util.Log.d(r2, r12)
            y44 r12 = defpackage.y44.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.j(ge0):java.lang.Object");
    }

    public final void k(String str, et etVar) {
        et etVar2 = et.e;
        zq3 zq3Var = (zq3) this.g.get(str);
        if (zq3Var != null) {
            zq3Var.j(null, etVar2);
            return;
        }
        Log.e("st", "Unknown SKU " + str + ". Make sure SKU matches SKUS in the Play developer console.");
    }

    public final void l(Purchase purchase) {
        JSONObject jSONObject = purchase.c;
        ArrayList arrayListA = purchase.a();
        int size = arrayListA.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            String str = (String) obj;
            zq3 zq3Var = (zq3) this.g.get(str);
            if (zq3Var == null) {
                Log.e("st", "Unknown SKU " + str + ". Check to make sure SKU matches SKUS in the Play developer console.");
            } else {
                char c = jSONObject.optInt("purchaseState", 1) != 4 ? (char) 1 : (char) 2;
                if (c != 1) {
                    if (c != 2) {
                        Log.e("st", "Purchase in unknown state: " + (jSONObject.optInt("purchaseState", 1) == 4 ? 2 : 1));
                    } else {
                        zq3Var.j(null, et.c);
                    }
                } else if (jSONObject.optBoolean("acknowledged", true)) {
                    zq3Var.j(null, et.e);
                } else {
                    zq3Var.j(null, et.d);
                }
            }
        }
    }
}
