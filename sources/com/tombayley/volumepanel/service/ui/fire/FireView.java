package com.tombayley.volumepanel.service.ui.fire;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.R;
import defpackage.a74;
import defpackage.b7;
import defpackage.bw1;
import defpackage.cq2;
import defpackage.d23;
import defpackage.dw1;
import defpackage.e01;
import defpackage.ee0;
import defpackage.j90;
import defpackage.jf4;
import defpackage.k01;
import defpackage.ke1;
import defpackage.l90;
import defpackage.l92;
import defpackage.ll0;
import defpackage.mk5;
import defpackage.nf;
import defpackage.nq3;
import defpackage.oc3;
import defpackage.oo0;
import defpackage.p34;
import defpackage.pc3;
import defpackage.pl0;
import defpackage.q81;
import defpackage.q90;
import defpackage.qc3;
import defpackage.r01;
import defpackage.rj2;
import defpackage.rv1;
import defpackage.s01;
import defpackage.s50;
import defpackage.sg0;
import defpackage.sq;
import defpackage.sv1;
import defpackage.tv1;
import defpackage.vk5;
import defpackage.wx4;
import defpackage.x13;
import defpackage.xp2;
import defpackage.ya4;
import defpackage.ye0;
import defpackage.z80;
import defpackage.za4;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class FireView extends FrameLayout implements bw1, za4, qc3 {
    public static final /* synthetic */ int j = 0;
    public final dw1 a;
    public final ya4 b;
    public final l92 c;
    public d23 d;
    public nq3 e;
    public final xp2 f;
    public final cq2 g;
    public q81 h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        dw1 dw1Var = new dw1(this);
        this.a = dw1Var;
        this.b = new ya4();
        pc3 pc3Var = new pc3(this, new b7(11, this));
        l92 l92Var = new l92(pc3Var);
        this.c = l92Var;
        this.f = new xp2(0.5f);
        this.g = sg0.L(new k01(0, 0, 0, 0, 0, 0, -1));
        pc3Var.a();
        l92Var.t(null);
        setTag(R.id.view_tree_lifecycle_owner, this);
        setTag(R.id.view_tree_view_model_store_owner, this);
        setTag(R.id.view_tree_saved_state_registry_owner, this);
        dw1Var.e(rv1.ON_CREATE);
        j90 j90Var = new j90(context);
        j90Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ye0 ye0Var = (ye0) nf.m.getValue();
        d23 d23Var = new d23(ye0Var);
        this.d = d23Var;
        LinkedHashMap linkedHashMap = jf4.a;
        j90Var.setTag(R.id.androidx_compose_ui_view_composition_context, d23Var);
        this.e = mk5.T(wx4.e(ye0Var.plus(rj2.a())), null, new sq(d23Var, (ee0) null, 2), 3);
        j90Var.setViewCompositionStrategy(ke1.u);
        j90Var.setContent(new z80(-566528035, true, new r01(this)));
        addView(j90Var);
    }

    public static long c(long j2, float f) {
        p34 p34Var;
        int iM = wx4.M(j2);
        float f2 = ((iM >> 24) & 255) / 255.0f;
        float f3 = ((iM >> 16) & 255) / 255.0f;
        float f4 = ((iM >> 8) & 255) / 255.0f;
        float f5 = (iM & 255) / 255.0f;
        float fMax = Math.max(f3, Math.max(f4, f5));
        float fMin = fMax - Math.min(f3, Math.min(f4, f5));
        float f6 = fMax == 0.0f ? 0.0f : fMin / fMax;
        float f7 = (fMin == 0.0f ? 0.0f : fMax == f3 ? ((f4 - f5) / fMin) % 6.0f : fMax == f4 ? ((f5 - f3) / fMin) + 2.0f : ((f3 - f4) / fMin) + 4.0f) / 6.0f;
        if (f7 < 0.0f) {
            f7 += 1.0f;
        }
        Float fValueOf = Float.valueOf(f7);
        Float fValueOf2 = Float.valueOf(f6);
        Float fValueOf3 = Float.valueOf(fMax);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = fValueOf3.floatValue();
        float f8 = ((f / 360.0f) + fFloatValue) % 1.0f;
        if (f8 < 0.0f) {
            f8 += 1.0f;
        }
        if (fFloatValue2 == 0.0f) {
            p34Var = new p34(Float.valueOf(fFloatValue3), Float.valueOf(fFloatValue3), Float.valueOf(fFloatValue3));
        } else {
            float f9 = f8 * 6.0f;
            int i = (int) f9;
            float f10 = f9 - i;
            float f11 = (1.0f - fFloatValue2) * fFloatValue3;
            float f12 = (1.0f - (fFloatValue2 * f10)) * fFloatValue3;
            float f13 = (1.0f - ((1.0f - f10) * fFloatValue2)) * fFloatValue3;
            p34Var = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? new p34(Float.valueOf(fFloatValue3), Float.valueOf(f11), Float.valueOf(f12)) : new p34(Float.valueOf(f13), Float.valueOf(f11), Float.valueOf(fFloatValue3)) : new p34(Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(fFloatValue3)) : new p34(Float.valueOf(f11), Float.valueOf(fFloatValue3), Float.valueOf(f13)) : new p34(Float.valueOf(f12), Float.valueOf(fFloatValue3), Float.valueOf(f11)) : new p34(Float.valueOf(fFloatValue3), Float.valueOf(f13), Float.valueOf(f11));
        }
        return wx4.d(p34Var.a.floatValue(), p34Var.b.floatValue(), p34Var.c.floatValue(), f2, 16);
    }

    private final k01 get_config() {
        return (k01) this.g.getValue();
    }

    private final float get_fireLevel() {
        return this.f.h();
    }

    private final void set_config(k01 k01Var) {
        this.g.setValue(k01Var);
    }

    private final void set_fireLevel(float f) {
        this.f.i(f);
    }

    public final void a(q90 q90Var, int i) {
        q90 q90Var2;
        q90Var.O(-1028813323);
        int i2 = (q90Var.d(this) ? 4 : 2) | i;
        if (q90Var.G(i2 & 1, (i2 & 3) != 2)) {
            e01 e01Var = a74.c;
            float f = get_fireLevel();
            k01 k01Var = get_config();
            boolean zD = q90Var.d(this);
            Object objE = q90Var.E();
            if (zD || objE == l90.a) {
                objE = new oo0(this, 1);
                q90Var.W(objE);
            }
            q90Var2 = q90Var;
            vk5.a(e01Var, f, k01Var, (q81) objE, q90Var2, 6);
        } else {
            q90Var2 = q90Var;
            q90Var2.J();
        }
        x13 x13VarM = q90Var2.m();
        if (x13VarM != null) {
            x13VarM.d = new r01(this, i);
        }
    }

    public final void b() {
        boolean z = this.i;
        dw1 dw1Var = this.a;
        if (z) {
            this.i = false;
            if (isAttachedToWindow()) {
                dw1Var.e(rv1.ON_PAUSE);
            }
        }
        if (dw1Var.d != sv1.a) {
            dw1Var.e(rv1.ON_STOP);
            dw1Var.e(rv1.ON_DESTROY);
        }
        nq3 nq3Var = this.e;
        if (nq3Var != null) {
            nq3Var.c(null);
        }
        this.e = null;
        d23 d23Var = this.d;
        if (d23Var != null) {
            d23Var.t();
        }
        this.d = null;
        this.b.a();
        this.h = null;
        removeAllViews();
    }

    @Override // defpackage.bw1
    public tv1 getLifecycle() {
        return this.a;
    }

    @Override // defpackage.qc3
    public oc3 getSavedStateRegistry() {
        return (oc3) this.c.c;
    }

    @Override // defpackage.za4
    public ya4 getViewModelStore() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dw1 dw1Var = this.a;
        if (dw1Var.d == sv1.a) {
            return;
        }
        dw1Var.e(rv1.ON_START);
        if (this.i) {
            dw1Var.e(rv1.ON_RESUME);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dw1 dw1Var = this.a;
        if (dw1Var.d == sv1.a) {
            return;
        }
        dw1Var.e(rv1.ON_PAUSE);
        dw1Var.e(rv1.ON_STOP);
    }

    /* JADX INFO: renamed from: setBackgroundColor-8_81llA, reason: not valid java name */
    public final void m9setBackgroundColor8_81llA(long j2) {
        set_config(k01.a(get_config(), 0L, 0L, 0L, 0L, 0L, 0L, j2, j2, 0L, 0L, 0L, 0L, 0L, 0L, false, -1, 8388595));
    }

    public final void setConfig(k01 k01Var) {
        k01Var.getClass();
        set_config(k01Var);
    }

    public final void setCornerRadius(float f) {
        if (f > 0.0f) {
            setOutlineProvider(new s01(f));
            setClipToOutline(true);
        } else {
            setOutlineProvider(null);
            setClipToOutline(false);
        }
    }

    /* JADX INFO: renamed from: setFireColor-8_81llA, reason: not valid java name */
    public final void m10setFireColor8_81llA(long j2) {
        k01 k01Var = get_config();
        long jB = s50.b(j2, s50.d(j2) * 0.7f);
        long jB2 = s50.b(j2, 0.9f);
        long jB3 = s50.b(j2, 0.4f);
        long jB4 = s50.b(j2, 0.9f);
        long jD = wx4.d(1.0f, 1.0f, 1.0f, 0.0f, 16);
        long jB5 = s50.b(c(j2, -25.0f), 1.0f);
        long jB6 = s50.b(j2, 1.0f);
        long jB7 = s50.b(c(j2, 25.0f), 1.0f);
        int iM = wx4.M(j2);
        int iN = ((int) ll0.n(((iM >> 16) & 255) * 0.5f, 0.0f, 255.0f)) << 16;
        set_config(k01.a(k01Var, j2, jD, jB5, jB6, jB7, s50.b(wx4.b(((int) ll0.n((iM & 255) * 0.5f, 0.0f, 255.0f)) | (((iM >> 24) & 255) << 24) | iN | (((int) ll0.n(((iM >> 8) & 255) * 0.5f, 0.0f, 255.0f)) << 8)), 0.6f), 0L, 0L, j2, jB, jB3, jB4, jB2, j2, false, 268435455, 8271772));
    }

    public final void setFireLevel(float f) {
        set_fireLevel(ll0.n(f, 0.0f, 1.0f));
    }

    public final void setOnLevelChangeListener(q81 q81Var) {
        this.h = q81Var;
    }

    public final void setParticlesEnabled(boolean z) {
        set_config(k01.a(get_config(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, z, -1, 4194303));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FireView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FireView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ FireView(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
