package com.tombayley.preferences;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.slider.Slider;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.volumepanel.R;
import defpackage.bs3;
import defpackage.j03;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.l7;
import defpackage.ll0;
import defpackage.m7;
import defpackage.n7;
import defpackage.o7;
import defpackage.pl0;
import defpackage.q7;
import defpackage.um1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AdvancedSeekBarLayout extends ConstraintLayout {
    public static final /* synthetic */ int C = 0;
    public n7 A;
    public m7 B;
    public q7 q;
    public float r;
    public String s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public final boolean x;
    public String y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedSeekBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.r = 1.0f;
        this.s = "";
        this.u = 1;
        this.w = 100;
        LayoutInflater.from(context).inflate(R.layout.advanced_seekbar_layout, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j03.a);
        typedArrayObtainStyledAttributes.getClass();
        this.t = typedArrayObtainStyledAttributes.getBoolean(4, this.t);
        this.u = typedArrayObtainStyledAttributes.getInt(0, this.u);
        this.r = typedArrayObtainStyledAttributes.getFloat(7, this.r);
        String string = typedArrayObtainStyledAttributes.getString(8);
        this.s = string == null ? this.s : string;
        this.v = typedArrayObtainStyledAttributes.getInt(2, this.v);
        this.w = typedArrayObtainStyledAttributes.getInt(1, this.w);
        this.x = typedArrayObtainStyledAttributes.getBoolean(3, this.x);
        this.y = typedArrayObtainStyledAttributes.getString(6);
        this.z = typedArrayObtainStyledAttributes.getString(5);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final m7 getAdjustClickListener() {
        return this.B;
    }

    public final int getProgress() {
        q7 q7Var = this.q;
        if (q7Var != null) {
            return Math.round(((Slider) q7Var.f).getValue() + this.v);
        }
        um1.w("binding");
        throw null;
    }

    public final float getScaledProgress() {
        return getProgress() * this.r;
    }

    public final n7 getSeekBarChangeListener() {
        return this.A;
    }

    public final void o(int i) {
        q7 q7Var = this.q;
        if (q7Var == null) {
            um1.w("binding");
            throw null;
        }
        float f = i;
        float value = ((Slider) q7Var.f).getValue() + f;
        q7 q7Var2 = this.q;
        if (q7Var2 == null) {
            um1.w("binding");
            throw null;
        }
        float valueFrom = ((Slider) q7Var2.f).getValueFrom();
        q7 q7Var3 = this.q;
        if (value < valueFrom) {
            if (q7Var3 == null) {
                um1.w("binding");
                throw null;
            }
            Slider slider = (Slider) q7Var3.f;
            slider.setValue(slider.getValueFrom());
            return;
        }
        if (q7Var3 == null) {
            um1.w("binding");
            throw null;
        }
        float value2 = ((Slider) q7Var3.f).getValue() + f;
        q7 q7Var4 = this.q;
        if (q7Var4 == null) {
            um1.w("binding");
            throw null;
        }
        float valueTo = ((Slider) q7Var4.f).getValueTo();
        q7 q7Var5 = this.q;
        if (value2 > valueTo) {
            if (q7Var5 == null) {
                um1.w("binding");
                throw null;
            }
            Slider slider2 = (Slider) q7Var5.f;
            slider2.setValue(slider2.getValueTo());
            return;
        }
        if (q7Var5 == null) {
            um1.w("binding");
            throw null;
        }
        Slider slider3 = (Slider) q7Var5.f;
        slider3.setValue(slider3.getValue() + f);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = R.id.content;
        if (((ConstraintLayout) jg0.l(this, R.id.content)) != null) {
            i = android.R.id.icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(this, android.R.id.icon);
            if (appCompatImageView != null) {
                i = R.id.minus;
                AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(this, R.id.minus);
                if (appCompatTextView != null) {
                    i = R.id.plus;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(this, R.id.plus);
                    if (appCompatTextView2 != null) {
                        i = R.id.seekbar;
                        Slider slider = (Slider) jg0.l(this, R.id.seekbar);
                        if (slider != null) {
                            i = R.id.summary;
                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) jg0.l(this, R.id.summary);
                            if (appCompatTextView3 != null) {
                                i = R.id.title;
                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) jg0.l(this, R.id.title);
                                if (appCompatTextView4 != null) {
                                    i = R.id.value;
                                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) jg0.l(this, R.id.value);
                                    if (appCompatTextView5 != null) {
                                        q7 q7Var = new q7();
                                        q7Var.a = appCompatTextView;
                                        q7Var.b = appCompatTextView2;
                                        q7Var.f = slider;
                                        q7Var.c = appCompatTextView3;
                                        q7Var.d = appCompatTextView4;
                                        q7Var.e = appCompatTextView5;
                                        this.q = q7Var;
                                        final int i2 = 0;
                                        appCompatImageView.setVisibility(this.x ? 0 : 8);
                                        setTitle(this.y);
                                        setSummary(this.z);
                                        setSeekBarMin(this.v);
                                        setSeekBarMax(this.w);
                                        p(this.t);
                                        setPlusMinusAmount(this.u);
                                        q7 q7Var2 = this.q;
                                        if (q7Var2 == null) {
                                            um1.w("binding");
                                            throw null;
                                        }
                                        ((AppCompatTextView) q7Var2.a).setOnClickListener(new View.OnClickListener(this) { // from class: k7
                                            public final /* synthetic */ AdvancedSeekBarLayout b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                int i3 = i2;
                                                AdvancedSeekBarLayout advancedSeekBarLayout = this.b;
                                                switch (i3) {
                                                    case 0:
                                                        advancedSeekBarLayout.o(-advancedSeekBarLayout.u);
                                                        m7 m7Var = advancedSeekBarLayout.B;
                                                        if (m7Var != null) {
                                                            m7Var.g(advancedSeekBarLayout.getProgress());
                                                        }
                                                        break;
                                                    default:
                                                        advancedSeekBarLayout.o(advancedSeekBarLayout.u);
                                                        m7 m7Var2 = advancedSeekBarLayout.B;
                                                        if (m7Var2 != null) {
                                                            m7Var2.m(advancedSeekBarLayout.getProgress());
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        q7 q7Var3 = this.q;
                                        if (q7Var3 == null) {
                                            um1.w("binding");
                                            throw null;
                                        }
                                        final int i3 = 1;
                                        ((AppCompatTextView) q7Var3.b).setOnClickListener(new View.OnClickListener(this) { // from class: k7
                                            public final /* synthetic */ AdvancedSeekBarLayout b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                int i32 = i3;
                                                AdvancedSeekBarLayout advancedSeekBarLayout = this.b;
                                                switch (i32) {
                                                    case 0:
                                                        advancedSeekBarLayout.o(-advancedSeekBarLayout.u);
                                                        m7 m7Var = advancedSeekBarLayout.B;
                                                        if (m7Var != null) {
                                                            m7Var.g(advancedSeekBarLayout.getProgress());
                                                        }
                                                        break;
                                                    default:
                                                        advancedSeekBarLayout.o(advancedSeekBarLayout.u);
                                                        m7 m7Var2 = advancedSeekBarLayout.B;
                                                        if (m7Var2 != null) {
                                                            m7Var2.m(advancedSeekBarLayout.getProgress());
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        q7 q7Var4 = this.q;
                                        if (q7Var4 == null) {
                                            um1.w("binding");
                                            throw null;
                                        }
                                        ((Slider) q7Var4.f).m.add(new l7(this));
                                        q7 q7Var5 = this.q;
                                        if (q7Var5 == null) {
                                            um1.w("binding");
                                            throw null;
                                        }
                                        ((Slider) q7Var5.f).n.add(new o7(this));
                                        q(Integer.valueOf(getProgress()));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(getResources().getResourceName(i)));
    }

    public final void p(boolean z) {
        this.t = z;
        int i = z ? 0 : 8;
        q7 q7Var = this.q;
        if (q7Var == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatTextView) q7Var.b).setVisibility(i);
        q7 q7Var2 = this.q;
        if (q7Var2 != null) {
            ((AppCompatTextView) q7Var2.a).setVisibility(i);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public final void q(Integer num) {
        String str;
        q7 q7Var = this.q;
        if (q7Var == null) {
            um1.w("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) q7Var.e;
        if (this.r == 1.0f) {
            str = num + this.s;
        } else {
            str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(num.doubleValue() * ((double) this.r))}, 1)) + this.s;
        }
        appCompatTextView.setText(str);
    }

    public final void setAdjustClickListener(m7 m7Var) {
        this.B = m7Var;
    }

    public final void setPlusMinusAmount(int i) {
        this.u = i;
        q7 q7Var = this.q;
        if (q7Var != null) {
            ((Slider) q7Var.f).setStepSize(i);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public final void setProgress(float f) {
        float f2 = f - this.v;
        q7 q7Var = this.q;
        if (q7Var == null) {
            um1.w("binding");
            throw null;
        }
        Slider slider = (Slider) q7Var.f;
        float valueFrom = slider.getValueFrom();
        q7 q7Var2 = this.q;
        if (q7Var2 != null) {
            slider.setValue(ll0.n(f2, valueFrom, ((Slider) q7Var2.f).getValueTo()));
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public final void setScaledValue(float f) {
        setProgress((f * 1.0f) / this.r);
    }

    public final void setSeekBarChangeListener(n7 n7Var) {
        this.A = n7Var;
    }

    public final void setSeekBarMax(int i) {
        this.w = i;
        q7 q7Var = this.q;
        if (q7Var != null) {
            ((Slider) q7Var.f).setValueTo(i - this.v);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public final void setSeekBarMin(int i) {
        this.v = i;
        setSeekBarMax(this.w);
    }

    public final void setSummary(String str) {
        this.z = str;
        q7 q7Var = this.q;
        if (q7Var == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatTextView) q7Var.c).setText(str);
        q7 q7Var2 = this.q;
        if (q7Var2 != null) {
            ((AppCompatTextView) q7Var2.c).setVisibility((str == null || bs3.U(str)) ? 8 : 0);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public final void setTitle(String str) {
        this.y = str;
        q7 q7Var = this.q;
        if (q7Var == null) {
            um1.w("binding");
            throw null;
        }
        ((AppCompatTextView) q7Var.d).setText(str);
        q7 q7Var2 = this.q;
        if (q7Var2 != null) {
            ((AppCompatTextView) q7Var2.d).setVisibility((str == null || bs3.U(str)) ? 8 : 0);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public final void setValueMult(float f) {
        this.r = f;
        q(Integer.valueOf(getProgress()));
    }

    public final void setValueSuffix(String str) {
        if (str == null) {
            str = "";
        }
        this.s = str;
        q(Integer.valueOf(getProgress()));
    }

    public final void setProgress(int i) {
        setProgress(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdvancedSeekBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdvancedSeekBarLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AdvancedSeekBarLayout(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
