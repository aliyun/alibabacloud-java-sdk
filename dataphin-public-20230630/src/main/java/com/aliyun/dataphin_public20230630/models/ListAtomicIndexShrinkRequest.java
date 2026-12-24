// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListAtomicIndexShrinkRequest extends TeaModel {
    /**
     * <p>Optional. A JSON object that specifies the atomic metric type, business entity, and development status. Specify only the fields that you want to filter by.</p>
     */
    @NameInMap("AtomicIndexFilterCriteria")
    public String atomicIndexFilterCriteriaShrink;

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
     * <p>Optional. If specified, the project must belong to the business unit specified by BizUnitId and you must have view permissions. If omitted, only the projects that the current user can view within the business unit are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>Optional. A JSON object that provides name keywords or a range of owners. If both are specified, the query matches by name or owner.</p>
     */
    @NameInMap("SearchCriteria")
    public String searchCriteriaShrink;

    public static ListAtomicIndexShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAtomicIndexShrinkRequest self = new ListAtomicIndexShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListAtomicIndexShrinkRequest setAtomicIndexFilterCriteriaShrink(String atomicIndexFilterCriteriaShrink) {
        this.atomicIndexFilterCriteriaShrink = atomicIndexFilterCriteriaShrink;
        return this;
    }
    public String getAtomicIndexFilterCriteriaShrink() {
        return this.atomicIndexFilterCriteriaShrink;
    }

    public ListAtomicIndexShrinkRequest setBizUnitId(Long bizUnitId) {
        this.bizUnitId = bizUnitId;
        return this;
    }
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    public ListAtomicIndexShrinkRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListAtomicIndexShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListAtomicIndexShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListAtomicIndexShrinkRequest setPaginationCriteriaShrink(String paginationCriteriaShrink) {
        this.paginationCriteriaShrink = paginationCriteriaShrink;
        return this;
    }
    public String getPaginationCriteriaShrink() {
        return this.paginationCriteriaShrink;
    }

    public ListAtomicIndexShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public ListAtomicIndexShrinkRequest setSearchCriteriaShrink(String searchCriteriaShrink) {
        this.searchCriteriaShrink = searchCriteriaShrink;
        return this;
    }
    public String getSearchCriteriaShrink() {
        return this.searchCriteriaShrink;
    }

}
