package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalSmartisan;
import defpackage.d55;
import defpackage.ii1;
import defpackage.ki4;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.rn2;
import defpackage.tz3;
import defpackage.um1;
import defpackage.v50;
import defpackage.x60;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperHorizontalSmartisan extends LinearLayout implements mi1 {
    public static final /* synthetic */ int f = 0;
    public o44 a;
    public rn2 b;
    public SliderMaster c;
    public AppCompatImageView d;
    public AppCompatImageView e;

    public /* synthetic */ WrapperHorizontalSmartisan(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public rn2 getPanelActions() {
        return this.b;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        SliderMaster sliderMaster = this.c;
        if (sliderMaster != null) {
            return sliderMaster;
        }
        um1.w("slider");
        throw null;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.a;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Context context = getContext();
        context.getClass();
        float fP = d55.p(context, 4);
        View viewFindViewById = findViewById(R.id.slider);
        SliderMaster sliderMaster = (SliderMaster) viewFindViewById;
        sliderMaster.setDirection(pm3.a);
        Context context2 = sliderMaster.getContext();
        context2.getClass();
        final int i = 1;
        sliderMaster.setThumb(new tz3(1, d55.p(context2, 10)));
        sliderMaster.setThickness(fP);
        sliderMaster.setCornerRadius(fP / 2.0f);
        sliderMaster.f();
        viewFindViewById.getClass();
        this.c = (SliderMaster) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn_start);
        viewFindViewById2.getClass();
        this.d = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.toggle_mute_btn_end);
        viewFindViewById3.getClass();
        this.e = (AppCompatImageView) viewFindViewById3;
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView == null) {
            um1.w("toggleBtnStart");
            throw null;
        }
        final int i2 = 0;
        appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: ch4
            public final /* synthetic */ WrapperHorizontalSmartisan b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                WrapperHorizontalSmartisan wrapperHorizontalSmartisan = this.b;
                switch (i3) {
                    case 0:
                        int i4 = WrapperHorizontalSmartisan.f;
                        rn2 panelActions = wrapperHorizontalSmartisan.getPanelActions();
                        if (panelActions != null) {
                            o44 type = wrapperHorizontalSmartisan.getType();
                            type.getClass();
                            ((vm2) panelActions).w(type);
                        }
                        break;
                    default:
                        int i5 = WrapperHorizontalSmartisan.f;
                        rn2 panelActions2 = wrapperHorizontalSmartisan.getPanelActions();
                        if (panelActions2 != null) {
                            o44 type2 = wrapperHorizontalSmartisan.getType();
                            type2.getClass();
                            ((vm2) panelActions2).w(type2);
                        }
                        break;
                }
            }
        });
        AppCompatImageView appCompatImageView2 = this.e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new View.OnClickListener(this) { // from class: ch4
                public final /* synthetic */ WrapperHorizontalSmartisan b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i;
                    WrapperHorizontalSmartisan wrapperHorizontalSmartisan = this.b;
                    switch (i3) {
                        case 0:
                            int i4 = WrapperHorizontalSmartisan.f;
                            rn2 panelActions = wrapperHorizontalSmartisan.getPanelActions();
                            if (panelActions != null) {
                                o44 type = wrapperHorizontalSmartisan.getType();
                                type.getClass();
                                ((vm2) panelActions).w(type);
                            }
                            break;
                        default:
                            int i5 = WrapperHorizontalSmartisan.f;
                            rn2 panelActions2 = wrapperHorizontalSmartisan.getPanelActions();
                            if (panelActions2 != null) {
                                o44 type2 = wrapperHorizontalSmartisan.getType();
                                type2.getClass();
                                ((vm2) panelActions2).w(type2);
                            }
                            break;
                    }
                }
            });
        } else {
            um1.w("toggleBtnEnd");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        SliderMaster sliderMaster = this.c;
        if (sliderMaster != null) {
            sliderMaster.setAccentColorData(v50Var);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setCornerRadius(float f2) {
    }

    public void setPanelActions(rn2 rn2Var) {
        this.b = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        SliderMaster sliderMaster = this.c;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster.setThumbColor(x60.c(i) > 0.2d ? x60.b(i, 0.08f, -16777216) : x60.b(i, 0.08f, -1));
        SliderMaster sliderMaster2 = this.c;
        if (sliderMaster2 == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster2.setProgressBackgroundColor(x60.c(i) > 0.2d ? x60.b(i, 0.04f, -16777216) : x60.b(i, 0.04f, -1));
        int iB = x60.c(i) > 0.2d ? x60.b(i, 0.6f, -16777216) : x60.b(i, 0.6f, -1);
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView == null) {
            um1.w("toggleBtnStart");
            throw null;
        }
        appCompatImageView.setImageTintList(ColorStateList.valueOf(iB));
        AppCompatImageView appCompatImageView2 = this.e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageTintList(ColorStateList.valueOf(iB));
        } else {
            um1.w("toggleBtnEnd");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        SliderMaster sliderMaster = this.c;
        if (sliderMaster == null) {
            um1.w("slider");
            throw null;
        }
        sliderMaster.getLayoutParams().height = i;
        SliderMaster sliderMaster2 = this.c;
        if (sliderMaster2 != null) {
            sliderMaster2.requestLayout();
        } else {
            um1.w("slider");
            throw null;
        }
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
    }

    public final void setSliderListener(om3 om3Var) {
        om3Var.getClass();
        SliderMaster sliderMaster = this.c;
        if (sliderMaster != null) {
            sliderMaster.setSliderListener(om3Var);
        } else {
            um1.w("slider");
            throw null;
        }
    }

    public void setType(o44 o44Var) {
        int i;
        this.a = o44Var;
        o44Var.getClass();
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView == null) {
            um1.w("toggleBtnStart");
            throw null;
        }
        int iOrdinal = o44Var.ordinal();
        int i2 = R.drawable.ic_smartisan_volume_voice_call;
        switch (iOrdinal) {
            case 0:
                i = R.drawable.ic_smartisan_volume_media_mute;
                break;
            case 1:
                i = R.drawable.ic_smartisan_volume_ring_mute;
                break;
            case 2:
                i = R.drawable.ic_smartisan_volume_notification_mute;
                break;
            case 3:
                i = R.drawable.ic_smartisan_volume_alarm_mute;
                break;
            case 4:
                i = R.drawable.ic_smartisan_brightness_low;
                break;
            case 5:
                i = R.drawable.ic_smartisan_volume_system_off;
                break;
            case 6:
                i = R.drawable.ic_android_volume_cast_off;
                break;
            case 7:
                i = R.drawable.ic_smartisan_volume_voice_call;
                break;
            case 8:
                i = R.drawable.ic_smartisan_volume_voice_call_bt;
                break;
            default:
                ki4.a();
                return;
        }
        appCompatImageView.setImageResource(i);
        AppCompatImageView appCompatImageView2 = this.e;
        if (appCompatImageView2 == null) {
            um1.w("toggleBtnEnd");
            throw null;
        }
        switch (o44Var.ordinal()) {
            case 0:
                i2 = R.drawable.ic_smartisan_volume_media;
                break;
            case 1:
                i2 = R.drawable.ic_smartisan_volume_ring;
                break;
            case 2:
                i2 = R.drawable.ic_smartisan_volume_notification;
                break;
            case 3:
                i2 = R.drawable.ic_smartisan_volume_alarm;
                break;
            case 4:
                i2 = R.drawable.ic_smartisan_brightness_high;
                break;
            case 5:
                i2 = R.drawable.ic_smartisan_volume_system;
                break;
            case 6:
                i2 = R.drawable.ic_android_volume_cast;
                break;
            case 7:
                break;
            case 8:
                i2 = R.drawable.ic_smartisan_volume_voice_call_bt;
                break;
            default:
                ki4.a();
                return;
        }
        appCompatImageView2.setImageResource(i2);
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalSmartisan(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalSmartisan(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperHorizontalSmartisan(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
