// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListStatPeriodsRequest extends TeaModel {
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
    public ListStatPeriodsRequestQuery query;

    public static ListStatPeriodsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListStatPeriodsRequest self = new ListStatPeriodsRequest();
        return TeaModel.build(map, self);
    }

    public ListStatPeriodsRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ListStatPeriodsRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public ListStatPeriodsRequest setQuery(ListStatPeriodsRequestQuery query) {
        this.query = query;
        return this;
    }
    public ListStatPeriodsRequestQuery getQuery() {
        return this.query;
    }

    public static class ListStatPeriodsRequestQuery extends TeaModel {
        /**
         * <p>Optional. Enter a part of the English or Chinese name for fuzzy match. If omitted or only blank spaces are passed, no name filtering is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>1d</p>
         */
        @NameInMap("Keyword")
        public String keyword;

        /**
         * <p>Optional. The page number, starting from 1. Default value: 1. Increment Page by 1 for each subsequent page while keeping other filtering conditions unchanged.</p>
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

        public static ListStatPeriodsRequestQuery build(java.util.Map<String, ?> map) throws Exception {
            ListStatPeriodsRequestQuery self = new ListStatPeriodsRequestQuery();
            return TeaModel.build(map, self);
        }

        public ListStatPeriodsRequestQuery setKeyword(String keyword) {
            this.keyword = keyword;
            return this;
        }
        public String getKeyword() {
            return this.keyword;
        }

        public ListStatPeriodsRequestQuery setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public ListStatPeriodsRequestQuery setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

    }

}
