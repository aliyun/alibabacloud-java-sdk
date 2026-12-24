// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListAtomicIndexRequest extends TeaModel {
    /**
     * <p>Optional. A JSON object that specifies the atomic metric type, business entity, and development status. Specify only the fields that you want to filter by.</p>
     */
    @NameInMap("AtomicIndexFilterCriteria")
    public ListAtomicIndexRequestAtomicIndexFilterCriteria atomicIndexFilterCriteria;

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
    public ListAtomicIndexRequestPaginationCriteria paginationCriteria;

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
    public ListAtomicIndexRequestSearchCriteria searchCriteria;

    public static ListAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAtomicIndexRequest self = new ListAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public ListAtomicIndexRequest setAtomicIndexFilterCriteria(ListAtomicIndexRequestAtomicIndexFilterCriteria atomicIndexFilterCriteria) {
        this.atomicIndexFilterCriteria = atomicIndexFilterCriteria;
        return this;
    }
    public ListAtomicIndexRequestAtomicIndexFilterCriteria getAtomicIndexFilterCriteria() {
        return this.atomicIndexFilterCriteria;
    }

    public ListAtomicIndexRequest setBizUnitId(Long bizUnitId) {
        this.bizUnitId = bizUnitId;
        return this;
    }
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    public ListAtomicIndexRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListAtomicIndexRequest setPaginationCriteria(ListAtomicIndexRequestPaginationCriteria paginationCriteria) {
        this.paginationCriteria = paginationCriteria;
        return this;
    }
    public ListAtomicIndexRequestPaginationCriteria getPaginationCriteria() {
        return this.paginationCriteria;
    }

    public ListAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public ListAtomicIndexRequest setSearchCriteria(ListAtomicIndexRequestSearchCriteria searchCriteria) {
        this.searchCriteria = searchCriteria;
        return this;
    }
    public ListAtomicIndexRequestSearchCriteria getSearchCriteria() {
        return this.searchCriteria;
    }

    public static class ListAtomicIndexRequestAtomicIndexFilterCriteria extends TeaModel {
        /**
         * <p>Set this parameter to the string &quot;0&quot; to filter regular atomic metrics, or &quot;1&quot; to filter derived atomic metrics. If omitted, all types are queried. The return values are PROTO and DERIVED, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AtomIndexType")
        public String atomIndexType;

        /**
         * <p>An array of strings that represent business entity IDs. Use the ID of a business object or business activity. Specify one entity at a time, such as [&quot;223386&quot;].</p>
         */
        @NameInMap("BizEntityIdList")
        public java.util.List<String> bizEntityIdList;

        /**
         * <p>An array of strings that represent development status codes. Valid values: &quot;0&quot; for Draft, &quot;1&quot; for Submitting, &quot;2&quot; for Submitted, and &quot;100&quot; for Developing. For example, set this parameter to [&quot;0&quot;,&quot;100&quot;] to find working versions that are pending submission.</p>
         */
        @NameInMap("StatusList")
        public java.util.List<String> statusList;

        public static ListAtomicIndexRequestAtomicIndexFilterCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListAtomicIndexRequestAtomicIndexFilterCriteria self = new ListAtomicIndexRequestAtomicIndexFilterCriteria();
            return TeaModel.build(map, self);
        }

        public ListAtomicIndexRequestAtomicIndexFilterCriteria setAtomIndexType(String atomIndexType) {
            this.atomIndexType = atomIndexType;
            return this;
        }
        public String getAtomIndexType() {
            return this.atomIndexType;
        }

        public ListAtomicIndexRequestAtomicIndexFilterCriteria setBizEntityIdList(java.util.List<String> bizEntityIdList) {
            this.bizEntityIdList = bizEntityIdList;
            return this;
        }
        public java.util.List<String> getBizEntityIdList() {
            return this.bizEntityIdList;
        }

        public ListAtomicIndexRequestAtomicIndexFilterCriteria setStatusList(java.util.List<String> statusList) {
            this.statusList = statusList;
            return this;
        }
        public java.util.List<String> getStatusList() {
            return this.statusList;
        }

    }

    public static class ListAtomicIndexRequestPaginationCriteria extends TeaModel {
        /**
         * <p>Specifies whether to skip counting the total number of records. If omitted or set to false, the total count is queried. Set this parameter to true to reduce counting overhead. When paginating, the pagination ends when the number of returned records is less than PageSize.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DoNotCount")
        public Boolean doNotCount;

        /**
         * <p>Starts counting from 0. If a non-negative value is passed, it takes precedence over Page. Omit this parameter when querying by page number.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Offset")
        public Integer offset;

        /**
         * <p>Starts from 1. When paginating by page number, specify a positive PageSize and omit Offset. If neither the page number nor the offset is specified, the query starts from the first record.</p>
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

        public static ListAtomicIndexRequestPaginationCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListAtomicIndexRequestPaginationCriteria self = new ListAtomicIndexRequestPaginationCriteria();
            return TeaModel.build(map, self);
        }

        public ListAtomicIndexRequestPaginationCriteria setDoNotCount(Boolean doNotCount) {
            this.doNotCount = doNotCount;
            return this;
        }
        public Boolean getDoNotCount() {
            return this.doNotCount;
        }

        public ListAtomicIndexRequestPaginationCriteria setOffset(Integer offset) {
            this.offset = offset;
            return this;
        }
        public Integer getOffset() {
            return this.offset;
        }

        public ListAtomicIndexRequestPaginationCriteria setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public ListAtomicIndexRequestPaginationCriteria setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

    }

    public static class ListAtomicIndexRequestSearchCriteria extends TeaModel {
        /**
         * <p>Performs a fuzzy search by English or Chinese name. If omitted, no name filter is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Keyword")
        public String keyword;

        /**
         * <p>An array of strings that represent owner user IDs. Used to match by owner. Pass user IDs instead of display names.</p>
         */
        @NameInMap("OwnerIdList")
        public java.util.List<String> ownerIdList;

        public static ListAtomicIndexRequestSearchCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListAtomicIndexRequestSearchCriteria self = new ListAtomicIndexRequestSearchCriteria();
            return TeaModel.build(map, self);
        }

        public ListAtomicIndexRequestSearchCriteria setKeyword(String keyword) {
            this.keyword = keyword;
            return this;
        }
        public String getKeyword() {
            return this.keyword;
        }

        public ListAtomicIndexRequestSearchCriteria setOwnerIdList(java.util.List<String> ownerIdList) {
            this.ownerIdList = ownerIdList;
            return this;
        }
        public java.util.List<String> getOwnerIdList() {
            return this.ownerIdList;
        }

    }

}
