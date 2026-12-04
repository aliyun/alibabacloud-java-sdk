// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionByProjectResponseBody extends TeaModel {
    /**
     * <p>The tiered storage suggestions for tables and partitions, and the pagination information.</p>
     */
    @NameInMap("data")
    public GetStorageSuggestionByProjectResponseBodyData data;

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

    public static GetStorageSuggestionByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionByProjectResponseBody self = new GetStorageSuggestionByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionByProjectResponseBody setData(GetStorageSuggestionByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetStorageSuggestionByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetStorageSuggestionByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetStorageSuggestionByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetStorageSuggestionByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetStorageSuggestionByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList extends TeaModel {
        /**
         * <p>The creation time of the table or partition, represented as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764547200</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The most recent access time recorded, represented as a UNIX timestamp in seconds.</p>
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
         * <p>The currency of the cost. RMB indicates Chinese yuan, and DOLLAR indicates US dollars.</p>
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
         * <p>The estimated storage cost savings after the suggestion is applied. The currency is specified by the priceUnit field.</p>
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
         * <p>The estimated storage cost after the suggested plan is applied. The currency is specified by the priceUnit field.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        @NameInMap("suggestedPrice")
        public Double suggestedPrice;

        /**
         * <p>The suggested storage type. The valid values are the same as those of the type field.</p>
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
         * <p>The current storage type. Valid values: standardStorage (standard storage), lowFreqStorage (low-frequency storage), and longTermStorage (long-term storage).</p>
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

        public static GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList self = new GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setLastAccessTime(Long lastAccessTime) {
            this.lastAccessTime = lastAccessTime;
            return this;
        }
        public Long getLastAccessTime() {
            return this.lastAccessTime;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setPartition(String partition) {
            this.partition = partition;
            return this;
        }
        public String getPartition() {
            return this.partition;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setPrice(Double price) {
            this.price = price;
            return this;
        }
        public Double getPrice() {
            return this.price;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setPriceUnit(String priceUnit) {
            this.priceUnit = priceUnit;
            return this;
        }
        public String getPriceUnit() {
            return this.priceUnit;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setSavedPrice(Double savedPrice) {
            this.savedPrice = savedPrice;
            return this;
        }
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setSuggestedPrice(Double suggestedPrice) {
            this.suggestedPrice = suggestedPrice;
            return this;
        }
        public Double getSuggestedPrice() {
            return this.suggestedPrice;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setSuggestedType(String suggestedType) {
            this.suggestedType = suggestedType;
            return this;
        }
        public String getSuggestedType() {
            return this.suggestedType;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class GetStorageSuggestionByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The date to which the statistics apply, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20260101</p>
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
         * <p>The page size used in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The tiered storage suggestions at the table or partition level.</p>
         */
        @NameInMap("storageSuggestionInfoList")
        public java.util.List<GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList> storageSuggestionInfoList;

        /**
         * <p>The total number of records that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static GetStorageSuggestionByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionByProjectResponseBodyData self = new GetStorageSuggestionByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionByProjectResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetStorageSuggestionByProjectResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public GetStorageSuggestionByProjectResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public GetStorageSuggestionByProjectResponseBodyData setStorageSuggestionInfoList(java.util.List<GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList> storageSuggestionInfoList) {
            this.storageSuggestionInfoList = storageSuggestionInfoList;
            return this;
        }
        public java.util.List<GetStorageSuggestionByProjectResponseBodyDataStorageSuggestionInfoList> getStorageSuggestionInfoList() {
            return this.storageSuggestionInfoList;
        }

        public GetStorageSuggestionByProjectResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
