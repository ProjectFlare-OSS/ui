package defpackage;

import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hw extends i93 {
    public final String l0;
    public final Runnable m0;
    public final Runnable n0;
    public o14 o0;

    public hw() {
        this(null, null, null);
        if (z()) {
            h0();
        }
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        if (bundle == null) {
            return (LinearLayout) o14.g(layoutInflater.inflate(R.layout.style_creator_sheet_video_ad_or_premium, viewGroup, false)).b;
        }
        h0();
        return null;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        o14 o14VarG = o14.g(view);
        this.o0 = o14VarG;
        ((AppCompatTextView) o14VarG.d).setText(this.l0);
        o14 o14Var = this.o0;
        if (o14Var == null) {
            um1.w("binding");
            throw null;
        }
        final int i = 0;
        ((MaterialButton) o14Var.e).setOnClickListener(new View.OnClickListener(this) { // from class: gw
            public final /* synthetic */ hw b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                hw hwVar = this.b;
                switch (i2) {
                    case 0:
                        Runnable runnable = hwVar.m0;
                        runnable.getClass();
                        runnable.run();
                        break;
                    default:
                        Runnable runnable2 = hwVar.n0;
                        runnable2.getClass();
                        runnable2.run();
                        break;
                }
            }
        });
        o14 o14Var2 = this.o0;
        if (o14Var2 == null) {
            um1.w("binding");
            throw null;
        }
        final int i2 = 1;
        ((MaterialButton) o14Var2.c).setOnClickListener(new View.OnClickListener(this) { // from class: gw
            public final /* synthetic */ hw b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i2;
                hw hwVar = this.b;
                switch (i22) {
                    case 0:
                        Runnable runnable = hwVar.m0;
                        runnable.getClass();
                        runnable.run();
                        break;
                    default:
                        Runnable runnable2 = hwVar.n0;
                        runnable2.getClass();
                        runnable2.run();
                        break;
                }
            }
        });
        o14 o14Var3 = this.o0;
        if (o14Var3 == null) {
            um1.w("binding");
            throw null;
        }
        MaterialButton materialButton = (MaterialButton) o14Var3.e;
        WeakHashMap weakHashMap = ey2.a;
        this.N.a(new e23(5, new WeakReference(materialButton)));
        o14 o14Var4 = this.o0;
        if (o14Var4 == null) {
            um1.w("binding");
            throw null;
        }
        MaterialButton materialButton2 = (MaterialButton) o14Var4.e;
        tx3 tx3Var = new tx3();
        tx3Var.a = materialButton2.getTextColors();
        materialButton2.addOnAttachStateChangeListener(ey2.d);
        ey2.a.put(materialButton2, tx3Var);
    }

    public final void i0() {
        o14 o14Var = this.o0;
        if (o14Var == null) {
            um1.w("binding");
            throw null;
        }
        MaterialButton materialButton = (MaterialButton) o14Var.e;
        String string = materialButton.getContext().getString(R.string.apply_style_by_video_ad);
        ey2.a(materialButton);
        if (ey2.a.containsKey(materialButton)) {
            sg0.g(materialButton, string != null ? new SpannableString(string) : null);
        } else {
            materialButton.setText(string);
        }
    }

    public hw(String str, ya0 ya0Var, ns3 ns3Var) {
        this.l0 = str;
        this.m0 = ya0Var;
        this.n0 = ns3Var;
    }
}
