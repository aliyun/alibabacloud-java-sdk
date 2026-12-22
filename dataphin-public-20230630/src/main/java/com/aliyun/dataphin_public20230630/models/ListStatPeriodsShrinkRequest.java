// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListStatPeriodsShrinkRequest extends TeaModel {
    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Optional. The pagination and filtering conditions in JSON format. If omitted, the first page is queried with 20 entries per page. Example: {&quot;Keyword&quot;:&quot;Last 1 day&quot;,&quot;Page&quot;:1,&quot;PageSize&quot;:20}.</p>
     */
    @NameInMap("Query")
    public String queryShrink;

    public static ListStatPeriodsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListStatPeriodsShrinkRequest self = new ListStatPeriodsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListStatPeriodsShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListStatPeriodsShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListStatPeriodsShrinkRequest setQueryShrink(String queryShrink) {
        this.queryShrink = queryShrink;
        return this;
    }
    public String getQueryShrink() {
        return this.queryShrink;
    }

}
