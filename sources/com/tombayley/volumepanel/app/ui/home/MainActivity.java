package com.tombayley.volumepanel.app.ui.home;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.net.Uri;
import android.os.Handler;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.shortcutpicker.ActionPickerActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import defpackage.as4;
import defpackage.b93;
import defpackage.bl;
import defpackage.bs3;
import defpackage.ei4;
import defpackage.el;
import defpackage.f52;
import defpackage.fw2;
import defpackage.g7;
import defpackage.gw3;
import defpackage.it3;
import defpackage.j5;
import defpackage.m23;
import defpackage.ma;
import defpackage.n95;
import defpackage.ni;
import defpackage.o44;
import defpackage.p60;
import defpackage.pw2;
import defpackage.q04;
import defpackage.qc3;
import defpackage.r22;
import defpackage.s22;
import defpackage.t83;
import defpackage.tb;
import defpackage.tm1;
import defpackage.tq;
import defpackage.uc3;
import defpackage.uf1;
import defpackage.um1;
import defpackage.ut3;
import defpackage.vk3;
import defpackage.vo2;
import defpackage.vt3;
import defpackage.w61;
import defpackage.xt3;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends tq implements View.OnClickListener, p60 {
    public static final /* synthetic */ int S = 0;
    public uf1 C;
    public j5 E;
    public vo2 F;
    public boolean H;
    public boolean J;
    public boolean K;
    public tm1 L;
    public ArrayList M;
    public final Handler D = new Handler();
    public final el G = new el();
    public ut3 I = xt3.a;
    public final ni N = new ni(3, this);
    public final s22 O = new s22(this);
    public final s22 P = new s22(this);
    public final r22 Q = new r22(this);
    public final b93 R = new b93(29, this);

    public final boolean A(Uri uri) {
        String strDecode = Uri.decode(uri != null ? uri.toString() : null);
        if (strDecode == null) {
            return false;
        }
        ma maVar = new ma(21, this, uri);
        String name = new File(strDecode).getName();
        name.getClass();
        int iW = bs3.W(6, name, ".");
        if (iW != -1) {
            name.substring(0, iW);
        }
        f52 f52Var = new f52(this);
        f52Var.e(getString(R.string.dialog_restore_backup));
        f52Var.b(getString(R.string.dialog_restore_backup_desc));
        f52Var.d = true;
        f52Var.d(getString(android.R.string.ok), R.drawable.ic_check, new g7(24, maVar));
        f52Var.c(getString(android.R.string.cancel), R.drawable.ic_close, new m23(3));
        f52Var.a().v();
        return true;
    }

    public final void B(boolean z) {
        Drawable drawable;
        int i;
        int i2;
        if (z == this.H) {
            return;
        }
        this.H = z;
        j5 j5Var = this.E;
        if (j5Var == null) {
            um1.w("binding");
            throw null;
        }
        Drawable background = ((AppCompatButton) j5Var.f).getBackground();
        background.getClass();
        TransitionDrawable transitionDrawable = (TransitionDrawable) background;
        j5 j5Var2 = this.E;
        if (z) {
            if (j5Var2 == null) {
                um1.w("binding");
                throw null;
            }
            ((ShimmerFrameLayout) j5Var2.j).c();
            transitionDrawable.startTransition(200);
            drawable = getDrawable(R.drawable.ic_stop);
            drawable.getClass();
            TypedValue typedValue = new TypedValue();
            getTheme().resolveAttribute(R.attr.colorText, typedValue, true);
            i2 = typedValue.data;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_ATOP));
            i = R.string.button_service_disable;
        } else {
            if (j5Var2 == null) {
                um1.w("binding");
                throw null;
            }
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) j5Var2.j;
            if (!shimmerFrameLayout.c) {
                shimmerFrameLayout.c = true;
                vk3 vk3Var = shimmerFrameLayout.b;
                ValueAnimator valueAnimator = vk3Var.e;
                if (valueAnimator != null && ((valueAnimator == null || !valueAnimator.isStarted()) && vk3Var.getCallback() != null)) {
                    vk3Var.e.start();
                }
            }
            transitionDrawable.reverseTransition(200);
            drawable = getDrawable(R.drawable.ic_play);
            drawable.getClass();
            i = R.string.button_service_enable;
            i2 = -1;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        j5 j5Var3 = this.E;
        if (j5Var3 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatButton) j5Var3.f).setCompoundDrawables(null, null, drawable, null);
        j5 j5Var4 = this.E;
        if (j5Var4 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatButton) j5Var4.f).setText(i);
        j5 j5Var5 = this.E;
        if (j5Var5 == null) {
            um1.w("binding");
            throw null;
        }
        int defaultColor = ((AppCompatButton) j5Var5.f).getTextColors().getDefaultColor();
        tb tbVar = new tb(6, this);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(defaultColor), Integer.valueOf(i2));
        valueAnimatorOfObject.setDuration(200L);
        valueAnimatorOfObject.addUpdateListener(tbVar);
        valueAnimatorOfObject.start();
    }

    public final void C(ut3 ut3Var) {
        this.M = w(ut3Var);
        ut3 ut3Var2 = xt3.a;
        if (!ei4.e(ut3.o, ut3.A, ut3.j).contains(ut3Var) && !this.J) {
            this.I = ut3Var;
        }
        vt3 vt3VarN = xt3.n(ut3Var, this);
        j5 j5Var = this.E;
        if (j5Var == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatImageView) j5Var.k).setImageResource(vt3VarN.a);
        Integer num = vt3VarN.b;
        ColorStateList colorStateListValueOf = (num == null || !vt3VarN.c) ? null : ColorStateList.valueOf(num.intValue());
        j5 j5Var2 = this.E;
        if (j5Var2 == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatImageView) j5Var2.k).setImageTintList(colorStateListValueOf);
        vo2 vo2Var = this.F;
        if (vo2Var != null) {
            vo2Var.d();
        }
        LayoutInflater layoutInflater = getLayoutInflater();
        layoutInflater.getClass();
        vo2 vo2VarF = xt3.F(ut3Var, layoutInflater);
        vo2VarF.setShortcutClickListener(this.P);
        vo2VarF.setCustomShortcutClickListener(this.O);
        vo2VarF.g();
        this.F = vo2VarF;
        j5 j5Var3 = this.E;
        if (j5Var3 == null) {
            um1.w("binding");
            throw null;
        }
        ((LinearLayout) j5Var3.g).removeAllViews();
        j5 j5Var4 = this.E;
        if (j5Var4 == null) {
            um1.w("binding");
            throw null;
        }
        LinearLayout linearLayout = (LinearLayout) j5Var4.g;
        vo2 vo2Var2 = this.F;
        if (vo2Var2 == null) {
            um1.w("panelStyle");
            throw null;
        }
        linearLayout.addView(vo2Var2);
        vo2 vo2Var3 = this.F;
        if (vo2Var3 == null) {
            um1.w("panelStyle");
            throw null;
        }
        el elVar = this.G;
        elVar.getClass();
        vo2Var3.setInterceptTouchListener(new bl(0, elVar));
        vo2 vo2Var4 = this.F;
        if (vo2Var4 == null) {
            um1.w("panelStyle");
            throw null;
        }
        LinkedList linkedListU = n95.u(this);
        vo2Var4.getLayoutParams().width = -2;
        vo2Var4.getLayoutParams().height = -2;
        vo2Var4.b();
        vo2Var4.setTypes(linkedListU);
        vo2Var4.a(true);
        vo2Var4.s(true, false);
        E();
        vo2 vo2Var5 = this.F;
        if (vo2Var5 == null) {
            um1.w("panelStyle");
            throw null;
        }
        vo2Var5.setEditMode(true);
        vo2 vo2Var6 = this.F;
        if (vo2Var6 == null) {
            um1.w("panelStyle");
            throw null;
        }
        if (!vo2Var6.i() || ut3Var == ut3.t || ut3Var == ut3.d || ut3Var == ut3.p) {
            vo2 vo2Var7 = this.F;
            if (vo2Var7 == null) {
                um1.w("panelStyle");
                throw null;
            }
            vo2Var7.getLayoutParams().width = -1;
            vo2 vo2Var8 = this.F;
            if (vo2Var8 == null) {
                um1.w("panelStyle");
                throw null;
            }
            vo2Var8.requestLayout();
        } else {
            vo2 vo2Var9 = this.F;
            if (vo2Var9 == null) {
                um1.w("panelStyle");
                throw null;
            }
            vo2Var9.getLayoutParams().width = -2;
            vo2 vo2Var10 = this.F;
            if (vo2Var10 == null) {
                um1.w("panelStyle");
                throw null;
            }
            vo2Var10.requestLayout();
        }
        vo2 vo2Var11 = this.F;
        if (vo2Var11 != null) {
            vo2Var11.getPanelShortcuts().setItemOrderChangeListener(new r22(this));
        } else {
            um1.w("panelStyle");
            throw null;
        }
    }

    public final void D() {
        List<qc3> listZ = m().c.z();
        listZ.getClass();
        for (qc3 qc3Var : listZ) {
            if (qc3Var instanceof fw2) {
                ((fw2) qc3Var).j();
            }
        }
    }

    public final void E() {
        vo2 vo2Var = this.F;
        if (vo2Var == null) {
            um1.w("panelStyle");
            throw null;
        }
        int i = 0;
        vo2Var.setAnimateSliderProgressSets(false);
        ArrayList arrayListE = ei4.e(o44.a, o44.b, o44.c, o44.d, o44.e, o44.f, o44.g, o44.h, o44.i);
        int size = arrayListE.size();
        while (i < size) {
            Object obj = arrayListE.get(i);
            i++;
            o44 o44Var = (o44) obj;
            vo2 vo2Var2 = this.F;
            if (vo2Var2 == null) {
                um1.w("panelStyle");
                throw null;
            }
            vo2Var2.n(6, 10, o44Var);
        }
        vo2 vo2Var3 = this.F;
        if (vo2Var3 != null) {
            vo2Var3.setAnimateSliderProgressSets(true);
        } else {
            um1.w("panelStyle");
            throw null;
        }
    }

    @Override // defpackage.p60
    public final void g(int i) {
    }

    @Override // defpackage.p60
    public final void h(int i, int i2) {
        List<qc3> listZ = m().c.z();
        listZ.getClass();
        for (qc3 qc3Var : listZ) {
            if (qc3Var instanceof p60) {
                ((p60) qc3Var).h(i, i2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017f  */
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
    @Override // defpackage.tq, defpackage.z61, defpackage.n80, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r26, int r27, android.content.Intent r28) {
        /*
            Method dump skipped, instruction units count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tombayley.volumepanel.app.ui.home.MainActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getClass();
        if (view.getId() == R.id.enable_button) {
            view.performHapticFeedback(1);
            if (MyAccessibilityService.A) {
                t83.L(this);
            } else {
                t83.K(this);
            }
            B(MyAccessibilityService.A);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0692 A[PHI: r7
      0x0692: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:37:0x011f, B:39:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.tq, defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r26) {
        /*
            Method dump skipped, instruction units count: 1711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tombayley.volumepanel.app.ui.home.MainActivity.onCreate(android.os.Bundle):void");
    }

    @Override // defpackage.vh, defpackage.z61, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        vo2 vo2Var = this.F;
        if (vo2Var == null) {
            um1.w("panelStyle");
            throw null;
        }
        vo2Var.d();
        try {
            unregisterReceiver(this.N);
        } catch (IllegalArgumentException unused) {
        }
        j5 j5Var = this.E;
        if (j5Var != null) {
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) j5Var.j;
            if (shimmerFrameLayout.c) {
                shimmerFrameLayout.c();
                shimmerFrameLayout.c = false;
                shimmerFrameLayout.invalidate();
            }
        }
        this.D.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.n80, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        x(intent);
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.J) {
            u();
        }
        vo2 vo2Var = this.F;
        if (vo2Var != null) {
            vo2Var.w(false);
        } else {
            um1.w("panelStyle");
            throw null;
        }
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onResume() {
        super.onResume();
        vo2 vo2Var = this.F;
        if (vo2Var != null) {
            vo2Var.w(true);
        } else {
            um1.w("panelStyle");
            throw null;
        }
    }

    @Override // defpackage.tq
    public final gw3 r() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(R.attr.colorBackgroundHighlight, typedValue, true);
        int i = typedValue.data;
        return new gw3(i, i, new uc3(25));
    }

    @Override // defpackage.tq
    public final void t() {
        uf1 uf1Var = this.C;
        if (uf1Var == null) {
            um1.w("viewModel");
            throw null;
        }
        if (uf1Var.d()) {
            return;
        }
        uf1 uf1Var2 = this.C;
        if (uf1Var2 == null) {
            um1.w("viewModel");
            throw null;
        }
        uf1Var2.c.a(this);
        uf1 uf1Var3 = this.C;
        if (uf1Var3 == null) {
            um1.w("viewModel");
            throw null;
        }
        uf1Var3.d.a(this);
        uf1 uf1Var4 = this.C;
        if (uf1Var4 == null) {
            um1.w("viewModel");
            throw null;
        }
        uf1Var4.c.j(this);
        uf1 uf1Var5 = this.C;
        if (uf1Var5 == null) {
            um1.w("viewModel");
            throw null;
        }
        uf1Var5.d.j(this);
        tm1 tm1Var = this.L;
        if (tm1Var != null) {
            tm1Var.a();
        } else {
            um1.w("interstitialManager");
            throw null;
        }
    }

    public final void u() {
        uf1 uf1Var = this.C;
        if (uf1Var == null) {
            um1.w("viewModel");
            throw null;
        }
        if (uf1Var.d()) {
            return;
        }
        ut3 ut3Var = xt3.a;
        vo2 vo2Var = this.F;
        if (vo2Var == null) {
            um1.w("panelStyle");
            throw null;
        }
        ut3 style = vo2Var.getStyle();
        style.getClass();
        if (ei4.e(ut3.o, ut3.A, ut3.j).contains(style)) {
            this.J = false;
            this.R.u(this.I, false);
            it3 it3Var = (it3) v(it3.class);
            if (it3Var != null) {
                pw2 pw2Var = it3Var.Y;
                if (pw2Var != null) {
                    it3Var.f0(pw2Var.d, true);
                } else {
                    um1.w("adapter");
                    throw null;
                }
            }
        }
    }

    public final w61 v(Class cls) {
        List<w61> listZ = m().c.z();
        listZ.getClass();
        for (w61 w61Var : listZ) {
            if (w61Var.getClass().equals(cls)) {
                return w61Var;
            }
        }
        return null;
    }

    public final ArrayList w(ut3 ut3Var) {
        ut3Var.getClass();
        if (this.M == null) {
            this.M = as4.k(ut3Var, true);
        }
        ArrayList arrayList = this.M;
        arrayList.getClass();
        return arrayList;
    }

    public final void x(Intent intent) {
        if (!um1.d(intent != null ? intent.getType() : null, "application/octet-stream") || A(intent.getData())) {
            return;
        }
        q04.b(this, R.string.error_message, 0).show();
    }

    public final void y(String str) {
        str.getClass();
        Intent intentPutExtra = new Intent(this, (Class<?>) ActionPickerActivity.class).putExtra("extra_allow_apps_and_shortcuts", false).putExtra("extra_payload", str);
        vo2 vo2Var = this.F;
        if (vo2Var == null) {
            um1.w("panelStyle");
            throw null;
        }
        Intent intentPutExtra2 = intentPutExtra.putExtra("extra_style", vo2Var.getStyle());
        intentPutExtra2.getClass();
        intentPutExtra2.putExtra("extra_slide_from", 2);
        startActivityForResult(intentPutExtra2, 7);
        overridePendingTransition(R.anim.activity_start_enter, R.anim.activity_start_exit);
    }

    public final void z() {
        List<qc3> listZ = m().c.z();
        listZ.getClass();
        for (qc3 qc3Var : listZ) {
            if (qc3Var instanceof fw2) {
                ((fw2) qc3Var).b();
            }
        }
    }
}
