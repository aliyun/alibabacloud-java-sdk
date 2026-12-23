// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetFileStorageCredentialWithEnvResponseBody extends TeaModel {
    /**
     * <p>The backend response code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The details of the backend exception.</p>
     * 
     * <strong>example:</strong>
     * <p>internal error</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>82E78D6B-AA8F-1FEF-8AA3-5C9DA2A79140</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The details of the temporary read and write authorization.</p>
     */
    @NameInMap("StorageCredential")
    public GetFileStorageCredentialWithEnvResponseBodyStorageCredential storageCredential;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetFileStorageCredentialWithEnvResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetFileStorageCredentialWithEnvResponseBody self = new GetFileStorageCredentialWithEnvResponseBody();
        return TeaModel.build(map, self);
    }

    public GetFileStorageCredentialWithEnvResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetFileStorageCredentialWithEnvResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetFileStorageCredentialWithEnvResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetFileStorageCredentialWithEnvResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetFileStorageCredentialWithEnvResponseBody setStorageCredential(GetFileStorageCredentialWithEnvResponseBodyStorageCredential storageCredential) {
        this.storageCredential = storageCredential;
        return this;
    }
    public GetFileStorageCredentialWithEnvResponseBodyStorageCredential getStorageCredential() {
        return this.storageCredential;
    }

    public GetFileStorageCredentialWithEnvResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetFileStorageCredentialWithEnvResponseBodyStorageCredential extends TeaModel {
        /**
         * <p>The temporary AccessKey ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sts.xxx</p>
         */
        @NameInMap("AccessId")
        public String accessId;

        /**
         * <p>The temporary AccessKey ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sts.xxx</p>
         */
        @NameInMap("AccessKey")
        public String accessKey;

        /**
         * <p>The bucket for file storage.</p>
         * 
         * <strong>example:</strong>
         * <p>dataphin</p>
         */
        @NameInMap("Bucket")
        public String bucket;

        /**
         * <p>The endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-shanghai.aliyuncs.com</p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p>The expiration time.</p>
         * 
         * <strong>example:</strong>
         * <p>17343434343434</p>
         */
        @NameInMap("Expiration")
        public Long expiration;

        /**
         * <p>The storage object.</p>
         * 
         * <strong>example:</strong>
         * <p>1023231111/abc</p>
         */
        @NameInMap("ObjectName")
        public String objectName;

        /**
         * <p>region</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The temporary security token.</p>
         * 
         * <strong>example:</strong>
         * <p>sts.token</p>
         */
        @NameInMap("SecurityToken")
        public String securityToken;

        /**
         * <p>The type of the storage cluster. Valid values: oss and ceph.</p>
         * 
         * <strong>example:</strong>
         * <p>oss</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        public static GetFileStorageCredentialWithEnvResponseBodyStorageCredential build(java.util.Map<String, ?> map) throws Exception {
            GetFileStorageCredentialWithEnvResponseBodyStorageCredential self = new GetFileStorageCredentialWithEnvResponseBodyStorageCredential();
            return TeaModel.build(map, self);
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setAccessId(String accessId) {
            this.accessId = accessId;
            return this;
        }
        public String getAccessId() {
            return this.accessId;
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setAccessKey(String accessKey) {
            this.accessKey = accessKey;
            return this;
        }
        public String getAccessKey() {
            return this.accessKey;
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setBucket(String bucket) {
            this.bucket = bucket;
            return this;
        }
        public String getBucket() {
            return this.bucket;
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setExpiration(Long expiration) {
            this.expiration = expiration;
            return this;
        }
        public Long getExpiration() {
            return this.expiration;
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setSecurityToken(String securityToken) {
            this.securityToken = securityToken;
            return this;
        }
        public String getSecurityToken() {
            return this.securityToken;
        }

        public GetFileStorageCredentialWithEnvResponseBodyStorageCredential setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

    }

}
