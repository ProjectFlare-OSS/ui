package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uv extends i93 {
    public final String l0;
    public final String m0;
    public final Runnable n0;

    public uv() {
        this(null, null, null);
        if (z()) {
            h0();
        }
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        if (bundle == null) {
            return (LinearLayout) jg.d(layoutInflater.inflate(R.layout.style_creator_sheet_reset, viewGroup, false)).b;
        }
        h0();
        return null;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        jg jgVarD = jg.d(view);
        ((AppCompatTextView) jgVarD.f).setText(this.l0);
        ((AppCompatTextView) jgVarD.c).setText(this.m0);
        final int i = 0;
        ((MaterialButton) jgVarD.e).setOnClickListener(new View.OnClickListener(this) { // from class: tv
            public final /* synthetic */ uv b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                uv uvVar = this.b;
                switch (i2) {
                    case 0:
                        Runnable runnable = uvVar.n0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        uvVar.h0();
                        break;
                    default:
                        uvVar.h0();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((MaterialButton) jgVarD.d).setOnClickListener(new View.OnClickListener(this) { // from class: tv
            public final /* synthetic */ uv b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i2;
                uv uvVar = this.b;
                switch (i22) {
                    case 0:
                        Runnable runnable = uvVar.n0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        uvVar.h0();
                        break;
                    default:
                        uvVar.h0();
                        break;
                }
            }
        });
    }

    public uv(String str, String str2, ns3 ns3Var) {
        this.l0 = str;
        this.m0 = str2;
        this.n0 = ns3Var;
    }
}
