// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class QueryAppDatabaseRecordsResponseBody extends TeaModel {
    @NameInMap("Code")
    public String code;

    @NameInMap("Data")
    public QueryAppDatabaseRecordsResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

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
        @NameInMap("HasMore")
        public Boolean hasMore;

        @NameInMap("Items")
        public java.util.List<java.util.Map<String, ?>> items;

        @NameInMap("NextCursor")
        public java.util.Map<String, String> nextCursor;

        @NameInMap("Page")
        public Integer page;

        @NameInMap("PageSize")
        public Integer pageSize;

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
