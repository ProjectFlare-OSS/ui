package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xf5 extends ys5 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xf5(ut5 ut5Var, int i) {
        super(ut5Var);
        this.e = i;
    }

    public static final void B(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static final void C(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static final String D(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable E(uh5 uh5Var) {
        if (uh5Var.q()) {
            return uh5Var.r();
        }
        if (uh5Var.s()) {
            return Long.valueOf(uh5Var.t());
        }
        if (uh5Var.w()) {
            return Double.valueOf(uh5Var.x());
        }
        if (uh5Var.z() > 0) {
            return e0((zp5) uh5Var.y());
        }
        return null;
    }

    public static final void F(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                C(builder, str3, string, set);
            }
        }
    }

    public static final void G(StringBuilder sb, String str, xi5 xi5Var) {
        if (xi5Var == null) {
            return;
        }
        B(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (xi5Var.r() != 0) {
            B(4, sb);
            sb.append("results: ");
            int i = 0;
            for (Long l : xi5Var.q()) {
                int i2 = i + 1;
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i = i2;
            }
            sb.append('\n');
        }
        if (xi5Var.p() != 0) {
            B(4, sb);
            sb.append("status: ");
            int i3 = 0;
            for (Long l2 : xi5Var.o()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (xi5Var.t() != 0) {
            B(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i5 = 0;
            for (lh5 lh5Var : xi5Var.s()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(lh5Var.o() ? Integer.valueOf(lh5Var.p()) : null);
                sb.append(":");
                sb.append(lh5Var.q() ? Long.valueOf(lh5Var.r()) : null);
                i5 = i6;
            }
            sb.append("}\n");
        }
        if (xi5Var.v() != 0) {
            B(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i7 = 0;
            for (bj5 bj5Var : xi5Var.u()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(bj5Var.o() ? Integer.valueOf(bj5Var.p()) : null);
                sb.append(": [");
                Iterator it = bj5Var.q().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i10 = i9 + 1;
                    if (i9 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i9 = i10;
                }
                sb.append("]");
                i7 = i8;
            }
            sb.append("}\n");
        }
        B(3, sb);
        sb.append("}\n");
    }

    public static final void H(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        B(i + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static final void I(StringBuilder sb, int i, String str, vc5 vc5Var) {
        if (vc5Var == null) {
            return;
        }
        B(i, sb);
        sb.append(str);
        sb.append(" {\n");
        if (vc5Var.o()) {
            int iY = vc5Var.y();
            H(sb, i, "comparison_type", iY != 1 ? iY != 2 ? iY != 3 ? iY != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (vc5Var.p()) {
            H(sb, i, "match_as_float", Boolean.valueOf(vc5Var.q()));
        }
        if (vc5Var.r()) {
            H(sb, i, "comparison_value", vc5Var.s());
        }
        if (vc5Var.t()) {
            H(sb, i, "min_comparison_value", vc5Var.u());
        }
        if (vc5Var.v()) {
            H(sb, i, "max_comparison_value", vc5Var.w());
        }
        B(i, sb);
        sb.append("}\n");
    }

    private final void K() {
    }

    private final void L() {
    }

    private final void M() {
    }

    public static boolean V(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean W(xp5 xp5Var, int i) {
        if (i < xp5Var.size() * 64) {
            return ((1 << (i % 64)) & ((Long) xp5Var.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    public static ArrayList X(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static gp5 c0(gp5 gp5Var, byte[] bArr) throws dq5 {
        oo5 oo5VarK;
        oo5 oo5Var = oo5.a;
        if (oo5Var == null) {
            synchronized (oo5.class) {
                try {
                    oo5VarK = oo5.a;
                    if (oo5VarK == null) {
                        kr5 kr5Var = kr5.c;
                        oo5VarK = a74.K();
                        oo5.a = oo5VarK;
                    }
                } finally {
                }
            }
            oo5Var = oo5VarK;
        }
        if (oo5Var != null) {
            gp5Var.getClass();
            gp5Var.h(bArr, bArr.length, oo5Var);
            return gp5Var;
        }
        gp5Var.getClass();
        int length = bArr.length;
        oo5 oo5Var2 = oo5.a;
        kr5 kr5Var2 = kr5.c;
        gp5Var.h(bArr, length, oo5.b);
        return gp5Var;
    }

    public static int d0(String str, hi5 hi5Var) {
        for (int i = 0; i < ((li5) hi5Var.b).U1(); i++) {
            if (str.equals(((li5) hi5Var.b).V1(i).q())) {
                return i;
            }
        }
        return -1;
    }

    public static Bundle[] e0(zp5 zp5Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = zp5Var.iterator();
        while (it.hasNext()) {
            uh5 uh5Var = (uh5) it.next();
            if (uh5Var != null) {
                Bundle bundle = new Bundle();
                for (uh5 uh5Var2 : uh5Var.y()) {
                    if (uh5Var2.q()) {
                        bundle.putString(uh5Var2.p(), uh5Var2.r());
                    } else if (uh5Var2.s()) {
                        bundle.putLong(uh5Var2.p(), uh5Var2.t());
                    } else if (uh5Var2.w()) {
                        bundle.putDouble(uh5Var2.p(), uh5Var2.x());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static HashMap f0(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(f0((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(f0((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(f0((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static p55 t(p25 p25Var) {
        Object obj;
        Bundle bundleU = u(p25Var.c, true);
        String string = (!bundleU.containsKey("_o") || (obj = bundleU.get("_o")) == null) ? "app" : obj.toString();
        String strH = vk5.H(p25Var.a, sg0.h, sg0.j);
        if (strH == null) {
            strH = p25Var.a;
        }
        return new p55(strH, new n55(bundleU), string, p25Var.b);
    }

    public static Bundle u(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(u((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void v(nh5 nh5Var, String str, Long l) {
        List listI = nh5Var.i();
        int i = 0;
        while (true) {
            if (i >= listI.size()) {
                i = -1;
                break;
            } else if (str.equals(((uh5) listI.get(i)).p())) {
                break;
            } else {
                i++;
            }
        }
        th5 th5VarA = uh5.A();
        th5VarA.i(str);
        th5VarA.k(l.longValue());
        if (i < 0) {
            nh5Var.m(th5VarA);
        } else {
            nh5Var.c();
            ((oh5) nh5Var.b).z(i, (uh5) th5VarA.f());
        }
    }

    public static final Bundle w(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uh5 uh5Var = (uh5) it.next();
            String strP = uh5Var.p();
            if (uh5Var.w()) {
                bundle.putDouble(strP, uh5Var.x());
            } else if (uh5Var.u()) {
                bundle.putFloat(strP, uh5Var.v());
            } else if (uh5Var.q()) {
                bundle.putString(strP, uh5Var.r());
            } else if (uh5Var.s()) {
                bundle.putLong(strP, uh5Var.t());
            }
        }
        return bundle;
    }

    public static final uh5 x(String str, oh5 oh5Var) {
        for (uh5 uh5Var : oh5Var.o()) {
            if (uh5Var.p().equals(str)) {
                return uh5Var;
            }
        }
        return null;
    }

    public static final Serializable y(String str, oh5 oh5Var) {
        uh5 uh5VarX = x(str, oh5Var);
        if (uh5VarX == null) {
            return null;
        }
        return E(uh5VarX);
    }

    public void A(StringBuilder sb, int i, pc5 pc5Var) {
        String str;
        if (pc5Var == null) {
            return;
        }
        B(i, sb);
        sb.append("filter {\n");
        if (pc5Var.s()) {
            H(sb, i, "complement", Boolean.valueOf(pc5Var.t()));
        }
        if (pc5Var.u()) {
            H(sb, i, "param_name", ((ji5) this.b).j.b(pc5Var.v()));
        }
        if (pc5Var.o()) {
            int i2 = i + 1;
            ed5 ed5VarP = pc5Var.p();
            if (ed5VarP != null) {
                B(i2, sb);
                sb.append("string_filter {\n");
                if (ed5VarP.o()) {
                    switch (ed5VarP.w()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    H(sb, i2, "match_type", str);
                }
                if (ed5VarP.p()) {
                    H(sb, i2, "expression", ed5VarP.q());
                }
                if (ed5VarP.r()) {
                    H(sb, i2, "case_sensitive", Boolean.valueOf(ed5VarP.s()));
                }
                if (ed5VarP.u() > 0) {
                    B(i + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str2 : ed5VarP.t()) {
                        B(i + 3, sb);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                B(i2, sb);
                sb.append("}\n");
            }
        }
        if (pc5Var.q()) {
            I(sb, i + 1, "number_filter", pc5Var.r());
        }
        B(i, sb);
        sb.append("}\n");
    }

    public boolean J() {
        q();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((ji5) this.b).a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public void N(String str, bt5 bt5Var, gi5 gi5Var, nf5 nf5Var) {
        String str2;
        URL url;
        byte[] bArrA;
        ci5 ci5Var;
        Map map;
        String str3 = bt5Var.a;
        ji5 ji5Var = (ji5) this.b;
        p();
        q();
        try {
            url = new URI(str3).toURL();
            this.c.i0();
            bArrA = gi5Var.a();
            ci5Var = ji5Var.g;
            ji5.l(ci5Var);
            map = bt5Var.b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            str2 = str;
        }
        try {
            ci5Var.B(new tf5(this, str2, url, bArrA, map, nf5Var));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.d(if5.x(str2), str3, "Failed to parse URL. Not uploading MeasurementBatch. appId");
        }
    }

    public void O(kj5 kj5Var, Object obj) {
        n95.j(obj);
        kj5Var.c();
        ((lj5) kj5Var.b).D();
        kj5Var.c();
        ((lj5) kj5Var.b).F();
        kj5Var.c();
        ((lj5) kj5Var.b).H();
        if (obj instanceof String) {
            kj5Var.c();
            ((lj5) kj5Var.b).C((String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            kj5Var.c();
            ((lj5) kj5Var.b).E(jLongValue);
        } else if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            kj5Var.c();
            ((lj5) kj5Var.b).G(dDoubleValue);
        } else {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.g.c(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public void P(th5 th5Var, Object obj) {
        th5Var.c();
        ((uh5) th5Var.b).D();
        th5Var.c();
        ((uh5) th5Var.b).F();
        th5Var.c();
        ((uh5) th5Var.b).H();
        th5Var.c();
        ((uh5) th5Var.b).K();
        if (obj instanceof String) {
            th5Var.j((String) obj);
            return;
        }
        if (obj instanceof Long) {
            th5Var.k(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            th5Var.c();
            ((uh5) th5Var.b).G(dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.g.c(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                th5 th5VarA = uh5.A();
                for (String str : bundle.keySet()) {
                    th5 th5VarA2 = uh5.A();
                    th5VarA2.i(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        th5VarA2.k(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        th5VarA2.j((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        th5VarA2.c();
                        ((uh5) th5VarA2.b).G(dDoubleValue2);
                    }
                    th5VarA.c();
                    ((uh5) th5VarA.b).I((uh5) th5VarA2.f());
                }
                if (((uh5) th5VarA.b).z() > 0) {
                    arrayList.add((uh5) th5VarA.f());
                }
            }
        }
        th5Var.c();
        ((uh5) th5Var.b).J(arrayList);
    }

    public is5 Q(String str, hi5 hi5Var, nh5 nh5Var, String str2) {
        int iIndexOf;
        ov5.a();
        ji5 ji5Var = (ji5) this.b;
        u35 u35Var = ji5Var.d;
        if (!u35Var.z(str, nd5.P0)) {
            return null;
        }
        ji5Var.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String[] strArrSplit = u35Var.v(str, nd5.u0).split(",");
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                zz0.p(str3, "duplicate element: ");
                return null;
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        ut5 ut5Var = this.c;
        ct5 ct5Var = ut5Var.j;
        ph5 ph5Var = ut5Var.a;
        ph5 ph5Var2 = ct5Var.c.a;
        ut5.T(ph5Var2);
        String strC = ph5Var2.C(str);
        Uri.Builder builder = new Uri.Builder();
        u35 u35Var2 = ((ji5) ct5Var.b).d;
        builder.scheme(u35Var2.v(str, nd5.n0));
        if (TextUtils.isEmpty(strC)) {
            builder.authority(u35Var2.v(str, nd5.o0));
        } else {
            String strV = u35Var2.v(str, nd5.o0);
            StringBuilder sb = new StringBuilder(String.valueOf(strC).length() + 1 + String.valueOf(strV).length());
            sb.append(strC);
            sb.append(".");
            sb.append(strV);
            builder.authority(sb.toString());
        }
        builder.path(u35Var2.v(str, nd5.p0));
        C(builder, "gmp_app_id", ((li5) hi5Var.b).D(), setUnmodifiableSet);
        u35Var.u();
        C(builder, "gmp_version", String.valueOf(133005L), setUnmodifiableSet);
        String strX = ((li5) hi5Var.b).x();
        ld5 ld5Var = nd5.S0;
        if (u35Var.z(str, ld5Var)) {
            ut5.T(ph5Var);
            if (ph5Var.I(str)) {
                strX = "";
            }
        }
        C(builder, "app_instance_id", strX, setUnmodifiableSet);
        C(builder, "rdid", ((li5) hi5Var.b).u(), setUnmodifiableSet);
        C(builder, "bundle_id", hi5Var.q(), setUnmodifiableSet);
        String strO = nh5Var.o();
        String strH = vk5.H(strO, sg0.j, sg0.h);
        if (true != TextUtils.isEmpty(strH)) {
            strO = strH;
        }
        C(builder, "app_event_name", strO, setUnmodifiableSet);
        C(builder, "app_version", String.valueOf(((li5) hi5Var.b).J()), setUnmodifiableSet);
        String strH2 = ((li5) hi5Var.b).h2();
        if (u35Var.z(str, ld5Var)) {
            ut5.T(ph5Var);
            if (ph5Var.H(str) && !TextUtils.isEmpty(strH2) && (iIndexOf = strH2.indexOf(".")) != -1) {
                strH2 = strH2.substring(0, iIndexOf);
            }
        }
        C(builder, "os_version", strH2, setUnmodifiableSet);
        C(builder, "timestamp", String.valueOf(nh5Var.q()), setUnmodifiableSet);
        if (((li5) hi5Var.b).w()) {
            C(builder, "lat", "1", setUnmodifiableSet);
        }
        C(builder, "privacy_sandbox_version", String.valueOf(((li5) hi5Var.b).F0()), setUnmodifiableSet);
        C(builder, "trigger_uri_source", "1", setUnmodifiableSet);
        C(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
        C(builder, "request_uuid", str2, setUnmodifiableSet);
        List<uh5> listI = nh5Var.i();
        Bundle bundle = new Bundle();
        for (uh5 uh5Var : listI) {
            String strP = uh5Var.p();
            if (uh5Var.w()) {
                bundle.putString(strP, String.valueOf(uh5Var.x()));
            } else if (uh5Var.u()) {
                bundle.putString(strP, String.valueOf(uh5Var.v()));
            } else if (uh5Var.q()) {
                bundle.putString(strP, uh5Var.r());
            } else if (uh5Var.s()) {
                bundle.putString(strP, String.valueOf(uh5Var.t()));
            }
        }
        F(builder, u35Var.v(str, nd5.t0).split("\\|"), bundle, setUnmodifiableSet);
        List<lj5> listUnmodifiableList = Collections.unmodifiableList(((li5) hi5Var.b).T1());
        Bundle bundle2 = new Bundle();
        for (lj5 lj5Var : listUnmodifiableList) {
            String strQ = lj5Var.q();
            if (lj5Var.x()) {
                bundle2.putString(strQ, String.valueOf(lj5Var.y()));
            } else if (lj5Var.v()) {
                bundle2.putString(strQ, String.valueOf(lj5Var.w()));
            } else if (lj5Var.r()) {
                bundle2.putString(strQ, lj5Var.s());
            } else if (lj5Var.t()) {
                bundle2.putString(strQ, String.valueOf(lj5Var.u()));
            }
        }
        F(builder, u35Var.v(str, nd5.s0).split("\\|"), bundle2, setUnmodifiableSet);
        C(builder, "dma", true != ((li5) hi5Var.b).C0() ? "0" : "1", setUnmodifiableSet);
        if (!((li5) hi5Var.b).E0().isEmpty()) {
            C(builder, "dma_cps", ((li5) hi5Var.b).E0(), setUnmodifiableSet);
        }
        if (((li5) hi5Var.b).K0()) {
            dg5 dg5VarL0 = ((li5) hi5Var.b).L0();
            if (!dg5VarL0.y().isEmpty()) {
                C(builder, "dl_gclid", dg5VarL0.y(), setUnmodifiableSet);
            }
            if (!dg5VarL0.A().isEmpty()) {
                C(builder, "dl_gbraid", dg5VarL0.A(), setUnmodifiableSet);
            }
            if (!dg5VarL0.C().isEmpty()) {
                C(builder, "dl_gs", dg5VarL0.C(), setUnmodifiableSet);
            }
            if (dg5VarL0.E() > 0) {
                C(builder, "dl_ss_ts", String.valueOf(dg5VarL0.E()), setUnmodifiableSet);
            }
            if (!dg5VarL0.G().isEmpty()) {
                C(builder, "mr_gclid", dg5VarL0.G(), setUnmodifiableSet);
            }
            if (!dg5VarL0.I().isEmpty()) {
                C(builder, "mr_gbraid", dg5VarL0.I(), setUnmodifiableSet);
            }
            if (!dg5VarL0.K().isEmpty()) {
                C(builder, "mr_gs", dg5VarL0.K(), setUnmodifiableSet);
            }
            if (dg5VarL0.M() > 0) {
                C(builder, "mr_click_ts", String.valueOf(dg5VarL0.M()), setUnmodifiableSet);
            }
        }
        return new is5(1, jCurrentTimeMillis, builder.build().toString());
    }

    public oh5 R(i55 i55Var) {
        nh5 nh5VarY = oh5.y();
        long j = i55Var.e;
        nh5VarY.c();
        ((oh5) nh5VarY.b).G(j);
        n55 n55Var = i55Var.f;
        Objects.requireNonNull(n55Var);
        Bundle bundle = n55Var.f;
        for (String str : bundle.keySet()) {
            th5 th5VarA = uh5.A();
            th5VarA.i(str);
            Object obj = bundle.get(str);
            n95.j(obj);
            P(th5VarA, obj);
            nh5VarY.m(th5VarA);
        }
        String str2 = i55Var.c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            th5 th5VarA2 = uh5.A();
            th5VarA2.i("_o");
            th5VarA2.j(str2);
            nh5VarY.l((uh5) th5VarA2.f());
        }
        return (oh5) nh5VarY.f();
    }

    public String S(gi5 gi5Var) {
        kg5 kg5VarH0;
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (gi5Var.t()) {
            H(sb, 0, "upload_subdomain", gi5Var.u());
        }
        if (gi5Var.r()) {
            H(sb, 0, "sgtm_join_id", gi5Var.s());
        }
        for (li5 li5Var : gi5Var.o()) {
            if (li5Var != null) {
                B(1, sb);
                sb.append("bundle {\n");
                if (li5Var.O()) {
                    H(sb, 1, "protocol_version", Integer.valueOf(li5Var.O0()));
                }
                ji5 ji5Var = (ji5) this.b;
                u35 u35Var = ji5Var.d;
                we5 we5Var = ji5Var.j;
                if (u35Var.z(li5Var.o(), nd5.M0) && li5Var.u0()) {
                    H(sb, 1, "session_stitching_token", li5Var.v0());
                }
                H(sb, 1, "platform", li5Var.g2());
                if (li5Var.q()) {
                    H(sb, 1, "gmp_version", Long.valueOf(li5Var.r()));
                }
                if (li5Var.s()) {
                    H(sb, 1, "uploading_gmp_version", Long.valueOf(li5Var.t()));
                }
                if (li5Var.q0()) {
                    H(sb, 1, "dynamite_version", Long.valueOf(li5Var.r0()));
                }
                if (li5Var.K()) {
                    H(sb, 1, "config_version", Long.valueOf(li5Var.L()));
                }
                H(sb, 1, "gmp_app_id", li5Var.D());
                H(sb, 1, "app_id", li5Var.o());
                H(sb, 1, "app_version", li5Var.p());
                if (li5Var.I()) {
                    H(sb, 1, "app_version_major", Integer.valueOf(li5Var.J()));
                }
                H(sb, 1, "firebase_instance_id", li5Var.H());
                if (li5Var.y()) {
                    H(sb, 1, "dev_cert_hash", Long.valueOf(li5Var.z()));
                }
                H(sb, 1, "app_store", li5Var.m2());
                if (li5Var.W1()) {
                    H(sb, 1, "upload_timestamp_millis", Long.valueOf(li5Var.X1()));
                }
                if (li5Var.Y1()) {
                    H(sb, 1, "start_timestamp_millis", Long.valueOf(li5Var.Z1()));
                }
                if (li5Var.a2()) {
                    H(sb, 1, "end_timestamp_millis", Long.valueOf(li5Var.b2()));
                }
                if (li5Var.c2()) {
                    H(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(li5Var.d2()));
                }
                if (li5Var.e2()) {
                    H(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(li5Var.f2()));
                }
                H(sb, 1, "app_instance_id", li5Var.x());
                H(sb, 1, "resettable_device_id", li5Var.u());
                H(sb, 1, "ds_id", li5Var.N());
                if (li5Var.v()) {
                    H(sb, 1, "limited_ad_tracking", Boolean.valueOf(li5Var.w()));
                }
                H(sb, 1, "os_version", li5Var.h2());
                H(sb, 1, "device_model", li5Var.i2());
                H(sb, 1, "user_default_language", li5Var.j2());
                if (li5Var.k2()) {
                    H(sb, 1, "time_zone_offset_minutes", Integer.valueOf(li5Var.l2()));
                }
                if (li5Var.A()) {
                    H(sb, 1, "bundle_sequential_index", Integer.valueOf(li5Var.B()));
                }
                if (li5Var.I0()) {
                    H(sb, 1, "delivery_index", Integer.valueOf(li5Var.J0()));
                }
                if (li5Var.E()) {
                    H(sb, 1, "service_upload", Boolean.valueOf(li5Var.F()));
                }
                H(sb, 1, "health_monitor", li5Var.C());
                if (li5Var.o0()) {
                    H(sb, 1, "retry_counter", Integer.valueOf(li5Var.p0()));
                }
                if (li5Var.s0()) {
                    H(sb, 1, "consent_signals", li5Var.t0());
                }
                if (li5Var.B0()) {
                    H(sb, 1, "is_dma_region", Boolean.valueOf(li5Var.C0()));
                }
                if (li5Var.D0()) {
                    H(sb, 1, "core_platform_services", li5Var.E0());
                }
                if (li5Var.z0()) {
                    H(sb, 1, "consent_diagnostics", li5Var.A0());
                }
                if (li5Var.w0()) {
                    H(sb, 1, "target_os_version", Long.valueOf(li5Var.x0()));
                }
                ov5.a();
                if (ji5Var.d.z(li5Var.o(), nd5.P0)) {
                    H(sb, 1, "ad_services_version", Integer.valueOf(li5Var.F0()));
                    if (li5Var.G0() && (kg5VarH0 = li5Var.H0()) != null) {
                        B(2, sb);
                        sb.append("attribution_eligibility_status {\n");
                        H(sb, 2, "eligible", Boolean.valueOf(kg5VarH0.o()));
                        H(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(kg5VarH0.p()));
                        H(sb, 2, "pre_r", Boolean.valueOf(kg5VarH0.q()));
                        H(sb, 2, "r_extensions_too_old", Boolean.valueOf(kg5VarH0.r()));
                        H(sb, 2, "adservices_extension_too_old", Boolean.valueOf(kg5VarH0.s()));
                        H(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(kg5VarH0.t()));
                        H(sb, 2, "measurement_manager_disabled", Boolean.valueOf(kg5VarH0.u()));
                        B(2, sb);
                        sb.append("}\n");
                    }
                }
                if (li5Var.K0()) {
                    dg5 dg5VarL0 = li5Var.L0();
                    B(2, sb);
                    sb.append("ad_campaign_info {\n");
                    if (dg5VarL0.x()) {
                        H(sb, 2, "deep_link_gclid", dg5VarL0.y());
                    }
                    if (dg5VarL0.z()) {
                        H(sb, 2, "deep_link_gbraid", dg5VarL0.A());
                    }
                    if (dg5VarL0.B()) {
                        H(sb, 2, "deep_link_gad_source", dg5VarL0.C());
                    }
                    if (dg5VarL0.D()) {
                        H(sb, 2, "deep_link_session_millis", Long.valueOf(dg5VarL0.E()));
                    }
                    if (dg5VarL0.F()) {
                        H(sb, 2, "market_referrer_gclid", dg5VarL0.G());
                    }
                    if (dg5VarL0.H()) {
                        H(sb, 2, "market_referrer_gbraid", dg5VarL0.I());
                    }
                    if (dg5VarL0.J()) {
                        H(sb, 2, "market_referrer_gad_source", dg5VarL0.K());
                    }
                    if (dg5VarL0.L()) {
                        H(sb, 2, "market_referrer_click_millis", Long.valueOf(dg5VarL0.M()));
                    }
                    B(2, sb);
                    sb.append("}\n");
                }
                if (li5Var.P()) {
                    H(sb, 1, "batching_timestamp_millis", Long.valueOf(li5Var.Q()));
                }
                if (li5Var.M0()) {
                    jj5 jj5VarN0 = li5Var.N0();
                    B(2, sb);
                    sb.append("sgtm_diagnostics {\n");
                    int iS = jj5VarN0.s();
                    H(sb, 2, "upload_type", iS != 1 ? iS != 2 ? iS != 3 ? iS != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD" : "SDK_CLIENT_UPLOAD" : "GA_UPLOAD" : "UPLOAD_TYPE_UNKNOWN");
                    H(sb, 2, "client_upload_eligibility", pk4.B(jj5VarN0.o()));
                    int iT = jj5VarN0.t();
                    H(sb, 2, "service_upload_eligibility", iT != 1 ? iT != 2 ? iT != 3 ? iT != 4 ? iT != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO" : "MISSING_SGTM_SETTINGS" : "NOT_IN_ROLLOUT" : "SERVICE_UPLOAD_ELIGIBLE" : "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN");
                    B(2, sb);
                    sb.append("}\n");
                }
                if (li5Var.R()) {
                    hh5 hh5VarS = li5Var.S();
                    B(2, sb);
                    sb.append("consent_info_extra {\n");
                    for (dh5 dh5Var : hh5VarS.o()) {
                        B(3, sb);
                        sb.append("limited_data_modes {\n");
                        int iP = dh5Var.p();
                        H(sb, 3, "type", iP != 1 ? iP != 2 ? iP != 3 ? iP != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA" : "ANALYTICS_STORAGE" : "AD_STORAGE" : "CONSENT_TYPE_UNSPECIFIED");
                        int iQ = dh5Var.q();
                        H(sb, 3, "mode", iQ != 1 ? iQ != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        B(3, sb);
                        sb.append("}\n");
                    }
                    B(2, sb);
                    sb.append("}\n");
                }
                zp5<lj5> zp5VarT1 = li5Var.T1();
                if (zp5VarT1 != null) {
                    for (lj5 lj5Var : zp5VarT1) {
                        if (lj5Var != null) {
                            B(2, sb);
                            sb.append("user_property {\n");
                            H(sb, 2, "set_timestamp_millis", lj5Var.o() ? Long.valueOf(lj5Var.p()) : null);
                            H(sb, 2, "name", we5Var.c(lj5Var.q()));
                            H(sb, 2, "string_value", lj5Var.s());
                            H(sb, 2, "int_value", lj5Var.t() ? Long.valueOf(lj5Var.u()) : null);
                            H(sb, 2, "double_value", lj5Var.x() ? Double.valueOf(lj5Var.y()) : null);
                            B(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                zp5<qg5> zp5VarG = li5Var.G();
                if (zp5VarG != null) {
                    for (qg5 qg5Var : zp5VarG) {
                        if (qg5Var != null) {
                            B(2, sb);
                            sb.append("audience_membership {\n");
                            if (qg5Var.o()) {
                                H(sb, 2, "audience_id", Integer.valueOf(qg5Var.p()));
                            }
                            if (qg5Var.t()) {
                                H(sb, 2, "new_audience", Boolean.valueOf(qg5Var.u()));
                            }
                            G(sb, "current_data", qg5Var.q());
                            if (qg5Var.r()) {
                                G(sb, "previous_data", qg5Var.s());
                            }
                            B(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                List<oh5> listO1 = li5Var.O1();
                if (listO1 != null) {
                    for (oh5 oh5Var : listO1) {
                        if (oh5Var != null) {
                            B(2, sb);
                            sb.append("event {\n");
                            H(sb, 2, "name", we5Var.a(oh5Var.r()));
                            if (oh5Var.s()) {
                                H(sb, 2, "timestamp_millis", Long.valueOf(oh5Var.t()));
                            }
                            if (oh5Var.u()) {
                                H(sb, 2, "previous_timestamp_millis", Long.valueOf(oh5Var.v()));
                            }
                            if (oh5Var.w()) {
                                H(sb, 2, "count", Integer.valueOf(oh5Var.x()));
                            }
                            if (oh5Var.p() != 0) {
                                z(sb, 2, (zp5) oh5Var.o());
                            }
                            B(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                B(1, sb);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }

    public String T(ad5 ad5Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (ad5Var.o()) {
            H(sb, 0, "filter_id", Integer.valueOf(ad5Var.p()));
        }
        H(sb, 0, "property_name", ((ji5) this.b).j.c(ad5Var.q()));
        String strD = D(ad5Var.s(), ad5Var.t(), ad5Var.v());
        if (!strD.isEmpty()) {
            H(sb, 0, "filter_type", strD);
        }
        A(sb, 1, ad5Var.r());
        sb.append("}\n");
        return sb.toString();
    }

    public Parcelable U(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
            } catch (ac3 unused) {
                if5 if5Var = ((ji5) this.b).f;
                ji5.l(if5Var);
                if5Var.g.b("Failed to load parcelable from buffer");
            }
            return parcelable;
        } finally {
            parcelObtain.recycle();
        }
    }

    public List Y(xp5 xp5Var, List list) {
        int i;
        ji5 ji5Var = (ji5) this.b;
        ArrayList arrayList = new ArrayList(xp5Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.j.c(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    if5 if5Var2 = ji5Var.f;
                    ji5.l(if5Var2);
                    if5Var2.j.d(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    public boolean Z(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        ((ji5) this.b).k.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    public long a0(byte[] bArr) {
        n95.j(bArr);
        ji5 ji5Var = (ji5) this.b;
        iu5 iu5Var = ji5Var.i;
        ji5.j(iu5Var);
        iu5Var.p();
        MessageDigest messageDigestG = iu5.G();
        if (messageDigestG != null) {
            return iu5.H(messageDigestG.digest(bArr));
        }
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        if5Var.g.b("Failed to get MD5");
        return 0L;
    }

    public byte[] b0(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.g.c(e, "Failed to gzip content");
            throw e;
        }
    }

    @Override // defpackage.ys5
    public final void s() {
        int i = this.e;
    }

    public void z(StringBuilder sb, int i, zp5 zp5Var) {
        if (zp5Var == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = zp5Var.iterator();
        while (it.hasNext()) {
            uh5 uh5Var = (uh5) it.next();
            if (uh5Var != null) {
                B(i2, sb);
                sb.append("param {\n");
                H(sb, i2, "name", uh5Var.o() ? ((ji5) this.b).j.b(uh5Var.p()) : null);
                H(sb, i2, "string_value", uh5Var.q() ? uh5Var.r() : null);
                H(sb, i2, "int_value", uh5Var.s() ? Long.valueOf(uh5Var.t()) : null);
                H(sb, i2, "double_value", uh5Var.w() ? Double.valueOf(uh5Var.x()) : null);
                if (uh5Var.z() > 0) {
                    z(sb, i2, (zp5) uh5Var.y());
                }
                B(i2, sb);
                sb.append("}\n");
            }
        }
    }
}
