package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u11 implements wy0, pi1, uf2, so2, rr2, ht2, rw2, ke3, mk3 {
    public static volatile u11 b;
    public static u11 c;
    public final /* synthetic */ int a;

    public u11(sw2 sw2Var, m51 m51Var) {
        this.a = 18;
    }

    public static final void h(View view, boolean z) {
        int i = PanelOneUi3.c0;
        float f = 1.1f;
        float f2 = 1.0f;
        if (z) {
            f2 = 1.1f;
            f = 1.0f;
        } else if (z) {
            ki4.a();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new bz0(1));
        valueAnimatorOfFloat.addUpdateListener(new wm2(view, 2));
        valueAnimatorOfFloat.start();
    }

    public static final String i(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b2 = bArr2[i10][i11];
                    byte[] bArr4 = k74.a;
                    int i13 = b2 & 255;
                    z = z2;
                    i3 = i13;
                }
                byte b3 = bArr[i7 + i12];
                byte[] bArr5 = k74.a;
                i4 = i3 - (b3 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    int length3 = bArr2.length;
                    for (int i15 = i10 + 1; i15 < length3; i15++) {
                        length2 += bArr2[i15].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            Charset charset = StandardCharsets.UTF_8;
                            charset.getClass();
                            return new String(bArr, i7, i9, charset);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006e -> B:27:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(java.io.FileOutputStream r11, defpackage.ge0 r12) throws java.lang.Throwable {
        /*
            boolean r0 = r12 instanceof defpackage.va2
            if (r0 == 0) goto L13
            r0 = r12
            va2 r0 = (defpackage.va2) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            va2 r0 = new va2
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.v
            int r1 = r0.w
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L2a
            long r3 = r0.u
            java.io.FileOutputStream r11 = r0.t
            defpackage.wx4.L(r12)
            r12 = r0
            goto L72
        L2a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r11)
            r11 = 0
            return r11
        L31:
            defpackage.wx4.L(r12)
            r3 = 10
            r12 = r0
        L37:
            r0 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L77
            java.nio.channels.FileChannel r5 = r11.getChannel()     // Catch: java.io.IOException -> L52
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            r6 = 0
            java.nio.channels.FileLock r0 = r5.lock(r6, r8, r10)     // Catch: java.io.IOException -> L52
            r0.getClass()     // Catch: java.io.IOException -> L52
            goto L8a
        L52:
            r0 = move-exception
            java.lang.String r1 = r0.getMessage()
            if (r1 == 0) goto L76
            java.lang.String r5 = "Resource deadlock would occur"
            r6 = 0
            boolean r1 = defpackage.bs3.N(r1, r5, r6)
            if (r1 != r2) goto L76
            r12.t = r11
            r12.u = r3
            r12.w = r2
            java.lang.Object r0 = defpackage.rx.s(r3, r12)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L72
            r0 = r1
            goto L8a
        L72:
            r0 = 2
            long r3 = r3 * r0
            goto L37
        L76:
            throw r0
        L77:
            java.nio.channels.FileChannel r5 = r11.getChannel()
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            r6 = 0
            java.nio.channels.FileLock r0 = r5.lock(r6, r8, r10)
            r0.getClass()
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u11.k(java.io.FileOutputStream, ge0):java.lang.Object");
    }

    public static String l(int i, int i2, int i3, String str, String str2) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
            int i6 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || bs3.O(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !r(iCharCount, str, length)))) || (iCodePointAt == 43 && z3)))) {
                ex exVar = new ex();
                exVar.c0(i4, str, iCharCount);
                ex exVar2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            exVar.d0(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < i6 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z4) || bs3.O(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !r(iCharCount, str, length)))))) {
                            if (exVar2 == null) {
                                exVar2 = new ex();
                            }
                            exVar2.e0(iCodePointAt2);
                            while (!exVar2.n()) {
                                byte b2 = exVar2.readByte();
                                exVar.X(37);
                                char[] cArr = ih1.k;
                                exVar.X(cArr[((b2 & 255) >> 4) & 15]);
                                exVar.X(cArr[b2 & 15]);
                            }
                        } else {
                            exVar.e0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
                    i6 = 32;
                }
                return exVar.M();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static lq2 o(float f, float f2, float f3, int i) {
        float f4 = (i & 8) != 0 ? 0.0f : 0.08f;
        float f5 = (i & 16) != 0 ? 0.002f : 0.0015f;
        float f6 = (i & 32) != 0 ? 0.002f : 0.0015f;
        float f7 = (i & 64) == 0 ? 0.003f : 0.002f;
        float f8 = (i & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) != 0 ? 1.5f : 2.5f;
        float f9 = (i & 256) != 0 ? 3.0f : 4.5f;
        float f10 = (i & 512) != 0 ? 0.025f : 0.03f;
        float f11 = (i & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 ? 0.05f : 0.06f;
        d2 d2Var = z03.a;
        return new lq2(f2, (d2Var.e() * f4) + f3, (0.001f * f) + ((d2Var.e() - 0.5f) * f7), -((d2Var.e() * f6) + f5), nm4.d(f9, f8, d2Var.e(), f8), nm4.d(f11, f10, d2Var.e(), f10), nq2.c);
    }

    public static int p(int i) {
        int iB = x60.c(i) > 0.2d ? x60.b(i, 0.85f, -16777216) : x60.b(i, 0.85f, -1);
        return Build.VERSION.SDK_INT >= 26 ? Color.argb(1.0f, Color.red(iB) / 255.0f, Color.green(iB) / 255.0f, Color.blue(iB) / 255.0f) : Color.argb(255, Color.red(iB), Color.green(iB), Color.blue(iB));
    }

    public static boolean r(int i, String str, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && k74.p(str.charAt(i + 1)) != -1 && k74.p(str.charAt(i3)) != -1;
    }

    public static String s(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                ex exVar = new ex();
                exVar.c0(i, str, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iP = k74.p(str.charAt(iCharCount + 1));
                        int iP2 = k74.p(str.charAt(i4));
                        if (iP == -1 || iP2 == -1) {
                            exVar.e0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            exVar.X((iP << 4) + iP2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        exVar.X(32);
                        iCharCount++;
                    } else {
                        exVar.e0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return exVar.M();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static ArrayList t(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iR = bs3.R(str, '&', i, 4);
            if (iR == -1) {
                iR = str.length();
            }
            int iR2 = bs3.R(str, '=', i, 4);
            if (iR2 == -1 || iR2 > iR) {
                arrayList.add(str.substring(i, iR));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iR2));
                arrayList.add(str.substring(iR2 + 1, iR));
            }
            i = iR + 1;
        }
        return arrayList;
    }

    @Override // defpackage.mk3
    public i31 a(cu3 cu3Var) {
        return new kt(4, new i5(cu3Var, null, 28));
    }

    @Override // defpackage.uf2
    public boolean b(w92 w92Var) {
        return false;
    }

    @Override // defpackage.ht2
    public Typeface c(d61 d61Var, int i) {
        if (i == 0 && um1.d(d61Var, d61.c)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(Typeface.DEFAULT, d61Var.a, i == 1);
    }

    @Override // defpackage.uf2
    public int d() {
        return 8;
    }

    @Override // defpackage.pi1
    public int[] e(sh1 sh1Var) {
        switch (this.a) {
            case 3:
                return new int[]{sh1Var.h(100), sh1Var.s()};
            case 4:
                return new int[]{sh1Var.t(100)};
            default:
                return new int[]{sh1Var.r(100)};
        }
    }

    @Override // defpackage.so2
    public void f(View view) {
        view.getClass();
        int i = PanelIOS.n0;
        m51.b(view, true);
    }

    @Override // defpackage.uf2
    public void g(du1 du1Var, long j, hf1 hf1Var, int i, boolean z) {
        eo eoVar = du1Var.F;
        yf2 yf2Var = (yf2) eoVar.e;
        t73 t73Var = yf2.M;
        ((yf2) eoVar.e).E0(yf2.P, yf2Var.w0(j), hf1Var, 1, z);
    }

    @Override // defpackage.zy2
    public Object get() {
        return s74.a;
    }

    @Override // defpackage.rr2
    public boolean j() {
        return q7.h != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r7 == r5) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [g11] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(defpackage.g11 r8, defpackage.ge0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.kl1
            if (r0 == 0) goto L13
            r0 = r9
            kl1 r0 = (defpackage.kl1) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            kl1 r0 = new kl1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.u
            int r9 = r0.w
            java.lang.String r1 = "FirebaseSessions"
            r2 = 2
            r3 = 1
            java.lang.String r4 = ""
            lf0 r5 = defpackage.lf0.a
            if (r9 == 0) goto L46
            if (r9 == r3) goto L3c
            if (r9 != r2) goto L35
            java.lang.Object r8 = r0.t
            java.lang.String r8 = (java.lang.String) r8
            defpackage.wx4.L(r7)     // Catch: java.lang.Exception -> L32
            goto L88
        L32:
            r7 = move-exception
            goto L8f
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            r7 = 0
            return r7
        L3c:
            java.lang.Object r8 = r0.t
            g11 r8 = (defpackage.g11) r8
            defpackage.wx4.L(r7)     // Catch: java.lang.Exception -> L44
            goto L61
        L44:
            r7 = move-exception
            goto L6d
        L46:
            defpackage.wx4.L(r7)
            r7 = r8
            f11 r7 = (defpackage.f11) r7     // Catch: java.lang.Exception -> L44
            ey5 r8 = r7.e()     // Catch: java.lang.Exception -> L44
            r8.getClass()     // Catch: java.lang.Exception -> L69
            r0.t = r7     // Catch: java.lang.Exception -> L69
            r0.w = r3     // Catch: java.lang.Exception -> L69
            java.lang.Object r8 = defpackage.y25.h(r8, r0)     // Catch: java.lang.Exception -> L69
            if (r8 != r5) goto L5e
            goto L87
        L5e:
            r6 = r8
            r8 = r7
            r7 = r6
        L61:
            mo r7 = (defpackage.mo) r7     // Catch: java.lang.Exception -> L44
            java.lang.String r7 = r7.a     // Catch: java.lang.Exception -> L44
            r6 = r8
            r8 = r7
            r7 = r6
            goto L74
        L69:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L6d:
            java.lang.String r9 = "Error getting authentication token."
            android.util.Log.w(r1, r9, r7)
            r7 = r8
            r8 = r4
        L74:
            f11 r7 = (defpackage.f11) r7     // Catch: java.lang.Exception -> L32
            ey5 r7 = r7.c()     // Catch: java.lang.Exception -> L32
            r7.getClass()     // Catch: java.lang.Exception -> L32
            r0.t = r8     // Catch: java.lang.Exception -> L32
            r0.w = r2     // Catch: java.lang.Exception -> L32
            java.lang.Object r7 = defpackage.y25.h(r7, r0)     // Catch: java.lang.Exception -> L32
            if (r7 != r5) goto L88
        L87:
            return r5
        L88:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L32
            if (r7 != 0) goto L8d
            goto L94
        L8d:
            r4 = r7
            goto L94
        L8f:
            java.lang.String r9 = "Error getting Firebase installation id ."
            android.util.Log.w(r1, r9, r7)
        L94:
            ll1 r7 = new ll1
            r7.<init>(r4, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u11.m(g11, ge0):java.lang.Object");
    }

    @Override // defpackage.uf2
    public boolean n(du1 du1Var) {
        kf3 kf3VarS = du1Var.s();
        boolean z = false;
        if (kf3VarS != null && kf3VarS.d) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.ke3
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // defpackage.ke3
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override // defpackage.so2
    public void q(View view) {
        view.getClass();
        int i = PanelIOS.n0;
        m51.b(view, false);
    }

    public String toString() {
        switch (this.a) {
            case 27:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ u11(int i) {
        this.a = i;
    }
}
