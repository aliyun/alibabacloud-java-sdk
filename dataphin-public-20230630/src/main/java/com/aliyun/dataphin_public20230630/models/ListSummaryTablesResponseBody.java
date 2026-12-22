// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListSummaryTablesResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated results returned based on the filter conditions, including TotalCount and Items on the current page.</p>
     */
    @NameInMap("Data")
    public ListSummaryTablesResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, use Code and RequestId to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListSummaryTablesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSummaryTablesResponseBody self = new ListSummaryTablesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSummaryTablesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListSummaryTablesResponseBody setData(ListSummaryTablesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListSummaryTablesResponseBodyData getData() {
        return this.data;
    }

    public ListSummaryTablesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListSummaryTablesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListSummaryTablesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSummaryTablesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListSummaryTablesResponseBodyDataItems extends TeaModel {
        /**
         * <p>The ID of the business unit to which the aggregate table belongs. Use this value when querying GetSummaryTable.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The development status of the aggregate table. Valid values: DRAFT (draft), DEVELOPING (developing), and SUBMITTED (submitted).</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        @NameInMap("DevStatus")
        public String devStatus;

        /**
         * <p>The Chinese name of the aggregate table.</p>
         * 
         * <strong>example:</strong>
         * <p>联调对象c21c3ac0an_天_汇总表_天</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The statistical granularity ID. It can be used to identify aggregate tables of the same granularity, but cannot be used as a ModelId.</p>
         * 
         * <strong>example:</strong>
         * <p>223551</p>
         */
        @NameInMap("GranularityId")
        public Long granularityId;

        /**
         * <p>The aggregate table ID. You can use it with BizUnitId and Env to query details, and use it with ProjectId to take the table offline or delete it.</p>
         * 
         * <strong>example:</strong>
         * <p>223553</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the aggregate table.</p>
         * 
         * <strong>example:</strong>
         * <p>dws_c21c3ac0aon</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The time granularity of the aggregate table. Valid values: DAY (day), HOUR (hour), and MINUTE (minute).</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PeriodType")
        public String periodType;

        /**
         * <p>The ID of the project to which the aggregate table belongs. Use this value when calling OfflineSummaryTable, DeleteSummaryTable, and subsequent GetModelAsyncResult.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static ListSummaryTablesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListSummaryTablesResponseBodyDataItems self = new ListSummaryTablesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListSummaryTablesResponseBodyDataItems setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListSummaryTablesResponseBodyDataItems setDevStatus(String devStatus) {
            this.devStatus = devStatus;
            return this;
        }
        public String getDevStatus() {
            return this.devStatus;
        }

        public ListSummaryTablesResponseBodyDataItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListSummaryTablesResponseBodyDataItems setGranularityId(Long granularityId) {
            this.granularityId = granularityId;
            return this;
        }
        public Long getGranularityId() {
            return this.granularityId;
        }

        public ListSummaryTablesResponseBodyDataItems setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public ListSummaryTablesResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSummaryTablesResponseBodyDataItems setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public ListSummaryTablesResponseBodyDataItems setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

    public static class ListSummaryTablesResponseBodyData extends TeaModel {
        /**
         * <p>The list of aggregate tables on the current page. An empty array is returned if no matching records are found or the last page is exceeded.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListSummaryTablesResponseBodyDataItems> items;

        /**
         * <p>The total number of entries that meet the filter conditions. You can stop pagination when the number of retrieved entries reaches this value.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListSummaryTablesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListSummaryTablesResponseBodyData self = new ListSummaryTablesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListSummaryTablesResponseBodyData setItems(java.util.List<ListSummaryTablesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListSummaryTablesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListSummaryTablesResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
