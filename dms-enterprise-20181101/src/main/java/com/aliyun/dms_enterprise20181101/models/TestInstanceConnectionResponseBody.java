// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class TestInstanceConnectionResponseBody extends TeaModel {
    /**
     * <p>The error code returned if an exception occurs during the request.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Specified parameter PageSize is not valid.</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The returned result.</p>
     */
    @NameInMap("PingResult")
    public TestInstanceConnectionResponseBodyPingResult pingResult;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>31853A2B-DC9D-5B39-8492-D2AC8BCF550E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static TestInstanceConnectionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TestInstanceConnectionResponseBody self = new TestInstanceConnectionResponseBody();
        return TeaModel.build(map, self);
    }

    public TestInstanceConnectionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TestInstanceConnectionResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public TestInstanceConnectionResponseBody setPingResult(TestInstanceConnectionResponseBodyPingResult pingResult) {
        this.pingResult = pingResult;
        return this;
    }
    public TestInstanceConnectionResponseBodyPingResult getPingResult() {
        return this.pingResult;
    }

    public TestInstanceConnectionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TestInstanceConnectionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class TestInstanceConnectionResponseBodyPingResult extends TeaModel {
        /**
         * <p>The error type.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCESS_DENIED</p>
         */
        @NameInMap("ErrorType")
        public String errorType;

        /**
         * <p>The error message returned if the execution fails.</p>
         * 
         * <strong>example:</strong>
         * <p>successful!</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request is successful.</li>
         * <li><strong>false</strong>: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        @NameInMap("Success")
        public Boolean success;

        /**
         * <p>The title.</p>
         * 
         * <strong>example:</strong>
         * <p>Access denied</p>
         */
        @NameInMap("Title")
        public String title;

        public static TestInstanceConnectionResponseBodyPingResult build(java.util.Map<String, ?> map) throws Exception {
            TestInstanceConnectionResponseBodyPingResult self = new TestInstanceConnectionResponseBodyPingResult();
            return TeaModel.build(map, self);
        }

        public TestInstanceConnectionResponseBodyPingResult setErrorType(String errorType) {
            this.errorType = errorType;
            return this;
        }
        public String getErrorType() {
            return this.errorType;
        }

        public TestInstanceConnectionResponseBodyPingResult setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public TestInstanceConnectionResponseBodyPingResult setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

        public TestInstanceConnectionResponseBodyPingResult setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}
