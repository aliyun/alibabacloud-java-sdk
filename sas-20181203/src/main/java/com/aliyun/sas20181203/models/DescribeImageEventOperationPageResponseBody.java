// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageEventOperationPageResponseBody extends TeaModel {
    /**
     * <p>The status code returned.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public DescribeImageEventOperationPageResponseBodyData data;

    /**
     * <p>The message returned.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A3D7C47D-3F11-57BB-90E8-E5C20C61****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.</li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeImageEventOperationPageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageEventOperationPageResponseBody self = new DescribeImageEventOperationPageResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeImageEventOperationPageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeImageEventOperationPageResponseBody setData(DescribeImageEventOperationPageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeImageEventOperationPageResponseBodyData getData() {
        return this.data;
    }

    public DescribeImageEventOperationPageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeImageEventOperationPageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeImageEventOperationPageResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeImageEventOperationPageResponseBodyDataList extends TeaModel {
        /**
         * <p>The rule conditions. The value is in JSON format. Valid keys:</p>
         * <ul>
         * <li><strong>condition</strong>: The matching condition.</li>
         * <li><strong>type</strong>: The matching type.</li>
         * <li><strong>value</strong>: The matching value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;condition&quot;: &quot;MD5&quot;, &quot;type&quot;: &quot;equals&quot;, &quot;value&quot;: &quot;0083a31cc0083a31ccf7c10367a6e783e&quot;}]</p>
         */
        @NameInMap("Conditions")
        public String conditions;

        /**
         * <p>The keyword of the alert item.</p>
         * 
         * <strong>example:</strong>
         * <p>PEM</p>
         */
        @NameInMap("EventKey")
        public String eventKey;

        /**
         * <p>The name of the alert item.</p>
         * 
         * <strong>example:</strong>
         * <p>PEM</p>
         */
        @NameInMap("EventName")
        public String eventName;

        /**
         * <p>The alerting Alarm Metric. Valid values:</p>
         * <ul>
         * <li><strong>sensitiveFile</strong>: Sensitive files.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sensitiveFile</p>
         */
        @NameInMap("EventType")
        public String eventType;

        /**
         * <p>The primary key of the alert handling rule.</p>
         * 
         * <strong>example:</strong>
         * <p>2646624</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The remarks.</p>
         * 
         * <strong>example:</strong>
         * <p>The alert has been checked</p>
         */
        @NameInMap("Note")
        public String note;

        /**
         * <p>The operation code. Valid values:</p>
         * <ul>
         * <li><strong>whitelist</strong>: Whitelist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>whitelist</p>
         */
        @NameInMap("OperationCode")
        public String operationCode;

        /**
         * <p>The rule scope. The value is in JSON format. Valid keys:</p>
         * <ul>
         * <li><strong>type</strong>: The scope type.</li>
         * <li><strong>value</strong>: The scope value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;: &quot;repo&quot;, &quot;value&quot;: &quot;test-aaa/shenzhen-repo-01&quot;}</p>
         */
        @NameInMap("Scenarios")
        public String scenarios;

        /**
         * <p>The source of the alert handling rule. Valid values:</p>
         * <ul>
         * <li><strong>default</strong>: Image.</li>
         * <li><strong>agentless</strong>: Agentless.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("Source")
        public String source;

        public static DescribeImageEventOperationPageResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageEventOperationPageResponseBodyDataList self = new DescribeImageEventOperationPageResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public DescribeImageEventOperationPageResponseBodyDataList setConditions(String conditions) {
            this.conditions = conditions;
            return this;
        }
        public String getConditions() {
            return this.conditions;
        }

        public DescribeImageEventOperationPageResponseBodyDataList setEventKey(String eventKey) {
            this.eventKey = eventKey;
            return this;
        }
        public String getEventKey() {
            return this.eventKey;
        }

        public DescribeImageEventOperationPageResponseBodyDataList setEventName(String eventName) {
            this.eventName = eventName;
            return this;
        }
        public String getEventName() {
            return this.eventName;
        }

        public DescribeImageEventOperationPageResponseBodyDataList setEventType(String eventType) {
            this.eventType = eventType;
            return this;
        }
        public String getEventType() {
            return this.eventType;
        }

        public DescribeImageEventOperationPageResponseBodyDataList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public DescribeImageEventOperationPageResponseBodyDataList setNote(String note) {
            this.note = note;
            return this;
        }
        public String getNote() {
            return this.note;
        }

        public DescribeImageEventOperationPageResponseBodyDataList setOperationCode(String operationCode) {
            this.operationCode = operationCode;
            return this;
        }
        public String getOperationCode() {
            return this.operationCode;
        }

        public DescribeImageEventOperationPageResponseBodyDataList setScenarios(String scenarios) {
            this.scenarios = scenarios;
            return this;
        }
        public String getScenarios() {
            return this.scenarios;
        }

        public DescribeImageEventOperationPageResponseBodyDataList setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

    }

    public static class DescribeImageEventOperationPageResponseBodyDataPageInfo extends TeaModel {
        /**
         * <p>The page number of the current page in a paged query with paging.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The maximum number of entries to return on each page in a paged query with paging.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries returned.</p>
         * 
         * <strong>example:</strong>
         * <p>109</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static DescribeImageEventOperationPageResponseBodyDataPageInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageEventOperationPageResponseBodyDataPageInfo self = new DescribeImageEventOperationPageResponseBodyDataPageInfo();
            return TeaModel.build(map, self);
        }

        public DescribeImageEventOperationPageResponseBodyDataPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public DescribeImageEventOperationPageResponseBodyDataPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public DescribeImageEventOperationPageResponseBodyDataPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class DescribeImageEventOperationPageResponseBodyData extends TeaModel {
        /**
         * <p>The list of alert handling rules.</p>
         */
        @NameInMap("List")
        public java.util.List<DescribeImageEventOperationPageResponseBodyDataList> list;

        /**
         * <p>The query parameter for paging in a paged query.</p>
         */
        @NameInMap("PageInfo")
        public DescribeImageEventOperationPageResponseBodyDataPageInfo pageInfo;

        public static DescribeImageEventOperationPageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageEventOperationPageResponseBodyData self = new DescribeImageEventOperationPageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeImageEventOperationPageResponseBodyData setList(java.util.List<DescribeImageEventOperationPageResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<DescribeImageEventOperationPageResponseBodyDataList> getList() {
            return this.list;
        }

        public DescribeImageEventOperationPageResponseBodyData setPageInfo(DescribeImageEventOperationPageResponseBodyDataPageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }
        public DescribeImageEventOperationPageResponseBodyDataPageInfo getPageInfo() {
            return this.pageInfo;
        }

    }

}
