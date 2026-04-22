package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.StrictMode;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Status;
import com.tombayley.volumepanel.R;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.net.IDN;
import java.net.InetAddress;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jw {
    public static final n9 b;
    public static final n9 c;
    public static final n9 d;
    public static final n9 e;
    public static final n9 f;
    public static String l;
    public static int m;
    public static Boolean n;
    public static final Object a = new Object();
    public static final wv0 g = new wv0(false);
    public static final wv0 h = new wv0(true);
    public static final int[] i = {R.attr.colorPrimary};
    public static final int[] j = {R.attr.colorPrimaryVariant};
    public static final ii4 k = new ii4(22);

    static {
        int i2 = 7;
        b = new n9("COMPLETING_ALREADY", i2);
        c = new n9("COMPLETING_WAITING_CHILDREN", i2);
        d = new n9("COMPLETING_RETRY", i2);
        e = new n9("TOO_LATE_TO_CANCEL", i2);
        f = new n9("SEALED", i2);
    }

    public static final String B(String str) {
        int i2;
        str.getClass();
        int i3 = 0;
        int i4 = -1;
        if (bs3.N(str, ":", false)) {
            InetAddress inetAddressM = (is3.K(str, "[", false) && is3.F(str, "]", false)) ? m(1, str, str.length() - 1) : m(0, str, str.length());
            if (inetAddressM != null) {
                byte[] address = inetAddressM.getAddress();
                if (address.length != 16) {
                    if (address.length == 4) {
                        return inetAddressM.getHostAddress();
                    }
                    xw.i(s82.o('\'', "Invalid IPv6 address: '", str));
                    return null;
                }
                int i5 = 0;
                int i6 = 0;
                while (i5 < address.length) {
                    int i7 = i5;
                    while (i7 < 16 && address[i7] == 0 && address[i7 + 1] == 0) {
                        i7 += 2;
                    }
                    int i8 = i7 - i5;
                    if (i8 > i6 && i8 >= 4) {
                        i4 = i5;
                        i6 = i8;
                    }
                    i5 = i7 + 2;
                }
                ex exVar = new ex();
                while (i3 < address.length) {
                    if (i3 == i4) {
                        exVar.X(58);
                        i3 += i6;
                        if (i3 == 16) {
                            exVar.X(58);
                        }
                    } else {
                        if (i3 > 0) {
                            exVar.X(58);
                        }
                        byte b2 = address[i3];
                        byte[] bArr = k74.a;
                        exVar.Z(((b2 & 255) << 8) | (address[i3 + 1] & 255));
                        i3 += 2;
                    }
                }
                return exVar.M();
            }
        } else {
            try {
                String ascii = IDN.toASCII(str);
                ascii.getClass();
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = ascii.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.length() != 0) {
                    int length = lowerCase.length();
                    for (0; i2 < length; i2 + 1) {
                        char cCharAt = lowerCase.charAt(i2);
                        i2 = (um1.g(cCharAt, 31) > 0 && um1.g(cCharAt, 127) < 0 && bs3.R(" #%/:?@[\\]", cCharAt, 0, 6) == -1) ? i2 + 1 : 0;
                    }
                    return lowerCase;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    public static final Object C(Object obj) {
        yj1 yj1Var;
        zj1 zj1Var = obj instanceof zj1 ? (zj1) obj : null;
        return (zj1Var == null || (yj1Var = zj1Var.a) == null) ? obj : yj1Var;
    }

    public static int D(int i2) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i2) * (-862048943)), 15)) * 461845907);
    }

    public static String E(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(F(objArr[i2]));
            i3 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i2 < length) {
            String str2 = " [";
            while (i2 < objArr.length) {
                sb.append(str2);
                sb.append(F(objArr[i2]));
                i2++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String F(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strQ = pk4.q(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strQ), (Throwable) e2);
            String name2 = e2.getClass().getName();
            StringBuilder sb = new StringBuilder(strQ.length() + 8 + name2.length() + 1);
            pk4.u(sb, "<", strQ, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }

    public static final void a(q90 q90Var, x92 x92Var) {
        int iHashCode = Long.hashCode(q90Var.S);
        x92 x92VarV = v(q90Var, x92Var);
        zr2 zr2VarH = q90Var.h();
        i90.a.getClass();
        yt1 yt1Var = h90.b;
        q90Var.P();
        if (q90Var.R) {
            q90Var.g(yt1Var);
        } else {
            q90Var.Z();
        }
        k85.D(q90Var, h90.e, ep3.a);
        k85.D(q90Var, h90.d, zr2VarH);
        k85.y(q90Var, h90.g);
        k85.D(q90Var, h90.c, x92VarV);
        k85.r(q90Var, Integer.valueOf(iHashCode), h90.f);
        q90Var.l(true);
    }

    public static final int b(Context context) {
        NetworkInfo activeNetworkInfo;
        context.getClass();
        if (!e(context, "android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService(ConnectivityManager.class)).getActiveNetworkInfo()) == null) {
            return -1;
        }
        return activeNetworkInfo.getDetailedState().ordinal();
    }

    public static final int c(Context context, NetworkCapabilities networkCapabilities) {
        context.getClass();
        if (!e(context, "android.permission.ACCESS_NETWORK_STATE") || networkCapabilities == null) {
            return -1;
        }
        if (networkCapabilities.hasTransport(3)) {
            return 9;
        }
        if (networkCapabilities.hasTransport(1)) {
            return 1;
        }
        return networkCapabilities.hasTransport(0) ? 0 : -1;
    }

    public static void d(Context context, FrameLayout frameLayout, String str) {
        DisplayMetrics displayMetrics;
        frameLayout.setClickable(false);
        frameLayout.setFocusable(false);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            bArrDecode.getClass();
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            frameLayout.setBackground(bitmapDrawable);
        } catch (IllegalArgumentException unused) {
        }
    }

    public static final boolean e(Context context, String str) {
        context.getClass();
        return context.checkSelfPermission(str) == 0;
    }

    public static final int f(Context context) {
        context.getClass();
        if (e(context, "android.permission.READ_PHONE_STATE") || (Build.VERSION.SDK_INT >= 33 && e(context, "android.permission.READ_BASIC_PHONE_STATE"))) {
            return ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getDataNetworkType();
        }
        return 0;
    }

    public static void g(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zz2.J, i2, i3);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                j(context, j, "Theme.MaterialComponents");
            }
        }
        j(context, i, "Theme.AppCompat");
    }

    public static final void h(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException("size=" + j2 + " offset=" + j3 + " byteCount=" + j4);
        }
    }

    public static void i(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zz2.J, i2, i3);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            for (int i4 : iArr2) {
                if (typedArrayObtainStyledAttributes2.getResourceId(i4, -1) == -1) {
                    typedArrayObtainStyledAttributes2.recycle();
                    break;
                }
            }
            typedArrayObtainStyledAttributes2.recycle();
            z = true;
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return;
        }
        xw.l("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    public static void j(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i2)) {
                typedArrayObtainStyledAttributes.recycle();
                xw.l(s82.q("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static o51 k(Context context) {
        ProviderInfo providerInfo;
        l51 l51Var;
        ApplicationInfo applicationInfo;
        int i2 = 23;
        uk5 rl0Var = Build.VERSION.SDK_INT >= 28 ? new rl0(i2) : new uk5(i2);
        PackageManager packageManager = context.getPackageManager();
        vl5.l(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            l51Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrG = rl0Var.g(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrG) {
                    arrayList.add(signature.toByteArray());
                }
                l51Var = new l51(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                l51Var = null;
            }
        }
        if (l51Var == null) {
            return null;
        }
        return new o51(new n51(context, l51Var));
    }

    public static hc3 l(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            hc3 hc3Var = new hc3();
            new LinkedHashMap();
            hc3Var.a = new jg(dw0.a);
            return hc3Var;
        }
        ClassLoader classLoader = hc3.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        f32 f32Var = new f32(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            f32Var.put(str, bundle.get(str));
        }
        f32 f32VarB = f32Var.b();
        hc3 hc3Var2 = new hc3();
        new LinkedHashMap();
        hc3Var2.a = new jg(f32VarB);
        return hc3Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00cb, code lost:
    
        if (r7 == 16) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00cd, code lost:
    
        if (r8 != (-1)) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d1, code lost:
    
        r0 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r0, r0);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e1, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:?, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.net.InetAddress m(int r17, java.lang.String r18, int r19) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw.m(int, java.lang.String, int):java.net.InetAddress");
    }

    public static kh n(Status status) {
        return status.h != null ? new n63(status) : new kh(status);
    }

    public static e72 o(String str) {
        str.getClass();
        Matcher matcher = e72.d.matcher(str);
        if (!matcher.lookingAt()) {
            xw.o(s82.o('\"', "No subtype found for: \"", str));
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = strGroup.toLowerCase(locale);
        lowerCase.getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        strGroup2.toLowerCase(locale).getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = e72.e.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (is3.K(strGroup4, "'", false) && is3.F(strGroup4, "'", false) && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new e72(str, lowerCase, (String[]) arrayList.toArray(new String[0]));
    }

    public static String q() throws Throwable {
        BufferedReader bufferedReader;
        if (l == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                l = Application.getProcessName();
            } else {
                int iMyPid = m;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    m = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        StringBuilder sb = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                        sb.append("/proc/");
                        sb.append(iMyPid);
                        sb.append("/cmdline");
                        String string = sb.toString();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(string));
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    } catch (IOException unused) {
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        String line = bufferedReader.readLine();
                        n95.j(line);
                        strTrim = line.trim();
                    } catch (IOException unused2) {
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        dk0.m(bufferedReader2);
                        throw th;
                    }
                    dk0.m(bufferedReader);
                }
                l = strTrim;
            }
        }
        return l;
    }

    public static final rz r(ee0 ee0Var) {
        rz rzVar;
        rz rzVar2;
        if (!(ee0Var instanceof kp0)) {
            return new rz(1, ee0Var);
        }
        kp0 kp0Var = (kp0) ee0Var;
        n9 n9Var = z34.b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kp0.h;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(kp0Var);
            rzVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(kp0Var, n9Var);
                rzVar2 = null;
                break;
            }
            if (obj instanceof rz) {
                while (!atomicReferenceFieldUpdater.compareAndSet(kp0Var, obj, n9Var)) {
                    if (atomicReferenceFieldUpdater.get(kp0Var) != obj) {
                        break;
                    }
                }
                rzVar2 = (rz) obj;
                break loop0;
            }
            if (obj != n9Var && !(obj instanceof Throwable)) {
                zz0.r(obj, "Inconsistent state ");
                return null;
            }
        }
        if (rzVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = rz.g;
            Object obj2 = atomicReferenceFieldUpdater2.get(rzVar2);
            if (!(obj2 instanceof u70) || ((u70) obj2).d == null) {
                rz.f.set(rzVar2, 536870911);
                atomicReferenceFieldUpdater2.set(rzVar2, g5.a);
                rzVar = rzVar2;
            } else {
                rzVar2.p();
            }
            if (rzVar != null) {
                return rzVar;
            }
        }
        return new rz(2, ee0Var);
    }

    public static final int u(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final x92 v(q90 q90Var, x92 x92Var) {
        q90Var.N(439770924);
        if (!x92Var.a(yc.n)) {
            q90Var.K(1219399079, null, 0, null);
            x92Var = (x92) x92Var.b(u92.a, new h0(3, q90Var));
            q90Var.l(false);
        }
        q90Var.l(false);
        return x92Var;
    }

    public static TypedArray w(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        g(context, attributeSet, i2, i3);
        i(context, attributeSet, iArr, i2, i3, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
    }

    public static bk1 x(String str) throws GeneralSecurityException {
        try {
            return bk1.x(new cq1(new ByteArrayInputStream(str.getBytes(cq1.b))));
        } catch (IOException unused) {
            ki4.s("Parse keyset failed");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void y(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.Object r0 = defpackage.jw.a
            monitor-enter(r0)
            java.lang.String r1 = ""
            boolean r1 = r6.equals(r1)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            java.lang.String r6 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r5.deleteFile(r6)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r5 = move-exception
            goto L60
        L14:
            java.lang.String r1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r2 = 0
            java.io.FileOutputStream r5 = r5.openFileOutput(r1, r2)     // Catch: java.lang.Throwable -> L12 java.io.FileNotFoundException -> L57
            org.xmlpull.v1.XmlSerializer r1 = android.util.Xml.newSerializer()     // Catch: java.lang.Throwable -> L12
            r2 = 0
            r1.setOutput(r5, r2)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "UTF-8"
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.startDocument(r3, r4)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "locales"
            r1.startTag(r2, r3)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "application_locales"
            r1.attribute(r2, r3, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r6 = "locales"
            r1.endTag(r2, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.endDocument()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r5 == 0) goto L4f
        L3e:
            r5.close()     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L4f
            goto L4f
        L42:
            r6 = move-exception
            goto L51
        L44:
            r6 = move-exception
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = "Storing App Locales : Failed to persist app-locales in storage "
            android.util.Log.w(r1, r2, r6)     // Catch: java.lang.Throwable -> L42
            if (r5 == 0) goto L4f
            goto L3e
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            goto L5f
        L51:
            if (r5 == 0) goto L56
            r5.close()     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L56
        L56:
            throw r6     // Catch: java.lang.Throwable -> L12
        L57:
            java.lang.String r5 = "AppLocalesStorageHelper"
            java.lang.String r6 = "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing "
            android.util.Log.w(r5, r6)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
        L5f:
            return
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw.y(android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r1 = r3.getAttributeValue(null, "application_locales");
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0046 A[EXC_TOP_SPLITTER, PHI: r1
      0x0046: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:29:0x0053, B:23:0x0044] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String z(android.content.Context r8) {
        /*
            java.lang.Object r0 = defpackage.jw.a
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch: java.lang.Throwable -> L4a java.io.FileNotFoundException -> L6a
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            int r4 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L18:
            int r5 = r3.next()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            r6 = 1
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 != r6) goto L2b
            int r7 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r7 <= r4) goto L44
            goto L2b
        L29:
            r8 = move-exception
            goto L64
        L2b:
            if (r5 == r6) goto L18
            r6 = 4
            if (r5 != r6) goto L31
            goto L18
        L31:
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r5 == 0) goto L18
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L44:
            if (r2 == 0) goto L56
        L46:
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L56
            goto L56
        L4a:
            r8 = move-exception
            goto L6c
        L4c:
            java.lang.String r3 = "AppLocalesStorageHelper"
            java.lang.String r4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r3, r4)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L56
            goto L46
        L56:
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L5d
            goto L62
        L5d:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch: java.lang.Throwable -> L4a
        L62:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L64:
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L69
        L69:
            throw r8     // Catch: java.lang.Throwable -> L4a
        L6a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L6c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw.z(android.content.Context):java.lang.String");
    }

    public abstract void A(pj3 pj3Var, float f2);

    public abstract Integer p();

    public abstract sp2 s();

    public abstract float t(pj3 pj3Var);
}
