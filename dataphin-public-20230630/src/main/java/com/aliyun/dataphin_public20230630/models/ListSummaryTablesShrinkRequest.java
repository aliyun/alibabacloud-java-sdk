// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListSummaryTablesShrinkRequest extends TeaModel {
    /**
     * <p>Required. The business unit ID. Only aggregate tables in visible projects under this unit in the current environment are returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7306990012783552</p>
     */
    @NameInMap("BizUnitId")
    public Long bizUnitId;

    /**
     * <p>Optional. Default value: PROD. The basic mode uses only PROD (production environment). The standard mode supports DEV (development environment) or PROD (production environment). List and detail queries use the same environment.</p>
     * 
     * <strong>example:</strong>
     * <p>DEV</p>
     */
    @NameInMap("Env")
    public String env;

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
     * <p>Optional. Pass pagination and filter conditions as a JSON object. If omitted, the first page with 20 entries per page is queried. Example: {&quot;PeriodTypes&quot;:[&quot;DAY&quot;],&quot;Page&quot;:1,&quot;PageSize&quot;:20}.</p>
     */
    @NameInMap("Query")
    public String queryShrink;

    public static ListSummaryTablesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSummaryTablesShrinkRequest self = new ListSummaryTablesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListSummaryTablesShrinkRequest setBizUnitId(Long bizUnitId) {
        this.bizUnitId = bizUnitId;
        return this;
    }
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    public ListSummaryTablesShrinkRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListSummaryTablesShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListSummaryTablesShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListSummaryTablesShrinkRequest setQueryShrink(String queryShrink) {
        this.queryShrink = queryShrink;
        return this;
    }
    public String getQueryShrink() {
        return this.queryShrink;
    }

}
