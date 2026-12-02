// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class UpgradeToRCSSignatureResponseBody extends TeaModel {
    /**
     * <p>The details returned when access is denied.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code. A return value of OK indicates that the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public UpgradeToRCSSignatureResponseBodyData data;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A90E4451-FED7-49D2-87C8-00700A8C4D0D</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * <ul>
     * <li><strong>true</strong>: The call was successful.</li>
     * <li><strong>false</strong>: The call failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpgradeToRCSSignatureResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpgradeToRCSSignatureResponseBody self = new UpgradeToRCSSignatureResponseBody();
        return TeaModel.build(map, self);
    }

    public UpgradeToRCSSignatureResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public UpgradeToRCSSignatureResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpgradeToRCSSignatureResponseBody setData(UpgradeToRCSSignatureResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpgradeToRCSSignatureResponseBodyData getData() {
        return this.data;
    }

    public UpgradeToRCSSignatureResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpgradeToRCSSignatureResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpgradeToRCSSignatureResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpgradeToRCSSignatureResponseBodyData extends TeaModel {
        /**
         * <p>The unique identifier of the chatbot.</p>
         * 
         * <strong>example:</strong>
         * <p>RCS_CHATBOT_123410123</p>
         */
        @NameInMap("ChatbotCode")
        public String chatbotCode;

        /**
         * <p>The unique identifier of the signature.</p>
         * 
         * <strong>example:</strong>
         * <p>100000</p>
         */
        @NameInMap("SignId")
        public Long signId;

        public static UpgradeToRCSSignatureResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpgradeToRCSSignatureResponseBodyData self = new UpgradeToRCSSignatureResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpgradeToRCSSignatureResponseBodyData setChatbotCode(String chatbotCode) {
            this.chatbotCode = chatbotCode;
            return this;
        }
        public String getChatbotCode() {
            return this.chatbotCode;
        }

        public UpgradeToRCSSignatureResponseBodyData setSignId(Long signId) {
            this.signId = signId;
            return this;
        }
        public Long getSignId() {
            return this.signId;
        }

    }

}
