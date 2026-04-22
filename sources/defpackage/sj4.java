package defpackage;

import ads_mobile_sdk.dr0;
import android.content.Context;
import android.provider.Settings;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sj4 {
    public static String b(Context context) {
        String string;
        context.getClass();
        AtomicReference atomicReference = dr0.g;
        String str = (String) atomicReference.get();
        if (str != null) {
            return str;
        }
        String strC = "B3EEABB8EE11C2BE770B684D95219ECB";
        if (!n95.b() && (string = Settings.Secure.getString(context.getContentResolver(), "android_id")) != null && string.length() != 0) {
            strC = c(string);
        }
        atomicReference.set(strC);
        return (String) atomicReference.get();
    }

    public static String c(String str) {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                byte[] bytes = str.getBytes(e20.a);
                bytes.getClass();
                messageDigest.update(bytes);
                return String.format(Locale.US, "%032X", Arrays.copyOf(new Object[]{new BigInteger(1, messageDigest.digest())}, 1));
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static String d(String str, String str2) {
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str2);
        matcher.getClass();
        xg0 xg0Var = !matcher.find(0) ? null : new xg0(matcher, str2);
        if (xg0Var != null) {
            Collection collectionG = xg0Var.G();
            g0 g0Var = (g0) collectionG;
            if (g0Var.a() >= 2) {
                int iA = g0Var.a();
                for (int i = 1; i < iA; i++) {
                    c42 c42Var = (c42) collectionG;
                    if (!bs3.U((CharSequence) c42Var.get(i))) {
                        return (String) c42Var.get(i);
                    }
                }
            }
        }
        return null;
    }

    public static boolean e(Context context, String str) {
        context.getClass();
        return context.checkSelfPermission(str) == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r5, defpackage.q81 r7, defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.yq0
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.yq0 r0 = (ads_mobile_sdk.yq0) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.yq0 r0 = new ads_mobile_sdk.yq0
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r4 = r0.a
            int r8 = r0.c
            r1 = 0
            r2 = 1
            if (r8 == 0) goto L2e
            if (r8 != r2) goto L28
            defpackage.wx4.L(r4)     // Catch: defpackage.i04 -> L26
            goto L41
        L26:
            r4 = move-exception
            goto L47
        L28:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r1
        L2e:
            defpackage.wx4.L(r4)
            ads_mobile_sdk.zq0 r4 = new ads_mobile_sdk.zq0     // Catch: defpackage.i04 -> L26
            r4.<init>(r7, r1)     // Catch: defpackage.i04 -> L26
            r0.c = r2     // Catch: defpackage.i04 -> L26
            java.lang.Object r4 = defpackage.rd.z(r5, r4, r0)     // Catch: defpackage.i04 -> L26
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L41
            return r5
        L41:
            ads_mobile_sdk.op0 r5 = new ads_mobile_sdk.op0     // Catch: defpackage.i04 -> L26
            r5.<init>(r4)     // Catch: defpackage.i04 -> L26
            return r5
        L47:
            ads_mobile_sdk.pp0 r5 = new ads_mobile_sdk.pp0
            r5.<init>(r4, r2)
            ads_mobile_sdk.p23 r6 = ads_mobile_sdk.c33.a()
            ads_mobile_sdk.h32 r7 = r6.e()
            r8 = 0
            r7.m = r8
            r6.a(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj4.a(long, q81, ge0):java.lang.Object");
    }
}
