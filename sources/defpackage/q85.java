package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.work.ListenableWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.hanks.htextview.evaporate.EvaporateTextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q85 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public q85(tm0 tm0Var, ArrayList arrayList, kp3 kp3Var) {
        this.a = 6;
        this.b = arrayList;
        this.c = kp3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:20|(1:22)(27:25|307|26|27|(1:30)(23:32|(1:34)|305|35|(7:37|(1:39)(1:41)|303|42|311|43|44)|24|48|(2:50|(2:52|(2:54|(2:56|(2:58|(2:60|(1:62)(1:63))(1:64))(1:65))(1:66))(1:67))(1:68))(1:69)|70|299|71|(1:73)(1:74)|75|(1:77)|78|81|(1:83)(7:85|(0)(1:88)|(3:301|90|(1:92)(1:93))(0)|(2:99|(1:101)(4:102|(3:105|(1:317)(1:318)|103)|316|108))(1:108)|(1:110)(1:111)|112|(30:114|(1:116)(1:117)|118|(1:120)|121|(1:123)(1:124)|125|(2:127|(4:132|(1:134)(2:135|(1:137)(1:138))|139|(1:141))(1:(5:131|132|(0)(0)|139|(0))(1:142)))(0)|143|(19:148|(1:150)|(1:164)(1:165)|166|(1:168)|169|(2:174|(2:180|(2:187|(2:188|(1:313)(2:190|(2:314|192)(1:315))))(0))(1:179))(1:173)|193|(3:197|(1:199)|200)|201|(1:203)(1:204)|205|(1:209)|210|(3:212|(7:214|(1:216)(1:217)|218|(1:220)|221|(4:225|(1:227)|228|(1:230))|231)(1:233)|232)(10:234|(2:236|(2:249|250)(3:239|(5:241|(1:243)(1:244)|245|(1:247)|248)(0)|250))(1:251)|252|(1:254)|255|309|256|257|261|(5:263|(1:265)(1:266)|(1:270)|(1:272)|273))|274|(3:276|(1:278)(1:279)|(5:281|(1:283)|284|(1:286)|287))|288|289)(1:147)|151|(1:162)|161|(0)(0)|166|(0)|169|(3:171|174|(3:177|180|(4:183|185|187|(3:188|(0)(0)|315))(0))(0))(0)|193|(4:195|197|(0)|200)(0)|201|(0)(0)|205|(2:207|209)|210|(0)(0)|274|(0)|288|289)(2:290|291))|84|(0)(0)|(0)(0)|(0)(0)|112|(0)(0))|31|305|35|(0)(0)|24|48|(0)(0)|70|299|71|(0)(0)|75|(0)|78|81|(0)(0)|84|(0)(0)|(0)(0)|(0)(0)|112|(0)(0))|23|24|48|(0)(0)|70|299|71|(0)(0)|75|(0)|78|81|(0)(0)|84|(0)(0)|(0)(0)|(0)(0)|112|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(26:25|(2:307|26)|27|(1:30)(23:32|(1:34)|305|35|(7:37|(1:39)(1:41)|303|42|311|43|44)|24|48|(2:50|(2:52|(2:54|(2:56|(2:58|(2:60|(1:62)(1:63))(1:64))(1:65))(1:66))(1:67))(1:68))(1:69)|70|299|71|(1:73)(1:74)|75|(1:77)|78|81|(1:83)(7:85|(0)(1:88)|(3:301|90|(1:92)(1:93))(0)|(2:99|(1:101)(4:102|(3:105|(1:317)(1:318)|103)|316|108))(1:108)|(1:110)(1:111)|112|(30:114|(1:116)(1:117)|118|(1:120)|121|(1:123)(1:124)|125|(2:127|(4:132|(1:134)(2:135|(1:137)(1:138))|139|(1:141))(1:(5:131|132|(0)(0)|139|(0))(1:142)))(0)|143|(19:148|(1:150)|(1:164)(1:165)|166|(1:168)|169|(2:174|(2:180|(2:187|(2:188|(1:313)(2:190|(2:314|192)(1:315))))(0))(1:179))(1:173)|193|(3:197|(1:199)|200)|201|(1:203)(1:204)|205|(1:209)|210|(3:212|(7:214|(1:216)(1:217)|218|(1:220)|221|(4:225|(1:227)|228|(1:230))|231)(1:233)|232)(10:234|(2:236|(2:249|250)(3:239|(5:241|(1:243)(1:244)|245|(1:247)|248)(0)|250))(1:251)|252|(1:254)|255|309|256|257|261|(5:263|(1:265)(1:266)|(1:270)|(1:272)|273))|274|(3:276|(1:278)(1:279)|(5:281|(1:283)|284|(1:286)|287))|288|289)(1:147)|151|(1:162)|161|(0)(0)|166|(0)|169|(3:171|174|(3:177|180|(4:183|185|187|(3:188|(0)(0)|315))(0))(0))(0)|193|(4:195|197|(0)|200)(0)|201|(0)(0)|205|(2:207|209)|210|(0)(0)|274|(0)|288|289)(2:290|291))|84|(0)(0)|(0)(0)|(0)(0)|112|(0)(0))|31|305|35|(0)(0)|24|48|(0)(0)|70|299|71|(0)(0)|75|(0)|78|81|(0)(0)|84|(0)(0)|(0)(0)|(0)(0)|112|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x018e, code lost:
    
        r6 = "Unknown";
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0251, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0252, code lost:
    
        defpackage.ji5.l(r15);
        r15.g.d(defpackage.if5.x(r5), r0, "Fetching Google App Id failed with exception. appId");
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0293 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x058b A[EDGE_INSN: B:313:0x058b->B:193:0x058b BREAK  A[LOOP:0: B:188:0x0576->B:315:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0171 A[Catch: NameNotFoundException -> 0x018e, TryCatch #3 {NameNotFoundException -> 0x018e, blocks: (B:35:0x0166, B:37:0x0171, B:39:0x017d), top: B:305:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0241 A[Catch: IllegalStateException -> 0x0251, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0251, blocks: (B:71:0x022f, B:75:0x023d, B:77:0x0241), top: B:299:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02bb  */
    /* JADX WARN: Type inference failed for: r0v46, types: [yn5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2171
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q85.a():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thD;
        lh1 vx5Var;
        Object[] objArr = 0;
        objArr = 0;
        Object[] objArr2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ig igVar = (ig) this.c;
                q95 q95Var = (q95) this.b;
                if ((q95Var instanceof x75) && (thD = ((x75) q95Var).d()) != null) {
                    igVar.c(thD);
                    return;
                }
                try {
                    if (!q95Var.isDone()) {
                        throw new IllegalStateException(cf1.U("Future was expected to be done: %s", q95Var));
                    }
                    while (true) {
                        try {
                            Object obj = q95Var.get();
                            if (objArr != 0) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int iIntValue = num.intValue();
                            r85 r85Var = (r85) igVar.d;
                            if (iIntValue <= 0) {
                                ((Runnable) igVar.c).run();
                                return;
                            }
                            int i2 = igVar.a;
                            int iIntValue2 = num.intValue();
                            r85Var.getClass();
                            zt ztVarA = r95.a(iIntValue2, "Billing override value was set by a license tester.");
                            r85Var.L(93, i2, ztVarA);
                            ((ld0) igVar.b).accept(ztVarA);
                            return;
                        } catch (InterruptedException unused) {
                            objArr = 1;
                        } catch (Throwable th) {
                            if (objArr != 0) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    igVar.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    igVar.c(th2);
                    return;
                }
                break;
            case 1:
                ((k5) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = l5.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        l5.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 3:
                gj2 gj2Var = (gj2) this.b;
                Typeface typeface = (Typeface) this.c;
                ei4 ei4Var = (ei4) gj2Var.a;
                if (ei4Var != null) {
                    ei4Var.w(typeface);
                    return;
                }
                return;
            case 4:
                synchronized (((ConstraintTrackingWorker) this.c).g) {
                    boolean z = ((ConstraintTrackingWorker) this.c).h;
                    bi3 bi3Var = ((ConstraintTrackingWorker) this.c).i;
                    if (z) {
                        bi3Var.j(new oy1());
                    } else {
                        bi3Var.l((my1) this.b);
                    }
                    break;
                }
                return;
            case 5:
                hm0 hm0Var = (hm0) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    fm0 fm0Var = (fm0) obj4;
                    ArrayList arrayList2 = hm0Var.r;
                    o33 o33Var = fm0Var.a;
                    View view = o33Var == null ? null : o33Var.a;
                    o33 o33Var2 = fm0Var.b;
                    View view2 = o33Var2 != null ? o33Var2.a : null;
                    if (view != null) {
                        ViewPropertyAnimator duration = view.animate().setDuration(hm0Var.f);
                        arrayList2.add(fm0Var.a);
                        duration.translationX(fm0Var.e - fm0Var.c);
                        duration.translationY(fm0Var.f - fm0Var.d);
                        duration.alpha(0.0f).setListener(new em0(hm0Var, fm0Var, duration, view, 0)).start();
                    }
                    if (view2 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                        arrayList2.add(fm0Var.b);
                        viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(hm0Var.f).alpha(1.0f).setListener(new em0(hm0Var, fm0Var, viewPropertyAnimatorAnimate, view2, 1)).start();
                    }
                }
                arrayList.clear();
                hm0Var.n.remove(arrayList);
                return;
            case 6:
                ArrayList arrayList3 = (ArrayList) this.b;
                kp3 kp3Var = (kp3) this.c;
                if (arrayList3.contains(kp3Var)) {
                    arrayList3.remove(kp3Var);
                    s82.a(kp3Var.c.E, kp3Var.a);
                    return;
                }
                return;
            case 7:
                hx0 hx0Var = (hx0) this.c;
                EvaporateTextView evaporateTextView = hx0Var.e;
                if (evaporateTextView == null || evaporateTextView.getLayout() == null) {
                    return;
                }
                hx0Var.j = hx0Var.e.getLayout().getLineLeft(0);
                CharSequence charSequence = (CharSequence) this.b;
                hx0Var.e.setText(charSequence);
                hx0Var.b = hx0Var.a;
                hx0Var.a = charSequence;
                hx0Var.a();
                ArrayList arrayList4 = hx0Var.n;
                arrayList4.clear();
                CharSequence charSequence2 = hx0Var.b;
                CharSequence charSequence3 = hx0Var.a;
                ArrayList arrayList5 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < charSequence2.length(); i3++) {
                    char cCharAt = charSequence2.charAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= charSequence3.length()) {
                        }
                        if (hashSet.contains(Integer.valueOf(i4)) || cCharAt != charSequence3.charAt(i4)) {
                            i4++;
                        } else {
                            hashSet.add(Integer.valueOf(i4));
                            d20 d20Var = new d20();
                            d20Var.a = i3;
                            d20Var.b = i4;
                            arrayList5.add(d20Var);
                        }
                        break;
                    }
                }
                arrayList4.addAll(arrayList5);
                Rect rect = new Rect();
                hx0Var.c.getTextBounds(hx0Var.a.toString(), 0, hx0Var.a.length(), rect);
                hx0Var.m = rect.height();
                int length = hx0Var.a.length();
                if (length <= 0) {
                    length = 1;
                }
                float f = hx0Var.k;
                hx0Var.o = (long) (((f / hx0Var.l) * (length - 1)) + f);
                hx0Var.p.cancel();
                hx0Var.p.setFloatValues(0.0f, 1.0f);
                hx0Var.p.setDuration(hx0Var.o);
                hx0Var.p.start();
                return;
            case 8:
                y25.t((gt1) this.b).resumeWith(wx4.v((Throwable) this.c));
                return;
            case 9:
                jm jmVar = (jm) this.c;
                Object obj5 = this.b;
                boolean z2 = jmVar.c.get();
                g15 g15Var = jmVar.e;
                if (z2) {
                    if (g15Var.h == jmVar) {
                        SystemClock.uptimeMillis();
                        g15Var.h = null;
                        g15Var.b();
                    }
                } else if (g15Var.g != jmVar) {
                    if (g15Var.h == jmVar) {
                        SystemClock.uptimeMillis();
                        g15Var.h = null;
                        g15Var.b();
                    }
                } else if (!g15Var.c) {
                    SystemClock.uptimeMillis();
                    g15Var.g = null;
                    az1 az1Var = g15Var.a;
                    if (az1Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            az1Var.j(obj5);
                        } else {
                            az1Var.h(obj5);
                        }
                    }
                }
                jmVar.b = 3;
                return;
            case 10:
                ((rz) this.c).C((yx0) this.b);
                return;
            case 11:
                pg3 pg3Var = (pg3) this.b;
                try {
                    ((Runnable) this.c).run();
                    return;
                } finally {
                    pg3Var.a();
                }
            case 12:
                tm0 tm0Var = (tm0) this.c;
                ArrayList arrayList6 = tm0Var.b;
                kp3 kp3Var2 = (kp3) this.b;
                arrayList6.remove(kp3Var2);
                tm0Var.c.remove(kp3Var2);
                return;
            case 13:
                eg4 eg4Var = (eg4) this.c;
                bi3 bi3Var2 = eg4Var.a;
                og4 og4Var = eg4Var.c;
                try {
                    h61 h61Var = (h61) ((bi3) this.b).get();
                    if (h61Var == null) {
                        throw new IllegalStateException("Worker was marked important (" + og4Var.c + ") but did not provide ForegroundInfo");
                    }
                    g02.e().b(eg4.g, "Updating notification for " + og4Var.c, new Throwable[0]);
                    ListenableWorker listenableWorker = eg4Var.d;
                    listenableWorker.e = true;
                    gg4 gg4Var = eg4Var.e;
                    Context context = eg4Var.b;
                    UUID uuid = listenableWorker.b.a;
                    gg4Var.getClass();
                    bi3 bi3Var3 = new bi3();
                    gg4Var.a.o(new fg4(gg4Var, bi3Var3, uuid, h61Var, context, 0));
                    bi3Var2.l(bi3Var3);
                    return;
                } catch (Throwable th4) {
                    bi3Var2.k(th4);
                    return;
                }
            case 14:
                h05 h05Var = (h05) this.c;
                t05 t05Var = (t05) this.b;
                pb0 pb0Var = t05Var.g;
                if (pb0Var.g == 0) {
                    a15 a15Var = t05Var.h;
                    n95.j(a15Var);
                    pb0 pb0Var2 = a15Var.h;
                    if (pb0Var2.g != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(pb0Var2)), new Exception());
                        h05Var.h.c(pb0Var2);
                        h05Var.g.disconnect();
                        return;
                    }
                    nv1 nv1Var = h05Var.h;
                    IBinder iBinder = a15Var.g;
                    if (iBinder == null) {
                        vx5Var = null;
                    } else {
                        int i5 = g4.b;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        vx5Var = iInterfaceQueryLocalInterface instanceof lh1 ? (lh1) iInterfaceQueryLocalInterface : new vx5(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                    }
                    Set set = h05Var.e;
                    nv1Var.getClass();
                    if (vx5Var == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        nv1Var.c(new pb0(4, null, null));
                    } else {
                        nv1Var.d = vx5Var;
                        nv1Var.e = set;
                        if (nv1Var.a) {
                            ((gh) nv1Var.b).getRemoteService(vx5Var, set);
                        }
                    }
                } else {
                    h05Var.h.c(pb0Var);
                }
                h05Var.g.disconnect();
                return;
            case 15:
                Context context2 = (Context) this.b;
                hx3 hx3Var = (hx3) this.c;
                try {
                    vg0.b(context2);
                    hx3Var.a(null);
                    return;
                } catch (Exception e3) {
                    hx3Var.a.o(e3);
                    return;
                }
            case 16:
                ut utVar = (ut) this.b;
                zt ztVar = (zt) this.c;
                ye2 ye2Var = (ye2) utVar.f.c;
                nv1 nv1Var2 = utVar.f;
                if (ye2Var != null) {
                    ((ye2) nv1Var2.c).o(ztVar, null);
                    return;
                } else {
                    z65.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                Future future = (Future) this.b;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.c;
                future.cancel(true);
                z65.h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                ut utVar2 = (ut) this.b;
                wa1 wa1Var = (wa1) this.c;
                zt ztVar2 = r95.k;
                utVar2.D(24, 7, ztVar2);
                h65 h65Var = k65.b;
                c75 c75Var = c75.e;
                q70 q70Var = (q70) wa1Var.b;
                ztVar2.getClass();
                q70Var.N(new wx2(ztVar2, c75Var));
                return;
            case 19:
                try {
                    ((ut) ((ps3) this.b).c).A.e((zt) this.c);
                    return;
                } catch (Throwable th5) {
                    z65.i("BillingClient", th5, "Exception calling onBillingSetupFinished.");
                    return;
                }
            case 20:
                gx3 gx3Var = (gx3) this.b;
                boolean z3 = ((ey5) gx3Var).d;
                a95 a95Var = (a95) this.c;
                if (z3) {
                    a95Var.d.p();
                    return;
                }
                try {
                    ((a95) this.c).d.m(a95Var.c.b(gx3Var));
                    return;
                } catch (kb3 e4) {
                    boolean z4 = e4.getCause() instanceof Exception;
                    a95 a95Var2 = (a95) this.c;
                    if (z4) {
                        a95Var2.d.o((Exception) e4.getCause());
                        return;
                    } else {
                        a95Var2.d.o(e4);
                        return;
                    }
                } catch (Exception e5) {
                    ((a95) this.c).d.o(e5);
                    return;
                }
            case 21:
                pn5 pn5Var = (pn5) this.b;
                hx3 hx3Var2 = (hx3) this.c;
                ey5 ey5Var = hx3Var2.a;
                Context context3 = (Context) pn5Var.b;
                String string = pn5.b(context3).getString("app_set_id", null);
                long j = pn5.b(context3).getLong("app_set_id_last_used_time", -1L);
                long j2 = j != -1 ? j + 33696000000L : -1L;
                if (string != null && System.currentTimeMillis() <= j2) {
                    try {
                        pn5.c(context3);
                    } catch (yl5 e6) {
                        ey5Var.o(e6);
                        return;
                    }
                    break;
                } else {
                    string = UUID.randomUUID().toString();
                    try {
                        if (!context3.getSharedPreferences("app_set_id_storage", 0).edit().putString("app_set_id", string).commit()) {
                            String strValueOf = String.valueOf(context3.getPackageName());
                            Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                            throw new yl5("Failed to store the app set ID.");
                        }
                        pn5.c(context3);
                        if (!context3.getSharedPreferences("app_set_id_storage", 0).edit().putLong("app_set_id_creation_time", System.currentTimeMillis()).commit()) {
                            String strValueOf2 = String.valueOf(context3.getPackageName());
                            Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                            throw new yl5("Failed to store the app set ID creation time.");
                        }
                    } catch (yl5 e7) {
                        ey5Var.o(e7);
                        return;
                    }
                }
                hx3Var2.a(new yk(string, 1));
                return;
            case 22:
                yq5 yq5VarO = ((AppMeasurementDynamiteService) this.c).a.o();
                m85 m85Var = (m85) this.b;
                yq5VarO.p();
                yq5VarO.q();
                yq5VarO.D(new rc0(22, yq5VarO, yq5VarO.F(false), m85Var, false));
                return;
            case 23:
                a();
                return;
            case 24:
                do5 do5Var = (do5) this.c;
                do5Var.p();
                do5Var.q();
                Bundle bundle = (Bundle) this.b;
                String string2 = bundle.getString("name");
                n95.g(string2);
                ji5 ji5Var = (ji5) do5Var.b;
                if (!ji5Var.d()) {
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.o.b("Conditional property not cleared since app measurement is disabled");
                    return;
                } else {
                    bu5 bu5Var = new bu5(0L, null, string2, "");
                    try {
                        iu5 iu5Var = ji5Var.i;
                        ji5.j(iu5Var);
                        bundle.getString("app_id");
                        ji5Var.o().I(new n35(bundle.getString("app_id"), "", bu5Var, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), iu5Var.R(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true)));
                        return;
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
            case 25:
                ((do5) this.c).G((Boolean) this.b, true);
                return;
            case 26:
                do5 do5Var2 = ((AppMeasurementDynamiteService) this.c).a.m;
                ji5.k(do5Var2);
                ol5 ol5Var = (ol5) this.b;
                do5Var2.p();
                do5Var2.q();
                bl5 bl5Var = do5Var2.e;
                if (ol5Var != bl5Var) {
                    n95.l("EventInterceptor already set.", bl5Var == null);
                }
                do5Var2.e = ol5Var;
                return;
            case 27:
                do5 do5Var3 = (do5) this.b;
                do5Var3.p();
                if (Build.VERSION.SDK_INT < 30) {
                    return;
                }
                List<is5> list = (List) this.c;
                ug5 ug5Var = ((ji5) do5Var3.b).e;
                ji5.j(ug5Var);
                SparseArray sparseArrayV = ug5Var.v();
                for (is5 is5Var : list) {
                    int i6 = is5Var.h;
                    if (!sparseArrayV.contains(i6) || ((Long) sparseArrayV.get(i6)).longValue() < is5Var.g) {
                        do5Var3.N().add(is5Var);
                    }
                }
                do5Var3.O();
                return;
            case 28:
                ji5 ji5Var2 = (ji5) ((do5) this.b).b;
                le5 le5VarQ = ji5Var2.q();
                String str = (String) this.c;
                String str2 = le5VarQ.r;
                if (str2 != null && !str2.equals(str)) {
                    objArr2 = 1;
                }
                le5VarQ.r = str;
                if (objArr2 != 0) {
                    ji5Var2.q().u();
                    return;
                }
                return;
            default:
                bg5 bg5Var = (bg5) this.c;
                synchronized (bg5Var.c) {
                    try {
                        si2 si2Var = (si2) bg5Var.d;
                        if (si2Var != null) {
                            si2Var.onSuccess(((gx3) this.b).g());
                        }
                    } finally {
                    }
                    break;
                }
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                x24 x24Var = new x24(q85.class.getSimpleName());
                ig igVar = (ig) this.c;
                ps3 ps3Var = new ps3(21, false);
                ((ps3) x24Var.d).c = ps3Var;
                x24Var.d = ps3Var;
                ps3Var.b = igVar;
                return x24Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ q85(int i, Object obj, Object obj2, boolean z) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ q85(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
