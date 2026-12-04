// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionEstimateSummaryResponseBody extends TeaModel {
    /**
     * <p>The estimation summary for the specified project. If computation is in progress, a comment is returned.</p>
     */
    @NameInMap("data")
    public GetStorageSuggestionEstimateSummaryResponseBodyData data;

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

    public static GetStorageSuggestionEstimateSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionEstimateSummaryResponseBody self = new GetStorageSuggestionEstimateSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionEstimateSummaryResponseBody setData(GetStorageSuggestionEstimateSummaryResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetStorageSuggestionEstimateSummaryResponseBodyData getData() {
        return this.data;
    }

    public GetStorageSuggestionEstimateSummaryResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetStorageSuggestionEstimateSummaryResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetStorageSuggestionEstimateSummaryResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetStorageSuggestionEstimateSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList extends TeaModel {
        /**
         * <p>The difference in access cost caused by the plan change. The currency is specified by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("costInputAmountPrice")
        public Double costInputAmountPrice;

        /**
         * <p>The amount of accessed data in the current plan. The unit is specified by inputAmountUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("inputAmount")
        public Double inputAmount;

        /**
         * <p>The current access cost. The currency is specified by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("inputAmountPrice")
        public Double inputAmountPrice;

        /**
         * <p>The unit of the current accessed data amount.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("inputAmountUnit")
        public String inputAmountUnit;

        /**
         * <p>The current storage cost. The currency is specified by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("price")
        public Double price;

        /**
         * <p>The currency of the cost. RMB indicates RMB. DOLLAR indicates USD.</p>
         * 
         * <strong>example:</strong>
         * <p>RMB</p>
         */
        @NameInMap("priceUnit")
        public String priceUnit;

        /**
         * <p>The name of the MaxCompute project to which the summary belongs.</p>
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
         * <p>The current storage capacity. The unit is specified by unit.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("size")
        public Double size;

        /**
         * <p>The estimated amount of accessed data attributed to this storage type under the suggested plan. The unit is specified by suggestedInputAmountUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("suggestedInputAmount")
        public Double suggestedInputAmount;

        /**
         * <p>The estimated access cost under the suggested plan. The currency is specified by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("suggestedInputAmountPrice")
        public Double suggestedInputAmountPrice;

        /**
         * <p>The unit of the estimated accessed data amount.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("suggestedInputAmountUnit")
        public String suggestedInputAmountUnit;

        /**
         * <p>The estimated storage cost after the suggested plan is applied. The currency is specified by priceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        @NameInMap("suggestedPrice")
        public Double suggestedPrice;

        /**
         * <p>The estimated storage capacity of this storage type after the suggestion is implemented. The unit is specified by suggestedUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>75</p>
         */
        @NameInMap("suggestedSize")
        public Double suggestedSize;

        /**
         * <p>The unit of the estimated storage capacity after the plan is implemented.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("suggestedUnit")
        public String suggestedUnit;

        /**
         * <p>The summary dimension. standardStorage, lowFreqStorage, and longTermStorage indicate standard, infrequent access, and long-term storage respectively. totalStorage indicates the total.</p>
         * 
         * <strong>example:</strong>
         * <p>standardStorage</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The unit of the current storage capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("unit")
        public String unit;

        public static GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList self = new GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setCostInputAmountPrice(Double costInputAmountPrice) {
            this.costInputAmountPrice = costInputAmountPrice;
            return this;
        }
        public Double getCostInputAmountPrice() {
            return this.costInputAmountPrice;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setInputAmount(Double inputAmount) {
            this.inputAmount = inputAmount;
            return this;
        }
        public Double getInputAmount() {
            return this.inputAmount;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setInputAmountPrice(Double inputAmountPrice) {
            this.inputAmountPrice = inputAmountPrice;
            return this;
        }
        public Double getInputAmountPrice() {
            return this.inputAmountPrice;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setInputAmountUnit(String inputAmountUnit) {
            this.inputAmountUnit = inputAmountUnit;
            return this;
        }
        public String getInputAmountUnit() {
            return this.inputAmountUnit;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setPrice(Double price) {
            this.price = price;
            return this;
        }
        public Double getPrice() {
            return this.price;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setPriceUnit(String priceUnit) {
            this.priceUnit = priceUnit;
            return this;
        }
        public String getPriceUnit() {
            return this.priceUnit;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setSavedPrice(Double savedPrice) {
            this.savedPrice = savedPrice;
            return this;
        }
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setSuggestedInputAmount(Double suggestedInputAmount) {
            this.suggestedInputAmount = suggestedInputAmount;
            return this;
        }
        public Double getSuggestedInputAmount() {
            return this.suggestedInputAmount;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setSuggestedInputAmountPrice(Double suggestedInputAmountPrice) {
            this.suggestedInputAmountPrice = suggestedInputAmountPrice;
            return this;
        }
        public Double getSuggestedInputAmountPrice() {
            return this.suggestedInputAmountPrice;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setSuggestedInputAmountUnit(String suggestedInputAmountUnit) {
            this.suggestedInputAmountUnit = suggestedInputAmountUnit;
            return this;
        }
        public String getSuggestedInputAmountUnit() {
            return this.suggestedInputAmountUnit;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setSuggestedPrice(Double suggestedPrice) {
            this.suggestedPrice = suggestedPrice;
            return this;
        }
        public Double getSuggestedPrice() {
            return this.suggestedPrice;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setSuggestedSize(Double suggestedSize) {
            this.suggestedSize = suggestedSize;
            return this;
        }
        public Double getSuggestedSize() {
            return this.suggestedSize;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setSuggestedUnit(String suggestedUnit) {
            this.suggestedUnit = suggestedUnit;
            return this;
        }
        public String getSuggestedUnit() {
            return this.suggestedUnit;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class GetStorageSuggestionEstimateSummaryResponseBodyData extends TeaModel {
        /**
         * <p>The prompt returned when the estimation is incomplete. You can perform a parameter query later with the original parameters after receiving this prompt.</p>
         * 
         * <strong>example:</strong>
         * <p>Storage cost estimation in progress</p>
         */
        @NameInMap("comment")
        public String comment;

        /**
         * <p>The date to which the estimation result belongs, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20260102</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>The estimation results summarized by storage type and overall total.</p>
         */
        @NameInMap("storageCostInfoList")
        public java.util.List<GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList> storageCostInfoList;

        public static GetStorageSuggestionEstimateSummaryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetStorageSuggestionEstimateSummaryResponseBodyData self = new GetStorageSuggestionEstimateSummaryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyData setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetStorageSuggestionEstimateSummaryResponseBodyData setStorageCostInfoList(java.util.List<GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList> storageCostInfoList) {
            this.storageCostInfoList = storageCostInfoList;
            return this;
        }
        public java.util.List<GetStorageSuggestionEstimateSummaryResponseBodyDataStorageCostInfoList> getStorageCostInfoList() {
            return this.storageCostInfoList;
        }

    }

}
