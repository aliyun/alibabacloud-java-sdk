// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListLogicalTablesResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, use it together with Message to troubleshoot parameter, permission, or business validation errors.</p>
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
    public ListLogicalTablesResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, use it together with Code and RequestId to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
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

    public static ListLogicalTablesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListLogicalTablesResponseBody self = new ListLogicalTablesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListLogicalTablesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListLogicalTablesResponseBody setData(ListLogicalTablesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListLogicalTablesResponseBodyData getData() {
        return this.data;
    }

    public ListLogicalTablesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListLogicalTablesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListLogicalTablesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListLogicalTablesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListLogicalTablesResponseBodyDataItems extends TeaModel {
        /**
         * <p>The ID of the data domain to which the table belongs. You can add it to Query.DataDomainIds to filter tables in the same data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>The development status of the logical table. Valid values: DRAFT (draft), DEVELOPING (developing), SUBMITTING (submitting), and SUBMITTED (submitted).</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        @NameInMap("DevStatus")
        public String devStatus;

        /**
         * <p>The Chinese name of the logical table.</p>
         * 
         * <strong>example:</strong>
         * <p>联调c21c3ac0an</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The logical table ID. Pass it to the ModelId parameter of GetDimTable or GetFactTable based on TableType.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the logical table.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The period type of the logical table. Valid values: DAY (day), HOUR (hour), and MINUTE (minute).</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PeriodType")
        public String periodType;

        /**
         * <p>For DIM, valid values are NORMAL_DIM (normal), ENUM_DIM (enumeration), and VIRTUAL_DIM (virtual). For FACT, valid values are TRANSACTION_FACT (transaction), SNAPSHOT_FACT (snapshot), and ACCUMULATING_FACT (accumulating). HIERARCHY_DIM may be returned for historical hierarchy dimensions and cannot be used as a filter value for SubTypes.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL_DIM</p>
         */
        @NameInMap("SubType")
        public String subType;

        /**
         * <p>DIM indicates a dimension table, and FACT indicates a fact table.</p>
         * 
         * <strong>example:</strong>
         * <p>DIM</p>
         */
        @NameInMap("TableType")
        public String tableType;

        public static ListLogicalTablesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListLogicalTablesResponseBodyDataItems self = new ListLogicalTablesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListLogicalTablesResponseBodyDataItems setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public ListLogicalTablesResponseBodyDataItems setDevStatus(String devStatus) {
            this.devStatus = devStatus;
            return this;
        }
        public String getDevStatus() {
            return this.devStatus;
        }

        public ListLogicalTablesResponseBodyDataItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListLogicalTablesResponseBodyDataItems setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public ListLogicalTablesResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListLogicalTablesResponseBodyDataItems setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public ListLogicalTablesResponseBodyDataItems setSubType(String subType) {
            this.subType = subType;
            return this;
        }
        public String getSubType() {
            return this.subType;
        }

        public ListLogicalTablesResponseBodyDataItems setTableType(String tableType) {
            this.tableType = tableType;
            return this;
        }
        public String getTableType() {
            return this.tableType;
        }

    }

    public static class ListLogicalTablesResponseBodyData extends TeaModel {
        /**
         * <p>The list of logical tables on the current page. An empty array is returned if no matching records are found or the last page is exceeded.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListLogicalTablesResponseBodyDataItems> items;

        /**
         * <p>The total number of entries that meet the filter conditions. You can stop paging when the number of retrieved entries reaches this value.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListLogicalTablesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListLogicalTablesResponseBodyData self = new ListLogicalTablesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListLogicalTablesResponseBodyData setItems(java.util.List<ListLogicalTablesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListLogicalTablesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListLogicalTablesResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
