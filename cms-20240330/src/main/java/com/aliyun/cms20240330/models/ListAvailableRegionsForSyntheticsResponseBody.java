// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAvailableRegionsForSyntheticsResponseBody extends TeaModel {
    /**
     * <p>The list of regions supported by synthetic monitoring. If <code>relatedService</code> is specified, the regions supported by both synthetic monitoring and all specified services are returned. The list may be empty.</p>
     */
    @NameInMap("regions")
    public java.util.List<String> regions;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>72D1A6B4-9F73-4DE8-8B5C-F4C12A0E998D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAvailableRegionsForSyntheticsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAvailableRegionsForSyntheticsResponseBody self = new ListAvailableRegionsForSyntheticsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAvailableRegionsForSyntheticsResponseBody setRegions(java.util.List<String> regions) {
        this.regions = regions;
        return this;
    }
    public java.util.List<String> getRegions() {
        return this.regions;
    }

    public ListAvailableRegionsForSyntheticsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
