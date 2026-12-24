// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListBizConditionRequest extends TeaModel {
    /**
     * <p>Optional. A JSON object used to filter business conditions by business entity and development status. If omitted, no restrictions are applied to these two items.</p>
     */
    @NameInMap("BizConditionFilterCriteria")
    public ListBizConditionRequestBizConditionFilterCriteria bizConditionFilterCriteria;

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
    public ListBizConditionRequestPaginationCriteria paginationCriteria;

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
    public ListBizConditionRequestSearchCriteria searchCriteria;

    public static ListBizConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        ListBizConditionRequest self = new ListBizConditionRequest();
        return TeaModel.build(map, self);
    }

    public ListBizConditionRequest setBizConditionFilterCriteria(ListBizConditionRequestBizConditionFilterCriteria bizConditionFilterCriteria) {
        this.bizConditionFilterCriteria = bizConditionFilterCriteria;
        return this;
    }
    public ListBizConditionRequestBizConditionFilterCriteria getBizConditionFilterCriteria() {
        return this.bizConditionFilterCriteria;
    }

    public ListBizConditionRequest setBizUnitId(Long bizUnitId) {
        this.bizUnitId = bizUnitId;
        return this;
    }
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    public ListBizConditionRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListBizConditionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListBizConditionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListBizConditionRequest setPaginationCriteria(ListBizConditionRequestPaginationCriteria paginationCriteria) {
        this.paginationCriteria = paginationCriteria;
        return this;
    }
    public ListBizConditionRequestPaginationCriteria getPaginationCriteria() {
        return this.paginationCriteria;
    }

    public ListBizConditionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public ListBizConditionRequest setSearchCriteria(ListBizConditionRequestSearchCriteria searchCriteria) {
        this.searchCriteria = searchCriteria;
        return this;
    }
    public ListBizConditionRequestSearchCriteria getSearchCriteria() {
        return this.searchCriteria;
    }

    public static class ListBizConditionRequestBizConditionFilterCriteria extends TeaModel {
        /**
         * <p>An array of strings that represent business entity IDs. The IDs are those of business objects or business activities. We recommend that you specify one entity at a time, such as [&quot;223386&quot;].</p>
         */
        @NameInMap("BizEntityIdList")
        public java.util.List<String> bizEntityIdList;

        /**
         * <p>An array of strings that represent development status codes. Valid values: &quot;0&quot; for Draft, &quot;1&quot; for Submitting, &quot;2&quot; for Submitted, and &quot;100&quot; for Developing. For example, set this parameter to [&quot;0&quot;,&quot;100&quot;] to find working versions to be submitted.</p>
         */
        @NameInMap("StatusList")
        public java.util.List<String> statusList;

        public static ListBizConditionRequestBizConditionFilterCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListBizConditionRequestBizConditionFilterCriteria self = new ListBizConditionRequestBizConditionFilterCriteria();
            return TeaModel.build(map, self);
        }

        public ListBizConditionRequestBizConditionFilterCriteria setBizEntityIdList(java.util.List<String> bizEntityIdList) {
            this.bizEntityIdList = bizEntityIdList;
            return this;
        }
        public java.util.List<String> getBizEntityIdList() {
            return this.bizEntityIdList;
        }

        public ListBizConditionRequestBizConditionFilterCriteria setStatusList(java.util.List<String> statusList) {
            this.statusList = statusList;
            return this;
        }
        public java.util.List<String> getStatusList() {
            return this.statusList;
        }

    }

    public static class ListBizConditionRequestPaginationCriteria extends TeaModel {
        /**
         * <p>If omitted or set to false, the total count is queried. Set this parameter to true to reduce the overhead of counting. When you turn pages, the pagination ends when the number of returned records is less than the value of PageSize.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DoNotCount")
        public Boolean doNotCount;

        /**
         * <p>The offset starts from 0. If a non-negative value is specified, this parameter takes precedence over Page. Omit this parameter when you query by page number.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Offset")
        public Integer offset;

        /**
         * <p>The page number starts from 1. When you paginate by page number, specify a positive value for PageSize and omit Offset. If neither the page number nor the offset is specified, the query starts from the first record.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Page")
        public Integer page;

        /**
         * <p>The maximum number of records to read at a time. If omitted or set to a value less than or equal to 0, the default value 10 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        public static ListBizConditionRequestPaginationCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListBizConditionRequestPaginationCriteria self = new ListBizConditionRequestPaginationCriteria();
            return TeaModel.build(map, self);
        }

        public ListBizConditionRequestPaginationCriteria setDoNotCount(Boolean doNotCount) {
            this.doNotCount = doNotCount;
            return this;
        }
        public Boolean getDoNotCount() {
            return this.doNotCount;
        }

        public ListBizConditionRequestPaginationCriteria setOffset(Integer offset) {
            this.offset = offset;
            return this;
        }
        public Integer getOffset() {
            return this.offset;
        }

        public ListBizConditionRequestPaginationCriteria setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public ListBizConditionRequestPaginationCriteria setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

    }

    public static class ListBizConditionRequestSearchCriteria extends TeaModel {
        /**
         * <p>Performs a fuzzy search by English or Chinese name. If omitted, no restriction is applied to the name.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Keyword")
        public String keyword;

        /**
         * <p>An array of strings that represent the user IDs of owners. The system matches by owner. Specify user IDs instead of display names.</p>
         */
        @NameInMap("OwnerIdList")
        public java.util.List<String> ownerIdList;

        public static ListBizConditionRequestSearchCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListBizConditionRequestSearchCriteria self = new ListBizConditionRequestSearchCriteria();
            return TeaModel.build(map, self);
        }

        public ListBizConditionRequestSearchCriteria setKeyword(String keyword) {
            this.keyword = keyword;
            return this;
        }
        public String getKeyword() {
            return this.keyword;
        }

        public ListBizConditionRequestSearchCriteria setOwnerIdList(java.util.List<String> ownerIdList) {
            this.ownerIdList = ownerIdList;
            return this;
        }
        public java.util.List<String> getOwnerIdList() {
            return this.ownerIdList;
        }

    }

}
