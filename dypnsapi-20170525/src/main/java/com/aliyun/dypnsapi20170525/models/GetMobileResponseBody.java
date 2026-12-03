// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class GetMobileResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * <ul>
     * <li>A value of OK indicates that the request is successful.</li>
     * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/85198.html">Server API response codes</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The struct.</p>
     */
    @NameInMap("GetMobileResultDTO")
    public GetMobileResponseBodyGetMobileResultDTO getMobileResultDTO;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Request succeeded</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8906582E-6722</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetMobileResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMobileResponseBody self = new GetMobileResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMobileResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetMobileResponseBody setGetMobileResultDTO(GetMobileResponseBodyGetMobileResultDTO getMobileResultDTO) {
        this.getMobileResultDTO = getMobileResultDTO;
        return this;
    }
    public GetMobileResponseBodyGetMobileResultDTO getGetMobileResultDTO() {
        return this.getMobileResultDTO;
    }

    public GetMobileResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetMobileResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMobileResponseBodyGetMobileResultDTO extends TeaModel {
        /**
         * <p>The retrieved mobile phone number.</p>
         * <blockquote>
         * <p>Notice: The example value of this field is desensitized. An 11-digit plaintext mobile phone number is returned when the number is successfully retrieved.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>139****1234</p>
         */
        @NameInMap("Mobile")
        public String mobile;

        public static GetMobileResponseBodyGetMobileResultDTO build(java.util.Map<String, ?> map) throws Exception {
            GetMobileResponseBodyGetMobileResultDTO self = new GetMobileResponseBodyGetMobileResultDTO();
            return TeaModel.build(map, self);
        }

        public GetMobileResponseBodyGetMobileResultDTO setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }
        public String getMobile() {
            return this.mobile;
        }

    }

}
