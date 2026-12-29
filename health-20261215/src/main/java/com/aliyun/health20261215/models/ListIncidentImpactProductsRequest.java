// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentImpactProductsRequest extends TeaModel {
    /**
     * <p>事件单号</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("IncidentId")
    public String incidentId;

    public static ListIncidentImpactProductsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentImpactProductsRequest self = new ListIncidentImpactProductsRequest();
        return TeaModel.build(map, self);
    }

    public ListIncidentImpactProductsRequest setIncidentId(String incidentId) {
        this.incidentId = incidentId;
        return this;
    }
    public String getIncidentId() {
        return this.incidentId;
    }

}
