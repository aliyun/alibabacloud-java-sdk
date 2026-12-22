// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListSummaryTablesRequest extends TeaModel {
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
    public ListSummaryTablesRequestQuery query;

    public static ListSummaryTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSummaryTablesRequest self = new ListSummaryTablesRequest();
        return TeaModel.build(map, self);
    }

    public ListSummaryTablesRequest setBizUnitId(Long bizUnitId) {
        this.bizUnitId = bizUnitId;
        return this;
    }
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    public ListSummaryTablesRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public ListSummaryTablesRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListSummaryTablesRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListSummaryTablesRequest setQuery(ListSummaryTablesRequestQuery query) {
        this.query = query;
        return this;
    }
    public ListSummaryTablesRequestQuery getQuery() {
        return this.query;
    }

    public static class ListSummaryTablesRequestQuery extends TeaModel {
        /**
         * <p>Optional. Enter a part of the English or Chinese name for fuzzy match. If omitted or only blank spaces are passed, no name filtering is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Keyword")
        public String keyword;

        /**
         * <p>Optional. The page number starts from 1. Default value: 1. Increment Page by 1 for each subsequent page while keeping other filter conditions unchanged.</p>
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
         * <p>Optional. Pass an array of time granularity strings. Valid values: DAY (day), HOUR (hour), and MINUTE (minute). Example: [&quot;DAY&quot;,&quot;HOUR&quot;]. If omitted or an empty array [] is passed, no time granularity filtering is applied.</p>
         */
        @NameInMap("PeriodTypes")
        public java.util.List<String> periodTypes;

        public static ListSummaryTablesRequestQuery build(java.util.Map<String, ?> map) throws Exception {
            ListSummaryTablesRequestQuery self = new ListSummaryTablesRequestQuery();
            return TeaModel.build(map, self);
        }

        public ListSummaryTablesRequestQuery setKeyword(String keyword) {
            this.keyword = keyword;
            return this;
        }
        public String getKeyword() {
            return this.keyword;
        }

        public ListSummaryTablesRequestQuery setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public ListSummaryTablesRequestQuery setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListSummaryTablesRequestQuery setPeriodTypes(java.util.List<String> periodTypes) {
            this.periodTypes = periodTypes;
            return this;
        }
        public java.util.List<String> getPeriodTypes() {
            return this.periodTypes;
        }

    }

}
