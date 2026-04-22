package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.cardview.widget.CardView;
import androidx.preference.Preference;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.extensions.SwitcherXLayout;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.fire.FireView;
import com.tombayley.volumepanel.service.ui.multiwave.MultiWaveHeader;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hh0 implements xu2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StyleCreatorActivity b;

    public /* synthetic */ hh0(StyleCreatorActivity styleCreatorActivity, int i) {
        this.a = i;
        this.b = styleCreatorActivity;
    }

    @Override // defpackage.xu2
    public final void d(Preference preference) {
        int[] iArrL;
        Set setH0;
        int i = this.a;
        int i2 = 5;
        int i3 = 3;
        int i4 = 7;
        int i5 = 1;
        int i6 = 2;
        StyleCreatorActivity styleCreatorActivity = this.b;
        int i7 = 0;
        switch (i) {
            case 0:
                kh0 kh0Var = new kh0(styleCreatorActivity);
                View viewInflate = LayoutInflater.from(styleCreatorActivity).inflate(R.layout.dialog_outline_settings, (ViewGroup) null, false);
                int i8 = R.id.anim_duration_layout;
                AdvancedSeekBarLayout advancedSeekBarLayout = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.anim_duration_layout);
                if (advancedSeekBarLayout != null) {
                    i8 = R.id.switcherx_layout;
                    SwitcherXLayout switcherXLayout = (SwitcherXLayout) jg0.l(viewInflate, R.id.switcherx_layout);
                    if (switcherXLayout != null) {
                        i8 = R.id.thickness_layout;
                        AdvancedSeekBarLayout advancedSeekBarLayout2 = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.thickness_layout);
                        if (advancedSeekBarLayout2 != null) {
                            d42 d42Var = new d42(styleCreatorActivity);
                            d42Var.y(R.string.outline_settings);
                            ((wa) d42Var.c).t = (ScrollView) viewInflate;
                            d42Var.t(android.R.string.ok, null);
                            ab abVarD = d42Var.d();
                            advancedSeekBarLayout2.setProgress(styleCreatorActivity.z().getCustomStyleData().y());
                            advancedSeekBarLayout2.setSeekBarChangeListener(new nl2(kh0Var, 0));
                            advancedSeekBarLayout2.setAdjustClickListener(new te2(29, kh0Var));
                            switcherXLayout.setChecked(styleCreatorActivity.z().getCustomStyleData().w());
                            switcherXLayout.setOnCheckedChangeListener(new h(16, kh0Var));
                            advancedSeekBarLayout.setProgress(styleCreatorActivity.z().getCustomStyleData().v());
                            advancedSeekBarLayout.setSeekBarChangeListener(new nl2(kh0Var, 1));
                            advancedSeekBarLayout.setAdjustClickListener(new gj2(kh0Var));
                            abVarD.show();
                        }
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i8)));
                break;
            case 1:
                lh0 lh0Var = new lh0(styleCreatorActivity);
                View viewInflate2 = LayoutInflater.from(styleCreatorActivity).inflate(R.layout.dialog_custom_style_slider_modifiers, (ViewGroup) null, false);
                int i9 = R.id.seekbar_layout_slider_scale;
                AdvancedSeekBarLayout advancedSeekBarLayout3 = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.seekbar_layout_slider_scale);
                if (advancedSeekBarLayout3 != null) {
                    i9 = R.id.seekbar_layout_slider_thickness;
                    AdvancedSeekBarLayout advancedSeekBarLayout4 = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.seekbar_layout_slider_thickness);
                    if (advancedSeekBarLayout4 != null) {
                        LinearLayout linearLayout = (LinearLayout) viewInflate2;
                        xg0 xg0Var = new xg0(linearLayout, advancedSeekBarLayout3, advancedSeekBarLayout4, 7);
                        if (styleCreatorActivity.z().getCustomStyleData().j1(styleCreatorActivity) != hi0.a) {
                            advancedSeekBarLayout4.setVisibility(8);
                        }
                        advancedSeekBarLayout3.setScaledValue(styleCreatorActivity.z().getCustomStyleData().H());
                        advancedSeekBarLayout4.setScaledValue(styleCreatorActivity.z().getCustomStyleData().I());
                        d42 d42Var2 = new d42(styleCreatorActivity);
                        d42Var2.y(R.string.slider_modifiers);
                        ((wa) d42Var2.c).t = linearLayout;
                        d42Var2.v(android.R.string.ok, new l(i3, lh0Var, xg0Var));
                        d42Var2.t(android.R.string.cancel, new k(5));
                        d42Var2.d().show();
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i9)));
                break;
            case 2:
                wh0 wh0Var = new wh0(styleCreatorActivity);
                View viewInflate3 = LayoutInflater.from(styleCreatorActivity).inflate(R.layout.dialog_thumb_modifiers, (ViewGroup) null, false);
                AdvancedSeekBarLayout advancedSeekBarLayout5 = (AdvancedSeekBarLayout) jg0.l(viewInflate3, R.id.seekbar_layout_thumb_scale);
                if (advancedSeekBarLayout5 != null) {
                    LinearLayout linearLayout2 = (LinearLayout) viewInflate3;
                    ye2 ye2Var = new ye2(linearLayout2, advancedSeekBarLayout5);
                    advancedSeekBarLayout5.setScaledValue(styleCreatorActivity.z().getCustomStyleData().P());
                    d42 d42Var3 = new d42(styleCreatorActivity);
                    d42Var3.y(R.string.thumb_modifiers);
                    ((wa) d42Var3.c).t = linearLayout2;
                    d42Var3.v(android.R.string.ok, new l(i2, wh0Var, ye2Var));
                    d42Var3.t(android.R.string.cancel, new k(7));
                    d42Var3.d().show();
                } else {
                    ki4.q("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(R.id.seekbar_layout_thumb_scale)));
                }
                break;
            case 3:
                vh0 vh0Var = new vh0(styleCreatorActivity);
                View viewInflate4 = LayoutInflater.from(styleCreatorActivity).inflate(R.layout.dialog_wave_settings, (ViewGroup) null, false);
                int i10 = R.id.seekbar_layout_wave_height;
                AdvancedSeekBarLayout advancedSeekBarLayout6 = (AdvancedSeekBarLayout) jg0.l(viewInflate4, R.id.seekbar_layout_wave_height);
                if (advancedSeekBarLayout6 != null) {
                    i10 = R.id.seekbar_layout_wave_number;
                    AdvancedSeekBarLayout advancedSeekBarLayout7 = (AdvancedSeekBarLayout) jg0.l(viewInflate4, R.id.seekbar_layout_wave_number);
                    if (advancedSeekBarLayout7 != null) {
                        i10 = R.id.seekbar_layout_wave_velocity;
                        AdvancedSeekBarLayout advancedSeekBarLayout8 = (AdvancedSeekBarLayout) jg0.l(viewInflate4, R.id.seekbar_layout_wave_velocity);
                        if (advancedSeekBarLayout8 != null) {
                            i10 = R.id.switcherx_layout_particles;
                            SwitcherXLayout switcherXLayout2 = (SwitcherXLayout) jg0.l(viewInflate4, R.id.switcherx_layout_particles);
                            if (switcherXLayout2 != null) {
                                i10 = R.id.wave_background;
                                CardView cardView = (CardView) jg0.l(viewInflate4, R.id.wave_background);
                                if (cardView != null) {
                                    i10 = R.id.wave_preview;
                                    MultiWaveHeader multiWaveHeader = (MultiWaveHeader) jg0.l(viewInflate4, R.id.wave_preview);
                                    if (multiWaveHeader != null) {
                                        LinearLayout linearLayout3 = (LinearLayout) viewInflate4;
                                        o14 o14Var = new o14(linearLayout3, advancedSeekBarLayout6, advancedSeekBarLayout7, advancedSeekBarLayout8, switcherXLayout2, cardView, multiWaveHeader);
                                        cardView.setCardBackgroundColor(styleCreatorActivity.z().getCustomStyleData().h());
                                        if (styleCreatorActivity.z().getCustomStyleData().a(styleCreatorActivity) == tt3.a) {
                                            iArrL = new int[]{styleCreatorActivity.z().getCustomStyleData().B()};
                                        } else {
                                            iArrL = styleCreatorActivity.z().getCustomStyleData().l();
                                            if (iArrL == null || iArrL.length == 0) {
                                                iArrL = new int[]{0};
                                            }
                                        }
                                        multiWaveHeader.setColors(iArrL);
                                        multiWaveHeader.setGradientAngle(90);
                                        multiWaveHeader.setProgress(0.5f);
                                        multiWaveHeader.setVelocity(styleCreatorActivity.z().getCustomStyleData().O() / 10.0f);
                                        multiWaveHeader.setWaveHeight(styleCreatorActivity.z().getCustomStyleData().L());
                                        multiWaveHeader.setWaves(wx4.F(styleCreatorActivity.z().getCustomStyleData().M()));
                                        Boolean boolN = styleCreatorActivity.z().getCustomStyleData().N();
                                        boolN.getClass();
                                        multiWaveHeader.setParticleEffectsEnabled(boolN.booleanValue());
                                        multiWaveHeader.setScaleY(-1.0f);
                                        multiWaveHeader.setColorAlpha(1.0f);
                                        multiWaveHeader.setCornerRadius(d55.p(styleCreatorActivity, 30));
                                        if (!multiWaveHeader.b0) {
                                            multiWaveHeader.b0 = true;
                                            multiWaveHeader.h0 = System.currentTimeMillis();
                                            multiWaveHeader.invalidate();
                                        }
                                        advancedSeekBarLayout8.setProgress((int) styleCreatorActivity.z().getCustomStyleData().O());
                                        advancedSeekBarLayout8.setSeekBarChangeListener(new bp0(multiWaveHeader, i7));
                                        advancedSeekBarLayout6.setProgress(styleCreatorActivity.z().getCustomStyleData().L());
                                        advancedSeekBarLayout6.setSeekBarChangeListener(new bp0(multiWaveHeader, i5));
                                        advancedSeekBarLayout7.setProgress(styleCreatorActivity.z().getCustomStyleData().M());
                                        advancedSeekBarLayout7.setSeekBarChangeListener(new bp0(multiWaveHeader, i6));
                                        Boolean boolN2 = styleCreatorActivity.z().getCustomStyleData().N();
                                        boolN2.getClass();
                                        switcherXLayout2.setChecked(boolN2.booleanValue());
                                        switcherXLayout2.setOnCheckedChangeListener(new h(10, multiWaveHeader));
                                        d42 d42Var4 = new d42(styleCreatorActivity);
                                        d42Var4.y(R.string.wave_settings);
                                        ((wa) d42Var4.c).t = linearLayout3;
                                        d42Var4.v(android.R.string.ok, new l(6, vh0Var, o14Var));
                                        d42Var4.t(android.R.string.cancel, new k(8));
                                        d42Var4.d().show();
                                    }
                                }
                            }
                        }
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate4.getResources().getResourceName(i10)));
                break;
            case 4:
                wh0 wh0Var2 = new wh0(styleCreatorActivity);
                View viewInflate5 = LayoutInflater.from(styleCreatorActivity).inflate(R.layout.dialog_fire_settings, (ViewGroup) null, false);
                int i11 = R.id.fire_background;
                CardView cardView2 = (CardView) jg0.l(viewInflate5, R.id.fire_background);
                if (cardView2 != null) {
                    i11 = R.id.fire_preview;
                    FireView fireView = (FireView) jg0.l(viewInflate5, R.id.fire_preview);
                    if (fireView != null) {
                        i11 = R.id.switch_fire_particles;
                        SwitcherXLayout switcherXLayout3 = (SwitcherXLayout) jg0.l(viewInflate5, R.id.switch_fire_particles);
                        if (switcherXLayout3 != null) {
                            LinearLayout linearLayout4 = (LinearLayout) viewInflate5;
                            ye2 ye2Var2 = new ye2(linearLayout4, cardView2, fireView, switcherXLayout3);
                            cardView2.setCardBackgroundColor(styleCreatorActivity.z().getCustomStyleData().h());
                            fireView.m10setFireColor8_81llA(wx4.b(styleCreatorActivity.z().getCustomStyleData().B()));
                            Boolean boolE = styleCreatorActivity.z().getCustomStyleData().E();
                            boolE.getClass();
                            fireView.setParticlesEnabled(boolE.booleanValue());
                            fireView.setFireLevel(0.6f);
                            if (!fireView.i) {
                                fireView.i = true;
                                if (fireView.isAttachedToWindow()) {
                                    fireView.a.e(rv1.ON_RESUME);
                                }
                            }
                            Boolean boolE2 = styleCreatorActivity.z().getCustomStyleData().E();
                            boolE2.getClass();
                            switcherXLayout3.setChecked(boolE2.booleanValue());
                            switcherXLayout3.setOnCheckedChangeListener(new oo0(fireView, 0));
                            d42 d42Var5 = new d42(styleCreatorActivity);
                            d42Var5.y(R.string.fire_settings);
                            ((wa) d42Var5.c).t = linearLayout4;
                            d42Var5.v(android.R.string.ok, new l(i6, wh0Var2, ye2Var2));
                            d42Var5.t(android.R.string.cancel, new k(3));
                            ab abVarD2 = d42Var5.d();
                            abVarD2.setOnDismissListener(new n0(i6, fireView));
                            abVarD2.show();
                        }
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate5.getResources().getResourceName(i11)));
                break;
            default:
                ji0 customStyleData = styleCreatorActivity.z().getCustomStyleData();
                aj0 aj0Var = new aj0(styleCreatorActivity);
                customStyleData.getClass();
                View viewInflate6 = LayoutInflater.from(styleCreatorActivity).inflate(R.layout.dialog_wrapper_item_order, (ViewGroup) null, false);
                RecyclerView recyclerView = (RecyclerView) jg0.l(viewInflate6, R.id.recyclerview);
                if (recyclerView != null) {
                    LinearLayout linearLayout5 = (LinearLayout) viewInflate6;
                    recyclerView.setLayoutManager(new LinearLayoutManager(false));
                    LinkedList linkedList = new LinkedList();
                    String[] strArrZ = customStyleData.Z();
                    if (strArrZ == null) {
                        strArrZ = new String[0];
                    }
                    String[] strArrA0 = customStyleData.a0();
                    if (strArrA0 == null) {
                        strArrA0 = new String[0];
                    }
                    Object[] objArrL0 = bm.l0(strArrZ, strArrA0);
                    String[] strArrW = customStyleData.W();
                    if (strArrW == null) {
                        strArrW = new String[0];
                    }
                    Object[] objArrL02 = bm.l0(objArrL0, strArrW);
                    String[] strArrY = customStyleData.Y();
                    if (strArrY == null) {
                        strArrY = new String[0];
                    }
                    Object[] objArrL03 = bm.l0(objArrL02, strArrY);
                    String[] strArrX = customStyleData.X();
                    if (strArrX == null) {
                        strArrX = new String[0];
                    }
                    String[] strArr = (String[]) bm.l0(objArrL03, strArrX);
                    String[] stringArray = styleCreatorActivity.getResources().getStringArray(R.array.value_custom_style_wrapper_items);
                    stringArray.getClass();
                    Set setQ0 = bm.q0(stringArray);
                    Set setQ02 = bm.q0(strArr);
                    if (!(setQ02 instanceof Collection)) {
                        setQ02 = l50.e0(setQ02);
                    }
                    Collection<?> collection = setQ02;
                    if (collection.isEmpty()) {
                        setH0 = l50.h0(setQ0);
                    } else if (collection instanceof Set) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        for (Object obj : setQ0) {
                            if (!((Set) collection).contains(obj)) {
                                linkedHashSet.add(obj);
                            }
                        }
                        setH0 = linkedHashSet;
                    } else {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet(setQ0);
                        linkedHashSet2.removeAll(collection);
                        setH0 = linkedHashSet2;
                    }
                    String[] strArr2 = (String[]) setH0.toArray(new String[0]);
                    String string = styleCreatorActivity.getString(R.string.wrapper_item_position_start);
                    string.getClass();
                    String string2 = styleCreatorActivity.getString(R.string.wrapper_item_position_start_inside);
                    string2.getClass();
                    String string3 = styleCreatorActivity.getString(R.string.wrapper_item_position_center_inside);
                    string3.getClass();
                    String string4 = styleCreatorActivity.getString(R.string.wrapper_item_position_end_inside);
                    string4.getClass();
                    String string5 = styleCreatorActivity.getString(R.string.wrapper_item_position_end);
                    string5.getClass();
                    String string6 = styleCreatorActivity.getString(R.string.wrapper_item_position_disabled);
                    string6.getClass();
                    eh4 eh4Var = eh4.a;
                    linkedList.add(new fh4(eh4Var, 1, eh4Var, string, null));
                    linkedList.addAll(a74.j(styleCreatorActivity, customStyleData.Z(), eh4Var));
                    eh4 eh4Var2 = eh4.b;
                    linkedList.add(new fh4(eh4Var2, 1, eh4Var2, string2, null));
                    linkedList.addAll(a74.j(styleCreatorActivity, customStyleData.a0(), eh4Var2));
                    eh4 eh4Var3 = eh4.c;
                    linkedList.add(new fh4(eh4Var3, 1, eh4Var3, string3, null));
                    linkedList.addAll(a74.j(styleCreatorActivity, customStyleData.W(), eh4Var3));
                    eh4 eh4Var4 = eh4.d;
                    linkedList.add(new fh4(eh4Var4, 1, eh4Var4, string4, null));
                    linkedList.addAll(a74.j(styleCreatorActivity, customStyleData.Y(), eh4Var4));
                    eh4 eh4Var5 = eh4.e;
                    linkedList.add(new fh4(eh4Var5, 1, eh4Var5, string5, null));
                    linkedList.addAll(a74.j(styleCreatorActivity, customStyleData.X(), eh4Var5));
                    eh4 eh4Var6 = eh4.f;
                    linkedList.add(new fh4(eh4Var6, 1, eh4Var6, string6, null));
                    linkedList.addAll(a74.j(styleCreatorActivity, strArr2, eh4Var6));
                    dh4 dh4Var = new dh4();
                    dh4Var.d = linkedList;
                    sn1 sn1Var = new sn1(new gv3(dh4Var));
                    dh4Var.e = sn1Var;
                    recyclerView.setAdapter(dh4Var);
                    sn1Var.i(recyclerView);
                    d42 d42Var6 = new d42(styleCreatorActivity);
                    d42Var6.y(R.string.slider_items);
                    ((wa) d42Var6.c).t = linearLayout5;
                    d42Var6.v(android.R.string.ok, new l(i4, dh4Var, aj0Var));
                    d42Var6.t(android.R.string.cancel, new k(2));
                    d42Var6.o();
                } else {
                    ki4.q("Missing required view with ID: ".concat(viewInflate6.getResources().getResourceName(R.id.recyclerview)));
                }
                break;
        }
    }
}
