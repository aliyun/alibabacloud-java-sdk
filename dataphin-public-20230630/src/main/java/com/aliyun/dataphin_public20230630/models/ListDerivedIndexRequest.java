// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListDerivedIndexRequest extends TeaModel {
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
    public ListDerivedIndexRequestDerivedIndexFilterCriteria derivedIndexFilterCriteria;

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
    public ListDerivedIndexRequestPaginationCriteria paginationCriteria;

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
    public ListDerivedIndexRequestSearchCriteria searchCriteria;

    public static ListDerivedIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDerivedIndexRequest self = new ListDerivedIndexRequest();
        return TeaModel.build(map, self);
    }

    public ListDerivedIndexRequest setBizUnitId(Long bizUnitId) {
        this.bizUnitId = bizUnitId;
        return this;
    }
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    public ListDerivedIndexRequest setDerivedIndexFilterCriteria(ListDerivedIndexRequestDerivedIndexFilterCriteria derivedIndexFilterCriteria) {
        this.derivedIndexFilterCriteria = derivedIndexFilterCriteria;
        return this;
    }
    public ListDerivedIndexRequestDerivedIndexFilterCriteria getDerivedIndexFilterCriteria() {
        return this.derivedIndexFilterCriteria;
    }

    public ListDerivedIndexRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListDerivedIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListDerivedIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListDerivedIndexRequest setPaginationCriteria(ListDerivedIndexRequestPaginationCriteria paginationCriteria) {
        this.paginationCriteria = paginationCriteria;
        return this;
    }
    public ListDerivedIndexRequestPaginationCriteria getPaginationCriteria() {
        return this.paginationCriteria;
    }

    public ListDerivedIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public ListDerivedIndexRequest setSearchCriteria(ListDerivedIndexRequestSearchCriteria searchCriteria) {
        this.searchCriteria = searchCriteria;
        return this;
    }
    public ListDerivedIndexRequestSearchCriteria getSearchCriteria() {
        return this.searchCriteria;
    }

    public static class ListDerivedIndexRequestDerivedIndexFilterCriteria extends TeaModel {
        /**
         * <p>An array of strings representing the IDs of parent atomic metrics. You can obtain the IDs from the Id field of the objects returned by ListAtomicIndex. Example: [&quot;223528&quot;].</p>
         */
        @NameInMap("AtomicIndexId")
        public java.util.List<String> atomicIndexId;

        /**
         * <p>An array of strings representing the IDs of directly associated business conditions. You can obtain the IDs from the Id field of the objects returned by ListBizCondition. This parameter does not expand the sub-conditions of combined conditions.</p>
         */
        @NameInMap("BizConditionId")
        public java.util.List<String> bizConditionId;

        /**
         * <p>An array of strings representing the user IDs of business owners. This is different from the owner specified by Creator.</p>
         */
        @NameInMap("BizOwnerId")
        public java.util.List<String> bizOwnerId;

        /**
         * <p>An array of strings representing the computing methods. Valid values: &quot;1&quot; for automatic coding, &quot;2&quot; for expert coding, &quot;3&quot; for external table registration, and &quot;4&quot; for derived metric specific. This parameter is used to filter existing records.</p>
         */
        @NameInMap("ComputeType")
        public java.util.List<String> computeType;

        /**
         * <p>An array of strings representing the user IDs of owners. The system actually matches the current owner. After the owner is changed, the owner may be different from the creator.</p>
         */
        @NameInMap("Creator")
        public java.util.List<String> creator;

        /**
         * <p>An array of strings representing the IDs of statistical granularities. Example: [&quot;223551&quot;]. Specify the identifier of the granularity itself, not the dimension ID within the granularity.</p>
         */
        @NameInMap("GranularityId")
        public java.util.List<String> granularityId;

        /**
         * <p>An array of strings representing the IDs of metric catalogs. Obtain the Id field from CatalogDTOS in the list result and convert it to a string.</p>
         */
        @NameInMap("IndexCatalog")
        public java.util.List<String> indexCatalog;

        /**
         * <p>An array of strings representing the types of computing periods. Valid values: &quot;1&quot; for day, &quot;2&quot; for hour, and &quot;3&quot; for minute. For example, [&quot;1&quot;] indicates a daily period. Use StatPeriod to filter by statistical window.</p>
         */
        @NameInMap("PeriodType")
        public java.util.List<String> periodType;

        /**
         * <p>An array of strings representing the IDs of statistical periods. You can obtain the IDs from the StatPeriodId field returned by ListStatPeriods. Example: [&quot;120023&quot;]. Do not pass values like 1d directly.</p>
         */
        @NameInMap("StatPeriod")
        public java.util.List<String> statPeriod;

        /**
         * <p>An array of strings representing the codes of development statuses. Valid values: &quot;0&quot; for draft, &quot;1&quot; for submitting, &quot;2&quot; for submitted, and &quot;100&quot; for developing. For example, [&quot;0&quot;,&quot;100&quot;] is used to find working versions to be submitted.</p>
         */
        @NameInMap("StatusList")
        public java.util.List<String> statusList;

        /**
         * <p>An array of strings representing the IDs of aggregate tables. The current implementation may misread IndexCatalog. Passing this parameter alone may cause an error, so we recommend that you omit it. To filter by the aggregate table of a business unit, you can check the UnitSummaryId field in the results page by page.</p>
         */
        @NameInMap("SummaryIds")
        public java.util.List<String> summaryIds;

        /**
         * <p>An array of strings representing the IDs of data domains. This corresponds to DataDomainId. You cannot use the business unit ID.</p>
         */
        @NameInMap("ThemeDomainId")
        public java.util.List<String> themeDomainId;

        public static ListDerivedIndexRequestDerivedIndexFilterCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexRequestDerivedIndexFilterCriteria self = new ListDerivedIndexRequestDerivedIndexFilterCriteria();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setAtomicIndexId(java.util.List<String> atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public java.util.List<String> getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setBizConditionId(java.util.List<String> bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public java.util.List<String> getBizConditionId() {
            return this.bizConditionId;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setBizOwnerId(java.util.List<String> bizOwnerId) {
            this.bizOwnerId = bizOwnerId;
            return this;
        }
        public java.util.List<String> getBizOwnerId() {
            return this.bizOwnerId;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setComputeType(java.util.List<String> computeType) {
            this.computeType = computeType;
            return this;
        }
        public java.util.List<String> getComputeType() {
            return this.computeType;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setCreator(java.util.List<String> creator) {
            this.creator = creator;
            return this;
        }
        public java.util.List<String> getCreator() {
            return this.creator;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setGranularityId(java.util.List<String> granularityId) {
            this.granularityId = granularityId;
            return this;
        }
        public java.util.List<String> getGranularityId() {
            return this.granularityId;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setIndexCatalog(java.util.List<String> indexCatalog) {
            this.indexCatalog = indexCatalog;
            return this;
        }
        public java.util.List<String> getIndexCatalog() {
            return this.indexCatalog;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setPeriodType(java.util.List<String> periodType) {
            this.periodType = periodType;
            return this;
        }
        public java.util.List<String> getPeriodType() {
            return this.periodType;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setStatPeriod(java.util.List<String> statPeriod) {
            this.statPeriod = statPeriod;
            return this;
        }
        public java.util.List<String> getStatPeriod() {
            return this.statPeriod;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setStatusList(java.util.List<String> statusList) {
            this.statusList = statusList;
            return this;
        }
        public java.util.List<String> getStatusList() {
            return this.statusList;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setSummaryIds(java.util.List<String> summaryIds) {
            this.summaryIds = summaryIds;
            return this;
        }
        public java.util.List<String> getSummaryIds() {
            return this.summaryIds;
        }

        public ListDerivedIndexRequestDerivedIndexFilterCriteria setThemeDomainId(java.util.List<String> themeDomainId) {
            this.themeDomainId = themeDomainId;
            return this;
        }
        public java.util.List<String> getThemeDomainId() {
            return this.themeDomainId;
        }

    }

    public static class ListDerivedIndexRequestPaginationCriteria extends TeaModel {
        /**
         * <p>If omitted or set to false, the total count is queried. Set this parameter to true to reduce the counting overhead. When paging, the pagination ends when the number of returned records is less than PageSize.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DoNotCount")
        public Boolean doNotCount;

        /**
         * <p>The offset starts from 0. If a non-negative value is passed, it takes precedence over Page. Omit this parameter when querying by page number.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Offset")
        public Integer offset;

        /**
         * <p>The page number starts from 1. When paging by page number, specify a positive PageSize and omit Offset. If neither the page number nor the offset is specified, the query starts from the first record.</p>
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

        public static ListDerivedIndexRequestPaginationCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexRequestPaginationCriteria self = new ListDerivedIndexRequestPaginationCriteria();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexRequestPaginationCriteria setDoNotCount(Boolean doNotCount) {
            this.doNotCount = doNotCount;
            return this;
        }
        public Boolean getDoNotCount() {
            return this.doNotCount;
        }

        public ListDerivedIndexRequestPaginationCriteria setOffset(Integer offset) {
            this.offset = offset;
            return this;
        }
        public Integer getOffset() {
            return this.offset;
        }

        public ListDerivedIndexRequestPaginationCriteria setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public ListDerivedIndexRequestPaginationCriteria setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

    }

    public static class ListDerivedIndexRequestSearchCriteria extends TeaModel {
        /**
         * <p>Performs a fuzzy search by English or Chinese name. If omitted, no restriction is applied to the name.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Keyword")
        public String keyword;

        /**
         * <p>This field is not used for the current derived metric name search. We recommend that you omit it. To query by owner, pass DerivedIndexFilterCriteria.Creator.</p>
         */
        @NameInMap("OwnerIdList")
        public java.util.List<String> ownerIdList;

        public static ListDerivedIndexRequestSearchCriteria build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexRequestSearchCriteria self = new ListDerivedIndexRequestSearchCriteria();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexRequestSearchCriteria setKeyword(String keyword) {
            this.keyword = keyword;
            return this;
        }
        public String getKeyword() {
            return this.keyword;
        }

        public ListDerivedIndexRequestSearchCriteria setOwnerIdList(java.util.List<String> ownerIdList) {
            this.ownerIdList = ownerIdList;
            return this;
        }
        public java.util.List<String> getOwnerIdList() {
            return this.ownerIdList;
        }

    }

}
