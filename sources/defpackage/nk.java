package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.shortcutpicker.ActivityListActivity;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nk extends p23 {
    public final /* synthetic */ int d = 0;
    public final AbstractList e;
    public final Object f;

    public nk(LinkedList linkedList) {
        linkedList.getClass();
        this.e = linkedList;
        this.f = new LinkedList(linkedList);
    }

    @Override // defpackage.p23
    public final int a() {
        switch (this.d) {
        }
        return ((LinkedList) this.e).size();
    }

    @Override // defpackage.p23
    public int c(int i) {
        switch (this.d) {
            case 0:
                ((lk) ((ArrayList) this.e).get(i)).getClass();
                return 0;
            default:
                return super.c(i);
        }
    }

    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        int i2 = this.d;
        Object obj = this.f;
        AbstractList abstractList = this.e;
        switch (i2) {
            case 0:
                if (o33Var instanceof ok) {
                    Object obj2 = ((ArrayList) abstractList).get(i);
                    obj2.getClass();
                    s15 s15Var = (s15) obj;
                    s15Var.getClass();
                    mk mkVar = ((lk) obj2).a;
                    vm2 vm2Var = ((ok) o33Var).u;
                    ((AppCompatTextView) vm2Var.b).setText(mkVar.b);
                    ((AppCompatTextView) vm2Var.b).setOnClickListener(new o4(1, s15Var, mkVar));
                }
                break;
            case 1:
                if (o33Var instanceof cu) {
                    Object obj3 = ((LinkedList) abstractList).get(i);
                    obj3.getClass();
                    bu buVar = (bu) obj3;
                    cu cuVar = (cu) o33Var;
                    cuVar.v.setText(buVar.b);
                    cuVar.u.setImageDrawable(buVar.c);
                    cuVar.w.setChecked(buVar.d);
                    o33Var.a.setOnClickListener(new o4(5, o33Var, buVar));
                    break;
                }
                break;
            default:
                if (o33Var instanceof u20) {
                    Object obj4 = ((LinkedList) abstractList).get(i);
                    obj4.getClass();
                    final o20 o20Var = (o20) obj4;
                    u20 u20Var = (u20) o33Var;
                    u20Var.v.setText(o20Var.b);
                    u20Var.u.setImageDrawable(o20Var.c);
                    final b93 b93Var = (b93) obj;
                    b93Var.getClass();
                    View view = u20Var.a;
                    view.setOnClickListener(new o4(7, b93Var, o20Var));
                    view.setOnLongClickListener(new View.OnLongClickListener() { // from class: t20
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            o20 o20Var2 = o20Var;
                            String str = o20Var2.a;
                            String str2 = o20Var2.b;
                            ActivityListActivity activityListActivity = (ActivityListActivity) b93Var.b;
                            try {
                                Intent component = new Intent().setComponent(new ComponentName(str, str2));
                                component.getClass();
                                activityListActivity.startActivity(component.addFlags(268435456));
                                return true;
                            } catch (Exception e) {
                                q04.b(activityListActivity, R.string.error_message, 0).show();
                                e.printStackTrace();
                                return true;
                            }
                        }
                    });
                    break;
                }
                break;
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) throws Exception {
        switch (this.d) {
            case 0:
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                if (i != 0) {
                    throw new Exception("Unexpected view type");
                }
                View viewInflate = layoutInflaterFrom.inflate(R.layout.view_holder_app_language, viewGroup, false);
                if (viewInflate != null) {
                    return new ok(new vm2(20, (AppCompatTextView) viewInflate));
                }
                ki4.q("rootView");
                return null;
            case 1:
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.blacklist_item, viewGroup, false);
                viewInflate2.getClass();
                cu cuVar = new cu(viewInflate2);
                View viewFindViewById = viewInflate2.findViewById(R.id.icon);
                viewFindViewById.getClass();
                cuVar.u = (ImageView) viewFindViewById;
                View viewFindViewById2 = viewInflate2.findViewById(R.id.text);
                viewFindViewById2.getClass();
                cuVar.v = (TextView) viewFindViewById2;
                View viewFindViewById3 = viewInflate2.findViewById(R.id.checkbox);
                viewFindViewById3.getClass();
                cuVar.w = (AppCompatCheckBox) viewFindViewById3;
                return cuVar;
            default:
                View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.recyclerview_dropdown_child, viewGroup, false);
                viewInflate3.getClass();
                u20 u20Var = new u20(viewInflate3);
                View viewFindViewById4 = viewInflate3.findViewById(R.id.icon);
                viewFindViewById4.getClass();
                u20Var.u = (ImageView) viewFindViewById4;
                View viewFindViewById5 = viewInflate3.findViewById(R.id.text);
                viewFindViewById5.getClass();
                u20Var.v = (TextView) viewFindViewById5;
                return u20Var;
        }
    }

    public nk(ArrayList arrayList, s15 s15Var) {
        this.e = arrayList;
        this.f = s15Var;
    }

    public nk(LinkedList linkedList, b93 b93Var) {
        linkedList.getClass();
        b93Var.getClass();
        this.e = linkedList;
        this.f = b93Var;
    }
}
