package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sv extends i93 {
    public final String l0;
    public final boolean m0;
    public final rv n0;
    public final rv o0;

    public sv() {
        this(null, true, null, null);
        if (z()) {
            h0();
        }
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        if (bundle == null) {
            return (LinearLayout) jo2.c(layoutInflater.inflate(R.layout.style_creator_sheet_premium, viewGroup, false)).c;
        }
        h0();
        return null;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        jo2 jo2VarC = jo2.c(view);
        MaterialButton materialButton = (MaterialButton) jo2VarC.d;
        if (this.m0) {
            String str = this.l0;
            if (str == null || bs3.U(str)) {
                str = "...";
            }
            materialButton.setText(str);
        } else {
            materialButton.setText(R.string.upgrade);
        }
        final int i = 0;
        ((MaterialButton) jo2VarC.b).setOnClickListener(new View.OnClickListener(this) { // from class: qv
            public final /* synthetic */ sv b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                sv svVar = this.b;
                switch (i2) {
                    case 0:
                        rv rvVar = svVar.o0;
                        rvVar.getClass();
                        rvVar.a(svVar);
                        break;
                    default:
                        rv rvVar2 = svVar.n0;
                        rvVar2.getClass();
                        rvVar2.a(svVar);
                        break;
                }
            }
        });
        final int i2 = 1;
        materialButton.setOnClickListener(new View.OnClickListener(this) { // from class: qv
            public final /* synthetic */ sv b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i2;
                sv svVar = this.b;
                switch (i22) {
                    case 0:
                        rv rvVar = svVar.o0;
                        rvVar.getClass();
                        rvVar.a(svVar);
                        break;
                    default:
                        rv rvVar2 = svVar.n0;
                        rvVar2.getClass();
                        rvVar2.a(svVar);
                        break;
                }
            }
        });
    }

    public sv(String str, boolean z, vh0 vh0Var, m51 m51Var) {
        this.l0 = str;
        this.m0 = z;
        this.n0 = vh0Var;
        this.o0 = m51Var;
    }
}
