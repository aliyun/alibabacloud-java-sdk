// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class QueryAppDatabaseRecordsResponseBody extends TeaModel {
    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SITE_ACCESS_DENIED</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paging query results of site content records.</p>
     */
    @NameInMap("Data")
    public QueryAppDatabaseRecordsResponseBodyData data;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>You are not authorized to access the target site</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>2BF206B1-8ACB-48D1-9578-3BEF56881FC9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. For batch operations, also check the processing result of each record.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QueryAppDatabaseRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryAppDatabaseRecordsResponseBody self = new QueryAppDatabaseRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryAppDatabaseRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryAppDatabaseRecordsResponseBody setData(QueryAppDatabaseRecordsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryAppDatabaseRecordsResponseBodyData getData() {
        return this.data;
    }

    public QueryAppDatabaseRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryAppDatabaseRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryAppDatabaseRecordsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryAppDatabaseRecordsResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether a next page exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>The list of records on the current page. An empty list is returned if no records match the conditions.</p>
         */
        @NameInMap("Items")
        public java.util.List<java.util.Map<String, ?>> items;

        /**
         * <p>The cursor returned when a next page exists. It includes UpdatedAt and Id. Pass the entire object to the Cursor parameter in the next request.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;UpdatedAt&quot;:&quot;2026-12-15T08:30:20.123456Z&quot;,&quot;Id&quot;:&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;}</p>
         */
        @NameInMap("NextCursor")
        public java.util.Map<String, String> nextCursor;

        /**
         * <p>The current page number. This parameter is returned only for offset pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Page")
        public Integer page;

        /**
         * <p>The number of records per page used in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of records that match the conditions. This parameter may not be returned if the total count is not requested.</p>
         * 
         * <strong>example:</strong>
         * <p>45</p>
         */
        @NameInMap("Total")
        public Long total;

        public static QueryAppDatabaseRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryAppDatabaseRecordsResponseBodyData self = new QueryAppDatabaseRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryAppDatabaseRecordsResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public QueryAppDatabaseRecordsResponseBodyData setItems(java.util.List<java.util.Map<String, ?>> items) {
            this.items = items;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getItems() {
            return this.items;
        }

        public QueryAppDatabaseRecordsResponseBodyData setNextCursor(java.util.Map<String, String> nextCursor) {
            this.nextCursor = nextCursor;
            return this;
        }
        public java.util.Map<String, String> getNextCursor() {
            return this.nextCursor;
        }

        public QueryAppDatabaseRecordsResponseBodyData setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public QueryAppDatabaseRecordsResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public QueryAppDatabaseRecordsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
