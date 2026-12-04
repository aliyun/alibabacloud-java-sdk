// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMyFocusResourceRequest extends TeaModel {
    /**
     * <p>Filters the results by the specified resource types. If this parameter is omitted, all watched resources of the current caller are queried.</p>
     */
    @NameInMap("resTypes")
    public java.util.List<String> resTypes;

    public static ListMyFocusResourceRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMyFocusResourceRequest self = new ListMyFocusResourceRequest();
        return TeaModel.build(map, self);
    }

    public ListMyFocusResourceRequest setResTypes(java.util.List<String> resTypes) {
        this.resTypes = resTypes;
        return this;
    }
    public java.util.List<String> getResTypes() {
        return this.resTypes;
    }

}
