// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetMetaAgentTrialPurchaseStatusResponseBody extends TeaModel {
    /**
     * <p>The historical purchase status of the trial package for the current Alibaba Cloud account, including expired and discontinued records. This does not indicate that the current entitlements are valid.</p>
     */
    @NameInMap("Data")
    public GetMetaAgentTrialPurchaseStatusResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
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

    public static GetMetaAgentTrialPurchaseStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMetaAgentTrialPurchaseStatusResponseBody self = new GetMetaAgentTrialPurchaseStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMetaAgentTrialPurchaseStatusResponseBody setData(GetMetaAgentTrialPurchaseStatusResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMetaAgentTrialPurchaseStatusResponseBodyData getData() {
        return this.data;
    }

    public GetMetaAgentTrialPurchaseStatusResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetMetaAgentTrialPurchaseStatusResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetMetaAgentTrialPurchaseStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMetaAgentTrialPurchaseStatusResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetMetaAgentTrialPurchaseStatusResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether a trial package has been purchased, including expired and discontinued records.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasPurchasedTrialPackage")
        public Boolean hasPurchasedTrialPackage;

        /**
         * <p>Indicates whether to remind associated instances to perform asset inventory. The value is true if a trial package has been purchased and the current tenant has no instances with a successful inventory.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ShouldShowInventoryReminder")
        public Boolean shouldShowInventoryReminder;

        public static GetMetaAgentTrialPurchaseStatusResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMetaAgentTrialPurchaseStatusResponseBodyData self = new GetMetaAgentTrialPurchaseStatusResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMetaAgentTrialPurchaseStatusResponseBodyData setHasPurchasedTrialPackage(Boolean hasPurchasedTrialPackage) {
            this.hasPurchasedTrialPackage = hasPurchasedTrialPackage;
            return this;
        }
        public Boolean getHasPurchasedTrialPackage() {
            return this.hasPurchasedTrialPackage;
        }

        public GetMetaAgentTrialPurchaseStatusResponseBodyData setShouldShowInventoryReminder(Boolean shouldShowInventoryReminder) {
            this.shouldShowInventoryReminder = shouldShowInventoryReminder;
            return this;
        }
        public Boolean getShouldShowInventoryReminder() {
            return this.shouldShowInventoryReminder;
        }

    }

}
