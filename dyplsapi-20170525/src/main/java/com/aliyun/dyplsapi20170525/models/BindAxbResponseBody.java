// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class BindAxbResponseBody extends TeaModel {
    /**
     * <p>The request status code.</p>
     * <ul>
     * <li>A value of OK indicates that the request is successful.</li>
     * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/109196.html">Error codes</a>.</li>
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
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9297B722-A016-43FB-B51A-E54050******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The struct returned after the number is successfully bound.</p>
     */
    @NameInMap("SecretBindDTO")
    public BindAxbResponseBodySecretBindDTO secretBindDTO;

    public static BindAxbResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BindAxbResponseBody self = new BindAxbResponseBody();
        return TeaModel.build(map, self);
    }

    public BindAxbResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BindAxbResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BindAxbResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BindAxbResponseBody setSecretBindDTO(BindAxbResponseBodySecretBindDTO secretBindDTO) {
        this.secretBindDTO = secretBindDTO;
        return this;
    }
    public BindAxbResponseBodySecretBindDTO getSecretBindDTO() {
        return this.secretBindDTO;
    }

    public static class BindAxbResponseBodySecretBindDTO extends TeaModel {
        /**
         * <p>This parameter is not applicable to the BindAxb operation. Ignore this response parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>130</p>
         */
        @NameInMap("Extension")
        public String extension;

        /**
         * <p>The purchased private number, which is Number X.</p>
         * 
         * <strong>example:</strong>
         * <p>171****1893</p>
         */
        @NameInMap("SecretNo")
        public String secretNo;

        /**
         * <p>The number binding ID.</p>
         * <blockquote>
         * <p>You can use the returned <strong>number binding ID</strong> to call the <a href="https://www.alibabacloud.com/help/en/pnp/developer-reference/api-dyplsapi-2017-05-25-querysubscriptiondetail">QuerySubscriptionDetail</a> operation to query the details of the number binding.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>100017838816****</p>
         */
        @NameInMap("SubsId")
        public String subsId;

        public static BindAxbResponseBodySecretBindDTO build(java.util.Map<String, ?> map) throws Exception {
            BindAxbResponseBodySecretBindDTO self = new BindAxbResponseBodySecretBindDTO();
            return TeaModel.build(map, self);
        }

        public BindAxbResponseBodySecretBindDTO setExtension(String extension) {
            this.extension = extension;
            return this;
        }
        public String getExtension() {
            return this.extension;
        }

        public BindAxbResponseBodySecretBindDTO setSecretNo(String secretNo) {
            this.secretNo = secretNo;
            return this;
        }
        public String getSecretNo() {
            return this.secretNo;
        }

        public BindAxbResponseBodySecretBindDTO setSubsId(String subsId) {
            this.subsId = subsId;
            return this;
        }
        public String getSubsId() {
            return this.subsId;
        }

    }

}
