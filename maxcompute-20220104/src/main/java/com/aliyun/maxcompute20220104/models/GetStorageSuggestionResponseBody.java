// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionResponseBody extends TeaModel {
    /**
     * <p>The project-level tiered storage suggestions and pagination information.</p>
     */
    @NameInMap("data")
    public GetStorageSuggestionResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API calls.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetStorageSuggestionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionResponseBody self = new GetStorageSuggestionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionResponseBody setData(GetStorageSuggestionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetStorageSuggestionResponseBodyData getData() {
        return this.data;
    }

    public GetStorageSuggestionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetStorageSuggestionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetStorageSuggestionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetStorageSuggestionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("createTime")
        @Deprecated
        public Long createTime;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("lastAccessTime")
        @Deprecated
        public Long lastAccessTime;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("partition")
        @Deprecated
        public String partition;

        /**
         * <p>The current storage cost. The currency is specified by priceUnit.</p>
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
         * <p>The estimated storage cost saved after the suggestion is applied. The currency is specified by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>35</p>
         */
        @NameInMap("savedPrice")
        public Double savedPrice;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("schema")
        @Deprecated
        public String schema;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("size")
        @Deprecated
        public Double size;

        /**
         * <p>The estimated storage cost after the suggested plan is applied. The currency is specified by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        @NameInMap("suggestedPrice")
        public Double suggestedPrice;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("suggestedType")
        @Deprecated
        public String suggestedType;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("table")
        @Deprecated
        public String table;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("type")
        @Deprecated
        public String type;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("unit")
        @Deprecated
        public String unit;

        public static GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList self = new GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setLastAccessTime(Long lastAccessTime) {
            this.lastAccessTime = lastAccessTime;
            return this;
        }
        public Long getLastAccessTime() {
            return this.lastAccessTime;
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setPartition(String partition) {
            this.partition = partition;
            return this;
        }
        public String getPartition() {
            return this.partition;
        }

        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setPrice(Double price) {
            this.price = price;
            return this;
        }
        public Double getPrice() {
            return this.price;
        }

        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setPriceUnit(String priceUnit) {
            this.priceUnit = priceUnit;
            return this;
        }
        public String getPriceUnit() {
            return this.priceUnit;
        }

        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setSavedPrice(Double savedPrice) {
            this.savedPrice = savedPrice;
            return this;
        }
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setSuggestedPrice(Double suggestedPrice) {
            this.suggestedPrice = suggestedPrice;
            return this;
        }
        public Double getSuggestedPrice() {
            return this.suggestedPrice;
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setSuggestedType(String suggestedType) {
            this.suggestedType = suggestedType;
            return this;
        }
        public String getSuggestedType() {
            return this.suggestedType;
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        @Deprecated
        public GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class GetStorageSuggestionResponseBodyData extends TeaModel {
        /**
         * <p>The date corresponding to the statistical data, in the yyyyMMdd format.</p>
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
         * <p>The page size used for the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The list of suggestions aggregated by project. Each record corresponds to a project.</p>
         */
        @NameInMap("storageSuggestionInfoList")
        public java.util.List<GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList> storageSuggestionInfoList;

        /**
         * <p>The total number of records that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static GetStorageSuggestionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionResponseBodyData self = new GetStorageSuggestionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetStorageSuggestionResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public GetStorageSuggestionResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public GetStorageSuggestionResponseBodyData setStorageSuggestionInfoList(java.util.List<GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList> storageSuggestionInfoList) {
            this.storageSuggestionInfoList = storageSuggestionInfoList;
            return this;
        }
        public java.util.List<GetStorageSuggestionResponseBodyDataStorageSuggestionInfoList> getStorageSuggestionInfoList() {
            return this.storageSuggestionInfoList;
        }

        public GetStorageSuggestionResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
