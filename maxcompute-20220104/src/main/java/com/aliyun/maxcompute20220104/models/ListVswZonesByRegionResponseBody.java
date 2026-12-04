// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListVswZonesByRegionResponseBody extends TeaModel {
    /**
     * <p>The list of vSwitch zone IDs supported in the specified region.</p>
     */
    @NameInMap("data")
    public java.util.List<String> data;

    /**
     * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListVswZonesByRegionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListVswZonesByRegionResponseBody self = new ListVswZonesByRegionResponseBody();
        return TeaModel.build(map, self);
    }

    public ListVswZonesByRegionResponseBody setData(java.util.List<String> data) {
        this.data = data;
        return this;
    }
    public java.util.List<String> getData() {
        return this.data;
    }

    public ListVswZonesByRegionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
