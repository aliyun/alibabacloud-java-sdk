// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class GetGatewayQuotaRuleSubjectUsageResponseBody extends TeaModel {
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
     * 
     * <strong>example:</strong>
     * <p>{&quot;usedAmount&quot;:500}</p>
     */
    @NameInMap("data")
    public GetGatewayQuotaRuleSubjectUsageResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetGatewayQuotaRuleSubjectUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGatewayQuotaRuleSubjectUsageResponseBody self = new GetGatewayQuotaRuleSubjectUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGatewayQuotaRuleSubjectUsageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetGatewayQuotaRuleSubjectUsageResponseBody setData(GetGatewayQuotaRuleSubjectUsageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetGatewayQuotaRuleSubjectUsageResponseBodyData getData() {
        return this.data;
    }

    public GetGatewayQuotaRuleSubjectUsageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetGatewayQuotaRuleSubjectUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems extends TeaModel {
        /**
         * <p>The consumption of cached tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("cachedAmount")
        public Long cachedAmount;

        /**
         * <p>The exact consumption of cached tokens. Decimals are supported in credit scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>10.5</p>
         */
        @NameInMap("cachedAmountDecimal")
        public Double cachedAmountDecimal;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>consumer-a</p>
         */
        @NameInMap("consumer")
        public String consumer;

        /**
         * <p>The consumption of input tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("inputAmount")
        public Long inputAmount;

        /**
         * <p>The exact consumption of input tokens. Decimals are supported in credit scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>120.5</p>
         */
        @NameInMap("inputAmountDecimal")
        public Double inputAmountDecimal;

        /**
         * <p>The name of the model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        @NameInMap("model")
        public String model;

        /**
         * <p>The ID of the executed model card.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-d00000000000000000000</p>
         */
        @NameInMap("modelCardId")
        public String modelCardId;

        /**
         * <p>The ID of the model source during execution. This field is empty for legacy records.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-d00000000000000000000</p>
         */
        @NameInMap("modelSourceId")
        public String modelSourceId;

        /**
         * <p>The snapshot of the model source name during execution.</p>
         * 
         * <strong>example:</strong>
         * <p>Model Studio model source</p>
         */
        @NameInMap("modelSourceName")
        public String modelSourceName;

        /**
         * <p>The consumption of output tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("outputAmount")
        public Long outputAmount;

        /**
         * <p>The exact consumption of output tokens. Decimals are supported in credit scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>80.5</p>
         */
        @NameInMap("outputAmountDecimal")
        public Double outputAmountDecimal;

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-123456</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>The ID of the executed service.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-d00000000000000000000</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        /**
         * <p>The consumption or request time in YYYY-MM-DD format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-05</p>
         */
        @NameInMap("startTime")
        public String startTime;

        /**
         * <p>The total consumption.</p>
         * 
         * <strong>example:</strong>
         * <p>210</p>
         */
        @NameInMap("usedAmount")
        public Long usedAmount;

        /**
         * <p>The exact total consumption. Decimals are supported in credit scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>210.5</p>
         */
        @NameInMap("usedAmountDecimal")
        public Double usedAmountDecimal;

        public static GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems self = new GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems();
            return TeaModel.build(map, self);
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setCachedAmount(Long cachedAmount) {
            this.cachedAmount = cachedAmount;
            return this;
        }
        public Long getCachedAmount() {
            return this.cachedAmount;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setCachedAmountDecimal(Double cachedAmountDecimal) {
            this.cachedAmountDecimal = cachedAmountDecimal;
            return this;
        }
        public Double getCachedAmountDecimal() {
            return this.cachedAmountDecimal;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setConsumer(String consumer) {
            this.consumer = consumer;
            return this;
        }
        public String getConsumer() {
            return this.consumer;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setInputAmount(Long inputAmount) {
            this.inputAmount = inputAmount;
            return this;
        }
        public Long getInputAmount() {
            return this.inputAmount;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setInputAmountDecimal(Double inputAmountDecimal) {
            this.inputAmountDecimal = inputAmountDecimal;
            return this;
        }
        public Double getInputAmountDecimal() {
            return this.inputAmountDecimal;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setModelCardId(String modelCardId) {
            this.modelCardId = modelCardId;
            return this;
        }
        public String getModelCardId() {
            return this.modelCardId;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setModelSourceId(String modelSourceId) {
            this.modelSourceId = modelSourceId;
            return this;
        }
        public String getModelSourceId() {
            return this.modelSourceId;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setModelSourceName(String modelSourceName) {
            this.modelSourceName = modelSourceName;
            return this;
        }
        public String getModelSourceName() {
            return this.modelSourceName;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setOutputAmount(Long outputAmount) {
            this.outputAmount = outputAmount;
            return this;
        }
        public Long getOutputAmount() {
            return this.outputAmount;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setOutputAmountDecimal(Double outputAmountDecimal) {
            this.outputAmountDecimal = outputAmountDecimal;
            return this;
        }
        public Double getOutputAmountDecimal() {
            return this.outputAmountDecimal;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setUsedAmount(Long usedAmount) {
            this.usedAmount = usedAmount;
            return this;
        }
        public Long getUsedAmount() {
            return this.usedAmount;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems setUsedAmountDecimal(Double usedAmountDecimal) {
            this.usedAmountDecimal = usedAmountDecimal;
            return this;
        }
        public Double getUsedAmountDecimal() {
            return this.usedAmountDecimal;
        }

    }

    public static class GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails extends TeaModel {
        /**
         * <p>The list of usage details.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;model&quot;:&quot;qwen-plus&quot;,&quot;usedAmount&quot;:210}]</p>
         */
        @NameInMap("items")
        public java.util.List<GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems> items;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Integer pageNumber;

        /**
         * <p>The current page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("totalSize")
        public Integer totalSize;

        public static GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails self = new GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails();
            return TeaModel.build(map, self);
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails setItems(java.util.List<GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetailsItems> getItems() {
            return this.items;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails setTotalSize(Integer totalSize) {
            this.totalSize = totalSize;
            return this;
        }
        public Integer getTotalSize() {
            return this.totalSize;
        }

    }

    public static class GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase extends TeaModel {
        /**
         * <p>The amount by which the base usage exceeds the base quota, in credits. The value is 0 if there is no overage.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("overage")
        public String overage;

        /**
         * <p>The base quota configured for the period rule, in credits, excluding the top-up package quota.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("quota")
        public String quota;

        /**
         * <p>The remaining amount of the base quota, in credits. The value is 0 if the quota is exhausted or exceeded.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("remaining")
        public String remaining;

        /**
         * <p>The actual credit usage covered by the base quota in the current period, including the overage of the base quota.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("used")
        public String used;

        public static GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase self = new GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase();
            return TeaModel.build(map, self);
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase setOverage(String overage) {
            this.overage = overage;
            return this;
        }
        public String getOverage() {
            return this.overage;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase setQuota(String quota) {
            this.quota = quota;
            return this;
        }
        public String getQuota() {
            return this.quota;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase setRemaining(String remaining) {
            this.remaining = remaining;
            return this;
        }
        public String getRemaining() {
            return this.remaining;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase setUsed(String used) {
            this.used = used;
            return this;
        }
        public String getUsed() {
            return this.used;
        }

    }

    public static class GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance extends TeaModel {
        /**
         * <p>The cumulative configured quota of the top-up package that has been accepted, which may include top-ups that have not yet been confirmed and delivered.</p>
         * 
         * <strong>example:</strong>
         * <p>70</p>
         */
        @NameInMap("configuredQuota")
        public String configuredQuota;

        /**
         * <p>The amount by which the top-up package usage exceeds the confirmed quota, in credits. The value is 0 if there is no overage.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("overage")
        public String overage;

        /**
         * <p>The confirmed and delivered quota of the top-up package, in credits. When a renewal top-up is pending confirmation, the previously confirmed quota is still displayed. This field may not be returned if the initial top-up or reset has not been confirmed.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("quota")
        public String quota;

        /**
         * <p>The remaining quota of the top-up package, in credits. The value is 0 if the quota is exhausted or exceeded.</p>
         * 
         * <strong>example:</strong>
         * <p>11.6</p>
         */
        @NameInMap("remaining")
        public String remaining;

        /**
         * <p>The start time of the top-up package. It is a UNIX timestamp in seconds. It is recorded during the initial top-up, remains unchanged during renewal top-ups, and is updated to the reset time when the period is reset and switched.</p>
         * 
         * <strong>example:</strong>
         * <p>1797314400</p>
         */
        @NameInMap("startTime")
        public Long startTime;

        /**
         * <p>The delivery status of the top-up package configuration. Pending indicates to be delivered, Unknown indicates the result is to be verified, and Effective indicates confirmed and delivered.</p>
         * 
         * <strong>example:</strong>
         * <p>Pending</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The actual credit usage covered by the top-up package in the current period, including the amount that exceeds the top-up package quota.</p>
         * 
         * <strong>example:</strong>
         * <p>38.4</p>
         */
        @NameInMap("used")
        public String used;

        public static GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance self = new GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance();
            return TeaModel.build(map, self);
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance setConfiguredQuota(String configuredQuota) {
            this.configuredQuota = configuredQuota;
            return this;
        }
        public String getConfiguredQuota() {
            return this.configuredQuota;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance setOverage(String overage) {
            this.overage = overage;
            return this;
        }
        public String getOverage() {
            return this.overage;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance setQuota(String quota) {
            this.quota = quota;
            return this;
        }
        public String getQuota() {
            return this.quota;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance setRemaining(String remaining) {
            this.remaining = remaining;
            return this;
        }
        public String getRemaining() {
            return this.remaining;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance setUsed(String used) {
            this.used = used;
            return this;
        }
        public String getUsed() {
            return this.used;
        }

    }

    public static class GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit extends TeaModel {
        /**
         * <p>The sum of the remaining base quota and the remaining top-up package quota for this rule, in credits. This field is not returned when it cannot be confirmed. A missing value does not indicate 0.</p>
         * 
         * <strong>example:</strong>
         * <p>11.6</p>
         */
        @NameInMap("available")
        public String available;

        /**
         * <p>The base quota and its usage for the current period, excluding the usage covered by the top-up package.</p>
         */
        @NameInMap("base")
        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase base;

        /**
         * <p>Indicates whether the current gateway and binding are eligible for a top-up.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("canRecharge")
        public Boolean canRecharge;

        /**
         * <p>The configuration and usage of the top-up package for the current period. This field is not returned when there is no active package.</p>
         */
        @NameInMap("packageBalance")
        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance packageBalance;

        /**
         * <p>Indicates whether the current top-up package has an accepted but unconfirmed top-up operation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("pendingRecharge")
        public Boolean pendingRecharge;

        /**
         * <p>The period type. Valid values: day, week, and month.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("periodType")
        public String periodType;

        /**
         * <p>The verification value that identifies the current binding and metering period. Pass this value as is in the top-up request to lock the top-up target.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-window-context</p>
         */
        @NameInMap("rechargeContext")
        public String rechargeContext;

        /**
         * <p>The time zone used by the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>UTC+8</p>
         */
        @NameInMap("timezone")
        public String timezone;

        /**
         * <p>The total amount of credits actually consumed in the current period, including the usage covered by the base quota and the top-up package, as well as the overage.</p>
         * 
         * <strong>example:</strong>
         * <p>88.4</p>
         */
        @NameInMap("totalUsed")
        public String totalUsed;

        /**
         * <p>The usage status. If the usage data is abnormal, such as a format error, Invalid is returned. In this case, available is not returned, and canRecharge is false. This field is not returned when the usage is normal.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid</p>
         */
        @NameInMap("usageStatus")
        public String usageStatus;

        /**
         * <p>The window alignment method. Valid values: calendar (natural period), epoch (custom period).</p>
         * 
         * <strong>example:</strong>
         * <p>calendar</p>
         */
        @NameInMap("windowAlignment")
        public String windowAlignment;

        /**
         * <p>The end time of the metering period. It is a UNIX timestamp in seconds. The top-up package expires at this time.</p>
         * 
         * <strong>example:</strong>
         * <p>1797350400</p>
         */
        @NameInMap("windowEnd")
        public Long windowEnd;

        /**
         * <p>The start time of the metering period. It is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797264000</p>
         */
        @NameInMap("windowStart")
        public Long windowStart;

        public static GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit self = new GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit();
            return TeaModel.build(map, self);
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setAvailable(String available) {
            this.available = available;
            return this;
        }
        public String getAvailable() {
            return this.available;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setBase(GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase base) {
            this.base = base;
            return this;
        }
        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditBase getBase() {
            return this.base;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setCanRecharge(Boolean canRecharge) {
            this.canRecharge = canRecharge;
            return this;
        }
        public Boolean getCanRecharge() {
            return this.canRecharge;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setPackageBalance(GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance packageBalance) {
            this.packageBalance = packageBalance;
            return this;
        }
        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCreditPackageBalance getPackageBalance() {
            return this.packageBalance;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setPendingRecharge(Boolean pendingRecharge) {
            this.pendingRecharge = pendingRecharge;
            return this;
        }
        public Boolean getPendingRecharge() {
            return this.pendingRecharge;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setRechargeContext(String rechargeContext) {
            this.rechargeContext = rechargeContext;
            return this;
        }
        public String getRechargeContext() {
            return this.rechargeContext;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setTotalUsed(String totalUsed) {
            this.totalUsed = totalUsed;
            return this;
        }
        public String getTotalUsed() {
            return this.totalUsed;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setUsageStatus(String usageStatus) {
            this.usageStatus = usageStatus;
            return this;
        }
        public String getUsageStatus() {
            return this.usageStatus;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setWindowAlignment(String windowAlignment) {
            this.windowAlignment = windowAlignment;
            return this;
        }
        public String getWindowAlignment() {
            return this.windowAlignment;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setWindowEnd(Long windowEnd) {
            this.windowEnd = windowEnd;
            return this;
        }
        public Long getWindowEnd() {
            return this.windowEnd;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit setWindowStart(Long windowStart) {
            this.windowStart = windowStart;
            return this;
        }
        public Long getWindowStart() {
            return this.windowStart;
        }

    }

    public static class GetGatewayQuotaRuleSubjectUsageResponseBodyData extends TeaModel {
        /**
         * <p>The total consumption of cached tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("cachedAmount")
        public Long cachedAmount;

        /**
         * <p>The exact total consumption of cached tokens. Decimals are supported in credit scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>20.5</p>
         */
        @NameInMap("cachedAmountDecimal")
        public Double cachedAmountDecimal;

        /**
         * <p>The pagination of usage details.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;totalSize&quot;:100}</p>
         */
        @NameInMap("details")
        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails details;

        /**
         * <p>The total consumption of input tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("inputAmount")
        public Long inputAmount;

        /**
         * <p>The exact total consumption of input tokens. Decimals are supported in credit scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>300.5</p>
         */
        @NameInMap("inputAmountDecimal")
        public Double inputAmountDecimal;

        /**
         * <p>The total consumption of output tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("outputAmount")
        public Long outputAmount;

        /**
         * <p>The exact total consumption of output tokens. Decimals are supported in credit scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>180.5</p>
         */
        @NameInMap("outputAmountDecimal")
        public Double outputAmountDecimal;

        /**
         * <p>Indicates whether the limit is exceeded.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("overLimit")
        public Boolean overLimit;

        /**
         * <p>The current bound period credit usage and one-time top-up conditions. This field is not returned for token rules.</p>
         */
        @NameInMap("periodCredit")
        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit periodCredit;

        /**
         * <p>The quota dimension. Valid values: token, credit.</p>
         * 
         * <strong>example:</strong>
         * <p>token</p>
         */
        @NameInMap("quotaDimension")
        public String quotaDimension;

        /**
         * <p>The subject type. Valid values: consumer, consumer_group.</p>
         * 
         * <strong>example:</strong>
         * <p>consumer_group</p>
         */
        @NameInMap("subjectType")
        public String subjectType;

        /**
         * <p>The total quota of the subject.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("totalQuota")
        public Long totalQuota;

        /**
         * <p>The total used quota of the subject.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("usedAmount")
        public Long usedAmount;

        /**
         * <p>The exact total used quota of the subject. Decimals are supported in credit scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>500.5</p>
         */
        @NameInMap("usedAmountDecimal")
        public Double usedAmountDecimal;

        public static GetGatewayQuotaRuleSubjectUsageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayQuotaRuleSubjectUsageResponseBodyData self = new GetGatewayQuotaRuleSubjectUsageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setCachedAmount(Long cachedAmount) {
            this.cachedAmount = cachedAmount;
            return this;
        }
        public Long getCachedAmount() {
            return this.cachedAmount;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setCachedAmountDecimal(Double cachedAmountDecimal) {
            this.cachedAmountDecimal = cachedAmountDecimal;
            return this;
        }
        public Double getCachedAmountDecimal() {
            return this.cachedAmountDecimal;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setDetails(GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails details) {
            this.details = details;
            return this;
        }
        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataDetails getDetails() {
            return this.details;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setInputAmount(Long inputAmount) {
            this.inputAmount = inputAmount;
            return this;
        }
        public Long getInputAmount() {
            return this.inputAmount;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setInputAmountDecimal(Double inputAmountDecimal) {
            this.inputAmountDecimal = inputAmountDecimal;
            return this;
        }
        public Double getInputAmountDecimal() {
            return this.inputAmountDecimal;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setOutputAmount(Long outputAmount) {
            this.outputAmount = outputAmount;
            return this;
        }
        public Long getOutputAmount() {
            return this.outputAmount;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setOutputAmountDecimal(Double outputAmountDecimal) {
            this.outputAmountDecimal = outputAmountDecimal;
            return this;
        }
        public Double getOutputAmountDecimal() {
            return this.outputAmountDecimal;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setOverLimit(Boolean overLimit) {
            this.overLimit = overLimit;
            return this;
        }
        public Boolean getOverLimit() {
            return this.overLimit;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setPeriodCredit(GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit periodCredit) {
            this.periodCredit = periodCredit;
            return this;
        }
        public GetGatewayQuotaRuleSubjectUsageResponseBodyDataPeriodCredit getPeriodCredit() {
            return this.periodCredit;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setQuotaDimension(String quotaDimension) {
            this.quotaDimension = quotaDimension;
            return this;
        }
        public String getQuotaDimension() {
            return this.quotaDimension;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setSubjectType(String subjectType) {
            this.subjectType = subjectType;
            return this;
        }
        public String getSubjectType() {
            return this.subjectType;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setTotalQuota(Long totalQuota) {
            this.totalQuota = totalQuota;
            return this;
        }
        public Long getTotalQuota() {
            return this.totalQuota;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setUsedAmount(Long usedAmount) {
            this.usedAmount = usedAmount;
            return this;
        }
        public Long getUsedAmount() {
            return this.usedAmount;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBodyData setUsedAmountDecimal(Double usedAmountDecimal) {
            this.usedAmountDecimal = usedAmountDecimal;
            return this;
        }
        public Double getUsedAmountDecimal() {
            return this.usedAmountDecimal;
        }

    }

}
