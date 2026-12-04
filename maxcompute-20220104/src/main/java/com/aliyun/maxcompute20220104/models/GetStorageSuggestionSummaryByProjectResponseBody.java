// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionSummaryByProjectResponseBody extends TeaModel {
    /**
     * <p>The tiered storage summary for the specified project.</p>
     */
    @NameInMap("data")
    public GetStorageSuggestionSummaryByProjectResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetStorageSuggestionSummaryByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionSummaryByProjectResponseBody self = new GetStorageSuggestionSummaryByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionSummaryByProjectResponseBody setData(GetStorageSuggestionSummaryByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetStorageSuggestionSummaryByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetStorageSuggestionSummaryByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetStorageSuggestionSummaryByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetStorageSuggestionSummaryByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetStorageSuggestionSummaryByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList extends TeaModel {
        /**
         * <p>The current storage cost. The currency is indicated by priceUnit.</p>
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
         * <p>The name of the MaxCompute project to which this summary belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The estimated storage cost saved after applying the suggestion. The currency is indicated by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>35</p>
         */
        @NameInMap("savedPrice")
        public Double savedPrice;

        /**
         * <p>The current storage volume. The unit is indicated by unit.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("size")
        public Double size;

        /**
         * <p>The estimated storage cost after applying the suggested plan. The currency is indicated by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        @NameInMap("suggestedPrice")
        public Double suggestedPrice;

        /**
         * <p>The estimated storage volume of this storage type after implementing the suggestion. The unit is indicated by suggestedUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>75</p>
         */
        @NameInMap("suggestedSize")
        public Double suggestedSize;

        /**
         * <p>The unit of the estimated storage volume after the plan is implemented.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("suggestedUnit")
        public String suggestedUnit;

        /**
         * <p>The aggregation dimension. standardStorage, lowFreqStorage, and longTermStorage indicate standard, low-frequency, and long-term storage respectively, and totalStorage indicates the total.</p>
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

        public static GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList self = new GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setPrice(Double price) {
            this.price = price;
            return this;
        }
        public Double getPrice() {
            return this.price;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setPriceUnit(String priceUnit) {
            this.priceUnit = priceUnit;
            return this;
        }
        public String getPriceUnit() {
            return this.priceUnit;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setSavedPrice(Double savedPrice) {
            this.savedPrice = savedPrice;
            return this;
        }
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setSuggestedPrice(Double suggestedPrice) {
            this.suggestedPrice = suggestedPrice;
            return this;
        }
        public Double getSuggestedPrice() {
            return this.suggestedPrice;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setSuggestedSize(Double suggestedSize) {
            this.suggestedSize = suggestedSize;
            return this;
        }
        public Double getSuggestedSize() {
            return this.suggestedSize;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setSuggestedUnit(String suggestedUnit) {
            this.suggestedUnit = suggestedUnit;
            return this;
        }
        public String getSuggestedUnit() {
            return this.suggestedUnit;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class GetStorageSuggestionSummaryByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The date corresponding to the statistics, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20260101</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>The storage volume and costs aggregated by storage type and overall total.</p>
         */
        @NameInMap("storageCostInfoList")
        public java.util.List<GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList> storageCostInfoList;

        public static GetStorageSuggestionSummaryByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionSummaryByProjectResponseBodyData self = new GetStorageSuggestionSummaryByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetStorageSuggestionSummaryByProjectResponseBodyData setStorageCostInfoList(java.util.List<GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList> storageCostInfoList) {
            this.storageCostInfoList = storageCostInfoList;
            return this;
        }
        public java.util.List<GetStorageSuggestionSummaryByProjectResponseBodyDataStorageCostInfoList> getStorageCostInfoList() {
            return this.storageCostInfoList;
        }

    }

}
