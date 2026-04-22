package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.work.OverwritingInputMerger;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.crypto.tink.internal.a;
import com.rd.PageIndicatorView2;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelAndroid;
import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelEMUI;
import com.tombayley.volumepanel.service.ui.panels.PanelFire;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalAndroid;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalEmoji;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalIOSAlt;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalRubber;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalWindowsPhone;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3;
import com.tombayley.volumepanel.service.ui.views.MIUISlideTrack;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperAndroid;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperColorOs6;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperEMUI;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperFire;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalAndroid;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalEmoji;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalIOSAlt;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalOneUi;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalRubber;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalWindowsPhone;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperMIUI;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi3;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bk1 implements wk1, om3, lm3 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0283  */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.graphics.Bitmap, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bk1(defpackage.lg2 r29) {
        /*
            Method dump skipped, instruction units count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk1.<init>(lg2):void");
    }

    public static jw A(ks1 ks1Var) {
        ky2 ky2VarB = B(ks1Var);
        nc2 nc2Var = nc2.b;
        vg3 vg3Var = (vg3) nc2Var.a.get();
        vg3Var.getClass();
        return !vg3Var.b.containsKey(new tg3(ky2.class, ky2VarB.b)) ? new fv1(ky2VarB) : nc2Var.a(ky2VarB);
    }

    public static ky2 B(ks1 ks1Var) {
        return ky2.a(ks1Var.A().B(), ks1Var.A().C(), ks1Var.A().A(), ks1Var.C(), ks1Var.C() == ol2.RAW ? null : Integer.valueOf(ks1Var.B()));
    }

    public static void h(ls1 ls1Var) throws GeneralSecurityException {
        for (ks1 ks1Var : ls1Var.A()) {
            if (ks1Var.A().A() == jr1.UNKNOWN_KEYMATERIAL || ks1Var.A().A() == jr1.SYMMETRIC || ks1Var.A().A() == jr1.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException("keyset contains key material of type " + ks1Var.A().A().name() + " for type url " + ks1Var.A().B());
            }
        }
    }

    public static ks1 j(jw jwVar, zr1 zr1Var, int i) throws GeneralSecurityException {
        ky2 ky2Var = (ky2) nc2.b.g(jwVar);
        Integer numP = jwVar.p();
        if (numP != null && numP.intValue() != i) {
            ki4.s("Wrong ID set for key with ID requirement");
            return null;
        }
        js1 js1VarF = ks1.F();
        ir1 ir1VarD = kr1.D();
        String str = ky2Var.a;
        ir1VarD.g();
        kr1.w((kr1) ir1VarD.b, str);
        ky kyVar = ky2Var.c;
        ir1VarD.g();
        kr1.x((kr1) ir1VarD.b, kyVar);
        jr1 jr1Var = ky2Var.d;
        ir1VarD.g();
        kr1.y((kr1) ir1VarD.b, jr1Var);
        js1VarF.g();
        ks1.w((ks1) js1VarF.b, (kr1) ir1VarD.c());
        js1VarF.g();
        ks1.y((ks1) js1VarF.b, zr1Var);
        js1VarF.g();
        ks1.z((ks1) js1VarF.b, i);
        ol2 ol2Var = ky2Var.e;
        js1VarF.g();
        ks1.x((ks1) js1VarF.b, ol2Var);
        return (ks1) js1VarF.c();
    }

    public static final bk1 m(ls1 ls1Var) throws GeneralSecurityException {
        jw fv1Var;
        boolean z;
        if (ls1Var.z() <= 0) {
            ki4.s("empty keyset");
            return null;
        }
        ArrayList arrayList = new ArrayList(ls1Var.z());
        for (ks1 ks1Var : ls1Var.A()) {
            int iB = ks1Var.B();
            try {
                fv1Var = A(ks1Var);
                z = false;
            } catch (GeneralSecurityException e) {
                if (((AtomicBoolean) gb1.a.b).get()) {
                    throw e;
                }
                fv1Var = new fv1(B(ks1Var));
                z = true;
            }
            if (((AtomicBoolean) gb1.a.b).get() && !v(ks1Var.D())) {
                ki4.s("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
                return null;
            }
            arrayList.add(new os1(fv1Var, ks1Var.D(), iB, iB == ls1Var.B(), z, os1.h));
        }
        return new bk1(Collections.unmodifiableList(arrayList), ba2.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final bk1 o(sp2 sp2Var) throws GeneralSecurityException {
        char c;
        int i;
        int i2 = 3;
        rl5 rl5Var = new rl5(3);
        ArrayList arrayList = (ArrayList) rl5Var.c;
        ns1 ns1Var = new ns1(sp2Var);
        ke1 ke1Var = ke1.n;
        ns1Var.c = ke1Var;
        char c2 = 1;
        ns1Var.a = true;
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((ns1) obj).a = false;
        }
        arrayList.add(ns1Var);
        bk1 bk1Var = null;
        if (rl5Var.b) {
            ki4.s("KeysetHandle.Builder#build must only be called once");
            return null;
        }
        rl5Var.b = true;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i5 = 0; i5 < arrayList.size() - 1; i5++) {
            if (((ns1) arrayList.get(i5)).c == ke1Var && ((ns1) arrayList.get(i5 + 1)).c != ke1Var) {
                ki4.s("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                return null;
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        Integer numValueOf = null;
        int i6 = 0;
        while (true) {
            int i7 = 2;
            if (i6 >= size2) {
                bk1 bk1Var2 = bk1Var;
                if (numValueOf == null) {
                    ki4.s("No primary was set");
                    return bk1Var2;
                }
                ba2 ba2Var = (ba2) rl5Var.d;
                bk1 bk1Var3 = new bk1(arrayList2, ba2Var);
                if (ba2Var.a.isEmpty()) {
                    return bk1Var3;
                }
                ms1 ms1Var = new ms1(i7);
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                int size3 = arrayList2.size();
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    os1 os1Var = (os1) obj2;
                    arrayList3.add(new os1(os1Var.a, os1Var.b, os1Var.d, os1Var.e, os1Var.f, ms1Var));
                }
                return new bk1(arrayList3, ba2Var, bk1Var3, i2);
            }
            Object obj3 = arrayList.get(i6);
            i6++;
            ns1 ns1Var2 = (ns1) obj3;
            ns1Var2.getClass();
            sp2 sp2Var2 = ns1Var2.b;
            ke1 ke1Var2 = ns1Var2.c;
            if (ke1Var2 == null) {
                bk1 bk1Var4 = bk1Var;
                ki4.s("No ID was set (with withFixedId or withRandomId)");
                return bk1Var4;
            }
            if (ke1Var2 == ke1Var) {
                int i8 = 0;
                while (true) {
                    c = c2;
                    if (i8 != 0 && !hashSet.contains(Integer.valueOf(i8))) {
                        break;
                    }
                    int i9 = j74.a;
                    i8 = 0;
                    while (i8 == 0) {
                        byte[] bArrA = a13.a(4);
                        i8 = ((bArrA[c] & 255) << 16) | ((bArrA[0] & 255) << 24) | ((bArrA[2] & 255) << 8) | (bArrA[3] & 255);
                        bk1Var = bk1Var;
                    }
                    c2 = c;
                }
                i = i8;
            } else {
                c = c2;
                i = 0;
            }
            bk1 bk1Var5 = bk1Var;
            if (hashSet.contains(Integer.valueOf(i))) {
                throw new GeneralSecurityException(pk4.l(i, "Id ", " is used twice in the keyset"));
            }
            hashSet.add(Integer.valueOf(i));
            os1 os1Var2 = new os1(ub2.b.b(sp2Var2, sp2Var2.a() ? Integer.valueOf(i) : bk1Var5), zr1.ENABLED, i, ns1Var2.a, false, os1.h);
            int i10 = i;
            if (ns1Var2.a) {
                if (numValueOf != null) {
                    ki4.s("Two primaries were set");
                    return bk1Var5;
                }
                numValueOf = Integer.valueOf(i10);
            }
            arrayList2.add(os1Var2);
            c2 = c;
            bk1Var = bk1Var5;
        }
    }

    public static TranslateAnimation u(d5 d5Var, float f, float f2, boolean z) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, f, 1, f2);
        translateAnimation.setDuration(200L);
        translateAnimation.setInterpolator(z ? new AccelerateInterpolator() : new bz0(1));
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new kv3(2, d5Var));
        return translateAnimation;
    }

    public static boolean v(zr1 zr1Var) {
        int iOrdinal = zr1Var.ordinal();
        return iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3;
    }

    public static final bk1 x(cq1 cq1Var) throws GeneralSecurityException, IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = cq1Var.a;
            try {
                try {
                    ls1 ls1VarB = cq1.b(a.b(new String(l74.a(byteArrayInputStream), cq1.b)).o());
                    byteArrayInputStream.close();
                    try {
                        ls1 ls1VarD = ls1.D(ls1VarB.e(), jy0.a());
                        h(ls1VarD);
                        return m(ls1VarD);
                    } catch (cn1 unused) {
                        ki4.s("invalid keyset");
                        return null;
                    }
                } catch (Throwable th) {
                    byteArrayInputStream.close();
                    throw th;
                }
            } catch (gq1 | IllegalStateException e) {
                throw new IOException(e);
            }
        } catch (cn1 unused2) {
            ki4.s("invalid keyset");
            return null;
        }
    }

    @Override // defpackage.om3
    public void a() {
        switch (this.a) {
            case 15:
                b44 sliderListener = ((PanelAndroid) this.b).getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).b((o44) this.c);
                }
                break;
            case 16:
                b44 sliderListener2 = ((PanelColorOs6) this.b).getSliderListener();
                if (sliderListener2 != null) {
                    ((bo2) sliderListener2).b((o44) this.c);
                }
                break;
            case 17:
                b44 sliderListener3 = ((PanelCustom) this.b).getSliderListener();
                if (sliderListener3 != null) {
                    ((bo2) sliderListener3).b((o44) this.c);
                }
                break;
            case 18:
                b44 sliderListener4 = ((PanelEMUI) this.b).getSliderListener();
                if (sliderListener4 != null) {
                    ((bo2) sliderListener4).b((o44) this.c);
                }
                break;
            case 19:
                b44 sliderListener5 = ((PanelFire) this.b).getSliderListener();
                if (sliderListener5 != null) {
                    ((bo2) sliderListener5).b((o44) this.c);
                }
                break;
            case 20:
                b44 sliderListener6 = ((PanelHorizontalAndroid) this.b).getSliderListener();
                if (sliderListener6 != null) {
                    ((bo2) sliderListener6).b((o44) this.c);
                }
                break;
            case 21:
                b44 sliderListener7 = ((PanelHorizontalEmoji) this.b).getSliderListener();
                if (sliderListener7 != null) {
                    ((bo2) sliderListener7).b((o44) this.c);
                }
                break;
            case 22:
                b44 sliderListener8 = ((PanelHorizontalIOSAlt) this.b).getSliderListener();
                if (sliderListener8 != null) {
                    ((bo2) sliderListener8).b((o44) this.c);
                }
                break;
            case 23:
                b44 sliderListener9 = ((PanelHorizontalOneUi) this.b).getSliderListener();
                if (sliderListener9 != null) {
                    ((bo2) sliderListener9).b((o44) this.c);
                }
                break;
            case 24:
                b44 sliderListener10 = ((PanelHorizontalRubber) this.b).getSliderListener();
                if (sliderListener10 != null) {
                    ((bo2) sliderListener10).b((o44) this.c);
                }
                break;
            case 25:
                b44 sliderListener11 = ((PanelHorizontalWindowsPhone) this.b).getSliderListener();
                if (sliderListener11 != null) {
                    ((bo2) sliderListener11).b((o44) this.c);
                }
                break;
            case 26:
            default:
                b44 sliderListener12 = ((PanelOneUi3) this.b).getSliderListener();
                if (sliderListener12 != null) {
                    ((bo2) sliderListener12).b((o44) this.c);
                }
                break;
            case 27:
                b44 sliderListener13 = ((PanelMIUI) this.b).getSliderListener();
                if (sliderListener13 != null) {
                    ((bo2) sliderListener13).b((o44) this.c);
                }
                break;
            case 28:
                b44 sliderListener14 = ((PanelOneUi) this.b).getSliderListener();
                if (sliderListener14 != null) {
                    ((bo2) sliderListener14).b((o44) this.c);
                }
                break;
        }
    }

    @Override // defpackage.om3
    public void b(int i, boolean z) {
        switch (this.a) {
            case 15:
                o44 o44Var = (o44) this.c;
                PanelAndroid panelAndroid = (PanelAndroid) this.b;
                b44 sliderListener = panelAndroid.getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).a(i, o44Var);
                }
                panelAndroid.O((WrapperAndroid) this.d, i, o44Var);
                break;
            case 16:
                o44 o44Var2 = (o44) this.c;
                PanelColorOs6 panelColorOs6 = (PanelColorOs6) this.b;
                b44 sliderListener2 = panelColorOs6.getSliderListener();
                if (sliderListener2 != null) {
                    ((bo2) sliderListener2).a(i, o44Var2);
                }
                panelColorOs6.O((WrapperColorOs6) this.d, i, o44Var2);
                break;
            case 17:
                WrapperCustom wrapperCustom = (WrapperCustom) this.d;
                o44 o44Var3 = (o44) this.c;
                PanelCustom panelCustom = (PanelCustom) this.b;
                b44 sliderListener3 = panelCustom.getSliderListener();
                if (sliderListener3 != null) {
                    ((bo2) sliderListener3).a(i, o44Var3);
                }
                panelCustom.O(wrapperCustom, i, o44Var3);
                if (!panelCustom.n) {
                    int iCeil = (int) Math.ceil((i / 100.0f) * 10.0f);
                    bh4 bh4Var = wrapperCustom.J;
                    bh4Var.a = iCeil;
                    bh4Var.b = 10;
                    ah0 ah0Var = wrapperCustom.r;
                    if (ah0Var != null) {
                        ah0.g(ah0Var, String.valueOf(iCeil), String.valueOf(wrapperCustom.J.b), 4);
                    }
                }
                break;
            case 18:
                o44 o44Var4 = (o44) this.c;
                PanelEMUI panelEMUI = (PanelEMUI) this.b;
                b44 sliderListener4 = panelEMUI.getSliderListener();
                if (sliderListener4 != null) {
                    ((bo2) sliderListener4).a(i, o44Var4);
                }
                panelEMUI.O((WrapperEMUI) this.d, i, o44Var4);
                break;
            case 19:
                o44 o44Var5 = (o44) this.c;
                PanelFire panelFire = (PanelFire) this.b;
                b44 sliderListener5 = panelFire.getSliderListener();
                if (sliderListener5 != null) {
                    ((bo2) sliderListener5).a(i, o44Var5);
                }
                panelFire.O((WrapperFire) this.d, i, o44Var5);
                break;
            case 20:
                o44 o44Var6 = (o44) this.c;
                PanelHorizontalAndroid panelHorizontalAndroid = (PanelHorizontalAndroid) this.b;
                b44 sliderListener6 = panelHorizontalAndroid.getSliderListener();
                if (sliderListener6 != null) {
                    ((bo2) sliderListener6).a(i, o44Var6);
                }
                panelHorizontalAndroid.O((WrapperHorizontalAndroid) this.d, i, o44Var6);
                break;
            case 21:
                o44 o44Var7 = (o44) this.c;
                PanelHorizontalEmoji panelHorizontalEmoji = (PanelHorizontalEmoji) this.b;
                b44 sliderListener7 = panelHorizontalEmoji.getSliderListener();
                if (sliderListener7 != null) {
                    ((bo2) sliderListener7).a(i, o44Var7);
                }
                panelHorizontalEmoji.O((WrapperHorizontalEmoji) this.d, i, o44Var7);
                break;
            case 22:
                o44 o44Var8 = (o44) this.c;
                PanelHorizontalIOSAlt panelHorizontalIOSAlt = (PanelHorizontalIOSAlt) this.b;
                b44 sliderListener8 = panelHorizontalIOSAlt.getSliderListener();
                if (sliderListener8 != null) {
                    ((bo2) sliderListener8).a(i, o44Var8);
                }
                panelHorizontalIOSAlt.O((WrapperHorizontalIOSAlt) this.d, i, o44Var8);
                break;
            case 23:
                o44 o44Var9 = (o44) this.c;
                PanelHorizontalOneUi panelHorizontalOneUi = (PanelHorizontalOneUi) this.b;
                b44 sliderListener9 = panelHorizontalOneUi.getSliderListener();
                if (sliderListener9 != null) {
                    ((bo2) sliderListener9).a(i, o44Var9);
                }
                panelHorizontalOneUi.O((WrapperHorizontalOneUi) this.d, i, o44Var9);
                break;
            case 24:
                o44 o44Var10 = (o44) this.c;
                PanelHorizontalRubber panelHorizontalRubber = (PanelHorizontalRubber) this.b;
                b44 sliderListener10 = panelHorizontalRubber.getSliderListener();
                if (sliderListener10 != null) {
                    ((bo2) sliderListener10).a(i, o44Var10);
                }
                panelHorizontalRubber.O((WrapperHorizontalRubber) this.d, i, o44Var10);
                break;
            case 25:
                WrapperHorizontalWindowsPhone wrapperHorizontalWindowsPhone = (WrapperHorizontalWindowsPhone) this.d;
                o44 o44Var11 = (o44) this.c;
                PanelHorizontalWindowsPhone panelHorizontalWindowsPhone = (PanelHorizontalWindowsPhone) this.b;
                b44 sliderListener11 = panelHorizontalWindowsPhone.getSliderListener();
                if (sliderListener11 != null) {
                    ((bo2) sliderListener11).a(i, o44Var11);
                }
                panelHorizontalWindowsPhone.O(wrapperHorizontalWindowsPhone, i, o44Var11);
                if (!panelHorizontalWindowsPhone.n) {
                    wrapperHorizontalWindowsPhone.o((int) Math.ceil((i / 100.0f) * 10.0f), 10);
                }
                break;
            case 26:
            default:
                o44 o44Var12 = (o44) this.c;
                PanelOneUi3 panelOneUi3 = (PanelOneUi3) this.b;
                b44 sliderListener12 = panelOneUi3.getSliderListener();
                if (sliderListener12 != null) {
                    ((bo2) sliderListener12).a(i, o44Var12);
                }
                panelOneUi3.O((WrapperOneUi3) this.d, i, o44Var12);
                break;
            case 27:
                o44 o44Var13 = (o44) this.c;
                PanelMIUI panelMIUI = (PanelMIUI) this.b;
                b44 sliderListener13 = panelMIUI.getSliderListener();
                if (sliderListener13 != null) {
                    ((bo2) sliderListener13).a(i, o44Var13);
                }
                panelMIUI.O((WrapperMIUI) this.d, i, o44Var13);
                break;
            case 28:
                o44 o44Var14 = (o44) this.c;
                PanelOneUi panelOneUi = (PanelOneUi) this.b;
                b44 sliderListener14 = panelOneUi.getSliderListener();
                if (sliderListener14 != null) {
                    ((bo2) sliderListener14).a(i, o44Var14);
                }
                panelOneUi.O((WrapperOneUi) this.d, i, o44Var14);
                break;
        }
    }

    @Override // defpackage.wk1
    public Uri c() {
        return (Uri) this.b;
    }

    @Override // defpackage.wk1
    public void d() {
    }

    @Override // defpackage.om3
    public void e() {
        switch (this.a) {
            case 15:
                b44 sliderListener = ((PanelAndroid) this.b).getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).c((o44) this.c);
                }
                break;
            case 16:
                b44 sliderListener2 = ((PanelColorOs6) this.b).getSliderListener();
                if (sliderListener2 != null) {
                    ((bo2) sliderListener2).c((o44) this.c);
                }
                break;
            case 17:
                b44 sliderListener3 = ((PanelCustom) this.b).getSliderListener();
                if (sliderListener3 != null) {
                    ((bo2) sliderListener3).c((o44) this.c);
                }
                break;
            case 18:
                b44 sliderListener4 = ((PanelEMUI) this.b).getSliderListener();
                if (sliderListener4 != null) {
                    ((bo2) sliderListener4).c((o44) this.c);
                }
                break;
            case 19:
                b44 sliderListener5 = ((PanelFire) this.b).getSliderListener();
                if (sliderListener5 != null) {
                    ((bo2) sliderListener5).c((o44) this.c);
                }
                break;
            case 20:
                b44 sliderListener6 = ((PanelHorizontalAndroid) this.b).getSliderListener();
                if (sliderListener6 != null) {
                    ((bo2) sliderListener6).c((o44) this.c);
                }
                break;
            case 21:
                b44 sliderListener7 = ((PanelHorizontalEmoji) this.b).getSliderListener();
                if (sliderListener7 != null) {
                    ((bo2) sliderListener7).c((o44) this.c);
                }
                break;
            case 22:
                b44 sliderListener8 = ((PanelHorizontalIOSAlt) this.b).getSliderListener();
                if (sliderListener8 != null) {
                    ((bo2) sliderListener8).c((o44) this.c);
                }
                break;
            case 23:
                b44 sliderListener9 = ((PanelHorizontalOneUi) this.b).getSliderListener();
                if (sliderListener9 != null) {
                    ((bo2) sliderListener9).c((o44) this.c);
                }
                break;
            case 24:
                b44 sliderListener10 = ((PanelHorizontalRubber) this.b).getSliderListener();
                if (sliderListener10 != null) {
                    ((bo2) sliderListener10).c((o44) this.c);
                }
                break;
            case 25:
                b44 sliderListener11 = ((PanelHorizontalWindowsPhone) this.b).getSliderListener();
                if (sliderListener11 != null) {
                    ((bo2) sliderListener11).c((o44) this.c);
                }
                break;
            case 26:
            default:
                b44 sliderListener12 = ((PanelOneUi3) this.b).getSliderListener();
                if (sliderListener12 != null) {
                    ((bo2) sliderListener12).c((o44) this.c);
                }
                break;
            case 27:
                b44 sliderListener13 = ((PanelMIUI) this.b).getSliderListener();
                if (sliderListener13 != null) {
                    ((bo2) sliderListener13).c((o44) this.c);
                }
                break;
            case 28:
                b44 sliderListener14 = ((PanelOneUi) this.b).getSliderListener();
                if (sliderListener14 != null) {
                    ((bo2) sliderListener14).c((o44) this.c);
                }
                break;
        }
    }

    @Override // defpackage.wk1
    public Uri f() {
        return (Uri) this.d;
    }

    @Override // defpackage.wk1
    public Object g() {
        return null;
    }

    @Override // defpackage.wk1
    public ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    public zi2 i() {
        UUID uuid = (UUID) this.b;
        og4 og4Var = (og4) this.c;
        HashSet hashSet = (HashSet) this.d;
        zi2 zi2Var = new zi2();
        zi2Var.a = uuid;
        zi2Var.b = og4Var;
        zi2Var.c = hashSet;
        cd0 cd0Var = og4Var.j;
        boolean z = cd0Var.h.a.size() > 0 || cd0Var.d || cd0Var.b || cd0Var.c;
        if (((og4) this.c).q && z) {
            xw.l("Expedited jobs only support network and storage constraints");
            return null;
        }
        this.b = UUID.randomUUID();
        og4 og4Var2 = (og4) this.c;
        og4 og4Var3 = new og4();
        og4Var3.b = 1;
        ak0 ak0Var = ak0.c;
        og4Var3.e = ak0Var;
        og4Var3.f = ak0Var;
        og4Var3.j = cd0.i;
        og4Var3.l = 1;
        og4Var3.m = 30000L;
        og4Var3.p = -1L;
        og4Var3.r = 1;
        og4Var3.a = og4Var2.a;
        og4Var3.c = og4Var2.c;
        og4Var3.b = og4Var2.b;
        og4Var3.d = og4Var2.d;
        og4Var3.e = new ak0(og4Var2.e);
        og4Var3.f = new ak0(og4Var2.f);
        og4Var3.g = og4Var2.g;
        og4Var3.h = og4Var2.h;
        og4Var3.i = og4Var2.i;
        cd0 cd0Var2 = og4Var2.j;
        cd0 cd0Var3 = new cd0();
        cd0Var3.a = 1;
        cd0Var3.f = -1L;
        cd0Var3.g = -1L;
        cd0Var3.h = new ae0();
        cd0Var3.b = cd0Var2.b;
        cd0Var3.c = cd0Var2.c;
        cd0Var3.a = cd0Var2.a;
        cd0Var3.d = cd0Var2.d;
        cd0Var3.e = cd0Var2.e;
        cd0Var3.h = cd0Var2.h;
        og4Var3.j = cd0Var3;
        og4Var3.k = og4Var2.k;
        og4Var3.l = og4Var2.l;
        og4Var3.m = og4Var2.m;
        og4Var3.n = og4Var2.n;
        og4Var3.o = og4Var2.o;
        og4Var3.p = og4Var2.p;
        og4Var3.q = og4Var2.q;
        og4Var3.r = og4Var2.r;
        this.c = og4Var3;
        og4Var3.a = ((UUID) this.b).toString();
        return zi2Var;
    }

    @Override // defpackage.lm3
    public void k(int i) {
        long j;
        String string;
        PanelMIUI panelMIUI = (PanelMIUI) this.b;
        MIUISlideTrack mIUISlideTrack = (MIUISlideTrack) this.c;
        if (i >= 0) {
            long[] jArr = (long[]) this.d;
            if (i < 5) {
                long j2 = jArr[i];
                if (j2 >= 7200000) {
                    j = (j2 / 3600000) % 60;
                    string = mIUISlideTrack.getContext().getString(R.string.hours);
                } else if (j2 >= 3600000) {
                    j = (j2 / 3600000) % 60;
                    string = mIUISlideTrack.getContext().getString(R.string.hour);
                } else if (j2 >= 120000) {
                    j = (j2 / 60000) % 60;
                    string = mIUISlideTrack.getContext().getString(R.string.minutes);
                } else if (j2 >= 2000) {
                    j = (j2 / 1000) % 60;
                    string = "seconds";
                } else {
                    if (j2 < 1000) {
                        return;
                    }
                    j = (j2 / 1000) % 60;
                    string = "second";
                }
                string.getClass();
                gc4 gc4Var = panelMIUI.a0;
                if (gc4Var == null) {
                    um1.w("toolsBinding");
                    throw null;
                }
                gc4Var.b.setText(j + " " + string);
                return;
            }
        }
        gc4 gc4Var2 = panelMIUI.a0;
        if (gc4Var2 != null) {
            gc4Var2.b.setText(mIUISlideTrack.getContext().getString(R.string.off));
        } else {
            um1.w("toolsBinding");
            throw null;
        }
    }

    @Override // defpackage.lm3
    public void l() {
        PanelMIUI panelMIUI = (PanelMIUI) this.b;
        gc4 gc4Var = panelMIUI.a0;
        if (gc4Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var.o.animate().alpha(0.0f).withEndAction(new in2(panelMIUI, 1)).start();
        gc4 gc4Var2 = panelMIUI.a0;
        if (gc4Var2 == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var2.b.setText(((MIUISlideTrack) this.c).getContext().getString(R.string.off));
        gc4 gc4Var3 = panelMIUI.a0;
        if (gc4Var3 != null) {
            gc4Var3.b.animate().alpha(1.0f).withStartAction(new in2(panelMIUI, 2)).start();
        } else {
            um1.w("toolsBinding");
            throw null;
        }
    }

    @Override // defpackage.lm3
    public void n() {
        PanelMIUI panelMIUI = (PanelMIUI) this.b;
        gc4 gc4Var = panelMIUI.a0;
        if (gc4Var == null) {
            um1.w("toolsBinding");
            throw null;
        }
        gc4Var.o.animate().alpha(1.0f).withStartAction(new in2(panelMIUI, 3)).start();
        gc4 gc4Var2 = panelMIUI.a0;
        if (gc4Var2 != null) {
            gc4Var2.b.animate().alpha(0.0f).withEndAction(new in2(panelMIUI, 4)).start();
        } else {
            um1.w("toolsBinding");
            throw null;
        }
    }

    public os1 p(int i) {
        List list = (List) this.b;
        if (i < 0 || i >= list.size()) {
            ms1.j(list.size(), pk4.r(i, "Invalid index ", " for keyset of size "));
            return null;
        }
        os1 os1Var = (os1) list.get(i);
        if (!v(os1Var.b)) {
            xw.p(pk4.l(i, "Keyset-Entry at position ", " has wrong status"));
            return null;
        }
        if (!os1Var.f) {
            return (os1) list.get(i);
        }
        xw.p(pk4.l(i, "Keyset-Entry at position ", " didn't parse correctly"));
        return null;
    }

    @Override // defpackage.lm3
    public void q(int i) {
    }

    public ls1 r() {
        try {
            is1 is1VarC = ls1.C();
            for (os1 os1Var : (List) this.b) {
                jw jwVarA = os1Var.a();
                int i = os1Var.d;
                ks1 ks1VarJ = j(jwVarA, os1Var.b, i);
                is1VarC.g();
                ls1.x((ls1) is1VarC.b, ks1VarJ);
                if (os1Var.e) {
                    is1VarC.g();
                    ls1.w((ls1) is1VarC.b, i);
                }
            }
            return (ls1) is1VarC.c();
        } catch (GeneralSecurityException e) {
            zz0.q(e);
            return null;
        }
    }

    public os1 s() {
        for (os1 os1Var : (List) this.b) {
            if (os1Var != null && os1Var.e) {
                if (os1Var.c == n9.f) {
                    return os1Var;
                }
                xw.p("Keyset has primary which isn't enabled");
                return null;
            }
        }
        xw.p("Keyset has no valid primary");
        return null;
    }

    public Object t() throws GeneralSecurityException {
        my myVarG;
        List arrayList;
        my myVarG2;
        List list;
        my myVarG3;
        List list2;
        my myVarG4;
        List arrayList2;
        List list3 = (List) this.b;
        bk1 bk1Var = (bk1) this.d;
        ls1 ls1VarR = (bk1Var == null ? this : bk1Var).r();
        int i = l74.a;
        int iB = ls1VarR.B();
        int i2 = 0;
        boolean z = true;
        int i3 = 0;
        boolean z2 = false;
        for (ks1 ks1Var : ls1VarR.A()) {
            if (ks1Var.D() == zr1.ENABLED) {
                if (!ks1Var.E()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(ks1Var.B())));
                }
                if (ks1Var.C() == ol2.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(ks1Var.B())));
                }
                if (ks1Var.D() == zr1.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(ks1Var.B())));
                }
                if (ks1Var.B() == iB) {
                    if (z2) {
                        ki4.s("keyset contains multiple primary keys");
                        return null;
                    }
                    z2 = true;
                }
                if (ks1Var.A().A() != jr1.ASYMMETRIC_PUBLIC) {
                    z = false;
                }
                i3++;
            }
        }
        if (i3 == 0) {
            ki4.s("keyset must contain at least one ENABLED key");
            return null;
        }
        if (!z2 && !z) {
            ki4.s("keyset doesn't contain a valid primary key");
            return null;
        }
        for (int i4 = 0; i4 < list3.size(); i4++) {
            if (((os1) list3.get(i4)).f || !v(((os1) list3.get(i4)).b)) {
                ks1 ks1VarY = ls1VarR.y(i4);
                StringBuilder sbR = pk4.r(i4, "Key parsing of key with index ", " and type_url ");
                sbR.append(ks1VarY.A().B());
                sbR.append(" failed, unable to get primitive");
                throw new GeneralSecurityException(sbR.toString());
            }
        }
        if (bk1Var == null) {
            bk1Var = this;
        }
        ba2 ba2Var = (ba2) this.c;
        bx2 bx2Var = (bx2) ic2.b.a.get();
        HashMap map = bx2Var.b;
        if (!map.containsKey(cz2.class)) {
            ms1.l(cz2.class, "No wrapper found for ");
            return null;
        }
        y7 y7Var = (y7) map.get(cz2.class);
        h7 h7Var = new h7(16, bx2Var, y7Var);
        switch (y7Var.a) {
            case 0:
                HashMap map2 = new HashMap();
                while (i2 < ((List) bk1Var.b).size()) {
                    os1 os1VarP = bk1Var.p(i2);
                    if (os1VarP.c.equals(n9.f)) {
                        jw jwVarA = os1VarP.a();
                        if (jwVarA instanceof v7) {
                            myVarG = ((v7) jwVarA).G();
                        } else {
                            if (!(jwVarA instanceof fv1)) {
                                throw new GeneralSecurityException("Cannot get output prefix for key of class " + jwVarA.getClass().getName() + " with parameters " + jwVarA.s());
                            }
                            myVarG = ((fv1) jwVarA).G();
                        }
                        ul5 ul5Var = new ul5(10);
                        byte[] bArr = myVarG.a;
                        if (bArr.length != 0 && bArr.length != 5) {
                            ki4.s("PrefixMap only supports 0 and 5 byte prefixes");
                            return null;
                        }
                        if (map2.containsKey(myVarG)) {
                            arrayList = (List) map2.get(myVarG);
                        } else {
                            arrayList = new ArrayList();
                            map2.put(myVarG, arrayList);
                        }
                        arrayList.add(ul5Var);
                    }
                    i2++;
                }
                if (!ba2Var.a.isEmpty()) {
                    cc2.b.a().getClass();
                }
                bk1Var.s();
                return new x7();
            case 1:
                os1 os1VarS = bk1Var.s();
                HashMap map3 = new HashMap();
                while (i2 < ((List) bk1Var.b).size()) {
                    os1 os1VarP2 = bk1Var.p(i2);
                    if (os1VarP2.c.equals(n9.f)) {
                        f30 f30Var = (f30) h7Var.f(os1VarP2);
                        jw jwVarA2 = os1VarP2.a();
                        if (jwVarA2 instanceof k22) {
                            myVarG2 = ((k22) jwVarA2).G();
                        } else {
                            if (!(jwVarA2 instanceof fv1)) {
                                throw new GeneralSecurityException("Cannot get output prefix for key of class " + jwVarA2.getClass().getName() + " with parameters " + jwVarA2.s());
                            }
                            myVarG2 = ((fv1) jwVarA2).G();
                        }
                        byte[] bArr2 = myVarG2.a;
                        if (bArr2.length != 0 && bArr2.length != 5) {
                            ki4.s("PrefixMap only supports 0 and 5 byte prefixes");
                            return null;
                        }
                        if (map3.containsKey(myVarG2)) {
                            list = (List) map3.get(myVarG2);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            map3.put(myVarG2, arrayList3);
                            list = arrayList3;
                        }
                        list.add(f30Var);
                    }
                    i2++;
                }
                return new f30();
            case 2:
                HashMap map4 = new HashMap();
                while (i2 < ((List) bk1Var.b).size()) {
                    os1 os1VarP3 = bk1Var.p(i2);
                    if (os1VarP3.c.equals(n9.f)) {
                        jw jwVarA3 = os1VarP3.a();
                        if (jwVarA3 instanceof k22) {
                            myVarG3 = ((k22) jwVarA3).G();
                        } else {
                            if (!(jwVarA3 instanceof fv1)) {
                                throw new GeneralSecurityException("Cannot get output prefix for key of class " + jwVarA3.getClass().getName() + " with parameters " + jwVarA3.s());
                            }
                            myVarG3 = ((fv1) jwVarA3).G();
                        }
                        u11 u11Var = new u11(9);
                        byte[] bArr3 = myVarG3.a;
                        if (bArr3.length != 0 && bArr3.length != 5) {
                            ki4.s("PrefixMap only supports 0 and 5 byte prefixes");
                            return null;
                        }
                        if (map4.containsKey(myVarG3)) {
                            list2 = (List) map4.get(myVarG3);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            map4.put(myVarG3, arrayList4);
                            list2 = arrayList4;
                        }
                        list2.add(u11Var);
                    }
                    i2++;
                }
                if (!ba2Var.a.isEmpty()) {
                    cc2.b.a().getClass();
                }
                bk1Var.s();
                return new uw2();
            case 3:
                if (!ba2Var.a.isEmpty()) {
                    cc2.b.a().getClass();
                }
                new z51((bz2) h7Var.f(bk1Var.s()), bk1Var.s().d);
                return new et0();
            default:
                HashMap map5 = new HashMap();
                while (i2 < ((List) bk1Var.b).size()) {
                    os1 os1VarP4 = bk1Var.p(i2);
                    if (os1VarP4.c.equals(n9.f)) {
                        cz2 cz2Var = (cz2) h7Var.f(os1VarP4);
                        jw jwVarA4 = os1VarP4.a();
                        if (jwVarA4 instanceof sl3) {
                            myVarG4 = ((sl3) jwVarA4).G();
                        } else {
                            if (!(jwVarA4 instanceof fv1)) {
                                throw new GeneralSecurityException("Cannot get output prefix for key of class " + jwVarA4.getClass().getName() + " with parameters " + jwVarA4.s());
                            }
                            myVarG4 = ((fv1) jwVarA4).G();
                        }
                        dz2 dz2Var = new dz2(cz2Var, os1VarP4.d);
                        byte[] bArr4 = myVarG4.a;
                        if (bArr4.length != 0 && bArr4.length != 5) {
                            ki4.s("PrefixMap only supports 0 and 5 byte prefixes");
                            return null;
                        }
                        if (map5.containsKey(myVarG4)) {
                            arrayList2 = (List) map5.get(myVarG4);
                        } else {
                            arrayList2 = new ArrayList();
                            map5.put(myVarG4, arrayList2);
                        }
                        arrayList2.add(dz2Var);
                    }
                    i2++;
                }
                if (!ba2Var.a.isEmpty()) {
                    cc2.b.a().getClass();
                }
                return new ez2(new ew2(map5));
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                ls1 ls1VarR = r();
                int i = l74.a;
                ps1 ps1VarY = ss1.y();
                int iB = ls1VarR.B();
                ps1VarY.g();
                ss1.w((ss1) ps1VarY.b, iB);
                for (ks1 ks1Var : ls1VarR.A()) {
                    qs1 qs1VarA = rs1.A();
                    String strB = ks1Var.A().B();
                    qs1VarA.g();
                    rs1.w((rs1) qs1VarA.b, strB);
                    zr1 zr1VarD = ks1Var.D();
                    qs1VarA.g();
                    rs1.y((rs1) qs1VarA.b, zr1VarD);
                    ol2 ol2VarC = ks1Var.C();
                    qs1VarA.g();
                    rs1.x((rs1) qs1VarA.b, ol2VarC);
                    int iB2 = ks1Var.B();
                    qs1VarA.g();
                    rs1.z((rs1) qs1VarA.b, iB2);
                    rs1 rs1Var = (rs1) qs1VarA.c();
                    ps1VarY.g();
                    ss1.x((ss1) ps1VarY.b, rs1Var);
                }
                return ((ss1) ps1VarY.c()).toString();
            case 10:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                l92 l92Var = (l92) ((l92) this.c).c;
                String str = "";
                while (l92Var != null) {
                    Object obj = l92Var.b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    l92Var = (l92) l92Var.c;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void w(u74 u74Var) {
        ((s15) ((s15) this.b).c).b = u74Var;
        ((PageIndicatorView2) this.d).invalidate();
    }

    public void y(cp cpVar, int i, boolean z) {
        yo yoVar = (yo) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = cpVar.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        dx2 dx2Var = cpVar.c;
        adler32.update(byteBufferAllocate.putInt(fx2.a(dx2Var)).array());
        byte[] bArr = cpVar.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        wx4.w("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", cpVar);
                        return;
                    }
                }
            }
        }
        Cursor cursorRawQuery = ((qb3) this.c).b().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(fx2.a(dx2Var))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(yoVar.a(dx2Var, jLongValue, i));
            Set set = ((zo) yoVar.b.get(dx2Var)).c;
            if (set.contains(jd3.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(jd3.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(jd3.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", fx2.a(dx2Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {cpVar, Integer.valueOf(value), Long.valueOf(yoVar.a(dx2Var, jLongValue, i)), lValueOf, Integer.valueOf(i)};
            String strE = wx4.E("JobInfoScheduler");
            if (Log.isLoggable(strE, 3)) {
                Log.d(strE, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void z() {
        ((CoordinatorLayout) this.b).addView((CardView) ((q7) this.c).a);
        CardView cardView = (CardView) this.d;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        layoutParams.getClass();
        pe0 pe0Var = (pe0) layoutParams;
        pe0Var.c = 81;
        Context context = cardView.getContext();
        ((ViewGroup.MarginLayoutParams) pe0Var).bottomMargin = nm4.f(context, 24, context);
        Context context2 = cardView.getContext();
        context2.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context2.getSystemService("window");
        systemService.getClass();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (i2 < i) {
            i = i2;
        }
        ((ViewGroup.MarginLayoutParams) pe0Var).width = (int) (((double) i) * 0.7d);
        cardView.startAnimation(u(null, 1.0f, 0.0f, false));
    }

    public bk1(CoordinatorLayout coordinatorLayout) {
        this.a = 4;
        this.b = coordinatorLayout;
        View viewInflate = LayoutInflater.from(coordinatorLayout.getContext()).inflate(R.layout.lower_dialog, (ViewGroup) null, false);
        int i = R.id.content;
        CardView cardView = (CardView) jg0.l(viewInflate, R.id.content);
        if (cardView != null) {
            i = R.id.icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(viewInflate, R.id.icon);
            if (appCompatImageView != null) {
                i = R.id.negative_btn;
                Button button = (Button) jg0.l(viewInflate, R.id.negative_btn);
                if (button != null) {
                    i = R.id.positive_btn;
                    Button button2 = (Button) jg0.l(viewInflate, R.id.positive_btn);
                    if (button2 != null) {
                        i = R.id.text;
                        TextView textView = (TextView) jg0.l(viewInflate, R.id.text);
                        if (textView != null) {
                            CardView cardView2 = (CardView) viewInflate;
                            this.c = new q7(cardView2, cardView, appCompatImageView, button, button2, textView);
                            cardView2.getClass();
                            this.d = cardView2;
                            return;
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        throw null;
    }

    public bk1(List list) {
        this.a = 7;
        this.d = list;
        this.b = new ArrayList(list.size());
        this.c = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ((ArrayList) this.b).add(new yi3((List) ((b42) list.get(i)).b.b));
            ((ArrayList) this.c).add(((b42) list.get(i)).c.g());
        }
    }

    public bk1(y13 y13Var) {
        this.a = 12;
        this.b = new qm(0);
        this.c = new jg(1);
        this.d = new z90(2, this, y13Var);
    }

    public bk1(h42 h42Var, View view) {
        Object i42Var;
        this.a = 8;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            i42Var = new k42();
        } else {
            i42Var = i >= 33 ? new i42() : null;
        }
        this.b = i42Var;
        this.c = h42Var;
        this.d = view;
    }

    public bk1(Runnable runnable) {
        this.a = 9;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public /* synthetic */ bk1(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public bk1(Class cls) {
        this.a = 14;
        HashSet hashSet = new HashSet();
        this.d = hashSet;
        this.b = UUID.randomUUID();
        this.c = new og4(((UUID) this.b).toString(), cls.getName());
        hashSet.add(cls.getName());
        ((og4) this.c).d = OverwritingInputMerger.class.getName();
    }

    public bk1(String str) {
        this.a = 10;
        l92 l92Var = new l92(1, false);
        this.c = l92Var;
        this.d = l92Var;
        this.b = str;
    }

    public bk1(int i) {
        this.a = i;
        switch (i) {
            case 11:
                String string = UUID.randomUUID().toString();
                string.getClass();
                ly lyVar = ly.d;
                this.b = xm5.n(string);
                this.c = ob2.e;
                this.d = new ArrayList();
                break;
        }
    }

    public bk1(List list, ba2 ba2Var) throws GeneralSecurityException {
        this.a = 3;
        this.b = list;
        this.c = ba2Var;
        if (((AtomicBoolean) gb1.a.b).get()) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                os1 os1Var = (os1) it.next();
                int i = os1Var.d;
                if (!hashSet.contains(Integer.valueOf(i))) {
                    hashSet.add(Integer.valueOf(i));
                    if (os1Var.e) {
                        z = true;
                    }
                } else {
                    throw new GeneralSecurityException(pk4.l(i, "KeyID ", " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                }
            }
            if (!z) {
                ki4.s("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                throw null;
            }
        }
        this.d = null;
    }
}
