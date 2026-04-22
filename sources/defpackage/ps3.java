package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimation;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.VolumeApp;
import com.tombayley.volumepanel.app.ui.extensions.SwitcherXLayout;
import com.tombayley.volumepanel.app.ui.extensions.SwitcherXNoTouch;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ps3 implements bz, n7, ai2, ki2, z64, vt, zx5, y85 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public ps3(int i) {
        this.a = i;
        switch (i) {
            case 9:
                this.b = new ul3(0);
                this.c = new p02((Object) null);
                break;
            case 12:
                this.b = new wc2(new Reference[16]);
                this.c = new ReferenceQueue();
                break;
            case 17:
                mb1 mb1Var = mb1.d;
                this.b = new SparseIntArray();
                this.c = mb1Var;
                break;
            case 20:
                this.b = new HashMap();
                this.c = new r45(6);
                r45 r45Var = new r45(0);
                r55 r55Var = r55.BITWISE_AND;
                ArrayList arrayList = r45Var.a;
                arrayList.add(r55Var);
                arrayList.add(r55.BITWISE_LEFT_SHIFT);
                arrayList.add(r55.BITWISE_NOT);
                arrayList.add(r55.BITWISE_OR);
                arrayList.add(r55.BITWISE_RIGHT_SHIFT);
                arrayList.add(r55.BITWISE_UNSIGNED_RIGHT_SHIFT);
                arrayList.add(r55.BITWISE_XOR);
                s(r45Var);
                r45 r45Var2 = new r45(1);
                r55 r55Var2 = r55.EQUALS;
                ArrayList arrayList2 = r45Var2.a;
                arrayList2.add(r55Var2);
                arrayList2.add(r55.GREATER_THAN);
                arrayList2.add(r55.GREATER_THAN_EQUALS);
                arrayList2.add(r55.IDENTITY_EQUALS);
                arrayList2.add(r55.IDENTITY_NOT_EQUALS);
                arrayList2.add(r55.LESS_THAN);
                arrayList2.add(r55.LESS_THAN_EQUALS);
                arrayList2.add(r55.NOT_EQUALS);
                s(r45Var2);
                r45 r45Var3 = new r45(2);
                r55 r55Var3 = r55.APPLY;
                ArrayList arrayList3 = r45Var3.a;
                arrayList3.add(r55Var3);
                arrayList3.add(r55.BLOCK);
                arrayList3.add(r55.BREAK);
                arrayList3.add(r55.CASE);
                arrayList3.add(r55.DEFAULT);
                arrayList3.add(r55.CONTINUE);
                arrayList3.add(r55.DEFINE_FUNCTION);
                arrayList3.add(r55.FN);
                arrayList3.add(r55.IF);
                arrayList3.add(r55.QUOTE);
                arrayList3.add(r55.RETURN);
                arrayList3.add(r55.SWITCH);
                arrayList3.add(r55.TERNARY);
                s(r45Var3);
                r45 r45Var4 = new r45(3);
                r55 r55Var4 = r55.AND;
                ArrayList arrayList4 = r45Var4.a;
                arrayList4.add(r55Var4);
                arrayList4.add(r55.NOT);
                arrayList4.add(r55.OR);
                s(r45Var4);
                r45 r45Var5 = new r45(4);
                r55 r55Var5 = r55.FOR_IN;
                ArrayList arrayList5 = r45Var5.a;
                arrayList5.add(r55Var5);
                arrayList5.add(r55.FOR_IN_CONST);
                arrayList5.add(r55.FOR_IN_LET);
                arrayList5.add(r55.FOR_LET);
                arrayList5.add(r55.FOR_OF);
                arrayList5.add(r55.FOR_OF_CONST);
                arrayList5.add(r55.FOR_OF_LET);
                arrayList5.add(r55.WHILE);
                s(r45Var5);
                r45 r45Var6 = new r45(5);
                r55 r55Var6 = r55.ADD;
                ArrayList arrayList6 = r45Var6.a;
                arrayList6.add(r55Var6);
                arrayList6.add(r55.DIVIDE);
                arrayList6.add(r55.MODULUS);
                arrayList6.add(r55.MULTIPLY);
                arrayList6.add(r55.NEGATE);
                arrayList6.add(r55.POST_DECREMENT);
                arrayList6.add(r55.POST_INCREMENT);
                arrayList6.add(r55.PRE_DECREMENT);
                arrayList6.add(r55.PRE_INCREMENT);
                arrayList6.add(r55.SUBTRACT);
                s(r45Var6);
                r45 r45Var7 = new r45(7);
                r55 r55Var7 = r55.ASSIGN;
                ArrayList arrayList7 = r45Var7.a;
                arrayList7.add(r55Var7);
                arrayList7.add(r55.CONST);
                arrayList7.add(r55.CREATE_ARRAY);
                arrayList7.add(r55.CREATE_OBJECT);
                arrayList7.add(r55.EXPRESSION_LIST);
                arrayList7.add(r55.GET);
                arrayList7.add(r55.GET_INDEX);
                arrayList7.add(r55.GET_PROPERTY);
                arrayList7.add(r55.NULL);
                arrayList7.add(r55.SET_PROPERTY);
                arrayList7.add(r55.TYPEOF);
                arrayList7.add(r55.UNDEFINED);
                arrayList7.add(r55.VAR);
                s(r45Var7);
                break;
            default:
                this.b = new z51(28);
                this.c = new h22(16);
                break;
        }
    }

    public static ps3 f(View view) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(view, R.id.text);
        if (appCompatTextView != null) {
            return new ps3(2, (LinearLayout) view, appCompatTextView);
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.text)));
        return null;
    }

    public void A(dn5 dn5Var) {
        if (dn5Var == null) {
            return;
        }
        try {
            om5 om5VarP = pm5.p();
            om5VarP.e((fl5) this.b);
            om5VarP.c();
            pm5.o((pm5) om5VarP.b, dn5Var);
            ((gv) this.c).j((pm5) om5VarP.a());
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public void B(qj5 qj5Var, fl5 fl5Var) {
        if (qj5Var == null) {
            return;
        }
        try {
            om5 om5VarP = pm5.p();
            om5VarP.e(fl5Var);
            om5VarP.c();
            pm5.q((pm5) om5VarP.b, qj5Var);
            ((gv) this.c).j((pm5) om5VarP.a());
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public void C(bk5 bk5Var, fl5 fl5Var) {
        if (bk5Var == null) {
            return;
        }
        try {
            om5 om5VarP = pm5.p();
            om5VarP.e(fl5Var);
            om5VarP.c();
            pm5.r((pm5) om5VarP.b, bk5Var);
            ((gv) this.c).j((pm5) om5VarP.a());
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    @Override // defpackage.n7
    public void a() {
        vo2 vo2VarL = ((qt3) this.b).h0().l();
        vo2VarL.getClass();
        vo2VarL.x();
        MainActivity mainActivity = (MainActivity) this.c;
        el elVar = mainActivity.G;
        elVar.a = true;
        j5 j5Var = mainActivity.E;
        if (j5Var == null) {
            um1.w("binding");
            throw null;
        }
        elVar.a((AppBarLayout) j5Var.c, true);
        vo2 vo2Var = mainActivity.F;
        if (vo2Var != null) {
            vo2Var.y();
        } else {
            um1.w("panelStyle");
            throw null;
        }
    }

    @Override // defpackage.n7
    public void b(int i, boolean z) {
    }

    @Override // defpackage.z64
    public void c(o55 o55Var) {
        Activity activity = (Activity) this.b;
        gc0 gc0Var = (gc0) this.c;
        o55Var.getClass();
        w85.a();
        ((Queue) o55Var.f.h.get()).add(Long.valueOf(System.currentTimeMillis()));
        int i = 0;
        if (!o55Var.i.compareAndSet(false, true)) {
            td5 td5Var = new td5(3, true != o55Var.m ? "ConsentForm#show can only be invoked once." : "Privacy options form is being loading. Please try again later.");
            o55Var.c(td5Var);
            gc0Var.a(td5Var.a());
            return;
        }
        n65 n65Var = o55Var.h;
        xa0 xa0Var = n65Var.b;
        Objects.requireNonNull(xa0Var);
        n65Var.a.post(new f65(xa0Var, i));
        g55 g55Var = new g55(o55Var, activity);
        o55Var.a.registerActivityLifecycleCallbacks(g55Var);
        o55Var.l.set(g55Var);
        o55Var.b.a = activity;
        Dialog dialog = new Dialog(activity, android.R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(o55Var.h);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window == null) {
            td5 td5Var2 = new td5(3, "Activity with null windows is passed in.");
            o55Var.c(td5Var2);
            gc0Var.a(td5Var2.a());
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setFlags(16777216, 16777216);
        k85.E(window, false);
        o55Var.k.set(gc0Var);
        dialog.show();
        o55Var.g = dialog;
        o55Var.h.a("UMP_messagePresented", "");
        o55Var.c(null);
    }

    public void d(o33 o33Var, se2 se2Var) {
        ul3 ul3Var = (ul3) this.b;
        ma4 ma4VarA = (ma4) ul3Var.get(o33Var);
        if (ma4VarA == null) {
            ma4VarA = ma4.a();
            ul3Var.put(o33Var, ma4VarA);
        }
        ma4VarA.c = se2Var;
        ma4VarA.a |= 8;
    }

    @Override // defpackage.vt
    public void e(zt ztVar) {
        z65.g("BillingClient", "Reconnection finished with result: " + ztVar.a);
        try {
            ((jt5) this.b).a(ztVar);
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Exception setting completer.");
        }
        ut utVar = (ut) this.c;
        if (utVar.A != null) {
            q85 q85Var = new q85(19, this, ztVar);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                q85Var.run();
            } else {
                utVar.e.post(q85Var);
            }
        }
    }

    @Override // defpackage.ay5
    public Object g() {
        o65 o65Var = (o65) ((yx5) this.b).g();
        Handler handler = w85.a;
        rd.K(handler);
        return new n65(o65Var, handler, ((q7) this.c).g());
    }

    public View h(int i, int i2, int i3, int i4) {
        c94 c94Var = (c94) this.c;
        d94 d94Var = (d94) this.b;
        int iG = d94Var.g();
        int iM = d94Var.m();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewO = d94Var.o(i);
            int iE = d94Var.e(viewO);
            int iP = d94Var.p(viewO);
            c94Var.b = iG;
            c94Var.c = iM;
            c94Var.d = iE;
            c94Var.e = iP;
            if (i3 != 0) {
                c94Var.a = i3;
                if (c94Var.a()) {
                    return viewO;
                }
            }
            if (i4 != 0) {
                c94Var.a = i4;
                if (c94Var.a()) {
                    view = viewO;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // defpackage.n7
    public void i(int i) {
        vo2 vo2VarL = ((qt3) this.b).h0().l();
        vo2VarL.getClass();
        vo2VarL.y();
        MainActivity mainActivity = (MainActivity) this.c;
        el elVar = mainActivity.G;
        elVar.a = false;
        j5 j5Var = mainActivity.E;
        if (j5Var == null) {
            um1.w("binding");
            throw null;
        }
        elVar.a((AppBarLayout) j5Var.c, false);
        vo2 vo2Var = mainActivity.F;
        if (vo2Var != null) {
            vo2Var.x();
        } else {
            um1.w("panelStyle");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    @Override // defpackage.ai2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.ue4 j(android.view.View r18, defpackage.ue4 r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.Object r3 = r0.b
            gv r3 = (defpackage.gv) r3
            java.lang.Object r0 = r0.c
            os0 r0 = (defpackage.os0) r0
            int r4 = r0.a
            int r5 = r0.b
            int r0 = r0.c
            re4 r6 = r2.a
            r7 = 519(0x207, float:7.27E-43)
            fl1 r7 = r6.f(r7)
            r8 = 32
            fl1 r6 = r6.f(r8)
            java.lang.Object r8 = r3.c
            com.google.android.material.bottomsheet.BottomSheetBehavior r8 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r8
            int r9 = r7.b
            int r10 = r7.c
            int r11 = r7.a
            r8.x = r9
            int r9 = r1.getLayoutDirection()
            r13 = 1
            if (r9 != r13) goto L37
            r9 = r13
            goto L38
        L37:
            r9 = 0
        L38:
            int r14 = r1.getPaddingBottom()
            int r15 = r1.getPaddingLeft()
            int r16 = r1.getPaddingRight()
            boolean r12 = r8.p
            if (r12 == 0) goto L4f
            int r14 = r2.a()
            r8.w = r14
            int r14 = r14 + r0
        L4f:
            boolean r0 = r8.q
            if (r0 == 0) goto L5a
            if (r9 == 0) goto L57
            r0 = r5
            goto L58
        L57:
            r0 = r4
        L58:
            int r15 = r0 + r11
        L5a:
            boolean r0 = r8.r
            if (r0 == 0) goto L64
            if (r9 == 0) goto L61
            goto L62
        L61:
            r4 = r5
        L62:
            int r16 = r4 + r10
        L64:
            r0 = r16
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            boolean r5 = r8.t
            if (r5 == 0) goto L78
            int r5 = r4.leftMargin
            if (r5 == r11) goto L78
            r4.leftMargin = r11
            r5 = r13
            goto L79
        L78:
            r5 = 0
        L79:
            boolean r9 = r8.u
            if (r9 == 0) goto L84
            int r9 = r4.rightMargin
            if (r9 == r10) goto L84
            r4.rightMargin = r10
            r5 = r13
        L84:
            boolean r9 = r8.v
            if (r9 == 0) goto L91
            int r9 = r4.topMargin
            int r7 = r7.b
            if (r9 == r7) goto L91
            r4.topMargin = r7
            goto L92
        L91:
            r13 = r5
        L92:
            if (r13 == 0) goto L97
            r1.setLayoutParams(r4)
        L97:
            int r4 = r1.getPaddingTop()
            r1.setPadding(r15, r4, r0, r14)
            boolean r0 = r3.b
            if (r0 == 0) goto La6
            int r1 = r6.d
            r8.n = r1
        La6:
            if (r12 != 0) goto Lac
            if (r0 == 0) goto Lab
            goto Lac
        Lab:
            return r2
        Lac:
            r8.T()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps3.j(android.view.View, ue4):ue4");
    }

    @Override // defpackage.vt
    public void k() {
        z65.g("BillingClient", "Reconnection attempt failed.");
        try {
            ((jt5) this.b).a(r95.j);
        } catch (Throwable th) {
            z65.i("BillingClient", th, "Exception setting completer.");
        }
        ut utVar = (ut) this.c;
        if (utVar.A != null) {
            wz4 wz4Var = new wz4(4, this);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                wz4Var.run();
            } else {
                utVar.e.post(wz4Var);
            }
        }
    }

    public ArrayList l(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        x83 x83VarB = x83.b(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            x83VarB.G(1);
        } else {
            x83VarB.g(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            ArrayList arrayList = new ArrayList(cursorT.getCount());
            while (cursorT.moveToNext()) {
                arrayList.add(cursorT.getString(0));
            }
            return arrayList;
        } finally {
            cursorT.close();
            x83VarB.c();
        }
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
        ws3 ws3Var = (ws3) this.b;
        ws3Var.q = false;
        ee0 ee0Var = null;
        if (!z63Var.a.c()) {
            jo2 jo2Var = ws3Var.p;
            if (jo2Var == null) {
                um1.w("feedStylesListListener");
                throw null;
            }
            jo2Var.x(new Exception("Server response unsuccessful"));
            ws3Var.r = true;
            return;
        }
        List list = (List) z63Var.b;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            ws3Var.r = true;
        }
        nm0 nm0Var = pp0.a;
        mk5.T(cb1.a, v22.a, new c0(ws3Var, list, (Context) this.c, ee0Var, 16), 2);
    }

    public boolean n(View view) {
        c94 c94Var = (c94) this.c;
        d94 d94Var = (d94) this.b;
        int iG = d94Var.g();
        int iM = d94Var.m();
        int iE = d94Var.e(view);
        int iP = d94Var.p(view);
        c94Var.b = iG;
        c94Var.c = iM;
        c94Var.d = iE;
        c94Var.e = iP;
        c94Var.a = 24579;
        return c94Var.a();
    }

    public se2 o(o33 o33Var, int i) {
        ma4 ma4Var;
        se2 se2Var;
        ul3 ul3Var = (ul3) this.b;
        int iD = ul3Var.d(o33Var);
        if (iD >= 0 && (ma4Var = (ma4) ul3Var.j(iD)) != null) {
            int i2 = ma4Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                ma4Var.a = i3;
                if (i == 4) {
                    se2Var = ma4Var.b;
                } else if (i == 8) {
                    se2Var = ma4Var.c;
                } else {
                    xw.l("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ul3Var.h(iD);
                    ma4Var.a = 0;
                    ma4Var.b = null;
                    ma4Var.c = null;
                    ma4.d.c(ma4Var);
                }
                return se2Var;
            }
        }
        return null;
    }

    @Override // defpackage.ki2
    public void onComplete(gx3 gx3Var) {
        ((dx0) this.c).b.remove((hx3) this.b);
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        if ((th instanceof UnknownHostException) || (th instanceof SocketTimeoutException)) {
            Log.e("VolumeStyles", String.valueOf(th));
        } else {
            Exception exc = new Exception(String.valueOf(th));
            nm4.n("VolumeStyles", "", exc, exc);
        }
        ws3 ws3Var = (ws3) this.b;
        ws3Var.q = false;
        jo2 jo2Var = ws3Var.p;
        if (jo2Var != null) {
            jo2Var.x(th);
        } else {
            um1.w("feedStylesListListener");
            throw null;
        }
    }

    public void q(o33 o33Var) {
        ma4 ma4Var = (ma4) ((ul3) this.b).get(o33Var);
        if (ma4Var == null) {
            return;
        }
        ma4Var.a &= -2;
    }

    public void r(o33 o33Var) {
        p02 p02Var = (p02) this.c;
        int iJ = p02Var.j() - 1;
        while (true) {
            if (iJ < 0) {
                break;
            }
            if (o33Var == p02Var.k(iJ)) {
                Object[] objArr = p02Var.c;
                Object obj = objArr[iJ];
                Object obj2 = jg0.b;
                if (obj != obj2) {
                    objArr[iJ] = obj2;
                    p02Var.a = true;
                }
            } else {
                iJ--;
            }
        }
        ma4 ma4Var = (ma4) ((ul3) this.b).remove(o33Var);
        if (ma4Var != null) {
            ma4Var.a = 0;
            ma4Var.b = null;
            ma4Var.c = null;
            ma4.d.c(ma4Var);
        }
    }

    public void s(r45 r45Var) {
        ArrayList arrayList = r45Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((HashMap) this.b).put(Integer.valueOf(((r55) obj).a).toString(), r45Var);
        }
    }

    public void t(qj5 qj5Var) {
        try {
            B(qj5Var, (fl5) this.b);
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public String toString() {
        switch (this.a) {
            case 13:
                return "Bounds{lower=" + ((fl1) this.b) + " upper=" + ((fl1) this.c) + "}";
            default:
                return super.toString();
        }
    }

    public c45 u(k24 k24Var, c45 c45Var) {
        q74.r0(k24Var);
        if (!(c45Var instanceof f45)) {
            return c45Var;
        }
        f45 f45Var = (f45) c45Var;
        ArrayList arrayList = f45Var.b;
        String str = f45Var.a;
        HashMap map = (HashMap) this.b;
        return (map.containsKey(str) ? (r45) map.get(str) : (r45) this.c).a(str, k24Var, arrayList);
    }

    public void v(qj5 qj5Var, int i, long j) {
        try {
            al5 al5Var = (al5) ((fl5) this.b).l();
            al5Var.c();
            fl5.B((fl5) al5Var.b, i);
            fl5 fl5Var = (fl5) al5Var.a();
            this.b = fl5Var;
            if (j != 0) {
                al5 al5Var2 = (al5) fl5Var.l();
                al5Var2.c();
                fl5.D((fl5) al5Var2.b, j);
                fl5Var = (fl5) al5Var2.a();
            }
            B(qj5Var, fl5Var);
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public void w(qj5 qj5Var, long j, boolean z) {
        try {
            mj5 mj5Var = (mj5) qj5Var.l();
            wl5 wl5Var = (wl5) qj5Var.t().l();
            wl5Var.c();
            lm5.p((lm5) wl5Var.b, z);
            mj5Var.c();
            qj5.o((qj5) mj5Var.b, (lm5) wl5Var.a());
            qj5 qj5Var2 = (qj5) mj5Var.a();
            fl5 fl5Var = (fl5) this.b;
            if (j != 0) {
                al5 al5Var = (al5) fl5Var.l();
                al5Var.c();
                fl5.D((fl5) al5Var.b, j);
                fl5Var = (fl5) al5Var.a();
            }
            B(qj5Var2, fl5Var);
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public void x(qj5 qj5Var, int i, long j, boolean z) {
        try {
            al5 al5Var = (al5) ((fl5) this.b).l();
            al5Var.c();
            fl5.B((fl5) al5Var.b, i);
            this.b = (fl5) al5Var.a();
            mj5 mj5Var = (mj5) qj5Var.l();
            wl5 wl5Var = (wl5) qj5Var.t().l();
            wl5Var.c();
            lm5.p((lm5) wl5Var.b, z);
            mj5Var.c();
            qj5.o((qj5) mj5Var.b, (lm5) wl5Var.a());
            qj5 qj5Var2 = (qj5) mj5Var.a();
            fl5 fl5Var = (fl5) this.b;
            if (j != 0) {
                al5 al5Var2 = (al5) fl5Var.l();
                al5Var2.c();
                fl5.D((fl5) al5Var2.b, j);
                fl5Var = (fl5) al5Var2.a();
            }
            B(qj5Var2, fl5Var);
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public void y(nk5 nk5Var) {
        try {
            om5 om5VarP = pm5.p();
            om5VarP.e((fl5) this.b);
            om5VarP.c();
            pm5.s((pm5) om5VarP.b, nk5Var);
            ((gv) this.c).j((pm5) om5VarP.a());
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public void z(wm5 wm5Var) {
        try {
            gv gvVar = (gv) this.c;
            om5 om5VarP = pm5.p();
            om5VarP.e((fl5) this.b);
            om5VarP.c();
            pm5.u((pm5) om5VarP.b, wm5Var);
            gvVar.j((pm5) om5VarP.a());
        } catch (Throwable th) {
            z65.i("BillingLogger", th, "Unable to log.");
        }
    }

    public /* synthetic */ ps3(int i, Object obj, Object obj2, boolean z) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ps3(int i, boolean z) {
        this.a = i;
    }

    public ps3(Context context, fl5 fl5Var) {
        this.a = 26;
        gv gvVar = new gv(5);
        int i = 1;
        try {
            w24.b(context);
            gvVar.c = w24.a().c(ny.e).a("PLAY_BILLING_LIBRARY", new kw0("proto"), new y95(i));
        } catch (Throwable unused) {
            gvVar.b = true;
        }
        this.c = gvVar;
        this.b = fl5Var;
    }

    public ps3(AppMeasurementSdk appMeasurementSdk, kb kbVar) {
        this.a = 28;
        this.c = kbVar;
        appMeasurementSdk.registerOnMeasurementEventListener(new d95(0, this));
        this.b = new HashSet();
    }

    public ps3(di5 di5Var) {
        this.a = 25;
        this.c = new Handler(Looper.getMainLooper());
        this.b = di5Var;
    }

    public ps3(WorkDatabase_Impl workDatabase_Impl, int i) {
        this.a = i;
        switch (i) {
            case 15:
                this.b = workDatabase_Impl;
                this.c = new bo0(workDatabase_Impl, 6);
                break;
            default:
                this.b = workDatabase_Impl;
                this.c = new bo0(workDatabase_Impl, 3);
                break;
        }
    }

    public ps3(SwitcherXLayout switcherXLayout, SwitcherXNoTouch switcherXNoTouch, AppCompatTextView appCompatTextView) {
        this.a = 6;
        this.b = switcherXLayout;
        this.c = switcherXNoTouch;
    }

    public ps3(VolumeApp volumeApp) {
        this.a = 11;
        zk zkVar = new zk();
        jo2 jo2Var = new jo2(10);
        SharedPreferences sharedPreferences = volumeApp.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        SharedPreferences sharedPreferences2 = volumeApp.getSharedPreferences(lv2.b(volumeApp), 0);
        sharedPreferences2.getClass();
        uk5 uk5Var = st.s;
        List list = jc4.e;
        HashSet hashSet = jc4.f;
        st stVar = st.u;
        if (stVar == null) {
            synchronized (uk5Var) {
                stVar = st.u;
                if (stVar == null) {
                    stVar = new st(volumeApp, list, hashSet);
                    st.u = stVar;
                }
            }
        }
        this.b = stVar;
        this.c = new jc4(new io2(6, stVar), zkVar, sharedPreferences, sharedPreferences2, jo2Var);
    }

    public ps3(d94 d94Var) {
        this.a = 8;
        this.b = d94Var;
        c94 c94Var = new c94();
        c94Var.a = 0;
        this.c = c94Var;
    }

    public /* synthetic */ ps3(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public ps3(WindowInsetsAnimation.Bounds bounds) {
        this.a = 13;
        this.b = fl1.d(bounds.getLowerBound());
        this.c = fl1.d(bounds.getUpperBound());
    }
}
