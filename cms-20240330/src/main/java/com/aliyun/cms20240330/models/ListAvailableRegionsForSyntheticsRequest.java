// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAvailableRegionsForSyntheticsRequest extends TeaModel {
    /**
     * <p>The identifier of the associated service, which is used to filter the regions available for synthetic monitoring. Separate multiple identifiers with commas (<code>,</code>). The returned list of regions depends on the service configuration and may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS</p>
     */
    @NameInMap("relatedService")
    public String relatedService;

    public static ListAvailableRegionsForSyntheticsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAvailableRegionsForSyntheticsRequest self = new ListAvailableRegionsForSyntheticsRequest();
        return TeaModel.build(map, self);
    }

    public ListAvailableRegionsForSyntheticsRequest setRelatedService(String relatedService) {
        this.relatedService = relatedService;
        return this;
    }
    public String getRelatedService() {
        return this.relatedService;
    }

}
