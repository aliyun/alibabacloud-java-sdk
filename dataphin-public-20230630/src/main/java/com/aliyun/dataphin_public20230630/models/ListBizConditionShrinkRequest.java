// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListBizConditionShrinkRequest extends TeaModel {
    /**
     * <p>Optional. A JSON object used to filter business conditions by business entity and development status. If omitted, no restrictions are applied to these two items.</p>
     */
    @NameInMap("BizConditionFilterCriteria")
    public String bizConditionFilterCriteriaShrink;

    /**
     * <p>Required. The business unit to query. If ProjectId is also specified, the project must belong to this business unit.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7306990012783552</p>
     */
    @NameInMap("BizUnitId")
    public Long bizUnitId;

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
     * <p>The operator ID.</p>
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
     * <p>Optional. A JSON object used to provide name keywords or a range of owners. If both are specified, the system matches by name or owner.</p>
     */
    @NameInMap("SearchCriteria")
    public String searchCriteriaShrink;

    public static ListBizConditionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListBizConditionShrinkRequest self = new ListBizConditionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListBizConditionShrinkRequest setBizConditionFilterCriteriaShrink(String bizConditionFilterCriteriaShrink) {
        this.bizConditionFilterCriteriaShrink = bizConditionFilterCriteriaShrink;
        return this;
    }
    public String getBizConditionFilterCriteriaShrink() {
        return this.bizConditionFilterCriteriaShrink;
    }

    public ListBizConditionShrinkRequest setBizUnitId(Long bizUnitId) {
        this.bizUnitId = bizUnitId;
        return this;
    }
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    public ListBizConditionShrinkRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListBizConditionShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListBizConditionShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListBizConditionShrinkRequest setPaginationCriteriaShrink(String paginationCriteriaShrink) {
        this.paginationCriteriaShrink = paginationCriteriaShrink;
        return this;
    }
    public String getPaginationCriteriaShrink() {
        return this.paginationCriteriaShrink;
    }

    public ListBizConditionShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public ListBizConditionShrinkRequest setSearchCriteriaShrink(String searchCriteriaShrink) {
        this.searchCriteriaShrink = searchCriteriaShrink;
        return this;
    }
    public String getSearchCriteriaShrink() {
        return this.searchCriteriaShrink;
    }

}
