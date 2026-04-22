package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w80 implements p80, wy0, xy0 {
    public static final u80 i = new u80(0);
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public w80(ArrayList arrayList, ArrayList arrayList2, xm5 xm5Var) {
        int i2 = 0;
        this.a = 0;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashSet();
        this.g = new AtomicReference();
        ix0 ix0Var = new ix0();
        this.f = ix0Var;
        this.h = xm5Var;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(c80.c(ix0Var, ix0.class, bu3.class, fz2.class));
        arrayList3.add(c80.c(this, w80.class, new Class[0]));
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            c80 c80Var = (c80) obj;
            if (c80Var != null) {
                arrayList3.add(c80Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((az2) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((xm5) this.h).o(componentRegistrar));
                        it.remove();
                    }
                } catch (fn1 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((c80) it2.next()).b.toArray();
                int length = array.length;
                int i5 = 0;
                while (true) {
                    if (i5 < length) {
                        Object obj3 = array[i5];
                        if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (((HashSet) this.e).contains(obj3.toString())) {
                                it2.remove();
                                break;
                            }
                            ((HashSet) this.e).add(obj3.toString());
                        }
                        i5++;
                    }
                }
            }
            if (((HashMap) this.b).isEmpty()) {
                sg0.t(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.b).keySet());
                arrayList6.addAll(arrayList3);
                sg0.t(arrayList6);
            }
            int size3 = arrayList3.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                c80 c80Var2 = (c80) obj4;
                ((HashMap) this.b).put(c80Var2, new lu1(new v80(i2, this, c80Var2)));
            }
            arrayList5.addAll(l(arrayList3));
            arrayList5.addAll(m());
            k();
        }
        int size4 = arrayList5.size();
        while (i2 < size4) {
            Object obj5 = arrayList5.get(i2);
            i2++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.g).get();
        if (bool != null) {
            j((HashMap) this.b, bool.booleanValue());
        }
    }

    @Override // defpackage.p80
    public synchronized az2 d(kz2 kz2Var) {
        mu1 mu1Var = (mu1) ((HashMap) this.d).get(kz2Var);
        if (mu1Var != null) {
            return mu1Var;
        }
        return i;
    }

    @Override // defpackage.p80
    public zm0 e(kz2 kz2Var) {
        az2 az2VarF = f(kz2Var);
        return az2VarF == null ? new fl2(fl2.c, fl2.d) : az2VarF instanceof fl2 ? (fl2) az2VarF : new fl2(null, az2VarF);
    }

    @Override // defpackage.p80
    public synchronized az2 f(kz2 kz2Var) {
        vk5.e(kz2Var, "Null interface requested.");
        return (az2) ((HashMap) this.c).get(kz2Var);
    }

    public y93 g() throws GeneralSecurityException {
        vm2 vm2Var;
        vm2 vm2Var2;
        ca3 ca3Var = (ca3) this.b;
        if (ca3Var == null) {
            ki4.s("Cannot build without a RSA SSA PKCS1 public key");
            return null;
        }
        vm2 vm2Var3 = (vm2) this.d;
        if (vm2Var3 == null || (vm2Var = (vm2) this.e) == null) {
            ki4.s("Cannot build without prime factors");
            return null;
        }
        vm2 vm2Var4 = (vm2) this.c;
        if (vm2Var4 == null) {
            ki4.s("Cannot build without private exponent");
            return null;
        }
        vm2 vm2Var5 = (vm2) this.f;
        if (vm2Var5 == null || (vm2Var2 = (vm2) this.g) == null) {
            ki4.s("Cannot build without prime exponents");
            return null;
        }
        vm2 vm2Var6 = (vm2) this.h;
        if (vm2Var6 == null) {
            ki4.s("Cannot build without CRT coefficient");
            return null;
        }
        BigInteger bigInteger = ca3Var.o.b;
        BigInteger bigInteger2 = ca3Var.p;
        BigInteger bigInteger3 = (BigInteger) vm2Var3.b;
        BigInteger bigInteger4 = (BigInteger) vm2Var.b;
        BigInteger bigInteger5 = (BigInteger) vm2Var4.b;
        BigInteger bigInteger6 = (BigInteger) vm2Var5.b;
        BigInteger bigInteger7 = (BigInteger) vm2Var2.b;
        BigInteger bigInteger8 = (BigInteger) vm2Var6.b;
        if (!bigInteger3.isProbablePrime(10)) {
            ki4.s("p is not a prime");
            return null;
        }
        if (!bigInteger4.isProbablePrime(10)) {
            ki4.s("q is not a prime");
            return null;
        }
        if (!bigInteger3.multiply(bigInteger4).equals(bigInteger2)) {
            ki4.s("Prime p times prime q is not equal to the public key's modulus");
            return null;
        }
        BigInteger bigInteger9 = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger3.subtract(bigInteger9);
        BigInteger bigIntegerSubtract2 = bigInteger4.subtract(bigInteger9);
        if (!bigInteger.multiply(bigInteger5).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger9)) {
            ki4.s("D is invalid.");
            return null;
        }
        if (!bigInteger.multiply(bigInteger6).mod(bigIntegerSubtract).equals(bigInteger9)) {
            ki4.s("dP is invalid.");
            return null;
        }
        if (!bigInteger.multiply(bigInteger7).mod(bigIntegerSubtract2).equals(bigInteger9)) {
            ki4.s("dQ is invalid.");
            return null;
        }
        if (bigInteger4.multiply(bigInteger8).mod(bigInteger3).equals(bigInteger9)) {
            return new y93((ca3) this.b, (vm2) this.d, (vm2) this.e, (vm2) this.c, (vm2) this.f, (vm2) this.g, (vm2) this.h);
        }
        ki4.s("qInv is invalid.");
        return null;
    }

    @Override // defpackage.zy2
    public Object get() {
        switch (this.a) {
            case 2:
                return new ik3((xh3) ((zy2) this.b).get(), (qh3) ((zy2) this.c).get(), (ph3) ((zy2) this.d).get(), (e04) ((zy2) this.e).get(), (kk0) ((zy2) this.f).get(), (kx2) ((yy2) this.g).get(), (ye0) ((zy2) this.h).get());
            default:
                return new l35((Context) ((zy2) this.b).get(), (k92) ((zy2) this.c).get(), (qb3) ((zy2) this.d).get(), (bk1) ((jo2) this.e).get(), (Executor) ((zy2) this.f).get(), (qb3) ((zy2) this.g).get(), new p14(3), new k14(2), (qb3) ((zy2) this.h).get());
        }
    }

    public void j(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            c80 c80Var = (c80) entry.getKey();
            az2 az2Var = (az2) entry.getValue();
            int i2 = c80Var.d;
            if (i2 == 1 || (i2 == 2 && z)) {
                az2Var.get();
            }
        }
        ix0 ix0Var = (ix0) this.f;
        synchronized (ix0Var) {
            try {
                arrayDeque = ix0Var.b;
                if (arrayDeque != null) {
                    ix0Var.b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw pk4.i(it);
            }
        }
    }

    public void k() {
        HashMap map = (HashMap) this.c;
        HashMap map2 = (HashMap) this.d;
        for (c80 c80Var : ((HashMap) this.b).keySet()) {
            for (yn0 yn0Var : c80Var.c) {
                boolean z = yn0Var.b == 2;
                kz2 kz2Var = yn0Var.a;
                if (z && !map2.containsKey(kz2Var)) {
                    Set set = Collections.EMPTY_SET;
                    mu1 mu1Var = new mu1();
                    mu1Var.b = null;
                    mu1Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    mu1Var.a.addAll(set);
                    map2.put(kz2Var, mu1Var);
                } else if (map.containsKey(kz2Var)) {
                    continue;
                } else {
                    int i2 = yn0Var.b;
                    if (i2 == 1) {
                        throw new ao0("Unsatisfied dependency for component " + c80Var + ": " + kz2Var);
                    }
                    if (i2 != 2) {
                        map.put(kz2Var, new fl2(fl2.c, fl2.d));
                    }
                }
            }
        }
    }

    public ArrayList l(ArrayList arrayList) {
        HashMap map = (HashMap) this.c;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            c80 c80Var = (c80) obj;
            if (c80Var.e == 0) {
                az2 az2Var = (az2) ((HashMap) this.b).get(c80Var);
                for (kz2 kz2Var : c80Var.b) {
                    if (map.containsKey(kz2Var)) {
                        arrayList2.add(new ma(6, (fl2) ((az2) map.get(kz2Var)), az2Var));
                    } else {
                        map.put(kz2Var, az2Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public ArrayList m() {
        HashMap map = (HashMap) this.d;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
            c80 c80Var = (c80) entry.getKey();
            if (c80Var.e != 0) {
                az2 az2Var = (az2) entry.getValue();
                for (kz2 kz2Var : c80Var.b) {
                    if (!map2.containsKey(kz2Var)) {
                        map2.put(kz2Var, new HashSet());
                    }
                    ((Set) map2.get(kz2Var)).add(az2Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                mu1 mu1Var = (mu1) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new ma(7, mu1Var, (az2) it.next()));
                }
            } else {
                kz2 kz2Var2 = (kz2) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                mu1 mu1Var2 = new mu1();
                mu1Var2.b = null;
                mu1Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                mu1Var2.a.addAll(set);
                map.put(kz2Var2, mu1Var2);
            }
        }
        return arrayList;
    }

    public w80(int i2) {
        this.a = i2;
        switch (i2) {
            case 4:
                this.e = new AtomicBoolean();
                this.b = null;
                this.c = new HashMap(16, 1.0f);
                this.d = new HashMap(16, 1.0f);
                this.f = new HashMap(16, 1.0f);
                this.g = new HashMap(16, 1.0f);
                this.h = null;
                break;
        }
    }

    public /* synthetic */ w80(zy2 zy2Var, zy2 zy2Var2, zy2 zy2Var3, zy2 zy2Var4, zy2 zy2Var5, zy2 zy2Var6, zy2 zy2Var7, int i2) {
        this.a = i2;
        this.b = zy2Var;
        this.c = zy2Var2;
        this.d = zy2Var3;
        this.e = zy2Var4;
        this.f = zy2Var5;
        this.g = zy2Var6;
        this.h = zy2Var7;
    }
}
