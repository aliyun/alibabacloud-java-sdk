// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class QueryPayAsYouGoQuotaRuleResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("data")
    public java.util.List<QueryPayAsYouGoQuotaRuleResponseBodyData> data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>E4C14AE6-E987-5C2F-9230-9960AB48F4F2</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static QueryPayAsYouGoQuotaRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryPayAsYouGoQuotaRuleResponseBody self = new QueryPayAsYouGoQuotaRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryPayAsYouGoQuotaRuleResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryPayAsYouGoQuotaRuleResponseBody setData(java.util.List<QueryPayAsYouGoQuotaRuleResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<QueryPayAsYouGoQuotaRuleResponseBodyData> getData() {
        return this.data;
    }

    public QueryPayAsYouGoQuotaRuleResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public QueryPayAsYouGoQuotaRuleResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryPayAsYouGoQuotaRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryPayAsYouGoQuotaRuleResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryPayAsYouGoQuotaRuleResponseBodyData extends TeaModel {
        /**
         * <p>The budget object type.</p>
         * 
         * <strong>example:</strong>
         * <p>workSpaceId</p>
         */
        @NameInMap("accSubObjType")
        public String accSubObjType;

        /**
         * <p>The budget object.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-123abc</p>
         */
        @NameInMap("accSubObjValue")
        public String accSubObjValue;

        /**
         * <p>The status of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("alertStatus")
        public String alertStatus;

        /**
         * <p>The budget alert threshold. The value is a percentage. For example, to trigger an alert when the usage reaches 80%, set this parameter to 80.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("alertThresholdAmount")
        public Double alertThresholdAmount;

        /**
         * <p>The current cumulative amount.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("currentAmount")
        public Double currentAmount;

        /**
         * <p>Specifies whether to immediately stop the service when the budget limit is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The budget limit threshold. Unit: CNY or USD, depending on the currency of the account.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("thresholdAmount")
        public Double thresholdAmount;

        public static QueryPayAsYouGoQuotaRuleResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryPayAsYouGoQuotaRuleResponseBodyData self = new QueryPayAsYouGoQuotaRuleResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryPayAsYouGoQuotaRuleResponseBodyData setAccSubObjType(String accSubObjType) {
            this.accSubObjType = accSubObjType;
            return this;
        }
        public String getAccSubObjType() {
            return this.accSubObjType;
        }

        public QueryPayAsYouGoQuotaRuleResponseBodyData setAccSubObjValue(String accSubObjValue) {
            this.accSubObjValue = accSubObjValue;
            return this;
        }
        public String getAccSubObjValue() {
            return this.accSubObjValue;
        }

        public QueryPayAsYouGoQuotaRuleResponseBodyData setAlertStatus(String alertStatus) {
            this.alertStatus = alertStatus;
            return this;
        }
        public String getAlertStatus() {
            return this.alertStatus;
        }

        public QueryPayAsYouGoQuotaRuleResponseBodyData setAlertThresholdAmount(Double alertThresholdAmount) {
            this.alertThresholdAmount = alertThresholdAmount;
            return this;
        }
        public Double getAlertThresholdAmount() {
            return this.alertThresholdAmount;
        }

        public QueryPayAsYouGoQuotaRuleResponseBodyData setCurrentAmount(Double currentAmount) {
            this.currentAmount = currentAmount;
            return this;
        }
        public Double getCurrentAmount() {
            return this.currentAmount;
        }

        public QueryPayAsYouGoQuotaRuleResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public QueryPayAsYouGoQuotaRuleResponseBodyData setThresholdAmount(Double thresholdAmount) {
            this.thresholdAmount = thresholdAmount;
            return this;
        }
        public Double getThresholdAmount() {
            return this.thresholdAmount;
        }

    }

}
