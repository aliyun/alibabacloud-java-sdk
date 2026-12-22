// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsOperateLogsResponseBody extends TeaModel {
    /**
     * <p>The list of operation logs for Public DNS.</p>
     */
    @NameInMap("Logs")
    public java.util.List<DescribePdnsOperateLogsResponseBodyLogs> logs;

    /**
     * <p>The page number of the returned result.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries returned on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that match the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>49</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribePdnsOperateLogsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsOperateLogsResponseBody self = new DescribePdnsOperateLogsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePdnsOperateLogsResponseBody setLogs(java.util.List<DescribePdnsOperateLogsResponseBodyLogs> logs) {
        this.logs = logs;
        return this;
    }
    public java.util.List<DescribePdnsOperateLogsResponseBodyLogs> getLogs() {
        return this.logs;
    }

    public DescribePdnsOperateLogsResponseBody setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribePdnsOperateLogsResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribePdnsOperateLogsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribePdnsOperateLogsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribePdnsOperateLogsResponseBodyLogs extends TeaModel {
        /**
         * <p>The operation action. For example, ADD indicates creation.</p>
         * 
         * <strong>example:</strong>
         * <p>ADD</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The time when the operation occurred. The time is in UTC+8. Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-14 08:00:00</p>
         */
        @NameInMap("OperateTime")
        public String operateTime;

        /**
         * <p>The type of the business resource involved in the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>APP_KEY</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The content of the operation log.</p>
         * 
         * <strong>example:</strong>
         * <p>Operation log content</p>
         */
        @NameInMap("content")
        public String content;

        public static DescribePdnsOperateLogsResponseBodyLogs build(java.util.Map<String, ?> map) throws Exception {
            DescribePdnsOperateLogsResponseBodyLogs self = new DescribePdnsOperateLogsResponseBodyLogs();
            return TeaModel.build(map, self);
        }

        public DescribePdnsOperateLogsResponseBodyLogs setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public DescribePdnsOperateLogsResponseBodyLogs setOperateTime(String operateTime) {
            this.operateTime = operateTime;
            return this;
        }
        public String getOperateTime() {
            return this.operateTime;
        }

        public DescribePdnsOperateLogsResponseBodyLogs setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public DescribePdnsOperateLogsResponseBodyLogs setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

    }

}
