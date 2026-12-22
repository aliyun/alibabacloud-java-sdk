// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListLogicalTablesRequest extends TeaModel {
    /**
     * <p>Optional. Default value: PROD. In basic mode, only PROD (production environment) is used. In standard mode, you can select DEV (development environment) or PROD (production environment). Use the same environment for list and detail queries.</p>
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
     * <p>Required. The ID of the target project that you have view permissions for. Reuse this ID when querying details.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>Optional. Pass pagination and filter conditions as a JSON object. If omitted, the first page is queried with 20 entries per page. Example: {&quot;TableType&quot;:&quot;FACT&quot;,&quot;SubTypes&quot;:[&quot;TRANSACTION_FACT&quot;],&quot;Page&quot;:1,&quot;PageSize&quot;:20}.</p>
     */
    @NameInMap("Query")
    public ListLogicalTablesRequestQuery query;

    public static ListLogicalTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListLogicalTablesRequest self = new ListLogicalTablesRequest();
        return TeaModel.build(map, self);
    }

    public ListLogicalTablesRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListLogicalTablesRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListLogicalTablesRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListLogicalTablesRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public ListLogicalTablesRequest setQuery(ListLogicalTablesRequestQuery query) {
        this.query = query;
        return this;
    }
    public ListLogicalTablesRequestQuery getQuery() {
        return this.query;
    }

    public static class ListLogicalTablesRequestQuery extends TeaModel {
        /**
         * <p>Optional. Pass an array of positive integer IDs for data domains to retain only tables in the selected data domains. If omitted or set to [], no data domain filtering is applied.</p>
         */
        @NameInMap("DataDomainIds")
        public java.util.List<Long> dataDomainIds;

        /**
         * <p>Optional. Pass an array of development statuses. Valid values: DRAFT (draft), DEVELOPING (developing), SUBMITTING (submitting), and SUBMITTED (submitted). Example: [&quot;DRAFT&quot;,&quot;DEVELOPING&quot;]. If omitted or set to [], no status restriction is applied.</p>
         */
        @NameInMap("DevStatuses")
        public java.util.List<String> devStatuses;

        /**
         * <p>Optional. Enter a part of the English or Chinese name for fuzzy match. If omitted or only blank spaces are passed, no name filtering is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Keyword")
        public String keyword;

        /**
         * <p>Optional. The page number, starting from 1. Default value: 1. Increment Page by 1 for each subsequent page while keeping other filter conditions unchanged.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Page")
        public Integer page;

        /**
         * <p>Optional. The number of entries per page. Default value: 20. Both Page and PageSize must be positive integers, and their product must not exceed 2147483647.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>Optional. Pass an array of period type strings. Valid values: DAY (day), HOUR (hour), and MINUTE (minute). Example: [&quot;DAY&quot;,&quot;HOUR&quot;]. If omitted or set to [], no period type filtering is applied.</p>
         */
        @NameInMap("PeriodTypes")
        public java.util.List<String> periodTypes;

        /**
         * <p>Optional. Pass an array of subtype strings. For DIM, valid values are NORMAL_DIM (normal), ENUM_DIM (enumeration), and VIRTUAL_DIM (virtual). For FACT, valid values are TRANSACTION_FACT (transaction), SNAPSHOT_FACT (snapshot), and ACCUMULATING_FACT (accumulating). If TableType is specified at the same time, all elements must belong to that type. If omitted or set to [], no subtype filtering is applied. Filtering by hierarchy dimension is not supported.</p>
         */
        @NameInMap("SubTypes")
        public java.util.List<String> subTypes;

        /**
         * <p>Optional. Set to DIM to query dimension tables, or FACT to query fact tables. If omitted, both types of tables are returned. Pass enum names in uppercase.</p>
         * 
         * <strong>example:</strong>
         * <p>DIM</p>
         */
        @NameInMap("TableType")
        public String tableType;

        public static ListLogicalTablesRequestQuery build(java.util.Map<String, ?> map) throws Exception {
            ListLogicalTablesRequestQuery self = new ListLogicalTablesRequestQuery();
            return TeaModel.build(map, self);
        }

        public ListLogicalTablesRequestQuery setDataDomainIds(java.util.List<Long> dataDomainIds) {
            this.dataDomainIds = dataDomainIds;
            return this;
        }
        public java.util.List<Long> getDataDomainIds() {
            return this.dataDomainIds;
        }

        public ListLogicalTablesRequestQuery setDevStatuses(java.util.List<String> devStatuses) {
            this.devStatuses = devStatuses;
            return this;
        }
        public java.util.List<String> getDevStatuses() {
            return this.devStatuses;
        }

        public ListLogicalTablesRequestQuery setKeyword(String keyword) {
            this.keyword = keyword;
            return this;
        }
        public String getKeyword() {
            return this.keyword;
        }

        public ListLogicalTablesRequestQuery setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public ListLogicalTablesRequestQuery setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListLogicalTablesRequestQuery setPeriodTypes(java.util.List<String> periodTypes) {
            this.periodTypes = periodTypes;
            return this;
        }
        public java.util.List<String> getPeriodTypes() {
            return this.periodTypes;
        }

        public ListLogicalTablesRequestQuery setSubTypes(java.util.List<String> subTypes) {
            this.subTypes = subTypes;
            return this;
        }
        public java.util.List<String> getSubTypes() {
            return this.subTypes;
        }

        public ListLogicalTablesRequestQuery setTableType(String tableType) {
            this.tableType = tableType;
            return this;
        }
        public String getTableType() {
            return this.tableType;
        }

    }

}
