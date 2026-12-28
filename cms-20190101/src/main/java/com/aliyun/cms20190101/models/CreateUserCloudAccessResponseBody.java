// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class CreateUserCloudAccessResponseBody extends TeaModel {
    /**
     * <p>The business status code for this call. <code>200</code> indicates that the call succeeded.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The third-party cloud access record returned after a successful call.</p>
     */
    @NameInMap("Data")
    public CreateUserCloudAccessResponseBodyData data;

    /**
     * <p>The result message for this call. <code>success</code> is returned if the call succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>f12ab3e8-76a9-4f2b-8c10-2d31ae479006</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call succeeded. <code>true</code> indicates success, and <code>false</code> indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public String success;

    public static CreateUserCloudAccessResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateUserCloudAccessResponseBody self = new CreateUserCloudAccessResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateUserCloudAccessResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateUserCloudAccessResponseBody setData(CreateUserCloudAccessResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateUserCloudAccessResponseBodyData getData() {
        return this.data;
    }

    public CreateUserCloudAccessResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateUserCloudAccessResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateUserCloudAccessResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class CreateUserCloudAccessResponseBodyData extends TeaModel {
        /**
         * <p>The description provided when the access record was created.</p>
         * 
         * <strong>example:</strong>
         * <p>AWS business monitoring access</p>
         */
        @NameInMap("CloudAccessDesc")
        public String cloudAccessDesc;

        /**
         * <p>The ID assigned by CloudMonitor to the new access record.</p>
         * 
         * <strong>example:</strong>
         * <p>uoo5ql3lmh1hnbditdlpsl3026</p>
         */
        @NameInMap("CloudAccessId")
        public String cloudAccessId;

        /**
         * <p>The desensitized display value of the third-party cloud AccessKey ID.</p>
         * 
         * <strong>example:</strong>
         * <p>AKI***LE</p>
         */
        @NameInMap("CloudAccessKeyIdDigest")
        public String cloudAccessKeyIdDigest;

        /**
         * <p>The desensitized display value of the third-party cloud AccessKey Secret.</p>
         * 
         * <strong>example:</strong>
         * <p>wJa***EY</p>
         */
        @NameInMap("CloudAccessSecretDigest")
        public String cloudAccessSecretDigest;

        /**
         * <p>The identifier of the third-party cloud vendor specified when the access record was created.</p>
         * 
         * <strong>example:</strong>
         * <p>aws</p>
         */
        @NameInMap("CloudType")
        public String cloudType;

        /**
         * <p>The identifier of the third-party cloud user corresponding to this access record.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("CloudUserId")
        public String cloudUserId;

        /**
         * <p>The region ID of the Alibaba Cloud KMS master key used when the access record was created.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("KmsKeyRegion")
        public String kmsKeyRegion;

        /**
         * <p>The desensitized value of the Alibaba Cloud KMS master key ID used when the access record was created.</p>
         * 
         * <strong>example:</strong>
         * <p>d20***fe930</p>
         */
        @NameInMap("KmsMainKeyId")
        public String kmsMainKeyId;

        public static CreateUserCloudAccessResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateUserCloudAccessResponseBodyData self = new CreateUserCloudAccessResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateUserCloudAccessResponseBodyData setCloudAccessDesc(String cloudAccessDesc) {
            this.cloudAccessDesc = cloudAccessDesc;
            return this;
        }
        public String getCloudAccessDesc() {
            return this.cloudAccessDesc;
        }

        public CreateUserCloudAccessResponseBodyData setCloudAccessId(String cloudAccessId) {
            this.cloudAccessId = cloudAccessId;
            return this;
        }
        public String getCloudAccessId() {
            return this.cloudAccessId;
        }

        public CreateUserCloudAccessResponseBodyData setCloudAccessKeyIdDigest(String cloudAccessKeyIdDigest) {
            this.cloudAccessKeyIdDigest = cloudAccessKeyIdDigest;
            return this;
        }
        public String getCloudAccessKeyIdDigest() {
            return this.cloudAccessKeyIdDigest;
        }

        public CreateUserCloudAccessResponseBodyData setCloudAccessSecretDigest(String cloudAccessSecretDigest) {
            this.cloudAccessSecretDigest = cloudAccessSecretDigest;
            return this;
        }
        public String getCloudAccessSecretDigest() {
            return this.cloudAccessSecretDigest;
        }

        public CreateUserCloudAccessResponseBodyData setCloudType(String cloudType) {
            this.cloudType = cloudType;
            return this;
        }
        public String getCloudType() {
            return this.cloudType;
        }

        public CreateUserCloudAccessResponseBodyData setCloudUserId(String cloudUserId) {
            this.cloudUserId = cloudUserId;
            return this;
        }
        public String getCloudUserId() {
            return this.cloudUserId;
        }

        public CreateUserCloudAccessResponseBodyData setKmsKeyRegion(String kmsKeyRegion) {
            this.kmsKeyRegion = kmsKeyRegion;
            return this;
        }
        public String getKmsKeyRegion() {
            return this.kmsKeyRegion;
        }

        public CreateUserCloudAccessResponseBodyData setKmsMainKeyId(String kmsMainKeyId) {
            this.kmsMainKeyId = kmsMainKeyId;
            return this;
        }
        public String getKmsMainKeyId() {
            return this.kmsMainKeyId;
        }

    }

}
