package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface s73 {
    @u91("/v1/styles/{sortMode}")
    vy<List<ys3>> a(@xq2("sortMode") String str, @mz2("user_id") String str2, @mz2("sort_duration") String str3, @mz2("filters") String[] strArr, @mz2("page") int i);

    @k61
    @ld1(hasBody = true, method = "DELETE", path = "/v1/favorites/{styleId}")
    vy<Void> b(@xq2("styleId") String str, @gz0("sign_in_id_token") String str2);

    @k61
    @yl2("/v1/users")
    vy<Void> c(@gz0("sign_in_id_token") String str);

    @u91("/v1/style/{styleId}")
    vy<ys3> d(@xq2("styleId") String str, @mz2("user_id") String str2);

    @k61
    @yl2("/v1/favorites/{styleId}")
    vy<Void> e(@xq2("styleId") String str, @gz0("sign_in_id_token") String str2);

    @yl2("/v1/style")
    vy<au3> f(@uu r73 r73Var);
}
