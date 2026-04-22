package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Log;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer.LenientTypeAdapterFactory;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vl5 {
    public static volatile dl2 a;
    public static final xm5 b = new xm5(29);
    public static final n9 c = new n9("NO_VALUE", 7);
    public static final ii4 d = new ii4(16);
    public static final Object e = new Object();
    public static boolean f;
    public static int g;

    public static boolean B(byte b2) {
        return b2 > -65;
    }

    public static ji0 C(Context context) {
        FileInputStream fileInputStreamOpenFileInput = context.openFileInput("current_custom_style");
        fileInputStreamOpenFileInput.getClass();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamOpenFileInput, e20.a), UserMetadata.MAX_INTERNAL_KEY_SIZE);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[UserMetadata.MAX_INTERNAL_KEY_SIZE];
            for (int i = bufferedReader.read(cArr); i >= 0; i = bufferedReader.read(cArr)) {
                stringWriter.write(cArr, 0, i);
            }
            String string = stringWriter.toString();
            string.getClass();
            bd1 bd1Var = new bd1();
            bd1Var.e.add(new LenientTypeAdapterFactory());
            ji0 ji0Var = (ji0) bd1Var.a().d(string, new a44(ji0.class));
            ji0Var.getClass();
            ji0Var.d(context, null);
            bufferedReader.close();
            return ji0Var;
        } finally {
        }
    }

    public static final mm F(InputStream inputStream) {
        Logger logger = th2.a;
        inputStream.getClass();
        return new mm(inputStream, new h04());
    }

    public static int G(int i) {
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return 0;
        }
        int i2 = 1;
        if (iQ != 1) {
            i2 = 2;
            if (iQ != 2) {
                i2 = 3;
                if (iQ != 3) {
                    i2 = 4;
                    if (iQ != 4) {
                        if (iQ == 5) {
                            return 5;
                        }
                        jd0.e(s82.C(i), " to int", "Could not convert ");
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public static String I(bo5 bo5Var) {
        StringBuilder sb = new StringBuilder(bo5Var.d());
        for (int i = 0; i < bo5Var.d(); i++) {
            byte b2 = bo5Var.b(i);
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static void J(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 9);
                sb.append("at index ");
                sb.append(i2);
                throw new NullPointerException(sb.toString());
            }
        }
    }

    public static final q70 a(Object obj) {
        q70 q70Var = new q70();
        q70Var.N(obj);
        return q70Var;
    }

    public static gp1 b() {
        return new gp1(null);
    }

    public static final uj3 c(int i, gx gxVar) {
        if (i < 0) {
            xw.o(pk4.k(i, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i <= 0 && gxVar != gx.a) {
            ms1.p(gxVar, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            return null;
        }
        if (i < 0) {
            i = Integer.MAX_VALUE;
        }
        return new uj3(0, i, gxVar);
    }

    public static /* synthetic */ uj3 d(int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return c(i, (i2 & 4) != 0 ? gx.a : gx.b);
    }

    public static final long e(int i, int i2) {
        if (i < 0 || i2 < 0) {
            nk1.a("start and end cannot be negative. [start: " + i + ", end: " + i2 + ']');
        }
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = ry3.c;
        return j;
    }

    public static void f(String str) {
        if (Log.isLoggable("InstallReferrerClient", 2)) {
            Log.v("InstallReferrerClient", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float g(defpackage.qs2 r6, boolean r7, defpackage.xf1[] r8, float r9) {
        /*
            int r0 = r8.length
            r1 = 2143289344(0x7fc00000, float:NaN)
            r2 = 0
            r3 = r2
        L5:
            if (r3 >= r0) goto L20
            r4 = r8[r3]
            float r4 = r6.b(r4)
            boolean r5 = java.lang.Float.isNaN(r1)
            if (r5 != 0) goto L1c
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 <= 0) goto L19
            r5 = 1
            goto L1a
        L19:
            r5 = r2
        L1a:
            if (r7 != r5) goto L1d
        L1c:
            r1 = r4
        L1d:
            int r3 = r3 + 1
            goto L5
        L20:
            boolean r6 = java.lang.Float.isNaN(r1)
            if (r6 == 0) goto L27
            return r9
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl5.g(qs2, boolean, xf1[], float):float");
    }

    public static final void h(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static void i(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ae0 j(byte[] r7) throws java.lang.Throwable {
        /*
            ae0 r0 = new ae0
            r0.<init>()
            if (r7 != 0) goto L8
            goto L55
        L8:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r7)
            r7 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4b
            int r7 = r2.readInt()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
        L17:
            if (r7 <= 0) goto L36
            java.lang.String r3 = r2.readUTF()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            boolean r4 = r2.readBoolean()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            zd0 r5 = new zd0     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            r5.<init>(r4, r3)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            java.util.HashSet r3 = r0.a     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            r3.add(r5)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34
            int r7 = r7 + (-1)
            goto L17
        L32:
            r7 = move-exception
            goto L56
        L34:
            r7 = move-exception
            goto L4f
        L36:
            r2.close()     // Catch: java.io.IOException -> L3a
            goto L3e
        L3a:
            r7 = move-exception
            r7.printStackTrace()
        L3e:
            r1.close()     // Catch: java.io.IOException -> L42
            goto L55
        L42:
            r7 = move-exception
            r7.printStackTrace()
            goto L55
        L47:
            r0 = move-exception
            r2 = r7
            r7 = r0
            goto L56
        L4b:
            r2 = move-exception
            r6 = r2
            r2 = r7
            r7 = r6
        L4f:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L3e
            goto L36
        L55:
            return r0
        L56:
            if (r2 == 0) goto L60
            r2.close()     // Catch: java.io.IOException -> L5c
            goto L60
        L5c:
            r0 = move-exception
            r0.printStackTrace()
        L60:
            r1.close()     // Catch: java.io.IOException -> L64
            goto L68
        L64:
            r0 = move-exception
            r0.printStackTrace()
        L68:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl5.j(byte[]):ae0");
    }

    public static final void k(ye0 ye0Var, CancellationException cancellationException) {
        ep1 ep1Var = (ep1) ye0Var.get(tx.y);
        if (ep1Var != null) {
            ep1Var.c(cancellationException);
        }
    }

    public static void l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ki4.q(str);
    }

    public static final long m(int i, long j) {
        int i2 = ry3.c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : e(i4, i);
    }

    public static final void n(ye0 ye0Var) {
        ep1 ep1Var = (ep1) ye0Var.get(tx.y);
        if (ep1Var != null && !ep1Var.b()) {
            throw ep1Var.q();
        }
    }

    public static final float o(float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f2)) & 8589934591L) / 3)) + 709952852);
        float f3 = fIntBitsToFloat - ((fIntBitsToFloat - (f2 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f3 - ((f3 - (f2 / (f3 * f3))) * 0.33333334f);
    }

    public static final i31 p(rj3 rj3Var, ye0 ye0Var, int i, gx gxVar) {
        return ((i == 0 || i == -3) && gxVar == gx.a) ? rj3Var : new o10(i, gxVar, ye0Var, rj3Var);
    }

    public static vd1 q(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        List listJ = cw0.a;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            xw.p("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            zz0.j("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        g30 g30VarN = g30.b.n(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            xw.p("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            zz0.j("tlsVersion == NONE");
            return null;
        }
        p04 p04VarW = rx.w(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        List listJ2 = peerCertificates != null ? k74.j(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listJ;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listJ = k74.j(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new vd1(p04VarW, g30VarN, listJ, new q(5, listJ2));
    }

    public static byte[] s(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo packageInfoC = jh4.a(context).c(64, str);
        Signature[] signatureArr = packageInfoC.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            int i = 0;
            while (true) {
                if (i >= 2) {
                    messageDigest = null;
                    break;
                }
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                } catch (NoSuchAlgorithmException unused) {
                }
                if (messageDigest != null) {
                    break;
                }
                i++;
            }
            if (messageDigest != null) {
                return messageDigest.digest(packageInfoC.signatures[0].toByteArray());
            }
        }
        return null;
    }

    public static Object t(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return r3.b(str, bundle);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (n5.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static int u(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        xw.l(pk4.l(i, "Could not convert ", " to BackoffPolicy"));
        return 0;
    }

    public static int v(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return 6;
        }
        xw.l(pk4.l(i, "Could not convert ", " to NetworkType"));
        return 0;
    }

    public static int w(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        xw.l(pk4.l(i, "Could not convert ", " to OutOfQuotaPolicy"));
        return 0;
    }

    public static int x(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        xw.l(pk4.l(i, "Could not convert ", " to State"));
        return 0;
    }

    public static final vp0 y(ep1 ep1Var, boolean z, hp1 hp1Var) {
        if (ep1Var instanceof lp1) {
            return ((lp1) ep1Var).J(z, hp1Var);
        }
        return ep1Var.h(hp1Var.k(), z, new jn1(1, hp1Var, hp1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 1));
    }

    public static final boolean z(AssertionError assertionError) {
        Logger logger = th2.a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? bs3.N(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean A();

    public abstract void D(boolean z);

    public abstract void E(boolean z);

    public abstract TransformationMethod H(TransformationMethod transformationMethod);

    public abstract InputFilter[] r(InputFilter[] inputFilterArr);
}
