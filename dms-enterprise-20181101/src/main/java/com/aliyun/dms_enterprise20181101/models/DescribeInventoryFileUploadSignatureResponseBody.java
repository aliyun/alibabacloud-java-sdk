// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class DescribeInventoryFileUploadSignatureResponseBody extends TeaModel {
    /**
     * <p>The OSS direct upload signature information.</p>
     */
    @NameInMap("Data")
    public DescribeInventoryFileUploadSignatureResponseBodyData data;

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
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeInventoryFileUploadSignatureResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeInventoryFileUploadSignatureResponseBody self = new DescribeInventoryFileUploadSignatureResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeInventoryFileUploadSignatureResponseBody setData(DescribeInventoryFileUploadSignatureResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeInventoryFileUploadSignatureResponseBodyData getData() {
        return this.data;
    }

    public DescribeInventoryFileUploadSignatureResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public DescribeInventoryFileUploadSignatureResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public DescribeInventoryFileUploadSignatureResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeInventoryFileUploadSignatureResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeInventoryFileUploadSignatureResponseBodyData extends TeaModel {
        /**
         * <p>The maximum file size allowed for uploads.</p>
         * 
         * <strong>example:</strong>
         * <p>209715200</p>
         */
        @NameInMap("MaxFileSizeBytes")
        public Long maxFileSizeBytes;

        /**
         * <p>The parameter set that specifies the derived key.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJleHBpcmFxxx</p>
         */
        @NameInMap("OssCredential")
        public String ossCredential;

        /**
         * <p>The time of the request in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>20260617T093434Z</p>
         */
        @NameInMap("OssDate")
        public String ossDate;

        /**
         * <p>The STS token used to upload files to OSS. The token is valid for 1 hour.</p>
         * 
         * <strong>example:</strong>
         * <p>CAIS5QJ1q6Ft5xxx</p>
         */
        @NameInMap("OssSecurityToken")
        public String ossSecurityToken;

        /**
         * <p>The description information used for signature authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>6475cdb70e1a5xxx</p>
         */
        @NameInMap("OssSignature")
        public String ossSignature;

        /**
         * <p>The signature version and algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS4-HMAC-SHA256</p>
         */
        @NameInMap("OssSignatureVersion")
        public String ossSignatureVersion;

        /**
         * <p>The policy content.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJleHBpcxxx</p>
         */
        @NameInMap("Policy")
        public String policy;

        /**
         * <p>The path for file uploads.</p>
         * 
         * <strong>example:</strong>
         * <p>metaagent_inventory/xxx</p>
         */
        @NameInMap("UploadDir")
        public String uploadDir;

        /**
         * <p>The destination address for file uploads.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://dms-metaagentxxx">https://dms-metaagentxxx</a></p>
         */
        @NameInMap("UploadHost")
        public String uploadHost;

        public static DescribeInventoryFileUploadSignatureResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeInventoryFileUploadSignatureResponseBodyData self = new DescribeInventoryFileUploadSignatureResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setMaxFileSizeBytes(Long maxFileSizeBytes) {
            this.maxFileSizeBytes = maxFileSizeBytes;
            return this;
        }
        public Long getMaxFileSizeBytes() {
            return this.maxFileSizeBytes;
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setOssCredential(String ossCredential) {
            this.ossCredential = ossCredential;
            return this;
        }
        public String getOssCredential() {
            return this.ossCredential;
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setOssDate(String ossDate) {
            this.ossDate = ossDate;
            return this;
        }
        public String getOssDate() {
            return this.ossDate;
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setOssSecurityToken(String ossSecurityToken) {
            this.ossSecurityToken = ossSecurityToken;
            return this;
        }
        public String getOssSecurityToken() {
            return this.ossSecurityToken;
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setOssSignature(String ossSignature) {
            this.ossSignature = ossSignature;
            return this;
        }
        public String getOssSignature() {
            return this.ossSignature;
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setOssSignatureVersion(String ossSignatureVersion) {
            this.ossSignatureVersion = ossSignatureVersion;
            return this;
        }
        public String getOssSignatureVersion() {
            return this.ossSignatureVersion;
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setUploadDir(String uploadDir) {
            this.uploadDir = uploadDir;
            return this;
        }
        public String getUploadDir() {
            return this.uploadDir;
        }

        public DescribeInventoryFileUploadSignatureResponseBodyData setUploadHost(String uploadHost) {
            this.uploadHost = uploadHost;
            return this;
        }
        public String getUploadHost() {
            return this.uploadHost;
        }

    }

}
