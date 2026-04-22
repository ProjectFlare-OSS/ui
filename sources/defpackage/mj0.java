package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mj0 extends gv2 implements SharedPreferences.OnSharedPreferenceChangeListener, fw2, p22, o22 {
    public final jg d0 = as4.l(this, x33.a(uf1.class), new lj0(this, 0), new lj0(this, 1));
    public b93 e0;
    public rd1 f0;
    public boolean g0;

    @Override // defpackage.w61
    public final void D(int i, int i2, Intent intent) {
        String[] stringArrayExtra;
        super.D(i, i2, intent);
        Context contextW = W();
        if (i != 0 || i2 != -1 || intent == null || (stringArrayExtra = intent.getStringArrayExtra("extra_list_data_item")) == null) {
            return;
        }
        SharedPreferences sharedPreferencesM = s82.m(contextW, 0);
        sharedPreferencesM.edit().putStringSet("app_blacklist", bm.q0(stringArrayExtra)).apply();
        onSharedPreferenceChanged(sharedPreferencesM, "app_blacklist");
    }

    @Override // defpackage.gv2, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        Context contextW = W();
        i(((MainActivity) V()).R);
        ((uf1) this.d0.getValue()).e().e(this, new o(new h(9, this), 6));
        Preference preferenceC0 = c0(v(R.string.key_reset_to_default));
        preferenceC0.getClass();
        final int i = 0;
        preferenceC0.e = new xu2(this) { // from class: ij0
            public final /* synthetic */ mj0 b;

            {
                this.b = this;
            }

            @Override // defpackage.xu2
            public final void d(Preference preference) {
                int i2 = i;
                int i3 = 0;
                final mj0 mj0Var = this.b;
                int i4 = 1;
                switch (i2) {
                    case 0:
                        q74.X(mj0Var.V(), new d5(16, mj0Var));
                        break;
                    case 1:
                        Context contextW2 = mj0Var.W();
                        View viewInflate = mj0Var.r().inflate(R.layout.dialog_slider_order, (ViewGroup) null, false);
                        RecyclerView recyclerView = (RecyclerView) jg0.l(viewInflate, R.id.recyclerview);
                        if (recyclerView == null) {
                            ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.recyclerview)));
                        } else {
                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                            recyclerView.setLayoutManager(new LinearLayoutManager(false));
                            LinkedList linkedList = new LinkedList();
                            LinkedList linkedListU = n95.u(contextW2);
                            LinkedList linkedListU2 = n95.u(contextW2);
                            ArrayList arrayListE = ei4.e(o44.a, o44.b, o44.c, o44.d, o44.e, o44.f, o44.g, o44.h, o44.i);
                            LinkedList linkedList2 = new LinkedList();
                            int size = arrayListE.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj = arrayListE.get(i5);
                                i5++;
                                o44 o44Var = (o44) obj;
                                if (!linkedListU2.contains(o44Var)) {
                                    linkedList2.add(o44Var);
                                }
                            }
                            String string = contextW2.getString(R.string.enabled);
                            string.getClass();
                            String string2 = contextW2.getString(R.string.hidden);
                            string2.getClass();
                            dn3 dn3Var = dn3.a;
                            linkedList.add(new ln3(dn3Var, 1, dn3Var, string, null));
                            int size2 = linkedListU.size();
                            int i6 = 0;
                            while (true) {
                                ut3 ut3Var = ut3.a;
                                if (i6 >= size2) {
                                    dn3 dn3Var2 = dn3.b;
                                    linkedList.add(new ln3(dn3Var2, 1, dn3Var2, string2, null));
                                    int size3 = linkedList2.size();
                                    while (i3 < size3) {
                                        o44 o44Var2 = (o44) linkedList2.get(i3);
                                        ut3 ut3Var2 = xt3.a;
                                        linkedList.add(new ln3(o44Var2, 0, dn3Var2, as4.w(o44Var2, contextW2), contextW2.getDrawable(xt3.k(ut3Var, o44Var2, 100))));
                                        i3++;
                                    }
                                    mn3 mn3Var = new mn3();
                                    mn3Var.d = linkedList;
                                    sn1 sn1Var = new sn1(new iv3(mn3Var));
                                    mn3Var.e = sn1Var;
                                    recyclerView.setAdapter(mn3Var);
                                    sn1Var.i(recyclerView);
                                    d42 d42Var = new d42(contextW2);
                                    d42Var.y(R.string.slider_types);
                                    ((wa) d42Var.c).t = linearLayout;
                                    d42Var.v(android.R.string.ok, new kl(mn3Var, contextW2, mj0Var, i4));
                                    d42Var.t(android.R.string.cancel, new k(2));
                                    d42Var.o();
                                } else {
                                    o44 o44Var3 = (o44) linkedListU.get(i6);
                                    ut3 ut3Var3 = xt3.a;
                                    linkedList.add(new ln3(o44Var3, 0, dn3Var, as4.w(o44Var3, contextW2), contextW2.getDrawable(xt3.k(ut3Var, o44Var3, 100))));
                                    i6++;
                                }
                            }
                        }
                        break;
                    default:
                        Context contextW3 = mj0Var.W();
                        MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
                        if (myAccessibilityService != null) {
                            Object systemService = myAccessibilityService.getSystemService("window");
                            systemService.getClass();
                            rd1 rd1Var = new rd1(myAccessibilityService, (WindowManager) systemService);
                            mj0Var.g0 = true;
                            rd1Var.a(true);
                            rd1Var.i = contextW3.getColor(R.color.colorPrimary);
                            if (rd1Var.c) {
                                View view = rd1Var.d;
                                view.getClass();
                                view.setBackgroundColor(rd1Var.i);
                            }
                            SharedPreferences sharedPreferences = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences.getClass();
                            rd1Var.e(sharedPreferences.getInt("handle_top_bottom_length", 30));
                            SharedPreferences sharedPreferences2 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences2.getClass();
                            rd1Var.f(sharedPreferences2.getInt("handle_top_bottom_vert_pos", 50));
                            SharedPreferences sharedPreferences3 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences3.getClass();
                            rd1Var.g(sharedPreferences3.getInt("handle_top_bottom_width", 8));
                            rd1Var.c(a74.n(contextW3));
                            mj0Var.f0 = rd1Var;
                        }
                        View viewInflate2 = mj0Var.r().inflate(R.layout.dialog_handle_top_bottom_edit, (ViewGroup) null, false);
                        int i7 = R.id.length;
                        AdvancedSeekBarLayout advancedSeekBarLayout = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.length);
                        if (advancedSeekBarLayout != null) {
                            i7 = R.id.pos_btn_group;
                            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) jg0.l(viewInflate2, R.id.pos_btn_group);
                            if (materialButtonToggleGroup != null) {
                                i7 = R.id.pos_left_btn;
                                MaterialButton materialButton = (MaterialButton) jg0.l(viewInflate2, R.id.pos_left_btn);
                                if (materialButton != null) {
                                    i7 = R.id.pos_right_btn;
                                    MaterialButton materialButton2 = (MaterialButton) jg0.l(viewInflate2, R.id.pos_right_btn);
                                    if (materialButton2 != null) {
                                        i7 = R.id.start_service_for_preview;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate2, R.id.start_service_for_preview);
                                        if (appCompatTextView != null) {
                                            i7 = R.id.vertical_position_pct;
                                            AdvancedSeekBarLayout advancedSeekBarLayout2 = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.vertical_position_pct);
                                            if (advancedSeekBarLayout2 != null) {
                                                i7 = R.id.width;
                                                AdvancedSeekBarLayout advancedSeekBarLayout3 = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.width);
                                                if (advancedSeekBarLayout3 != null) {
                                                    LinearLayout linearLayout2 = (LinearLayout) viewInflate2;
                                                    final uo0 uo0Var = new uo0(linearLayout2, advancedSeekBarLayout, materialButtonToggleGroup, materialButton, materialButton2, appCompatTextView, advancedSeekBarLayout2, advancedSeekBarLayout3);
                                                    final SharedPreferences sharedPreferencesD = mj0Var.W.d();
                                                    sharedPreferencesD.getClass();
                                                    if (myAccessibilityService == null) {
                                                        appCompatTextView.setVisibility(0);
                                                    }
                                                    int iOrdinal = a74.n(contextW3).ordinal();
                                                    if (iOrdinal == 0) {
                                                        materialButtonToggleGroup.l(materialButton.getId(), true);
                                                    } else if (iOrdinal != 1) {
                                                        ki4.a();
                                                    } else {
                                                        materialButtonToggleGroup.l(materialButton2.getId(), true);
                                                    }
                                                    materialButtonToggleGroup.m.add(new v42() { // from class: jj0
                                                        @Override // defpackage.v42
                                                        public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i8, boolean z) {
                                                            od1 od1Var;
                                                            String str;
                                                            if (z) {
                                                                uo0 uo0Var2 = uo0Var;
                                                                if (i8 == uo0Var2.a.getId()) {
                                                                    od1Var = od1.a;
                                                                    str = "handle_top_bottom_pos_left";
                                                                } else {
                                                                    if (i8 != uo0Var2.b.getId()) {
                                                                        return;
                                                                    }
                                                                    od1Var = od1.b;
                                                                    str = "handle_top_bottom_pos_right";
                                                                }
                                                                sharedPreferencesD.edit().putString("handle_top_bottom_pos", str).apply();
                                                                rd1 rd1Var2 = mj0Var.f0;
                                                                if (rd1Var2 != null) {
                                                                    rd1Var2.c(od1Var);
                                                                }
                                                            }
                                                        }
                                                    });
                                                    SharedPreferences sharedPreferences4 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences4.getClass();
                                                    advancedSeekBarLayout.setProgress(sharedPreferences4.getInt("handle_top_bottom_length", 30));
                                                    advancedSeekBarLayout.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, i3));
                                                    SharedPreferences sharedPreferences5 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences5.getClass();
                                                    advancedSeekBarLayout2.setProgress(sharedPreferences5.getInt("handle_top_bottom_vert_pos", 50));
                                                    advancedSeekBarLayout2.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, i4));
                                                    SharedPreferences sharedPreferences6 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences6.getClass();
                                                    advancedSeekBarLayout3.setProgress(sharedPreferences6.getInt("handle_top_bottom_width", 8));
                                                    advancedSeekBarLayout3.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, 2));
                                                    ma maVar = new ma(12, mj0Var, new r33());
                                                    d42 d42Var2 = new d42(contextW3);
                                                    wa waVar = (wa) d42Var2.c;
                                                    d42Var2.y(R.string.swipe_to_open_other_positions_edit);
                                                    waVar.t = linearLayout2;
                                                    d42Var2.v(android.R.string.ok, new n(2, maVar));
                                                    waVar.n = new m0(i4, maVar);
                                                    waVar.o = new n0(i4, maVar);
                                                    d42Var2.o();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        ki4.q("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i7)));
                        break;
                }
            }
        };
        Preference preferenceC02 = c0("slider_types");
        preferenceC02.getClass();
        final int i2 = 1;
        preferenceC02.e = new xu2(this) { // from class: ij0
            public final /* synthetic */ mj0 b;

            {
                this.b = this;
            }

            @Override // defpackage.xu2
            public final void d(Preference preference) {
                int i22 = i2;
                int i3 = 0;
                final mj0 mj0Var = this.b;
                int i4 = 1;
                switch (i22) {
                    case 0:
                        q74.X(mj0Var.V(), new d5(16, mj0Var));
                        break;
                    case 1:
                        Context contextW2 = mj0Var.W();
                        View viewInflate = mj0Var.r().inflate(R.layout.dialog_slider_order, (ViewGroup) null, false);
                        RecyclerView recyclerView = (RecyclerView) jg0.l(viewInflate, R.id.recyclerview);
                        if (recyclerView == null) {
                            ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.recyclerview)));
                        } else {
                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                            recyclerView.setLayoutManager(new LinearLayoutManager(false));
                            LinkedList linkedList = new LinkedList();
                            LinkedList linkedListU = n95.u(contextW2);
                            LinkedList linkedListU2 = n95.u(contextW2);
                            ArrayList arrayListE = ei4.e(o44.a, o44.b, o44.c, o44.d, o44.e, o44.f, o44.g, o44.h, o44.i);
                            LinkedList linkedList2 = new LinkedList();
                            int size = arrayListE.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj = arrayListE.get(i5);
                                i5++;
                                o44 o44Var = (o44) obj;
                                if (!linkedListU2.contains(o44Var)) {
                                    linkedList2.add(o44Var);
                                }
                            }
                            String string = contextW2.getString(R.string.enabled);
                            string.getClass();
                            String string2 = contextW2.getString(R.string.hidden);
                            string2.getClass();
                            dn3 dn3Var = dn3.a;
                            linkedList.add(new ln3(dn3Var, 1, dn3Var, string, null));
                            int size2 = linkedListU.size();
                            int i6 = 0;
                            while (true) {
                                ut3 ut3Var = ut3.a;
                                if (i6 >= size2) {
                                    dn3 dn3Var2 = dn3.b;
                                    linkedList.add(new ln3(dn3Var2, 1, dn3Var2, string2, null));
                                    int size3 = linkedList2.size();
                                    while (i3 < size3) {
                                        o44 o44Var2 = (o44) linkedList2.get(i3);
                                        ut3 ut3Var2 = xt3.a;
                                        linkedList.add(new ln3(o44Var2, 0, dn3Var2, as4.w(o44Var2, contextW2), contextW2.getDrawable(xt3.k(ut3Var, o44Var2, 100))));
                                        i3++;
                                    }
                                    mn3 mn3Var = new mn3();
                                    mn3Var.d = linkedList;
                                    sn1 sn1Var = new sn1(new iv3(mn3Var));
                                    mn3Var.e = sn1Var;
                                    recyclerView.setAdapter(mn3Var);
                                    sn1Var.i(recyclerView);
                                    d42 d42Var = new d42(contextW2);
                                    d42Var.y(R.string.slider_types);
                                    ((wa) d42Var.c).t = linearLayout;
                                    d42Var.v(android.R.string.ok, new kl(mn3Var, contextW2, mj0Var, i4));
                                    d42Var.t(android.R.string.cancel, new k(2));
                                    d42Var.o();
                                } else {
                                    o44 o44Var3 = (o44) linkedListU.get(i6);
                                    ut3 ut3Var3 = xt3.a;
                                    linkedList.add(new ln3(o44Var3, 0, dn3Var, as4.w(o44Var3, contextW2), contextW2.getDrawable(xt3.k(ut3Var, o44Var3, 100))));
                                    i6++;
                                }
                            }
                        }
                        break;
                    default:
                        Context contextW3 = mj0Var.W();
                        MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
                        if (myAccessibilityService != null) {
                            Object systemService = myAccessibilityService.getSystemService("window");
                            systemService.getClass();
                            rd1 rd1Var = new rd1(myAccessibilityService, (WindowManager) systemService);
                            mj0Var.g0 = true;
                            rd1Var.a(true);
                            rd1Var.i = contextW3.getColor(R.color.colorPrimary);
                            if (rd1Var.c) {
                                View view = rd1Var.d;
                                view.getClass();
                                view.setBackgroundColor(rd1Var.i);
                            }
                            SharedPreferences sharedPreferences = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences.getClass();
                            rd1Var.e(sharedPreferences.getInt("handle_top_bottom_length", 30));
                            SharedPreferences sharedPreferences2 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences2.getClass();
                            rd1Var.f(sharedPreferences2.getInt("handle_top_bottom_vert_pos", 50));
                            SharedPreferences sharedPreferences3 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences3.getClass();
                            rd1Var.g(sharedPreferences3.getInt("handle_top_bottom_width", 8));
                            rd1Var.c(a74.n(contextW3));
                            mj0Var.f0 = rd1Var;
                        }
                        View viewInflate2 = mj0Var.r().inflate(R.layout.dialog_handle_top_bottom_edit, (ViewGroup) null, false);
                        int i7 = R.id.length;
                        AdvancedSeekBarLayout advancedSeekBarLayout = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.length);
                        if (advancedSeekBarLayout != null) {
                            i7 = R.id.pos_btn_group;
                            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) jg0.l(viewInflate2, R.id.pos_btn_group);
                            if (materialButtonToggleGroup != null) {
                                i7 = R.id.pos_left_btn;
                                MaterialButton materialButton = (MaterialButton) jg0.l(viewInflate2, R.id.pos_left_btn);
                                if (materialButton != null) {
                                    i7 = R.id.pos_right_btn;
                                    MaterialButton materialButton2 = (MaterialButton) jg0.l(viewInflate2, R.id.pos_right_btn);
                                    if (materialButton2 != null) {
                                        i7 = R.id.start_service_for_preview;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate2, R.id.start_service_for_preview);
                                        if (appCompatTextView != null) {
                                            i7 = R.id.vertical_position_pct;
                                            AdvancedSeekBarLayout advancedSeekBarLayout2 = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.vertical_position_pct);
                                            if (advancedSeekBarLayout2 != null) {
                                                i7 = R.id.width;
                                                AdvancedSeekBarLayout advancedSeekBarLayout3 = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.width);
                                                if (advancedSeekBarLayout3 != null) {
                                                    LinearLayout linearLayout2 = (LinearLayout) viewInflate2;
                                                    final uo0 uo0Var = new uo0(linearLayout2, advancedSeekBarLayout, materialButtonToggleGroup, materialButton, materialButton2, appCompatTextView, advancedSeekBarLayout2, advancedSeekBarLayout3);
                                                    final SharedPreferences sharedPreferencesD = mj0Var.W.d();
                                                    sharedPreferencesD.getClass();
                                                    if (myAccessibilityService == null) {
                                                        appCompatTextView.setVisibility(0);
                                                    }
                                                    int iOrdinal = a74.n(contextW3).ordinal();
                                                    if (iOrdinal == 0) {
                                                        materialButtonToggleGroup.l(materialButton.getId(), true);
                                                    } else if (iOrdinal != 1) {
                                                        ki4.a();
                                                    } else {
                                                        materialButtonToggleGroup.l(materialButton2.getId(), true);
                                                    }
                                                    materialButtonToggleGroup.m.add(new v42() { // from class: jj0
                                                        @Override // defpackage.v42
                                                        public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i8, boolean z) {
                                                            od1 od1Var;
                                                            String str;
                                                            if (z) {
                                                                uo0 uo0Var2 = uo0Var;
                                                                if (i8 == uo0Var2.a.getId()) {
                                                                    od1Var = od1.a;
                                                                    str = "handle_top_bottom_pos_left";
                                                                } else {
                                                                    if (i8 != uo0Var2.b.getId()) {
                                                                        return;
                                                                    }
                                                                    od1Var = od1.b;
                                                                    str = "handle_top_bottom_pos_right";
                                                                }
                                                                sharedPreferencesD.edit().putString("handle_top_bottom_pos", str).apply();
                                                                rd1 rd1Var2 = mj0Var.f0;
                                                                if (rd1Var2 != null) {
                                                                    rd1Var2.c(od1Var);
                                                                }
                                                            }
                                                        }
                                                    });
                                                    SharedPreferences sharedPreferences4 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences4.getClass();
                                                    advancedSeekBarLayout.setProgress(sharedPreferences4.getInt("handle_top_bottom_length", 30));
                                                    advancedSeekBarLayout.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, i3));
                                                    SharedPreferences sharedPreferences5 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences5.getClass();
                                                    advancedSeekBarLayout2.setProgress(sharedPreferences5.getInt("handle_top_bottom_vert_pos", 50));
                                                    advancedSeekBarLayout2.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, i4));
                                                    SharedPreferences sharedPreferences6 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences6.getClass();
                                                    advancedSeekBarLayout3.setProgress(sharedPreferences6.getInt("handle_top_bottom_width", 8));
                                                    advancedSeekBarLayout3.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, 2));
                                                    ma maVar = new ma(12, mj0Var, new r33());
                                                    d42 d42Var2 = new d42(contextW3);
                                                    wa waVar = (wa) d42Var2.c;
                                                    d42Var2.y(R.string.swipe_to_open_other_positions_edit);
                                                    waVar.t = linearLayout2;
                                                    d42Var2.v(android.R.string.ok, new n(2, maVar));
                                                    waVar.n = new m0(i4, maVar);
                                                    waVar.o = new n0(i4, maVar);
                                                    d42Var2.o();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        ki4.q("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i7)));
                        break;
                }
            }
        };
        Preference preferenceC03 = c0("handle_top_bottom_styles_edit");
        preferenceC03.getClass();
        final int i3 = 2;
        preferenceC03.e = new xu2(this) { // from class: ij0
            public final /* synthetic */ mj0 b;

            {
                this.b = this;
            }

            @Override // defpackage.xu2
            public final void d(Preference preference) {
                int i22 = i3;
                int i32 = 0;
                final mj0 mj0Var = this.b;
                int i4 = 1;
                switch (i22) {
                    case 0:
                        q74.X(mj0Var.V(), new d5(16, mj0Var));
                        break;
                    case 1:
                        Context contextW2 = mj0Var.W();
                        View viewInflate = mj0Var.r().inflate(R.layout.dialog_slider_order, (ViewGroup) null, false);
                        RecyclerView recyclerView = (RecyclerView) jg0.l(viewInflate, R.id.recyclerview);
                        if (recyclerView == null) {
                            ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.recyclerview)));
                        } else {
                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                            recyclerView.setLayoutManager(new LinearLayoutManager(false));
                            LinkedList linkedList = new LinkedList();
                            LinkedList linkedListU = n95.u(contextW2);
                            LinkedList linkedListU2 = n95.u(contextW2);
                            ArrayList arrayListE = ei4.e(o44.a, o44.b, o44.c, o44.d, o44.e, o44.f, o44.g, o44.h, o44.i);
                            LinkedList linkedList2 = new LinkedList();
                            int size = arrayListE.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj = arrayListE.get(i5);
                                i5++;
                                o44 o44Var = (o44) obj;
                                if (!linkedListU2.contains(o44Var)) {
                                    linkedList2.add(o44Var);
                                }
                            }
                            String string = contextW2.getString(R.string.enabled);
                            string.getClass();
                            String string2 = contextW2.getString(R.string.hidden);
                            string2.getClass();
                            dn3 dn3Var = dn3.a;
                            linkedList.add(new ln3(dn3Var, 1, dn3Var, string, null));
                            int size2 = linkedListU.size();
                            int i6 = 0;
                            while (true) {
                                ut3 ut3Var = ut3.a;
                                if (i6 >= size2) {
                                    dn3 dn3Var2 = dn3.b;
                                    linkedList.add(new ln3(dn3Var2, 1, dn3Var2, string2, null));
                                    int size3 = linkedList2.size();
                                    while (i32 < size3) {
                                        o44 o44Var2 = (o44) linkedList2.get(i32);
                                        ut3 ut3Var2 = xt3.a;
                                        linkedList.add(new ln3(o44Var2, 0, dn3Var2, as4.w(o44Var2, contextW2), contextW2.getDrawable(xt3.k(ut3Var, o44Var2, 100))));
                                        i32++;
                                    }
                                    mn3 mn3Var = new mn3();
                                    mn3Var.d = linkedList;
                                    sn1 sn1Var = new sn1(new iv3(mn3Var));
                                    mn3Var.e = sn1Var;
                                    recyclerView.setAdapter(mn3Var);
                                    sn1Var.i(recyclerView);
                                    d42 d42Var = new d42(contextW2);
                                    d42Var.y(R.string.slider_types);
                                    ((wa) d42Var.c).t = linearLayout;
                                    d42Var.v(android.R.string.ok, new kl(mn3Var, contextW2, mj0Var, i4));
                                    d42Var.t(android.R.string.cancel, new k(2));
                                    d42Var.o();
                                } else {
                                    o44 o44Var3 = (o44) linkedListU.get(i6);
                                    ut3 ut3Var3 = xt3.a;
                                    linkedList.add(new ln3(o44Var3, 0, dn3Var, as4.w(o44Var3, contextW2), contextW2.getDrawable(xt3.k(ut3Var, o44Var3, 100))));
                                    i6++;
                                }
                            }
                        }
                        break;
                    default:
                        Context contextW3 = mj0Var.W();
                        MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
                        if (myAccessibilityService != null) {
                            Object systemService = myAccessibilityService.getSystemService("window");
                            systemService.getClass();
                            rd1 rd1Var = new rd1(myAccessibilityService, (WindowManager) systemService);
                            mj0Var.g0 = true;
                            rd1Var.a(true);
                            rd1Var.i = contextW3.getColor(R.color.colorPrimary);
                            if (rd1Var.c) {
                                View view = rd1Var.d;
                                view.getClass();
                                view.setBackgroundColor(rd1Var.i);
                            }
                            SharedPreferences sharedPreferences = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences.getClass();
                            rd1Var.e(sharedPreferences.getInt("handle_top_bottom_length", 30));
                            SharedPreferences sharedPreferences2 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences2.getClass();
                            rd1Var.f(sharedPreferences2.getInt("handle_top_bottom_vert_pos", 50));
                            SharedPreferences sharedPreferences3 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                            sharedPreferences3.getClass();
                            rd1Var.g(sharedPreferences3.getInt("handle_top_bottom_width", 8));
                            rd1Var.c(a74.n(contextW3));
                            mj0Var.f0 = rd1Var;
                        }
                        View viewInflate2 = mj0Var.r().inflate(R.layout.dialog_handle_top_bottom_edit, (ViewGroup) null, false);
                        int i7 = R.id.length;
                        AdvancedSeekBarLayout advancedSeekBarLayout = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.length);
                        if (advancedSeekBarLayout != null) {
                            i7 = R.id.pos_btn_group;
                            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) jg0.l(viewInflate2, R.id.pos_btn_group);
                            if (materialButtonToggleGroup != null) {
                                i7 = R.id.pos_left_btn;
                                MaterialButton materialButton = (MaterialButton) jg0.l(viewInflate2, R.id.pos_left_btn);
                                if (materialButton != null) {
                                    i7 = R.id.pos_right_btn;
                                    MaterialButton materialButton2 = (MaterialButton) jg0.l(viewInflate2, R.id.pos_right_btn);
                                    if (materialButton2 != null) {
                                        i7 = R.id.start_service_for_preview;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate2, R.id.start_service_for_preview);
                                        if (appCompatTextView != null) {
                                            i7 = R.id.vertical_position_pct;
                                            AdvancedSeekBarLayout advancedSeekBarLayout2 = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.vertical_position_pct);
                                            if (advancedSeekBarLayout2 != null) {
                                                i7 = R.id.width;
                                                AdvancedSeekBarLayout advancedSeekBarLayout3 = (AdvancedSeekBarLayout) jg0.l(viewInflate2, R.id.width);
                                                if (advancedSeekBarLayout3 != null) {
                                                    LinearLayout linearLayout2 = (LinearLayout) viewInflate2;
                                                    final uo0 uo0Var = new uo0(linearLayout2, advancedSeekBarLayout, materialButtonToggleGroup, materialButton, materialButton2, appCompatTextView, advancedSeekBarLayout2, advancedSeekBarLayout3);
                                                    final SharedPreferences sharedPreferencesD = mj0Var.W.d();
                                                    sharedPreferencesD.getClass();
                                                    if (myAccessibilityService == null) {
                                                        appCompatTextView.setVisibility(0);
                                                    }
                                                    int iOrdinal = a74.n(contextW3).ordinal();
                                                    if (iOrdinal == 0) {
                                                        materialButtonToggleGroup.l(materialButton.getId(), true);
                                                    } else if (iOrdinal != 1) {
                                                        ki4.a();
                                                    } else {
                                                        materialButtonToggleGroup.l(materialButton2.getId(), true);
                                                    }
                                                    materialButtonToggleGroup.m.add(new v42() { // from class: jj0
                                                        @Override // defpackage.v42
                                                        public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i8, boolean z) {
                                                            od1 od1Var;
                                                            String str;
                                                            if (z) {
                                                                uo0 uo0Var2 = uo0Var;
                                                                if (i8 == uo0Var2.a.getId()) {
                                                                    od1Var = od1.a;
                                                                    str = "handle_top_bottom_pos_left";
                                                                } else {
                                                                    if (i8 != uo0Var2.b.getId()) {
                                                                        return;
                                                                    }
                                                                    od1Var = od1.b;
                                                                    str = "handle_top_bottom_pos_right";
                                                                }
                                                                sharedPreferencesD.edit().putString("handle_top_bottom_pos", str).apply();
                                                                rd1 rd1Var2 = mj0Var.f0;
                                                                if (rd1Var2 != null) {
                                                                    rd1Var2.c(od1Var);
                                                                }
                                                            }
                                                        }
                                                    });
                                                    SharedPreferences sharedPreferences4 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences4.getClass();
                                                    advancedSeekBarLayout.setProgress(sharedPreferences4.getInt("handle_top_bottom_length", 30));
                                                    advancedSeekBarLayout.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, i32));
                                                    SharedPreferences sharedPreferences5 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences5.getClass();
                                                    advancedSeekBarLayout2.setProgress(sharedPreferences5.getInt("handle_top_bottom_vert_pos", 50));
                                                    advancedSeekBarLayout2.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, i4));
                                                    SharedPreferences sharedPreferences6 = contextW3.getSharedPreferences(lv2.b(contextW3), 0);
                                                    sharedPreferences6.getClass();
                                                    advancedSeekBarLayout3.setProgress(sharedPreferences6.getInt("handle_top_bottom_width", 8));
                                                    advancedSeekBarLayout3.setSeekBarChangeListener(new kj0(sharedPreferencesD, mj0Var, 2));
                                                    ma maVar = new ma(12, mj0Var, new r33());
                                                    d42 d42Var2 = new d42(contextW3);
                                                    wa waVar = (wa) d42Var2.c;
                                                    d42Var2.y(R.string.swipe_to_open_other_positions_edit);
                                                    waVar.t = linearLayout2;
                                                    d42Var2.v(android.R.string.ok, new n(2, maVar));
                                                    waVar.n = new m0(i4, maVar);
                                                    waVar.o = new n0(i4, maVar);
                                                    d42Var2.o();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        ki4.q("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i7)));
                        break;
                }
            }
        };
        Preference preferenceC04 = c0("app_blacklist");
        preferenceC04.getClass();
        preferenceC04.e = new h7(11, this, contextW);
        k(nl1.y(contextW));
    }

    @Override // defpackage.w61
    public final void M() {
        rd1 rd1Var;
        this.C = true;
        j();
        if (!this.g0 || (rd1Var = this.f0) == null) {
            return;
        }
        rd1Var.a(false);
    }

    @Override // defpackage.w61
    public final void O() {
        rd1 rd1Var;
        this.C = true;
        b();
        if (!this.g0 || (rd1Var = this.f0) == null) {
            return;
        }
        rd1Var.a(true);
    }

    @Override // defpackage.fw2
    public final void b() {
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.registerOnSharedPreferenceChangeListener(this);
    }

    @Override // defpackage.gv2
    public final void d0(String str) {
        f0(R.xml.pref_main_customize, str);
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
        preferenceScreen.getClass();
        z51.C(preferenceScreen);
    }

    public final void g0(LinkedList linkedList) {
        b93 b93Var = this.e0;
        if (b93Var == null) {
            um1.w("panelPreview");
            throw null;
        }
        vo2 vo2VarL = b93Var.l();
        vo2VarL.getClass();
        vo2VarL.setTypes(linkedList);
        vo2VarL.a(true);
        b93 b93Var2 = this.e0;
        if (b93Var2 == null) {
            um1.w("panelPreview");
            throw null;
        }
        MainActivity mainActivity = (MainActivity) b93Var2.b;
        int i = MainActivity.S;
        mainActivity.E();
        eo2 eo2Var = eo2.O;
        bi1 bi1VarG = eo2Var != null ? eo2Var.g() : null;
        int i2 = 0;
        if (bi1VarG != null) {
            bi1VarG.e(new hj0(linkedList, i2));
        }
        MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
        if (myAccessibilityService != null) {
            o44 o44Var = (o44) linkedList.get(0);
            o44Var.getClass();
            myAccessibilityService.c = o44Var;
            myAccessibilityService.d = o44Var;
            if (myAccessibilityService.g != null) {
                MyAccessibilityService myAccessibilityService2 = myAccessibilityService.r.a;
                if (myAccessibilityService2.e) {
                    myAccessibilityService2.h();
                }
            }
        }
        if (bi1VarG != null) {
            bi1VarG.e(new qw(2));
        }
    }

    @Override // defpackage.p22
    public final void i(b93 b93Var) {
        b93Var.getClass();
        this.e0 = b93Var;
    }

    @Override // defpackage.fw2
    public final void j() {
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // defpackage.o22
    public final void k(ut3 ut3Var) {
        ut3Var.getClass();
        if (q() == null) {
            return;
        }
        String strV = v(R.string.key_panel_position_vertical_pct);
        strV.getClass();
        Preference preferenceC0 = c0(strV);
        preferenceC0.getClass();
        AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) preferenceC0;
        ut3 ut3Var2 = xt3.a;
        advancedSeekBarPreference.H(xt3.B(ut3Var) == st3.b);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        eo2 eo2Var;
        rd1 rd1Var;
        sharedPreferences.getClass();
        if (q() == null) {
            return;
        }
        Context contextW = W();
        if (um1.d(str, v(R.string.key_panel_timeout))) {
            eo2 eo2Var2 = eo2.O;
            if (eo2Var2 != null) {
                eo2Var2.x = a74.o(contextW);
                return;
            }
            return;
        }
        if (um1.d(str, v(R.string.key_panel_position_vertical_pct))) {
            eo2 eo2Var3 = eo2.O;
            if (eo2Var3 != null) {
                eo2Var3.o = a74.p(contextW);
                return;
            }
            return;
        }
        if (um1.d(str, v(R.string.key_auto_change_main_slider))) {
            MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
            if (myAccessibilityService != null) {
                myAccessibilityService.e = nm4.o(contextW, R.bool.default_auto_change_main_slider, s82.m(contextW, 0), contextW.getString(R.string.key_auto_change_main_slider));
                myAccessibilityService.h();
                return;
            }
            return;
        }
        if (um1.d(str, v(R.string.key_show_panel_as_expanded))) {
            eo2 eo2Var4 = eo2.O;
            if (eo2Var4 != null) {
                eo2Var4.r = nm4.o(contextW, R.bool.default_show_panel_as_expanded, s82.m(contextW, 0), contextW.getString(R.string.key_show_panel_as_expanded));
                return;
            }
            return;
        }
        if (um1.d(str, "app_blacklist")) {
            MyAccessibilityService myAccessibilityService2 = MyAccessibilityService.z;
            if (myAccessibilityService2 != null) {
                Set<String> stringSet = s82.m(contextW, 0).getStringSet("app_blacklist", gw0.a);
                stringSet.getClass();
                String[] strArr = (String[]) stringSet.toArray(new String[0]);
                strArr.getClass();
                myAccessibilityService2.k = strArr;
                return;
            }
            return;
        }
        if (um1.d(str, v(R.string.key_swipe_to_open))) {
            eo2 eo2Var5 = eo2.O;
            if (eo2Var5 == null || (rd1Var = eo2Var5.k) == null) {
                return;
            }
            rd1Var.a(s82.m(contextW, 0).getBoolean(contextW.getString(R.string.key_swipe_to_open), contextW.getResources().getBoolean(R.bool.default_swipe_to_open)));
            return;
        }
        if (um1.d(str, "handle_top_bottom_vert_pos")) {
            eo2 eo2Var6 = eo2.O;
            if (eo2Var6 != null) {
                eo2Var6.p();
                return;
            }
            return;
        }
        if (um1.d(str, "handle_top_bottom_length")) {
            eo2 eo2Var7 = eo2.O;
            if (eo2Var7 != null) {
                eo2Var7.n();
                return;
            }
            return;
        }
        if (um1.d(str, "handle_top_bottom_pos")) {
            eo2 eo2Var8 = eo2.O;
            if (eo2Var8 != null) {
                eo2Var8.o();
                return;
            }
            return;
        }
        if (!um1.d(str, "handle_top_bottom_width") || (eo2Var = eo2.O) == null) {
            return;
        }
        rd1 rd1Var2 = eo2Var.k;
        MyAccessibilityService myAccessibilityService3 = eo2Var.a;
        SharedPreferences sharedPreferences2 = myAccessibilityService3.getSharedPreferences(lv2.b(myAccessibilityService3), 0);
        sharedPreferences2.getClass();
        rd1Var2.g(sharedPreferences2.getInt("handle_top_bottom_width", 8));
    }
}
