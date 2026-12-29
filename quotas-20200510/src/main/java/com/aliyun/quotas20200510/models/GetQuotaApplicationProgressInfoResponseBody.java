// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quotas20200510.models;

import com.aliyun.tea.*;

public class GetQuotaApplicationProgressInfoResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>PARAMETER.ILLEGALL</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <strong>example:</strong>
     * <p>Parameter[%s] is required.</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <strong>example:</strong>
     * <p>RAM.PERMISSION.DENIED</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>You are not authorized to do this action or the API input parameter is invalid.</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    @NameInMap("Module")
    public GetQuotaApplicationProgressInfoResponseBodyModule module;

    /**
     * <strong>example:</strong>
     * <p>CB38DDF9-B1E0-48C1-9966-19C443C2841E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetQuotaApplicationProgressInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaApplicationProgressInfoResponseBody self = new GetQuotaApplicationProgressInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetQuotaApplicationProgressInfoResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public GetQuotaApplicationProgressInfoResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public GetQuotaApplicationProgressInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetQuotaApplicationProgressInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetQuotaApplicationProgressInfoResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetQuotaApplicationProgressInfoResponseBody setModule(GetQuotaApplicationProgressInfoResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public GetQuotaApplicationProgressInfoResponseBodyModule getModule() {
        return this.module;
    }

    public GetQuotaApplicationProgressInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetQuotaApplicationProgressInfoResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Duration")
        public Integer duration;

        /**
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("Unit")
        public String unit;

        public static GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration self = new GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration();
            return TeaModel.build(map, self);
        }

        public GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration setDuration(Integer duration) {
            this.duration = duration;
            return this;
        }
        public Integer getDuration() {
            return this.duration;
        }

        public GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CanRemind")
        public Boolean canRemind;

        /**
         * <strong>example:</strong>
         * <p>2026-12-28T04:00:00Z</p>
         */
        @NameInMap("NextRemindTime")
        public String nextRemindTime;

        /**
         * <strong>example:</strong>
         * <p>A reminder has recently been sent for this application.</p>
         */
        @NameInMap("Reason")
        public String reason;

        public static GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo self = new GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo();
            return TeaModel.build(map, self);
        }

        public GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo setCanRemind(Boolean canRemind) {
            this.canRemind = canRemind;
            return this;
        }
        public Boolean getCanRemind() {
            return this.canRemind;
        }

        public GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo setNextRemindTime(String nextRemindTime) {
            this.nextRemindTime = nextRemindTime;
            return this;
        }
        public String getNextRemindTime() {
            return this.nextRemindTime;
        }

        public GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

    }

    public static class GetQuotaApplicationProgressInfoResponseBodyModule extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>6b0e2312-6d38-4cd4-a03e-8a429d90e7a2</p>
         */
        @NameInMap("ApplicationId")
        public String applicationId;

        @NameInMap("EstimatedApprovalDuration")
        public GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration estimatedApprovalDuration;

        /**
         * <strong>example:</strong>
         * <p>84</p>
         */
        @NameInMap("Percent")
        public Integer percent;

        @NameInMap("ReminderInfo")
        public GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo reminderInfo;

        /**
         * <strong>example:</strong>
         * <p>Process</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetQuotaApplicationProgressInfoResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaApplicationProgressInfoResponseBodyModule self = new GetQuotaApplicationProgressInfoResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public GetQuotaApplicationProgressInfoResponseBodyModule setApplicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }
        public String getApplicationId() {
            return this.applicationId;
        }

        public GetQuotaApplicationProgressInfoResponseBodyModule setEstimatedApprovalDuration(GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration estimatedApprovalDuration) {
            this.estimatedApprovalDuration = estimatedApprovalDuration;
            return this;
        }
        public GetQuotaApplicationProgressInfoResponseBodyModuleEstimatedApprovalDuration getEstimatedApprovalDuration() {
            return this.estimatedApprovalDuration;
        }

        public GetQuotaApplicationProgressInfoResponseBodyModule setPercent(Integer percent) {
            this.percent = percent;
            return this;
        }
        public Integer getPercent() {
            return this.percent;
        }

        public GetQuotaApplicationProgressInfoResponseBodyModule setReminderInfo(GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo reminderInfo) {
            this.reminderInfo = reminderInfo;
            return this;
        }
        public GetQuotaApplicationProgressInfoResponseBodyModuleReminderInfo getReminderInfo() {
            return this.reminderInfo;
        }

        public GetQuotaApplicationProgressInfoResponseBodyModule setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
