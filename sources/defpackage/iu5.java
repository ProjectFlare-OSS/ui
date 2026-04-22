package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iu5 extends ik5 {
    public static final String[] j = {"firebase_", "google_", "ga_"};
    public static final String[] k = {"_err"};
    public SecureRandom d;
    public final AtomicLong e;
    public int f;
    public x52 g;
    public Boolean h;
    public Integer i;

    public iu5(ji5 ji5Var) {
        super(ji5Var);
        this.i = null;
        this.e = new AtomicLong(0L);
    }

    public static void F(fu5 fu5Var, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        i0(i, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        fu5Var.a(str, "_err", bundle);
    }

    public static MessageDigest G() {
        MessageDigest messageDigest;
        for (int i = 0; i < 2; i++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static long H(byte[] bArr) {
        n95.j(bArr);
        int length = bArr.length;
        long j2 = 0;
        if (length <= 0) {
            ki4.i();
            return 0L;
        }
        int i = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j2 += (((long) bArr[i2]) & 255) << i;
            i += 8;
        }
        return j2;
    }

    public static boolean I(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean L(String str) {
        String str2 = (String) nd5.r0.a(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    public static boolean N(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static boolean O(String str, String[] strArr) {
        n95.j(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] T(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList e0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n35 n35Var = (n35) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", n35Var.f);
            bundle.putString("origin", n35Var.g);
            bundle.putLong("creation_timestamp", n35Var.i);
            bundle.putString("name", n35Var.h.g);
            Object objF = n35Var.h.f();
            n95.j(objF);
            k85.H(bundle, objF);
            bundle.putBoolean("active", n35Var.j);
            String str = n35Var.k;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            p55 p55Var = n35Var.l;
            if (p55Var != null) {
                bundle.putString("timed_out_event_name", p55Var.f);
                n55 n55Var = p55Var.g;
                if (n55Var != null) {
                    bundle.putBundle("timed_out_event_params", n55Var.G());
                }
            }
            bundle.putLong("trigger_timeout", n35Var.m);
            p55 p55Var2 = n35Var.n;
            if (p55Var2 != null) {
                bundle.putString("triggered_event_name", p55Var2.f);
                n55 n55Var2 = p55Var2.g;
                if (n55Var2 != null) {
                    bundle.putBundle("triggered_event_params", n55Var2.G());
                }
            }
            bundle.putLong("triggered_timestamp", n35Var.h.h);
            bundle.putLong("time_to_live", n35Var.o);
            p55 p55Var3 = n35Var.p;
            if (p55Var3 != null) {
                bundle.putString("expired_event_name", p55Var3.f);
                n55 n55Var3 = p55Var3.g;
                if (n55Var3 != null) {
                    bundle.putBundle("expired_event_params", n55Var3.G());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean f0(Context context) {
        ActivityInfo receiverInfo;
        n95.j(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static void g0(to5 to5Var, Bundle bundle, boolean z) {
        if (bundle != null && to5Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = to5Var.a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = to5Var.b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", to5Var.c);
                return;
            }
            z = false;
        }
        if (bundle != null && to5Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static final boolean i0(int i, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    public static boolean n0(String str) {
        n95.g(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static String u(int i, String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return str.substring(0, str.offsetByCodePoints(0, i)).concat("...");
        }
        return null;
    }

    public static boolean x0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public final void A(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                iu5 iu5Var = ((ji5) this.b).i;
                ji5.j(iu5Var);
                iu5Var.E(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void B(Bundle bundle, int i, String str, Object obj) {
        if (i0(i, bundle)) {
            ((ji5) this.b).getClass();
            bundle.putString("_ev", u(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final int C(Object obj, String str) {
        return "_ldl".equals(str) ? y0("user property referrer", str, k0(str), obj) : y0("user property", str, k0(str), obj) ? 0 : 7;
    }

    public final Object D(Object obj, String str) {
        return "_ldl".equals(str) ? j0(k0(str), obj, true, false) : j0(k0(str), obj, false, false);
    }

    public final void E(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            ji5 ji5Var = (ji5) this.b;
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.l.d(ji5Var.j.b(str), simpleName, "Not putting event parameter. Invalid value type. name, type");
        }
    }

    public final x52 J() {
        if (this.g == null) {
            Context context = ((ji5) this.b).a;
            context.getClass();
            y52 y52VarE = cf1.E(context);
            this.g = y52VarE != null ? new x52(y52VarE) : null;
        }
        return this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long K() {
        /*
            r11 = this;
            r11.p()
            java.lang.Object r0 = r11.b
            ji5 r0 = (defpackage.ji5) r0
            le5 r1 = r0.q()
            if5 r0 = r0.f
            java.lang.String r1 = r1.v()
            boolean r1 = L(r1)
            r2 = 0
            if (r1 != 0) goto L1a
            return r2
        L1a:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            r5 = 0
            r6 = 30
            if (r1 >= r6) goto L25
            r6 = 4
            goto L50
        L25:
            int r7 = defpackage.hu5.a()
            r8 = 4
            if (r7 >= r8) goto L2f
            r6 = 8
            goto L50
        L2f:
            if (r1 < r6) goto L3d
            int r1 = defpackage.hu5.a()
            r6 = 3
            if (r1 <= r6) goto L3d
            int r1 = defpackage.xe4.r()
            goto L3e
        L3d:
            r1 = r4
        L3e:
            ld5 r6 = defpackage.nd5.l0
            java.lang.Object r6 = r6.a(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r1 >= r6) goto L4f
            r6 = 16
            goto L50
        L4f:
            r6 = r2
        L50:
            java.lang.String r1 = "android.permission.ACCESS_ADSERVICES_ATTRIBUTION"
            boolean r1 = r11.M(r1)
            if (r1 != 0) goto L5b
            r8 = 2
            long r6 = r6 | r8
        L5b:
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 != 0) goto Lc0
            java.lang.Boolean r1 = r11.h
            if (r1 != 0) goto Lb6
            x52 r1 = r11.J()
            if (r1 != 0) goto L6a
            goto Lbc
        L6a:
            my1 r1 = r1.b()
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L94 java.lang.InterruptedException -> L97 java.util.concurrent.ExecutionException -> L99 java.util.concurrent.CancellationException -> L9b
            r9 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r1 = r1.get(r9, r8)     // Catch: java.util.concurrent.TimeoutException -> L94 java.lang.InterruptedException -> L97 java.util.concurrent.ExecutionException -> L99 java.util.concurrent.CancellationException -> L9b
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.util.concurrent.TimeoutException -> L94 java.lang.InterruptedException -> L97 java.util.concurrent.ExecutionException -> L99 java.util.concurrent.CancellationException -> L9b
            if (r1 == 0) goto L8b
            int r5 = r1.intValue()     // Catch: java.util.concurrent.TimeoutException -> L83 java.lang.InterruptedException -> L85 java.util.concurrent.ExecutionException -> L87 java.util.concurrent.CancellationException -> L89
            r8 = 1
            if (r5 != r8) goto L8b
            r4 = r8
            goto L8b
        L83:
            r4 = move-exception
            goto L92
        L85:
            r4 = move-exception
            goto L92
        L87:
            r4 = move-exception
            goto L92
        L89:
            r4 = move-exception
            goto L92
        L8b:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.util.concurrent.TimeoutException -> L83 java.lang.InterruptedException -> L85 java.util.concurrent.ExecutionException -> L87 java.util.concurrent.CancellationException -> L89
            r11.h = r4     // Catch: java.util.concurrent.TimeoutException -> L83 java.lang.InterruptedException -> L85 java.util.concurrent.ExecutionException -> L87 java.util.concurrent.CancellationException -> L89
            goto Lac
        L92:
            r5 = r1
            goto L9d
        L94:
            r1 = move-exception
        L95:
            r4 = r1
            goto L9d
        L97:
            r1 = move-exception
            goto L95
        L99:
            r1 = move-exception
            goto L95
        L9b:
            r1 = move-exception
            goto L95
        L9d:
            defpackage.ji5.l(r0)
            sb0 r1 = r0.j
            java.lang.String r8 = "Measurement manager api exception"
            r1.c(r4, r8)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r11.h = r1
            r1 = r5
        Lac:
            defpackage.ji5.l(r0)
            sb0 r0 = r0.o
            java.lang.String r4 = "Measurement manager api status result"
            r0.c(r1, r4)
        Lb6:
            java.lang.Boolean r11 = r11.h
            boolean r4 = r11.booleanValue()
        Lbc:
            if (r4 != 0) goto Lc0
            r6 = 64
        Lc0:
            int r11 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r11 != 0) goto Lc7
            r0 = 1
            return r0
        Lc7:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu5.K():long");
    }

    public final boolean M(String str) {
        p();
        ji5 ji5Var = (ji5) this.b;
        if (jh4.a(ji5Var.a).a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        if5Var.n.c(str, "Permission not granted");
        return false;
    }

    public final boolean P(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((ji5) this.b).d.t("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle Q(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objW = w(bundle.get(str), str);
                if (objW == null) {
                    ji5 ji5Var = (ji5) this.b;
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.l.c(ji5Var.j.b(str), "Param value can't be null");
                } else {
                    E(bundle2, str, objW);
                }
            }
        }
        return bundle2;
    }

    public final p55 R(String str, Bundle bundle, String str2, long j2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (t0(str) != 0) {
            ji5 ji5Var = (ji5) this.b;
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.c(ji5Var.j.c(str), "Invalid conditional property event name");
            m23.h();
            return null;
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleX = x(str, bundle2, Collections.singletonList("_o"), true);
        if (z) {
            bundleX = Q(bundleX);
        }
        n95.j(bundleX);
        return new p55(str, new n55(bundleX), str2, j2);
    }

    public final boolean S(Context context, String str) {
        Signature[] signatureArr;
        ji5 ji5Var = (ji5) this.b;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoC = jh4.a(context).c(64, str);
            if (packageInfoC == null || (signatureArr = packageInfoC.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.c(e, "Package name not found");
            return true;
        } catch (CertificateException e2) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.c(e2, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean U(int i) {
        Boolean bool = ((ji5) this.b).o().f;
        if (V() < i / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int V() {
        if (this.i == null) {
            ji5 ji5Var = (ji5) this.b;
            nb1 nb1Var = nb1.b;
            Context context = ji5Var.a;
            nb1Var.getClass();
            int i = tb1.e;
            int i2 = 0;
            try {
                i2 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            this.i = Integer.valueOf(i2 / 1000);
        }
        return this.i.intValue();
    }

    public final void W(Bundle bundle, long j2) {
        long j3 = bundle.getLong("_et");
        if (j3 != 0) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(Long.valueOf(j3), "Params already contained engagement");
        } else {
            j3 = 0;
        }
        bundle.putLong("_et", j2 + j3);
    }

    public final void X(String str, m85 m85Var) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            m85Var.s(bundle);
        } catch (RemoteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error returning string value to wrapper");
        }
    }

    public final void Y(m85 m85Var, long j2) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j2);
        try {
            m85Var.s(bundle);
        } catch (RemoteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error returning long value to wrapper");
        }
    }

    public final void Z(m85 m85Var, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            m85Var.s(bundle);
        } catch (RemoteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error returning int value to wrapper");
        }
    }

    public final void a0(m85 m85Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            m85Var.s(bundle);
        } catch (RemoteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error returning byte array to wrapper");
        }
    }

    public final void b0(m85 m85Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            m85Var.s(bundle);
        } catch (RemoteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error returning boolean value to wrapper");
        }
    }

    public final void c0(m85 m85Var, Bundle bundle) {
        try {
            m85Var.s(bundle);
        } catch (RemoteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error returning bundle value to wrapper");
        }
    }

    public final void d0(m85 m85Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            m85Var.s(bundle);
        } catch (RemoteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error returning bundle list to wrapper");
        }
    }

    public final String h0() {
        byte[] bArr = new byte[16];
        m0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final Object j0(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return u(i, obj.toString(), z);
        }
        if (!z2) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleQ = Q((Bundle) parcelable);
                if (!bundleQ.isEmpty()) {
                    arrayList.add(bundleQ);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final int k0(String str) {
        ji5 ji5Var = (ji5) this.b;
        if ("_ldl".equals(str)) {
            ji5Var.getClass();
            return 2048;
        }
        if ("_id".equals(str)) {
            ji5Var.getClass();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            ji5Var.getClass();
            return 100;
        }
        ji5Var.getClass();
        return 36;
    }

    public final long l0() {
        long andIncrement;
        long j2;
        AtomicLong atomicLong = this.e;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.e;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNanoTime = System.nanoTime();
            ((ji5) this.b).k.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i = this.f + 1;
            this.f = i;
            j2 = jNextLong + ((long) i);
        }
        return j2;
    }

    public final SecureRandom m0() {
        p();
        if (this.d == null) {
            this.d = new SecureRandom();
        }
        return this.d;
    }

    public final Bundle o0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String str;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                    queryParameter5 = uri.getQueryParameter("gbraid");
                    queryParameter6 = uri.getQueryParameter("utm_id");
                    queryParameter7 = uri.getQueryParameter("dclid");
                    queryParameter8 = uri.getQueryParameter("srsltid");
                    queryParameter9 = uri.getQueryParameter("sfmc_id");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                    queryParameter8 = null;
                    queryParameter9 = null;
                }
                if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (TextUtils.isEmpty(queryParameter)) {
                    str = "sfmc_id";
                } else {
                    str = "sfmc_id";
                    bundle.putString("campaign", queryParameter);
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("source", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("medium", queryParameter3);
                }
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("gclid", queryParameter4);
                }
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("gbraid", queryParameter5);
                }
                String queryParameter10 = uri.getQueryParameter("gad_source");
                if (!TextUtils.isEmpty(queryParameter10)) {
                    bundle.putString("gad_source", queryParameter10);
                }
                String queryParameter11 = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter11)) {
                    bundle.putString("term", queryParameter11);
                }
                String queryParameter12 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter12)) {
                    bundle.putString("content", queryParameter12);
                }
                String queryParameter13 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter13)) {
                    bundle.putString("aclid", queryParameter13);
                }
                String queryParameter14 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter14)) {
                    bundle.putString("cp1", queryParameter14);
                }
                String queryParameter15 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter15)) {
                    bundle.putString("anid", queryParameter15);
                }
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("campaign_id", queryParameter6);
                }
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("dclid", queryParameter7);
                }
                String queryParameter16 = uri.getQueryParameter("utm_source_platform");
                if (!TextUtils.isEmpty(queryParameter16)) {
                    bundle.putString("source_platform", queryParameter16);
                }
                String queryParameter17 = uri.getQueryParameter("utm_creative_format");
                if (!TextUtils.isEmpty(queryParameter17)) {
                    bundle.putString("creative_format", queryParameter17);
                }
                String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
                if (!TextUtils.isEmpty(queryParameter18)) {
                    bundle.putString("marketing_tactic", queryParameter18);
                }
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("srsltid", queryParameter8);
                }
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString(str, queryParameter9);
                }
                for (String str2 : uri.getQueryParameterNames()) {
                    if (str2.startsWith("gad_")) {
                        String queryParameter19 = uri.getQueryParameter(str2);
                        if (!TextUtils.isEmpty(queryParameter19)) {
                            bundle.putString(str2, queryParameter19);
                        }
                    }
                }
                return bundle;
            } catch (UnsupportedOperationException e) {
                if5 if5Var = ((ji5) this.b).f;
                ji5.l(if5Var);
                if5Var.j.c(e, "Install referrer url isn't a hierarchical URI");
            }
        }
        return null;
    }

    public final boolean p0(String str, String str2) {
        ji5 ji5Var = (ji5) this.b;
        if (str2 == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.i.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.i.c(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if5 if5Var3 = ji5Var.f;
            ji5.l(if5Var3);
            if5Var3.i.d(str, str2, "Name must start with a letter. Type, name");
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                if5 if5Var4 = ji5Var.f;
                ji5.l(if5Var4);
                if5Var4.i.d(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    @Override // defpackage.ik5
    public final boolean q() {
        return true;
    }

    public final boolean q0(String str, String str2) {
        ji5 ji5Var = (ji5) this.b;
        if (str2 == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.i.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.i.c(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                if5 if5Var3 = ji5Var.f;
                ji5.l(if5Var3);
                if5Var3.i.d(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                if5 if5Var4 = ji5Var.f;
                ji5.l(if5Var4);
                if5Var4.i.d(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean r0(String str, String[] strArr, String[] strArr2, String str2) {
        ji5 ji5Var = (ji5) this.b;
        if (str2 == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.i.c(str, "Name is required and can't be null. Type");
            return false;
        }
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(j[i])) {
                if5 if5Var2 = ji5Var.f;
                ji5.l(if5Var2);
                if5Var2.i.d(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !O(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && O(str2, strArr2)) {
            return true;
        }
        if5 if5Var3 = ji5Var.f;
        ji5.l(if5Var3);
        if5Var3.i.d(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final boolean s0(int i, String str, String str2) {
        ji5 ji5Var = (ji5) this.b;
        if (str2 == null) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.i.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        if5 if5Var2 = ji5Var.f;
        ji5.l(if5Var2);
        if5Var2.i.e("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    public final boolean t(String str) {
        ji5 ji5Var = (ji5) this.b;
        if (TextUtils.isEmpty(str)) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.i.b("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        n95.j(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        if5 if5Var2 = ji5Var.f;
        ji5.l(if5Var2);
        if5Var2.i.c(if5.x(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return false;
    }

    public final int t0(String str) {
        if (!q0("event", str)) {
            return 2;
        }
        if (!r0("event", sg0.h, sg0.i, str)) {
            return 13;
        }
        ((ji5) this.b).getClass();
        return !s0(40, "event", str) ? 2 : 0;
    }

    public final int u0(String str) {
        if (!q0("user property", str)) {
            return 6;
        }
        if (!r0("user property", cf1.j, null, str)) {
            return 15;
        }
        ((ji5) this.b).getClass();
        return !s0(24, "user property", str) ? 6 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int v(java.lang.String r13, java.lang.String r14, java.lang.Object r15, android.os.Bundle r16, java.util.List r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu5.v(java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    public final int v0(String str) {
        if (!p0("event param", str)) {
            return 3;
        }
        if (!r0("event param", null, null, str)) {
            return 14;
        }
        ((ji5) this.b).getClass();
        return !s0(40, "event param", str) ? 3 : 0;
    }

    public final Object w(Object obj, String str) {
        ji5 ji5Var = (ji5) this.b;
        int iMax = 500;
        if ("_ev".equals(str)) {
            ji5Var.d.getClass();
            return j0(Math.max(500, 256), obj, true, true);
        }
        if (N(str)) {
            ji5Var.d.getClass();
            iMax = Math.max(500, 256);
        } else {
            ji5Var.d.getClass();
        }
        return j0(iMax, obj, false, true);
    }

    public final int w0(String str) {
        if (!q0("event param", str)) {
            return 3;
        }
        if (!r0("event param", null, null, str)) {
            return 14;
        }
        ((ji5) this.b).getClass();
        return !s0(40, "event param", str) ? 3 : 0;
    }

    public final Bundle x(String str, Bundle bundle, List list, boolean z) {
        int iV0;
        String str2;
        List list2 = list;
        boolean zO = O(str, sg0.k);
        String str3 = null;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        ji5 ji5Var = (ji5) this.b;
        u35 u35Var = ji5Var.d;
        we5 we5Var = ji5Var.j;
        iu5 iu5Var = ((ji5) u35Var.b).i;
        ji5.j(iu5Var);
        int i = iu5Var.U(201500000) ? 100 : 25;
        int i2 = 0;
        boolean z2 = false;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str4)) {
                iV0 = !z ? v0(str4) : 0;
                if (iV0 == 0) {
                    iV0 = w0(str4);
                }
            } else {
                iV0 = 0;
            }
            if (iV0 != 0) {
                B(bundle2, iV0, str4, iV0 == 3 ? str4 : str3);
                bundle2.remove(str4);
            } else {
                int iV = v(str, str4, bundle.get(str4), bundle2, list2, z, zO);
                if (iV == 17) {
                    B(bundle2, 17, str4, Boolean.FALSE);
                } else if (iV != 0 && !"_ev".equals(str4)) {
                    B(bundle2, iV, iV == 21 ? str : str4, bundle.get(str4));
                    bundle2.remove(str4);
                }
                if (n0(str4)) {
                    i2++;
                    if (i2 > i) {
                        if (ji5Var.d.z(str3, nd5.e1) && z2) {
                            str2 = str3;
                        } else {
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                            sb.append("Event can't contain more than ");
                            sb.append(i);
                            sb.append(" params");
                            String string = sb.toString();
                            if5 if5Var = ji5Var.f;
                            ji5.l(if5Var);
                            str2 = str3;
                            if5Var.i.d(we5Var.a(str), we5Var.e(bundle), string);
                        }
                        i0(5, bundle2);
                        bundle2.remove(str4);
                        z2 = true;
                        list2 = list;
                        str3 = str2;
                    } else {
                        list2 = list;
                    }
                }
            }
            str2 = str3;
            list2 = list;
            str3 = str2;
        }
        return bundle2;
    }

    public final void y(pu0 pu0Var, int i) {
        Bundle bundle = (Bundle) pu0Var.e;
        int i2 = 0;
        boolean z = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (n0(str) && (i2 = i2 + 1) > i) {
                ji5 ji5Var = (ji5) this.b;
                u35 u35Var = ji5Var.d;
                we5 we5Var = ji5Var.j;
                if (!u35Var.z(null, nd5.e1) || !z) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i);
                    sb.append(" params");
                    String string = sb.toString();
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.i.d(we5Var.a((String) pu0Var.c), we5Var.e(bundle), string);
                    i0(5, bundle);
                }
                bundle.remove(str);
                z = true;
            }
        }
    }

    public final boolean y0(String str, String str2, int i, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String string = obj.toString();
        if (string.codePointCount(0, string.length()) <= i) {
            return true;
        }
        if5 if5Var = ((ji5) this.b).f;
        ji5.l(if5Var);
        if5Var.l.e("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
        return false;
    }

    public final void z(Parcelable[] parcelableArr, int i) {
        n95.j(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i2 = 0;
            boolean z = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (n0(str) && !O(str, w22.l) && (i2 = i2 + 1) > i) {
                    ji5 ji5Var = (ji5) this.b;
                    u35 u35Var = ji5Var.d;
                    we5 we5Var = ji5Var.j;
                    if (!u35Var.z(null, nd5.e1) || !z) {
                        if5 if5Var = ji5Var.f;
                        ji5.l(if5Var);
                        sb0 sb0Var = if5Var.i;
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i);
                        sb.append(" item-scoped custom parameters");
                        sb0Var.d(we5Var.b(str), we5Var.e(bundle), sb.toString());
                    }
                    i0(28, bundle);
                    bundle.remove(str);
                    z = true;
                }
            }
        }
    }

    public final void z0(String str, String str2, Bundle bundle, List list, boolean z) {
        int iV0;
        String str3;
        int iV;
        List list2 = list;
        if (bundle == null) {
            return;
        }
        ji5 ji5Var = (ji5) this.b;
        u35 u35Var = ji5Var.d;
        if5 if5Var = ji5Var.f;
        we5 we5Var = ji5Var.j;
        iu5 iu5Var = ((ji5) u35Var.b).i;
        ji5.j(iu5Var);
        int i = true != iu5Var.U(231100000) ? 0 : 35;
        int i2 = 0;
        boolean z2 = false;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str4)) {
                iV0 = !z ? v0(str4) : 0;
                if (iV0 == 0) {
                    iV0 = w0(str4);
                }
            } else {
                iV0 = 0;
            }
            if (iV0 != 0) {
                B(bundle, iV0, str4, iV0 == 3 ? str4 : null);
                bundle.remove(str4);
            } else {
                if (x0(bundle.get(str4))) {
                    ji5.l(if5Var);
                    if5Var.l.e("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str4);
                    iV = 22;
                    str3 = null;
                } else {
                    str3 = null;
                    iV = v(str, str4, bundle.get(str4), bundle, list2, z, false);
                }
                if (iV != 0 && !"_ev".equals(str4)) {
                    B(bundle, iV, str4, bundle.get(str4));
                    bundle.remove(str4);
                } else if (n0(str4) && !O(str4, w22.l)) {
                    int i3 = i2 + 1;
                    if (!U(231100000)) {
                        ji5.l(if5Var);
                        if5Var.i.d(we5Var.a(str), we5Var.e(bundle), "Item array not supported on client's version of Google Play Services (Android Only)");
                        i0(23, bundle);
                        bundle.remove(str4);
                    } else if (i3 > i) {
                        if (!ji5Var.d.z(str3, nd5.e1) || !z2) {
                            ji5.l(if5Var);
                            sb0 sb0Var = if5Var.i;
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 55);
                            sb.append("Item can't contain more than ");
                            sb.append(i);
                            sb.append(" item-scoped custom params");
                            sb0Var.d(we5Var.a(str), we5Var.e(bundle), sb.toString());
                        }
                        i0(28, bundle);
                        bundle.remove(str4);
                        list2 = list;
                        i2 = i3;
                        z2 = true;
                    }
                    list2 = list;
                    i2 = i3;
                }
            }
            list2 = list;
        }
    }
}
