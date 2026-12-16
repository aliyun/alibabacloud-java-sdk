// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class CreateOssUploadResponseBody extends TeaModel {
    /**
     * <p>The name of the OSS object.</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p><strong>The OSS presigned GET URL.</strong> It is valid for 24 hours and uses the public endpoint. If signature generation fails, null is returned, which does not affect direct upload using the credentials.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://yike-shared-pre-2.oss-cn-shanghai.aliyuncs.com/yike-v1/ge2tqn-o5zv6m/2026/11/18/13/upload/media/hkyo9v003.mp4?Expires=1795095160&OSSAccessKeyId=STS.Nxxxxxxxxxxxxxxxxxxxxxxxx&Signature=xxxxxxxxxxx%3D">https://yike-shared-pre-2.oss-cn-shanghai.aliyuncs.com/yike-v1/ge2tqn-o5zv6m/2026/11/18/13/upload/media/hkyo9v003.mp4?Expires=1795095160&amp;OSSAccessKeyId=STS.Nxxxxxxxxxxxxxxxxxxxxxxxx&amp;Signature=xxxxxxxxxxx%3D</a></p>
     */
    @NameInMap("OssUrl")
    public String ossUrl;

    /**
     * <p><strong>The request ID.</strong></p>
     * 
     * <strong>example:</strong>
     * <p>F99F2AE5-***-BBD18F101455</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The upload credentials. Some fields may be empty depending on the CredentialType.</p>
     */
    @NameInMap("UploadCredentials")
    public CreateOssUploadResponseBodyUploadCredentials uploadCredentials;

    public static CreateOssUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateOssUploadResponseBody self = new CreateOssUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateOssUploadResponseBody setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public CreateOssUploadResponseBody setOssUrl(String ossUrl) {
        this.ossUrl = ossUrl;
        return this;
    }
    public String getOssUrl() {
        return this.ossUrl;
    }

    public CreateOssUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateOssUploadResponseBody setUploadCredentials(CreateOssUploadResponseBodyUploadCredentials uploadCredentials) {
        this.uploadCredentials = uploadCredentials;
        return this;
    }
    public CreateOssUploadResponseBodyUploadCredentials getUploadCredentials() {
        return this.uploadCredentials;
    }

    public static class CreateOssUploadResponseBodyUploadCredentials extends TeaModel {
        /**
         * <p>The Security Token Service (STS) temporary AccessKey ID.</p>
         * 
         * <strong>example:</strong>
         * <p>STS.Nxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        @NameInMap("AccessKeyId")
        public String accessKeyId;

        /**
         * <p>The STS temporary AccessKey secret.</p>
         * 
         * <strong>example:</strong>
         * <p>KZo1********</p>
         */
        @NameInMap("AccessKeySecret")
        public String accessKeySecret;

        /**
         * <p>The name of the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>yike-shared-cn-shanghai-1</p>
         */
        @NameInMap("Bucket")
        public String bucket;

        /**
         * <p>The expiration time of the credentials. The time is in UTC and follows the ISO 8601 standard. The actual return value prevails.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-20T01:32:40Z</p>
         */
        @NameInMap("Expiration")
        public String expiration;

        /**
         * <p>The PostObject policy, which is Base64-encoded. This field is returned when CredentialType is set to POST_POLICY.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJleHBpcmF0aW9uIjoiMjAxMy0xMi0wMVQxMjowMDowMFoiLCJjb25kaXRpb25zIjpbWyJjb250ZW50LWxlbmd0aC1yYW5nZSIsIDAsIDEwNDg1NzYwXSx7ImJ1Y2tldCI6ImFoYWhhIn0sIHsiQSI6ICJhIn0seyJrZXkiOiAiQUJDIn1dfQ==</p>
         */
        @NameInMap("Policy")
        public String policy;

        /**
         * <p>The AccessKey ID used for the signature. This field is returned when CredentialType is set to POST_POLICY.</p>
         * 
         * <strong>example:</strong>
         * <p>44CF9590006BF252****</p>
         */
        @NameInMap("PostAccessKeyId")
        public String postAccessKeyId;

        /**
         * <p>The target endpoint for the POST request. This field is returned when CredentialType is set to POST_POLICY.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://examplebucket.oss-cn-hangzhou.aliyuncs.com">https://examplebucket.oss-cn-hangzhou.aliyuncs.com</a></p>
         */
        @NameInMap("PostEndpoint")
        public String postEndpoint;

        /**
         * <p>The OSS region, such as cn-shanghai.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The STS security token.</p>
         * 
         * <strong>example:</strong>
         * <p>CAIS********</p>
         */
        @NameInMap("SecurityToken")
        public String securityToken;

        /**
         * <p>The PostObject signature. This field is returned when CredentialType is set to POST_POLICY.</p>
         * 
         * <strong>example:</strong>
         * <p>kZoYNv66bsmc10+dcGKw5x2P****</p>
         */
        @NameInMap("Signature")
        public String signature;

        /**
         * <p>The presigned PUT URL. This field is returned when CredentialType is set to PRESIGNED_URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://exampleobject.oss-cn-hangzhou.aliyuncs.com/exampleobject.txt?x-oss-date=20241112T083238Z&x-oss-expires=3599&x-oss-signature-version=OSS4-HMAC-SHA256&x-oss-credential=LTAI****************%2F20241112%2Fcn-hangzhou%2Foss%2Faliyun_v4_request&x-oss-signature=ed5a">https://exampleobject.oss-cn-hangzhou.aliyuncs.com/exampleobject.txt?x-oss-date=20241112T083238Z&amp;x-oss-expires=3599&amp;x-oss-signature-version=OSS4-HMAC-SHA256&amp;x-oss-credential=LTAI****************%2F20241112%2Fcn-hangzhou%2Foss%2Faliyun_v4_request&amp;x-oss-signature=ed5a</a>******************************************************</p>
         */
        @NameInMap("SignedUrl")
        public String signedUrl;

        public static CreateOssUploadResponseBodyUploadCredentials build(java.util.Map<String, ?> map) throws Exception {
            CreateOssUploadResponseBodyUploadCredentials self = new CreateOssUploadResponseBodyUploadCredentials();
            return TeaModel.build(map, self);
        }

        public CreateOssUploadResponseBodyUploadCredentials setAccessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
            return this;
        }
        public String getAccessKeyId() {
            return this.accessKeyId;
        }

        public CreateOssUploadResponseBodyUploadCredentials setAccessKeySecret(String accessKeySecret) {
            this.accessKeySecret = accessKeySecret;
            return this;
        }
        public String getAccessKeySecret() {
            return this.accessKeySecret;
        }

        public CreateOssUploadResponseBodyUploadCredentials setBucket(String bucket) {
            this.bucket = bucket;
            return this;
        }
        public String getBucket() {
            return this.bucket;
        }

        public CreateOssUploadResponseBodyUploadCredentials setExpiration(String expiration) {
            this.expiration = expiration;
            return this;
        }
        public String getExpiration() {
            return this.expiration;
        }

        public CreateOssUploadResponseBodyUploadCredentials setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

        public CreateOssUploadResponseBodyUploadCredentials setPostAccessKeyId(String postAccessKeyId) {
            this.postAccessKeyId = postAccessKeyId;
            return this;
        }
        public String getPostAccessKeyId() {
            return this.postAccessKeyId;
        }

        public CreateOssUploadResponseBodyUploadCredentials setPostEndpoint(String postEndpoint) {
            this.postEndpoint = postEndpoint;
            return this;
        }
        public String getPostEndpoint() {
            return this.postEndpoint;
        }

        public CreateOssUploadResponseBodyUploadCredentials setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public CreateOssUploadResponseBodyUploadCredentials setSecurityToken(String securityToken) {
            this.securityToken = securityToken;
            return this;
        }
        public String getSecurityToken() {
            return this.securityToken;
        }

        public CreateOssUploadResponseBodyUploadCredentials setSignature(String signature) {
            this.signature = signature;
            return this;
        }
        public String getSignature() {
            return this.signature;
        }

        public CreateOssUploadResponseBodyUploadCredentials setSignedUrl(String signedUrl) {
            this.signedUrl = signedUrl;
            return this;
        }
        public String getSignedUrl() {
            return this.signedUrl;
        }

    }

}
