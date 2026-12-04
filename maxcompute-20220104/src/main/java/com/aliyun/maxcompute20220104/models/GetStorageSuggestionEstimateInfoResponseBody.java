// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionEstimateInfoResponseBody extends TeaModel {
    /**
     * <p>The estimation results for tables and partitions. If the calculation is in progress, the comment field is returned.</p>
     */
    @NameInMap("data")
    public GetStorageSuggestionEstimateInfoResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the API request. You can provide this identifier when troubleshooting call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetStorageSuggestionEstimateInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionEstimateInfoResponseBody self = new GetStorageSuggestionEstimateInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionEstimateInfoResponseBody setData(GetStorageSuggestionEstimateInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetStorageSuggestionEstimateInfoResponseBodyData getData() {
        return this.data;
    }

    public GetStorageSuggestionEstimateInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetStorageSuggestionEstimateInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetStorageSuggestionEstimateInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetStorageSuggestionEstimateInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList extends TeaModel {
        /**
         * <p>The creation time of the table or partition, represented as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764547200</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The difference in access cost caused by the plan change. The currency is specified by the priceUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("inputAmountCostPrice")
        public Double inputAmountCostPrice;

        /**
         * <p>The access cost under the current plan. The currency is specified by the priceUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("inputAmountPrice")
        public Double inputAmountPrice;

        /**
         * <p>The estimated access cost after the storage type is changed. The currency is specified by the priceUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("inputAmountSuggestedPrice")
        public Double inputAmountSuggestedPrice;

        /**
         * <p>The most recent recorded access time, represented as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1767225600</p>
         */
        @NameInMap("lastAccessTime")
        public Long lastAccessTime;

        /**
         * <p>The partition expression. This field may not be returned for table-level records.</p>
         * 
         * <strong>example:</strong>
         * <p>ds=20260101</p>
         */
        @NameInMap("partition")
        public String partition;

        /**
         * <p>The current storage cost. The currency is specified by the priceUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("price")
        public Double price;

        /**
         * <p>The currency of the cost. RMB indicates Chinese yuan, and DOLLAR indicates US dollar.</p>
         * 
         * <strong>example:</strong>
         * <p>RMB</p>
         */
        @NameInMap("priceUnit")
        public String priceUnit;

        /**
         * <p>The name of the MaxCompute project to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The estimated storage cost savings after the recommendation is applied. The currency is specified by the priceUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>35</p>
         */
        @NameInMap("savedPrice")
        public Double savedPrice;

        /**
         * <p>The name of the schema to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("schema")
        public String schema;

        /**
         * <p>The current storage volume. The unit is specified by the unit field.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("size")
        public Double size;

        /**
         * <p>The estimated storage cost after the recommended plan is applied. The currency is specified by the priceUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        @NameInMap("suggestedPrice")
        public Double suggestedPrice;

        /**
         * <p>The recommended storage type. The valid values are the same as those of the type field.</p>
         * 
         * <strong>example:</strong>
         * <p>lowFreqStorage</p>
         */
        @NameInMap("suggestedType")
        public String suggestedType;

        /**
         * <p>The table name.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_detail</p>
         */
        @NameInMap("table")
        public String table;

        /**
         * <p>The number of accesses within the statistical window.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalFrequency")
        public Long totalFrequency;

        /**
         * <p>The volume of accessed data within the statistical window. The unit is specified by the totalInputAmountUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("totalInputAmount")
        public Double totalInputAmount;

        /**
         * <p>The unit of the accessed data volume.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("totalInputAmountUnit")
        public String totalInputAmountUnit;

        /**
         * <p>The estimated total cost savings after accounting for changes in both storage and access costs. The currency is specified by the priceUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>31</p>
         */
        @NameInMap("totalSavedPrice")
        public Double totalSavedPrice;

        /**
         * <p>The current storage type. Valid values: standardStorage (standard storage), lowFreqStorage (infrequent access storage), and longTermStorage (long-term storage).</p>
         * 
         * <strong>example:</strong>
         * <p>standardStorage</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The unit of the current storage volume.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("unit")
        public String unit;

        public static GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList self = new GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setInputAmountCostPrice(Double inputAmountCostPrice) {
            this.inputAmountCostPrice = inputAmountCostPrice;
            return this;
        }
        public Double getInputAmountCostPrice() {
            return this.inputAmountCostPrice;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setInputAmountPrice(Double inputAmountPrice) {
            this.inputAmountPrice = inputAmountPrice;
            return this;
        }
        public Double getInputAmountPrice() {
            return this.inputAmountPrice;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setInputAmountSuggestedPrice(Double inputAmountSuggestedPrice) {
            this.inputAmountSuggestedPrice = inputAmountSuggestedPrice;
            return this;
        }
        public Double getInputAmountSuggestedPrice() {
            return this.inputAmountSuggestedPrice;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setLastAccessTime(Long lastAccessTime) {
            this.lastAccessTime = lastAccessTime;
            return this;
        }
        public Long getLastAccessTime() {
            return this.lastAccessTime;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setPartition(String partition) {
            this.partition = partition;
            return this;
        }
        public String getPartition() {
            return this.partition;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setPrice(Double price) {
            this.price = price;
            return this;
        }
        public Double getPrice() {
            return this.price;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setPriceUnit(String priceUnit) {
            this.priceUnit = priceUnit;
            return this;
        }
        public String getPriceUnit() {
            return this.priceUnit;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setSavedPrice(Double savedPrice) {
            this.savedPrice = savedPrice;
            return this;
        }
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setSuggestedPrice(Double suggestedPrice) {
            this.suggestedPrice = suggestedPrice;
            return this;
        }
        public Double getSuggestedPrice() {
            return this.suggestedPrice;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setSuggestedType(String suggestedType) {
            this.suggestedType = suggestedType;
            return this;
        }
        public String getSuggestedType() {
            return this.suggestedType;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setTotalFrequency(Long totalFrequency) {
            this.totalFrequency = totalFrequency;
            return this;
        }
        public Long getTotalFrequency() {
            return this.totalFrequency;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setTotalInputAmount(Double totalInputAmount) {
            this.totalInputAmount = totalInputAmount;
            return this;
        }
        public Double getTotalInputAmount() {
            return this.totalInputAmount;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setTotalInputAmountUnit(String totalInputAmountUnit) {
            this.totalInputAmountUnit = totalInputAmountUnit;
            return this;
        }
        public String getTotalInputAmountUnit() {
            return this.totalInputAmountUnit;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setTotalSavedPrice(Double totalSavedPrice) {
            this.totalSavedPrice = totalSavedPrice;
            return this;
        }
        public Double getTotalSavedPrice() {
            return this.totalSavedPrice;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class GetStorageSuggestionEstimateInfoResponseBodyData extends TeaModel {
        /**
         * <p>The prompt returned when the estimation is not yet complete. After receiving this prompt, you can perform a parameter query later with the original parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>Storage cost estimation in progress</p>
         */
        @NameInMap("comment")
        public String comment;

        /**
         * <p>The date to which the estimation results belong, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20260102</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>The actual page number of the current query. Pages start from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The page size used for the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The list of estimated storage and access costs for tables or partitions.</p>
         */
        @NameInMap("storageSuggestionInfoList")
        public java.util.List<GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList> storageSuggestionInfoList;

        /**
         * <p>The total number of records that meet the filtering conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static GetStorageSuggestionEstimateInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionEstimateInfoResponseBodyData self = new GetStorageSuggestionEstimateInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionEstimateInfoResponseBodyData setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyData setStorageSuggestionInfoList(java.util.List<GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList> storageSuggestionInfoList) {
            this.storageSuggestionInfoList = storageSuggestionInfoList;
            return this;
        }
        public java.util.List<GetStorageSuggestionEstimateInfoResponseBodyDataStorageSuggestionInfoList> getStorageSuggestionInfoList() {
            return this.storageSuggestionInfoList;
        }

        public GetStorageSuggestionEstimateInfoResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
