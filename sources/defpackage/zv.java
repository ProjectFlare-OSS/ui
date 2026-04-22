package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zv extends i93 {
    public final gj2 l0;
    public final ArrayList m0;

    public zv() {
        this(null, null);
        if (z()) {
            h0();
        }
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        if (bundle == null) {
            return (LinearLayout) x43.a(layoutInflater.inflate(R.layout.style_creator_sheet_filters, viewGroup, false)).a;
        }
        h0();
        return null;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        x43 x43VarA = x43.a(view);
        ((ChipGroup) x43VarA.c).getLayoutTransition().enableTransitionType(4);
        Chip chip = (Chip) x43VarA.j;
        chip.setOnCheckedChangeListener(new yv(0, x43VarA));
        Chip chip2 = (Chip) x43VarA.f;
        chip2.setOnCheckedChangeListener(new yv(1, x43VarA));
        Chip chip3 = (Chip) x43VarA.g;
        ArrayList arrayList = this.m0;
        arrayList.getClass();
        chip3.setChecked(arrayList.contains("preset"));
        ((Chip) x43VarA.i).setChecked(arrayList.contains("user_style"));
        ((Chip) x43VarA.h).setChecked(arrayList.contains("user_favorite"));
        ((Chip) x43VarA.e).setChecked(arrayList.contains("gradient"));
        ((Chip) x43VarA.k).setChecked(arrayList.contains("wave"));
        ((Chip) x43VarA.d).setChecked(arrayList.contains("fire"));
        chip.setChecked(arrayList.contains("vertical"));
        chip2.setChecked(arrayList.contains("horizontal"));
        ((MaterialButton) x43VarA.b).setOnClickListener(new o4(6, x43VarA, this));
    }

    public zv(gj2 gj2Var, ArrayList arrayList) {
        this.l0 = gj2Var;
        this.m0 = arrayList;
    }
}
