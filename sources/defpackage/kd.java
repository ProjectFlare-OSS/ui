package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kd extends d3 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final rb2 L;
    public final qb2 A;
    public final String B;
    public final String C;
    public final x24 D;
    public final sb2 E;
    public pf3 F;
    public boolean G;
    public final qb2 H;
    public final d5 I;
    public final ArrayList J;
    public final jd K;
    public final ed d;
    public int e = Integer.MIN_VALUE;
    public final jd f;
    public final AccessibilityManager g;
    public long h;
    public List i;
    public final Handler j;
    public final fd k;
    public int l;
    public int m;
    public final sb2 n;
    public final sb2 o;
    public final jp3 p;
    public final jp3 q;
    public int r;
    public Integer s;
    public final am t;
    public final lx u;
    public boolean v;
    public gd w;
    public sb2 x;
    public final tb2 y;
    public final qb2 z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i = sl1.a;
        rb2 rb2Var = new rb2(32);
        int i2 = rb2Var.b;
        if (i2 < 0) {
            ki4.o("");
            return;
        }
        int i3 = i2 + 32;
        int[] iArr2 = rb2Var.a;
        if (iArr2.length < i3) {
            rb2Var.a = Arrays.copyOf(iArr2, Math.max(i3, (iArr2.length * 3) / 2));
        }
        int[] iArr3 = rb2Var.a;
        int i4 = rb2Var.b;
        if (i2 != i4) {
            bm.W(i3, i2, i4, iArr3, iArr3);
        }
        bm.a0(i2, 0, 12, iArr, iArr3);
        rb2Var.b += 32;
        L = rb2Var;
    }

    public kd(ed edVar) {
        this.d = edVar;
        int i = 0;
        this.f = new jd(this, i);
        Object systemService = edVar.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.g = (AccessibilityManager) systemService;
        this.h = 100L;
        this.j = new Handler(Looper.getMainLooper());
        this.k = new fd(this, i);
        this.l = Integer.MIN_VALUE;
        this.m = Integer.MIN_VALUE;
        this.n = new sb2();
        this.o = new sb2();
        this.p = new jp3(0);
        this.q = new jp3(0);
        this.r = -1;
        this.t = new am(0);
        this.u = nl1.a(1, 6, null);
        this.v = true;
        sb2 sb2Var = vl1.a;
        sb2Var.getClass();
        this.x = sb2Var;
        this.y = new tb2();
        this.z = new qb2();
        this.A = new qb2();
        this.B = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.C = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.D = new x24(2);
        this.E = new sb2();
        this.F = new pf3(edVar.getSemanticsOwner().a(), sb2Var);
        int i2 = rl1.a;
        this.H = new qb2();
        edVar.addOnAttachStateChangeListener(this);
        this.I = new d5(3, this);
        this.J = new ArrayList();
        this.K = new jd(this, 1);
    }

    public static /* synthetic */ void A(kd kdVar, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        kdVar.z(i, i2, num, null);
    }

    public static Rect G(jg0 jg0Var, float f, float f2) {
        if (!(jg0Var instanceof ll2) && !(jg0Var instanceof ml2)) {
            return null;
        }
        f23 f23VarO = jg0Var.o();
        return new Rect((int) (f23VarO.a + f), (int) (f23VarO.b + f2), (int) (f23VarO.c + f), (int) (f23VarO.d + f2));
    }

    public static float[] I(jg0 jg0Var) {
        if (!(jg0Var instanceof ml2)) {
            return null;
        }
        e93 e93Var = ((ml2) jg0Var).f;
        long j = e93Var.h;
        long j2 = e93Var.g;
        long j3 = e93Var.f;
        long j4 = e93Var.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region J(jg0 jg0Var, float f, float f2) {
        if (jg0Var instanceof kl2) {
            kl2 kl2Var = (kl2) jg0Var;
            f23 f23VarC = kl2Var.o().c(f, f2);
            Region region = new Region(new Rect((int) (f23VarC.a + 0.0f), (int) (f23VarC.b + 0.0f), (int) (f23VarC.c + 0.0f), (int) (f23VarC.d + 0.0f)));
            Region region2 = new Region();
            bf bfVar = kl2Var.f;
            if (bfVar instanceof bf) {
                Path path = bfVar.a;
                path.offset(f, f2);
                region2.setPath(path, region);
                return region2;
            }
            ki4.t("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence K(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String s(of3 of3Var) {
        ah ahVar;
        if (of3Var != null) {
            kf3 kf3Var = of3Var.d;
            lc2 lc2Var = kf3Var.a;
            vf3 vf3Var = sf3.a;
            if (lc2Var.c(vf3Var)) {
                return ky1.a((List) kf3Var.c(vf3Var), ",", null, 62);
            }
            vf3 vf3Var2 = sf3.B;
            if (lc2Var.c(vf3Var2)) {
                Object objG = lc2Var.g(vf3Var2);
                if (objG == null) {
                    objG = null;
                }
                ah ahVar2 = (ah) objG;
                if (ahVar2 != null) {
                    return ahVar2.b;
                }
            } else {
                Object objG2 = lc2Var.g(sf3.y);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (ahVar = (ah) l50.Q(list)) != null) {
                    return ahVar.b;
                }
            }
        }
        return null;
    }

    public final void B(int i, String str, int i2) {
        AccessibilityEvent accessibilityEventN = n(w(i), 32);
        accessibilityEventN.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventN.getText().add(str);
        }
        y(accessibilityEventN);
    }

    public final void C(int i) {
        gd gdVar = this.w;
        if (gdVar != null) {
            of3 of3Var = gdVar.a;
            if (i != of3Var.g) {
                return;
            }
            if (SystemClock.uptimeMillis() - gdVar.f <= 1000) {
                AccessibilityEvent accessibilityEventN = n(w(of3Var.g), 131072);
                accessibilityEventN.setFromIndex(gdVar.d);
                accessibilityEventN.setToIndex(gdVar.e);
                accessibilityEventN.setAction(gdVar.b);
                accessibilityEventN.setMovementGranularity(gdVar.c);
                accessibilityEventN.getText().add(s(of3Var));
                y(accessibilityEventN);
            }
        }
        this.w = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(defpackage.ul1 r58) {
        /*
            Method dump skipped, instruction units count: 1431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd.D(ul1):void");
    }

    public final void E(du1 du1Var, tb2 tb2Var) {
        kf3 kf3VarS;
        if (du1Var.C() && !this.d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(du1Var)) {
            du1 du1Var2 = null;
            if (!du1Var.F.f(8)) {
                du1Var = du1Var.q();
                while (true) {
                    if (du1Var == null) {
                        du1Var = null;
                        break;
                    } else if (du1Var.F.f(8)) {
                        break;
                    } else {
                        du1Var = du1Var.q();
                    }
                }
            }
            if (du1Var == null || (kf3VarS = du1Var.s()) == null) {
                return;
            }
            if (!kf3VarS.c) {
                du1 du1VarQ = du1Var.q();
                while (true) {
                    if (du1VarQ != null) {
                        kf3 kf3VarS2 = du1VarQ.s();
                        if (kf3VarS2 != null && kf3VarS2.c) {
                            du1Var2 = du1VarQ;
                            break;
                        }
                        du1VarQ = du1VarQ.q();
                    } else {
                        break;
                    }
                }
                if (du1Var2 != null) {
                    du1Var = du1Var2;
                }
            }
            int i = du1Var.c;
            if (tb2Var.a(i)) {
                A(this, w(i), 2048, 1, 8);
            }
        }
    }

    public final boolean F(of3 of3Var, int i, int i2, boolean z) {
        String strS;
        kf3 kf3Var = of3Var.d;
        int i3 = of3Var.g;
        vf3 vf3Var = jf3.i;
        if (kf3Var.a.c(vf3Var) && y25.e(of3Var)) {
            f91 f91Var = (f91) ((a3) of3Var.d.c(vf3Var)).b;
            if (f91Var != null) {
                return ((Boolean) f91Var.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.r) && (strS = s(of3Var)) != null) {
            if (i < 0 || i != i2 || i2 > strS.length()) {
                i = -1;
            }
            this.r = i;
            boolean z2 = strS.length() > 0;
            y(o(w(i3), z2 ? Integer.valueOf(this.r) : null, z2 ? Integer.valueOf(this.r) : null, z2 ? Integer.valueOf(strS.length()) : null, strS));
            C(i3);
            return true;
        }
        return false;
    }

    public final Rect H(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f2)) & 4294967295L;
        ed edVar = this.d;
        long jT = edVar.t(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jT2 = edVar.t((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jT >> 32);
        int i2 = (int) (jT2 >> 32);
        int i3 = (int) (jT & 4294967295L);
        int i4 = (int) (jT2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x013f, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0149, code lost:
    
        if (((r7 & ((~r7) << 6)) & r20) == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014b, code lost:
    
        r25 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L() {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd.L():void");
    }

    @Override // defpackage.d3
    public final ye2 b(View view) {
        return this.k;
    }

    public final void j(int i, v3 v3Var, String str, Bundle bundle) {
        of3 of3Var;
        AccessibilityNodeInfo accessibilityNodeInfo = v3Var.a;
        qf3 qf3Var = (qf3) r().b(i);
        if (qf3Var == null || (of3Var = qf3Var.a) == null) {
            return;
        }
        du1 du1Var = of3Var.c;
        kf3 kf3Var = of3Var.d;
        lc2 lc2Var = kf3Var.a;
        String strS = s(of3Var);
        if (um1.d(str, this.B)) {
            int iD = this.z.d(i);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (um1.d(str, this.C)) {
            int iD2 = this.A.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        if (lc2Var.c(jf3.a) && bundle != null && um1.d(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            if (bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1) > 0 && i2 >= 0) {
                if (i2 < (strS != null ? strS.length() : Integer.MAX_VALUE)) {
                    nl1.z(kf3Var);
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        vf3 vf3Var = sf3.w;
        if (lc2Var.c(vf3Var) && bundle != null && um1.d(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = lc2Var.g(vf3Var);
            String str2 = (String) (objG != null ? objG : null);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (um1.d(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, of3Var.g);
            return;
        }
        boolean zD = um1.d(str, "androidx.compose.ui.semantics.shapeType");
        ed edVar = this.d;
        if (zD) {
            Object objG2 = lc2Var.g(sf3.J);
            k23 k23Var = (k23) (objG2 != null ? objG2 : null);
            if (k23Var != null) {
                Rect rect = new Rect();
                v3Var.f(rect);
                f23 f23VarT = t(of3Var, rect, k23Var);
                float f = f23VarT.b;
                float f2 = f23VarT.a;
                jg0 jg0VarA = k23Var.a(f23VarT.b(), du1Var.z, edVar.getDensity());
                if (jg0VarA instanceof ll2) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(jg0VarA, f2, f));
                    return;
                } else if (jg0VarA instanceof ml2) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(jg0VarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", I(jg0VarA));
                    return;
                } else if (!(jg0VarA instanceof kl2)) {
                    ki4.a();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", J(jg0VarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (um1.d(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = lc2Var.g(sf3.J);
            k23 k23Var2 = (k23) (objG3 != null ? objG3 : null);
            if (k23Var2 != null) {
                Rect rect2 = new Rect();
                v3Var.f(rect2);
                f23 f23VarT2 = t(of3Var, rect2, k23Var2);
                Rect rectG = G(k23Var2.a(f23VarT2.b(), du1Var.z, edVar.getDensity()), f23VarT2.a, f23VarT2.b);
                if (rectG != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectG);
                    return;
                }
                return;
            }
            return;
        }
        if (um1.d(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = lc2Var.g(sf3.J);
            k23 k23Var3 = (k23) (objG4 != null ? objG4 : null);
            if (k23Var3 != null) {
                Rect rect3 = new Rect();
                v3Var.f(rect3);
                float[] fArrI = I(k23Var3.a(t(of3Var, rect3, k23Var3).b(), du1Var.z, edVar.getDensity()));
                if (fArrI != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrI);
                    return;
                }
                return;
            }
            return;
        }
        if (um1.d(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object objG5 = lc2Var.g(sf3.J);
            k23 k23Var4 = (k23) (objG5 != null ? objG5 : null);
            if (k23Var4 != null) {
                Rect rect4 = new Rect();
                v3Var.f(rect4);
                f23 f23VarT3 = t(of3Var, rect4, k23Var4);
                Region regionJ = J(k23Var4.a(f23VarT3.b(), du1Var.z, edVar.getDensity()), f23VarT3.a, f23VarT3.b);
                if (regionJ != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionJ);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0030, B:24:0x0060, B:28:0x0075, B:30:0x007d, B:33:0x008a, B:35:0x0090, B:45:0x00bf, B:38:0x00a0, B:41:0x00b1, B:43:0x00b9, B:46:0x00c2, B:47:0x00c7, B:48:0x00c8, B:49:0x00cd, B:50:0x00ce, B:52:0x00d6, B:20:0x004a, B:23:0x0051), top: B:73:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0132 -> B:66:0x0135). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.ge0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd.k(ge0):java.lang.Object");
    }

    public final void l(long j, boolean z) {
        vf3 vf3Var;
        int i;
        if (!um1.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return;
        }
        ul1 ul1VarR = r();
        if (hh2.a(j, 9205357640488583168L) || (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return;
        }
        if (z) {
            vf3Var = sf3.u;
        } else {
            if (z) {
                ki4.a();
                return;
            }
            vf3Var = sf3.t;
        }
        Object[] objArr = ul1VarR.c;
        long[] jArr = ul1VarR.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j2) < 128) {
                        qf3 qf3Var = (qf3) objArr[(i2 << 3) + i5];
                        zl1 zl1Var = qf3Var.b;
                        float f = zl1Var.a;
                        float f2 = zl1Var.b;
                        i = i3;
                        float f3 = zl1Var.c;
                        float f4 = zl1Var.d;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                        if ((fIntBitsToFloat2 < f4) && ((((fIntBitsToFloat > f ? 1 : (fIntBitsToFloat == f ? 0 : -1)) >= 0) & ((fIntBitsToFloat > f3 ? 1 : (fIntBitsToFloat == f3 ? 0 : -1)) < 0)) & ((fIntBitsToFloat2 > f2 ? 1 : (fIntBitsToFloat2 == f2 ? 0 : -1)) >= 0))) {
                            Object objG = qf3Var.a.d.a.g(vf3Var);
                            if (objG == null) {
                                objG = null;
                            }
                            if (objG != null) {
                                ki4.p();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        i = i3;
                    }
                    j2 >>= i;
                    i5++;
                    i3 = i;
                }
                if (i4 != i3) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void m() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (u()) {
                x(this.d.getSemanticsOwner().a(), this.F);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                D(r());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    L();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent n(int i, int i2) {
        qf3 qf3Var;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        ed edVar = this.d;
        accessibilityEventObtain.setPackageName(edVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(edVar, i);
        if (u() && (qf3Var = (qf3) r().b(i)) != null) {
            of3 of3Var = qf3Var.a;
            accessibilityEventObtain.setPassword(of3Var.d.a.c(sf3.F));
            Object objG = of3Var.d.a.g(sf3.m);
            if (objG == null) {
                objG = null;
            }
            boolean zD = um1.d(objG, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                e3.l(accessibilityEventObtain, zD);
            }
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent o(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventN = n(i, UserMetadata.MAX_INTERNAL_KEY_SIZE);
        if (num != null) {
            accessibilityEventN.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventN.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventN.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventN.getText().add(charSequence);
        }
        return accessibilityEventN;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.i = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.i = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.g;
        if (accessibilityManager.isEnabled()) {
            this.i = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.j.removeCallbacks(this.I);
        AccessibilityManager accessibilityManager = this.g;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    public final int p(of3 of3Var) {
        kf3 kf3Var = of3Var.d;
        if (!kf3Var.a.c(sf3.a)) {
            vf3 vf3Var = sf3.C;
            if (kf3Var.a.c(vf3Var)) {
                return (int) (((ry3) kf3Var.c(vf3Var)).a & 4294967295L);
            }
        }
        return this.r;
    }

    public final int q(of3 of3Var) {
        kf3 kf3Var = of3Var.d;
        if (!kf3Var.a.c(sf3.a)) {
            vf3 vf3Var = sf3.C;
            if (kf3Var.a.c(vf3Var)) {
                return (int) (((ry3) kf3Var.c(vf3Var)).a >> 32);
            }
        }
        return this.r;
    }

    public final ul1 r() {
        if (this.v) {
            this.v = false;
            ed edVar = this.d;
            this.x = mk5.E(edVar.getSemanticsOwner(), yc.k);
            if (u()) {
                sb2 sb2Var = this.x;
                Resources resources = edVar.getContext().getResources();
                qb2 qb2Var = this.z;
                qb2Var.a();
                qb2 qb2Var2 = this.A;
                qb2Var2.a();
                qf3 qf3Var = (qf3) sb2Var.b(-1);
                of3 of3Var = qf3Var != null ? qf3Var.a : null;
                of3Var.getClass();
                ArrayList arrayListB = yf3.b(of3Var, new eb(4, sb2Var), new eb(5, resources), ei4.r(of3Var));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((of3) arrayListB.get(i - 1)).g;
                        int i3 = ((of3) arrayListB.get(i)).g;
                        qb2Var.f(i2, i3);
                        qb2Var2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.x;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0071 A[LOOP:0: B:4:0x0016->B:36:0x0071, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0074 A[EDGE_INSN: B:47:0x0074->B:37:0x0074 BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0071], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.f23 t(defpackage.of3 r10, android.graphics.Rect r11, defpackage.k23 r12) {
        /*
            r9 = this;
            id r0 = new id
            r0.<init>(r12)
            du1 r10 = r10.c
            eo r12 = r10.F
            java.lang.Object r12 = r12.g
            w92 r12 = (defpackage.w92) r12
            int r1 = r12.e
            r1 = r1 & 8
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L74
        L16:
            if (r12 == 0) goto L74
            int r1 = r12.d
            r1 = r1 & 8
            if (r1 == 0) goto L6b
            r1 = r12
            r5 = r4
        L20:
            if (r1 == 0) goto L6b
            boolean r6 = r1 instanceof defpackage.mf3
            if (r6 == 0) goto L32
            r6 = r1
            mf3 r6 = (defpackage.mf3) r6
            r6.N(r0)
            boolean r6 = r0.a
            if (r6 == 0) goto L66
            r4 = r1
            goto L74
        L32:
            int r6 = r1.d
            r6 = r6 & 8
            if (r6 == 0) goto L66
            boolean r6 = r1 instanceof defpackage.hn0
            if (r6 == 0) goto L66
            r7 = r3
            r6 = r4
        L3e:
            if (r6 == 0) goto L63
            int r8 = r6.d
            r8 = r8 & 8
            if (r8 == 0) goto L60
            int r7 = r7 + 1
            if (r7 != r2) goto L4c
            r1 = r6
            goto L60
        L4c:
            if (r5 != 0) goto L57
            wc2 r5 = new wc2
            r8 = 16
            w92[] r8 = new defpackage.w92[r8]
            r5.<init>(r8)
        L57:
            if (r1 == 0) goto L5d
            r5.b(r1)
            r1 = r4
        L5d:
            r5.b(r6)
        L60:
            w92 r6 = r6.g
            goto L3e
        L63:
            if (r7 != r2) goto L66
            goto L20
        L66:
            w92 r1 = defpackage.jg0.g(r5)
            goto L20
        L6b:
            int r1 = r12.e
            r1 = r1 & 8
            if (r1 == 0) goto L74
            w92 r12 = r12.g
            goto L16
        L74:
            mf3 r4 = (defpackage.mf3) r4
            if (r4 == 0) goto Lb7
            r12 = r4
            w92 r12 = (defpackage.w92) r12
            w92 r12 = r12.b
            boolean r12 = r12.o
            if (r12 != r2) goto Lb7
            yf2 r10 = defpackage.jg0.w(r4)
            tt1 r12 = defpackage.ll0.t(r10)
            f23 r10 = r12.H(r10, r2)
            float r12 = r10.a
            float r0 = r10.b
            float r1 = r10.c
            float r10 = r10.d
            android.graphics.Rect r9 = r9.H(r12, r0, r1, r10)
            int r10 = r9.left
            int r12 = r11.left
            int r10 = r10 - r12
            float r10 = (float) r10
            int r12 = r9.top
            int r11 = r11.top
            int r12 = r12 - r11
            float r11 = (float) r12
            f23 r12 = new f23
            int r0 = r9.width()
            float r0 = (float) r0
            float r0 = r0 + r10
            int r9 = r9.height()
            float r9 = (float) r9
            float r9 = r9 + r11
            r12.<init>(r10, r11, r0, r9)
            return r12
        Lb7:
            eo r9 = r10.F
            java.lang.Object r9 = r9.e
            yf2 r9 = (defpackage.yf2) r9
            f23 r9 = defpackage.ll0.j(r9, r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd.t(of3, android.graphics.Rect, k23):f23");
    }

    public final boolean u() {
        AccessibilityManager accessibilityManager = this.g;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.i;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.i = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void v(du1 du1Var) {
        if (this.t.add(du1Var)) {
            this.u.l(y44.a);
        }
    }

    public final int w(int i) {
        if (i == this.d.getSemanticsOwner().a().g) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(defpackage.of3 r20, defpackage.pf3 r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            int[] r3 = defpackage.cm1.a
            tb2 r3 = new tb2
            r3.<init>()
            r4 = 4
            java.util.List r5 = defpackage.of3.j(r4, r1)
            du1 r6 = r1.c
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
            r8 = 0
            r9 = r8
        L1d:
            if (r9 >= r7) goto L43
            java.lang.Object r10 = r5.get(r9)
            of3 r10 = (defpackage.of3) r10
            ul1 r11 = r0.r()
            int r10 = r10.g
            boolean r11 = r11.a(r10)
            if (r11 == 0) goto L40
            tb2 r11 = r2.b
            boolean r11 = r11.b(r10)
            if (r11 != 0) goto L3d
            r0.v(r6)
            return
        L3d:
            r3.a(r10)
        L40:
            int r9 = r9 + 1
            goto L1d
        L43:
            tb2 r2 = r2.b
            int[] r5 = r2.b
            long[] r2 = r2.a
            int r7 = r2.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L8e
            r9 = r8
        L4f:
            r10 = r2[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L89
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L69:
            if (r14 >= r12) goto L87
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L83
            int r15 = r9 << 3
            int r15 = r15 + r14
            r15 = r5[r15]
            boolean r15 = r3.b(r15)
            if (r15 != 0) goto L83
            r0.v(r6)
            return
        L83:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L69
        L87:
            if (r12 != r13) goto L8e
        L89:
            if (r9 == r7) goto L8e
            int r9 = r9 + 1
            goto L4f
        L8e:
            java.util.List r1 = defpackage.of3.j(r4, r1)
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L99:
            if (r8 >= r2) goto Lbf
            java.lang.Object r3 = r1.get(r8)
            of3 r3 = (defpackage.of3) r3
            sb2 r4 = r0.E
            int r5 = r3.g
            java.lang.Object r4 = r4.b(r5)
            pf3 r4 = (defpackage.pf3) r4
            if (r4 == 0) goto Lbc
            ul1 r5 = r0.r()
            int r6 = r3.g
            boolean r5 = r5.a(r6)
            if (r5 == 0) goto Lbc
            r0.x(r3, r4)
        Lbc:
            int r8 = r8 + 1
            goto L99
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd.x(of3, pf3):void");
    }

    public final boolean y(AccessibilityEvent accessibilityEvent) {
        if (!u()) {
            return false;
        }
        if (accessibilityEvent.getEventType() != 2048) {
            accessibilityEvent.getEventType();
        }
        return ((Boolean) this.f.invoke(accessibilityEvent)).booleanValue();
    }

    public final boolean z(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !u()) {
            return false;
        }
        AccessibilityEvent accessibilityEventN = n(i, i2);
        if (num != null) {
            accessibilityEventN.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventN.setContentDescription(ky1.a(list, ",", null, 62));
        }
        return y(accessibilityEventN);
    }
}
