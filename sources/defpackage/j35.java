package defpackage;

import ads_mobile_sdk.ib;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j35 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j35(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        Bundle bundleC;
        g45 g45Var;
        g45 g45Var2;
        g45 g45Var3;
        int i;
        String strF;
        Exception exc;
        ve veVar;
        int i2;
        g45 g45Var4;
        int i3;
        int i4;
        int i5;
        int i6 = this.a;
        int i7 = ib.h1;
        Exception exc2 = null;
        switch (i6) {
            case 0:
                ut utVar = (ut) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (utVar.a) {
                        g45Var = utVar.i;
                        break;
                    }
                    if (g45Var == null) {
                        return z65.c(r95.j, ib.h1);
                    }
                    return ((b45) g45Var).P(utVar.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    zt ztVar = r95.j;
                    String strA = v85.a(e);
                    bundleC = z65.c(ztVar, 5);
                    if (strA != null) {
                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                    }
                    return bundleC;
                } catch (Exception e2) {
                    zt ztVar2 = r95.h;
                    String strA2 = v85.a(e2);
                    bundleC = z65.c(ztVar2, 5);
                    if (strA2 != null) {
                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                    }
                    return bundleC;
                }
            case 1:
                ut utVar2 = (ut) this.b;
                te2 te2Var = (te2) this.c;
                n9 n9Var = (n9) this.d;
                try {
                    if (!utVar2.z()) {
                        zt ztVar3 = r95.j;
                        utVar2.D(2, 3, ztVar3);
                        te2Var.v(ztVar3);
                        return null;
                    }
                    if (TextUtils.isEmpty(n9Var.b)) {
                        z65.h("BillingClient", "Please provide a valid purchase token.");
                        zt ztVar4 = r95.g;
                        utVar2.D(26, 3, ztVar4);
                        te2Var.v(ztVar4);
                        return null;
                    }
                    if (!utVar2.n) {
                        zt ztVar5 = r95.a;
                        utVar2.D(27, 3, ztVar5);
                        te2Var.v(ztVar5);
                        return null;
                    }
                    synchronized (utVar2.a) {
                        g45Var2 = utVar2.i;
                        break;
                    }
                    if (g45Var2 == null) {
                        utVar2.l(te2Var, r95.j, ib.h1, null);
                    } else {
                        String packageName = utVar2.g.getPackageName();
                        String str3 = n9Var.b;
                        String str4 = utVar2.c;
                        String str5 = utVar2.d;
                        long jLongValue = utVar2.C.longValue();
                        int i8 = z65.a;
                        Bundle bundle = new Bundle();
                        z65.b(str4, str5, bundle, jLongValue);
                        Bundle bundleN = ((b45) g45Var2).N(packageName, str3, bundle);
                        ((q70) te2Var.b).N(r95.a(z65.a("BillingClient", bundleN), z65.f("BillingClient", bundleN)));
                    }
                } catch (DeadObjectException e3) {
                    utVar2.l(te2Var, r95.j, 28, e3);
                } catch (Exception e4) {
                    utVar2.l(te2Var, r95.h, 28, e4);
                }
                return null;
            case 2:
                return Boolean.valueOf(((j95) this.b).a((JSONObject) this.d, (String) this.c));
            case 3:
                ut utVar3 = (ut) this.b;
                b93 b93Var = (b93) this.c;
                v8 v8Var = (v8) this.d;
                if (utVar3.z()) {
                    String str6 = v8Var.b;
                    try {
                        z65.g("BillingClient", "Consuming purchase with token: ".concat(str6));
                        synchronized (utVar3.a) {
                            g45Var3 = utVar3.i;
                            break;
                        }
                        if (g45Var3 == null) {
                            utVar3.m(b93Var, str6, r95.j, ib.h1, "Service has been reset to null.", null);
                        } else {
                            boolean z = utVar3.n;
                            Context context = utVar3.g;
                            if (z) {
                                String packageName2 = context.getPackageName();
                                boolean z2 = utVar3.n;
                                String str7 = utVar3.c;
                                String str8 = utVar3.d;
                                long jLongValue2 = utVar3.C.longValue();
                                Bundle bundle2 = new Bundle();
                                if (z2) {
                                    z65.b(str7, str8, bundle2, jLongValue2);
                                }
                                Bundle bundleO = ((b45) g45Var3).O(packageName2, str6, bundle2);
                                i = bundleO.getInt("RESPONSE_CODE");
                                strF = z65.f("BillingClient", bundleO);
                            } else {
                                String packageName3 = context.getPackageName();
                                b45 b45Var = (b45) g45Var3;
                                Parcel parcelK = b45Var.K();
                                parcelK.writeInt(3);
                                parcelK.writeString(packageName3);
                                parcelK.writeString(str6);
                                Parcel parcelL = b45Var.L(parcelK, 5);
                                i = parcelL.readInt();
                                parcelL.recycle();
                                strF = "";
                            }
                            zt ztVarA = r95.a(i, strF);
                            if (i == 0) {
                                z65.g("BillingClient", "Successfully consumed purchase.");
                                b93Var.s(ztVarA, str6);
                            } else {
                                utVar3.m(b93Var, str6, ztVarA, 23, "Error consuming purchase with token. Response code: " + i, null);
                            }
                        }
                    } catch (DeadObjectException e5) {
                        utVar3.m(b93Var, str6, r95.j, 29, "Error consuming purchase!", e5);
                    } catch (Exception e6) {
                        utVar3.m(b93Var, str6, r95.h, 29, "Error consuming purchase!", e6);
                    }
                } else {
                    zt ztVar6 = r95.j;
                    utVar3.D(2, 4, ztVar6);
                    b93Var.s(ztVar6, v8Var.b);
                }
                return null;
            default:
                ut utVar4 = (ut) this.b;
                wa1 wa1Var = (wa1) this.c;
                s42 s42Var = (s42) this.d;
                if (!utVar4.z()) {
                    zt ztVar7 = r95.j;
                    utVar4.D(2, 7, ztVar7);
                    h65 h65Var = k65.b;
                    c75 c75Var = c75.e;
                    q70 q70Var = (q70) wa1Var.b;
                    ztVar7.getClass();
                    q70Var.N(new wx2(ztVar7, c75Var));
                } else {
                    if (utVar4.r) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i9 = 0;
                        String str9 = ((pz2) ((k65) s42Var.b).get(0)).b;
                        k65 k65Var = (k65) s42Var.b;
                        int size = k65Var.size();
                        int i10 = 0;
                        while (i10 < size) {
                            int i11 = i10 + 20;
                            ArrayList arrayList3 = new ArrayList(k65Var.subList(i10, i11 > size ? size : i11));
                            ArrayList<String> arrayList4 = new ArrayList<>();
                            int size2 = arrayList3.size();
                            for (int i12 = i9; i12 < size2; i12++) {
                                arrayList4.add(((pz2) arrayList3.get(i12)).a);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putStringArrayList("ITEM_ID_LIST", arrayList4);
                            String str10 = utVar4.c;
                            bundle3.putString("playBillingLibraryVersion", str10);
                            try {
                                synchronized (utVar4.a) {
                                    try {
                                        g45Var4 = utVar4.i;
                                        break;
                                    } catch (Throwable th) {
                                        th = th;
                                        exc = exc2;
                                        i2 = 43;
                                        while (true) {
                                            try {
                                                try {
                                                    throw th;
                                                } catch (DeadObjectException e7) {
                                                    e = e7;
                                                    veVar = utVar4.p(r95.j, i2, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                                    ((q70) wa1Var.b).N(new wx2(r95.a(veVar.b, (String) veVar.d), (ArrayList) veVar.c));
                                                    return exc;
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    veVar = utVar4.p(r95.h, i2, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                                    ((q70) wa1Var.b).N(new wx2(r95.a(veVar.b, (String) veVar.d), (ArrayList) veVar.c));
                                                    return exc;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                if (g45Var4 == null) {
                                    veVar = utVar4.p(r95.j, i7, "Service has been reset to null.", exc2);
                                    break;
                                } else {
                                    if (utVar4.s) {
                                        utVar4.x.getClass();
                                    }
                                    utVar4.j();
                                    utVar4.j();
                                    utVar4.j();
                                    utVar4.j();
                                    try {
                                        i3 = i11;
                                        i2 = 43;
                                    } catch (DeadObjectException e9) {
                                        e = e9;
                                        i2 = 43;
                                    } catch (Exception e10) {
                                        e = e10;
                                        i2 = 43;
                                    }
                                    try {
                                        Bundle bundleT = ((b45) g45Var4).T(true != utVar4.t ? 17 : 20, utVar4.g.getPackageName(), str9, bundle3, z65.d(str10, utVar4.d, arrayList3, new k14(10), utVar4.C.longValue()));
                                        if (bundleT == null) {
                                            veVar = utVar4.p(r95.p, 44, "queryProductDetailsAsync got empty product details response.", exc2);
                                        } else if (bundleT.containsKey("DETAILS_LIST")) {
                                            ArrayList<String> stringArrayList = bundleT.getStringArrayList("DETAILS_LIST");
                                            if (stringArrayList == null) {
                                                veVar = utVar4.p(r95.p, 46, "queryProductDetailsAsync got null response list", exc2);
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                int size3 = stringArrayList.size();
                                                exc = exc2;
                                                int i13 = 0;
                                                while (i13 < size3) {
                                                    try {
                                                        vx2 vx2Var = new vx2(stringArrayList.get(i13));
                                                        z65.g("BillingClient", "Got product details: ".concat(vx2Var.toString()));
                                                        arrayList5.add(vx2Var);
                                                        i13++;
                                                        k65Var = k65Var;
                                                    } catch (JSONException e11) {
                                                        veVar = utVar4.p(r95.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e11);
                                                    }
                                                }
                                                k65 k65Var2 = k65Var;
                                                ArrayList<String> stringArrayList2 = bundleT.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                                new ArrayList();
                                                try {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    if (stringArrayList2 != null) {
                                                        int size4 = stringArrayList2.size();
                                                        int i14 = 0;
                                                        while (i14 < size4) {
                                                            String str11 = stringArrayList2.get(i14);
                                                            i14++;
                                                            u44 u44Var = new u44(str11);
                                                            z65.g("BillingClient", "Got unfetchedProduct: ".concat(u44Var.toString()));
                                                            arrayList6.add(u44Var);
                                                        }
                                                    } else {
                                                        int size5 = arrayList3.size();
                                                        int i15 = 0;
                                                        while (i15 < size5) {
                                                            Object obj = arrayList3.get(i15);
                                                            i15++;
                                                            pz2 pz2Var = (pz2) obj;
                                                            int size6 = arrayList5.size();
                                                            int i16 = 0;
                                                            while (true) {
                                                                if (i16 < size6) {
                                                                    Object obj2 = arrayList5.get(i16);
                                                                    i16++;
                                                                    vx2 vx2Var2 = (vx2) obj2;
                                                                    i4 = size5;
                                                                    i5 = i3;
                                                                    if (!pz2Var.a.equals(vx2Var2.c) || !pz2Var.b.equals(vx2Var2.d)) {
                                                                        size5 = i4;
                                                                        i3 = i5;
                                                                    }
                                                                } else {
                                                                    i4 = size5;
                                                                    i5 = i3;
                                                                    arrayList6.add(new u44(new JSONObject().put("productId", pz2Var.a).put("type", pz2Var.b).put("statusCode", 0).toString()));
                                                                }
                                                            }
                                                            size5 = i4;
                                                            i3 = i5;
                                                        }
                                                    }
                                                    int i17 = i3;
                                                    arrayList.addAll(arrayList5);
                                                    arrayList2.addAll(arrayList6);
                                                    exc2 = exc;
                                                    k65Var = k65Var2;
                                                    i10 = i17;
                                                    i7 = ib.h1;
                                                    i9 = 0;
                                                } catch (JSONException e12) {
                                                    veVar = utVar4.p(r95.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e12);
                                                }
                                            }
                                        } else {
                                            int iA = z65.a("BillingClient", bundleT);
                                            String strF2 = z65.f("BillingClient", bundleT);
                                            veVar = iA != 0 ? utVar4.p(r95.a(iA, strF2), 23, pk4.k(iA, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), exc2) : utVar4.p(r95.a(6, strF2), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", exc2);
                                        }
                                    } catch (DeadObjectException e13) {
                                        e = e13;
                                        exc = exc2;
                                        veVar = utVar4.p(r95.j, i2, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                    } catch (Exception e14) {
                                        e = e14;
                                        exc = exc2;
                                        veVar = utVar4.p(r95.h, i2, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                    }
                                }
                                exc = exc2;
                            } catch (DeadObjectException e15) {
                                e = e15;
                                exc = exc2;
                                i2 = 43;
                            } catch (Exception e16) {
                                e = e16;
                                exc = exc2;
                                i2 = 43;
                            }
                            ((q70) wa1Var.b).N(new wx2(r95.a(veVar.b, (String) veVar.d), (ArrayList) veVar.c));
                            return exc;
                        }
                        exc = exc2;
                        veVar = new ve(0, "", arrayList, arrayList2);
                        ((q70) wa1Var.b).N(new wx2(r95.a(veVar.b, (String) veVar.d), (ArrayList) veVar.c));
                        return exc;
                    }
                    z65.h("BillingClient", "Querying product details is not supported.");
                    zt ztVar8 = r95.o;
                    utVar4.D(20, 7, ztVar8);
                    h65 h65Var2 = k65.b;
                    c75 c75Var2 = c75.e;
                    q70 q70Var2 = (q70) wa1Var.b;
                    ztVar8.getClass();
                    q70Var2.N(new wx2(ztVar8, c75Var2));
                }
                return null;
        }
    }
}
