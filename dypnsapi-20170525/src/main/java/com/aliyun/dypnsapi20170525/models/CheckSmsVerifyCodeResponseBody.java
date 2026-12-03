// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class CheckSmsVerifyCodeResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code of the API request.</p>
     * <ul>
     * <li><p>A value of OK indicates that the request succeeded.</p>
     * </li>
     * <li><p>For other error codes, see <a href="https://www.alibabacloud.com/help/en/pnvs/developer-reference/api-return-code">Return codes</a>.
     * <notice>A successful API request does not mean that the SMS verification code verification succeeded. The verification result is subject only to the return value of the <code>Model.VerifyResult</code> parameter.</notice></p>
     * </li>
     * </ul>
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
    public CheckSmsVerifyCodeResponseBodyModel model;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CF8854E5-DB21-3E5D-A9B1-DDC752FD7384</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the API call succeeded. Valid values:</p>
     * <ul>
     * <li><p>true: The API call succeeded.</p>
     * </li>
     * <li><p>false: The API call failed.
     * <notice>A successful API call does not mean that the SMS verification code verification succeeded. The verification result is subject only to the return value of the <code>Model.VerifyResult</code> parameter.</notice></p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CheckSmsVerifyCodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CheckSmsVerifyCodeResponseBody self = new CheckSmsVerifyCodeResponseBody();
        return TeaModel.build(map, self);
    }

    public CheckSmsVerifyCodeResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public CheckSmsVerifyCodeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CheckSmsVerifyCodeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CheckSmsVerifyCodeResponseBody setModel(CheckSmsVerifyCodeResponseBodyModel model) {
        this.model = model;
        return this;
    }
    public CheckSmsVerifyCodeResponseBodyModel getModel() {
        return this.model;
    }

    public CheckSmsVerifyCodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CheckSmsVerifyCodeResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CheckSmsVerifyCodeResponseBodyModel extends TeaModel {
        /**
         * <p>The external serial number.</p>
         * 
         * <strong>example:</strong>
         * <p>1212312</p>
         */
        @NameInMap("OutId")
        public String outId;

        /**
         * <p>The SMS verification code verification result. Valid values:</p>
         * <ul>
         * <li><p>PASS: The SMS verification code verification succeeded.</p>
         * </li>
         * <li><p>UNKNOWN: The SMS verification code verification failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PASS</p>
         */
        @NameInMap("VerifyResult")
        public String verifyResult;

        public static CheckSmsVerifyCodeResponseBodyModel build(java.util.Map<String, ?> map) throws Exception {
            CheckSmsVerifyCodeResponseBodyModel self = new CheckSmsVerifyCodeResponseBodyModel();
            return TeaModel.build(map, self);
        }

        public CheckSmsVerifyCodeResponseBodyModel setOutId(String outId) {
            this.outId = outId;
            return this;
        }
        public String getOutId() {
            return this.outId;
        }

        public CheckSmsVerifyCodeResponseBodyModel setVerifyResult(String verifyResult) {
            this.verifyResult = verifyResult;
            return this;
        }
        public String getVerifyResult() {
            return this.verifyResult;
        }

    }

}
