// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quickbi_public20220101.models;

import com.aliyun.tea.*;

public class SetUserCreditLimitResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D787E*****05DF8D885</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The response result.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Result")
    public SetUserCreditLimitResponseBodyResult result;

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
    @NameInMap("Success")
    public Boolean success;

    public static SetUserCreditLimitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SetUserCreditLimitResponseBody self = new SetUserCreditLimitResponseBody();
        return TeaModel.build(map, self);
    }

    public SetUserCreditLimitResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SetUserCreditLimitResponseBody setResult(SetUserCreditLimitResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public SetUserCreditLimitResponseBodyResult getResult() {
        return this.result;
    }

    public SetUserCreditLimitResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SetUserCreditLimitResponseBodyResultFailedList extends TeaModel {
        /**
         * <p>The reason for the failure. Examples: the user is not in the organization or has expired, or a system exception occurred. Retry the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>some ip in cidr has been allocated</p>
         */
        @NameInMap("FailReason")
        public String failReason;

        /**
         * <p>The nickname of the failed user. This value is null if the user record is not found.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Nick")
        public String nick;

        /**
         * <p>The Quick BI user ID of the failed user.</p>
         * 
         * <strong>example:</strong>
         * <p>asdasfa</p>
         */
        @NameInMap("UserId")
        public String userId;

        public static SetUserCreditLimitResponseBodyResultFailedList build(java.util.Map<String, ?> map) throws Exception {
            SetUserCreditLimitResponseBodyResultFailedList self = new SetUserCreditLimitResponseBodyResultFailedList();
            return TeaModel.build(map, self);
        }

        public SetUserCreditLimitResponseBodyResultFailedList setFailReason(String failReason) {
            this.failReason = failReason;
            return this;
        }
        public String getFailReason() {
            return this.failReason;
        }

        public SetUserCreditLimitResponseBodyResultFailedList setNick(String nick) {
            this.nick = nick;
            return this;
        }
        public String getNick() {
            return this.nick;
        }

        public SetUserCreditLimitResponseBodyResultFailedList setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class SetUserCreditLimitResponseBodyResult extends TeaModel {
        /**
         * <p>The list of details for members whose settings failed. An empty array is returned if all settings succeed or the group is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("FailedList")
        public java.util.List<SetUserCreditLimitResponseBodyResultFailedList> failedList;

        /**
         * <p>The number of members for whom the individual limit was successfully set. Returns 0 for a valid empty user group.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SuccessCount")
        public Integer successCount;

        public static SetUserCreditLimitResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            SetUserCreditLimitResponseBodyResult self = new SetUserCreditLimitResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public SetUserCreditLimitResponseBodyResult setFailedList(java.util.List<SetUserCreditLimitResponseBodyResultFailedList> failedList) {
            this.failedList = failedList;
            return this;
        }
        public java.util.List<SetUserCreditLimitResponseBodyResultFailedList> getFailedList() {
            return this.failedList;
        }

        public SetUserCreditLimitResponseBodyResult setSuccessCount(Integer successCount) {
            this.successCount = successCount;
            return this;
        }
        public Integer getSuccessCount() {
            return this.successCount;
        }

    }

}
