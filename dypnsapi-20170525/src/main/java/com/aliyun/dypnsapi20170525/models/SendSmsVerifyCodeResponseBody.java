// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class SendSmsVerifyCodeResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code. A value of OK indicates that the request is successful. For other error codes, refer to <a href="https://www.alibabacloud.com/help/en/pnvs/developer-reference/api-return-code">List of return codes</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request result data.</p>
     */
    @NameInMap("Model")
    public SendSmsVerifyCodeResponseBodyModel model;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CC3BB6D2-2FDF-4321-9DCE-B38165CE4C47</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: The request is successful.</p>
     * </li>
     * <li><p><strong>false</strong>: The request fails.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SendSmsVerifyCodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SendSmsVerifyCodeResponseBody self = new SendSmsVerifyCodeResponseBody();
        return TeaModel.build(map, self);
    }

    public SendSmsVerifyCodeResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public SendSmsVerifyCodeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SendSmsVerifyCodeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SendSmsVerifyCodeResponseBody setModel(SendSmsVerifyCodeResponseBodyModel model) {
        this.model = model;
        return this;
    }
    public SendSmsVerifyCodeResponseBodyModel getModel() {
        return this.model;
    }

    public SendSmsVerifyCodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SendSmsVerifyCodeResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SendSmsVerifyCodeResponseBodyModel extends TeaModel {
        /**
         * <p>The business ID.</p>
         * 
         * <strong>example:</strong>
         * <p>112231421412414124123^4</p>
         */
        @NameInMap("BizId")
        public String bizId;

        /**
         * <p>The external serial number.</p>
         * 
         * <strong>example:</strong>
         * <p>1231231313</p>
         */
        @NameInMap("OutId")
        public String outId;

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a3671ccf-0102-4c8e-8797-a3678e091d09</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The verification code.</p>
         * 
         * <strong>example:</strong>
         * <p>4232</p>
         */
        @NameInMap("VerifyCode")
        public String verifyCode;

        public static SendSmsVerifyCodeResponseBodyModel build(java.util.Map<String, ?> map) throws Exception {
            SendSmsVerifyCodeResponseBodyModel self = new SendSmsVerifyCodeResponseBodyModel();
            return TeaModel.build(map, self);
        }

        public SendSmsVerifyCodeResponseBodyModel setBizId(String bizId) {
            this.bizId = bizId;
            return this;
        }
        public String getBizId() {
            return this.bizId;
        }

        public SendSmsVerifyCodeResponseBodyModel setOutId(String outId) {
            this.outId = outId;
            return this;
        }
        public String getOutId() {
            return this.outId;
        }

        public SendSmsVerifyCodeResponseBodyModel setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public SendSmsVerifyCodeResponseBodyModel setVerifyCode(String verifyCode) {
            this.verifyCode = verifyCode;
            return this;
        }
        public String getVerifyCode() {
            return this.verifyCode;
        }

    }

}
