// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListDerivedIndexShrinkRequest extends TeaModel {
    /**
     * <p>Required. The ID of the business unit to query. If ProjectId is also specified, the project must belong to this business unit.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7306990012783552</p>
     */
    @NameInMap("BizUnitId")
    public Long bizUnitId;

    /**
     * <p>Optional. A JSON object used to filter derived metrics by parent atomic metric, business condition, statistical granularity, and other attributes. Each sub-item is an array of strings. Numeric IDs must also be enclosed in double quotation marks. We recommend that you omit SummaryIds for now.</p>
     */
    @NameInMap("DerivedIndexFilterCriteria")
    public String derivedIndexFilterCriteriaShrink;

    /**
     * <p>For dual-environment projects, set this parameter to DEV to query the development environment or PROD to query the production environment. For basic projects, only PROD is supported. If omitted, the default value is PROD.</p>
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
     * <p>Optional. A JSON object. To query by page, use Page and PageSize. To query by offset, use Offset and PageSize. By default, 10 records are retrieved starting from the first record.</p>
     */
    @NameInMap("PaginationCriteria")
    public String paginationCriteriaShrink;

    /**
     * <p>Optional. If specified, the project must belong to the business unit specified by BizUnitId and you must have view permissions on the project. If omitted, only projects in the business unit that the current user can view are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>Optional. A JSON object used to perform fuzzy search on names by using the Keyword field. To filter by owner, use DerivedIndexFilterCriteria.Creator.</p>
     */
    @NameInMap("SearchCriteria")
    public String searchCriteriaShrink;

    public static ListDerivedIndexShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDerivedIndexShrinkRequest self = new ListDerivedIndexShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListDerivedIndexShrinkRequest setBizUnitId(Long bizUnitId) {
        this.bizUnitId = bizUnitId;
        return this;
    }
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    public ListDerivedIndexShrinkRequest setDerivedIndexFilterCriteriaShrink(String derivedIndexFilterCriteriaShrink) {
        this.derivedIndexFilterCriteriaShrink = derivedIndexFilterCriteriaShrink;
        return this;
    }
    public String getDerivedIndexFilterCriteriaShrink() {
        return this.derivedIndexFilterCriteriaShrink;
    }

    public ListDerivedIndexShrinkRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListDerivedIndexShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListDerivedIndexShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListDerivedIndexShrinkRequest setPaginationCriteriaShrink(String paginationCriteriaShrink) {
        this.paginationCriteriaShrink = paginationCriteriaShrink;
        return this;
    }
    public String getPaginationCriteriaShrink() {
        return this.paginationCriteriaShrink;
    }

    public ListDerivedIndexShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public ListDerivedIndexShrinkRequest setSearchCriteriaShrink(String searchCriteriaShrink) {
        this.searchCriteriaShrink = searchCriteriaShrink;
        return this;
    }
    public String getSearchCriteriaShrink() {
        return this.searchCriteriaShrink;
    }

}
