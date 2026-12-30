// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class GetSubtitleUploadCredentialResponseBody extends TeaModel {
    /**
     * <p>The return code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The business data.</p>
     */
    @NameInMap("Data")
    public GetSubtitleUploadCredentialResponseBodyData data;

    /**
     * <p>The return message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9F80A58B-DFBA-55A1-B9D2-819B32904127</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetSubtitleUploadCredentialResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSubtitleUploadCredentialResponseBody self = new GetSubtitleUploadCredentialResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSubtitleUploadCredentialResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetSubtitleUploadCredentialResponseBody setData(GetSubtitleUploadCredentialResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetSubtitleUploadCredentialResponseBodyData getData() {
        return this.data;
    }

    public GetSubtitleUploadCredentialResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetSubtitleUploadCredentialResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSubtitleUploadCredentialResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetSubtitleUploadCredentialResponseBodyData extends TeaModel {
        /**
         * <p>The folder.</p>
         */
        @NameInMap("Dir")
        public String dir;

        /**
         * <p>The expiration time in UNIX seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1798561480</p>
         */
        @NameInMap("ExpireTime")
        public Long expireTime;

        /**
         * <p>The upload endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://gtm-translate-service-prod.oss-cn-zhangjiakou.aliyuncs.com">https://gtm-translate-service-prod.oss-cn-zhangjiakou.aliyuncs.com</a></p>
         */
        @NameInMap("Host")
        public String host;

        /**
         * <p>The object key used for uploading.</p>
         */
        @NameInMap("ObjectKey")
        public String objectKey;

        /**
         * <p>The credential scope.</p>
         * 
         * <strong>example:</strong>
         * <p>STS.jpiobVqGjSgca3as8LMSQspco/20261229/cn-zhangjiakou/oss/aliyun_v4_request</p>
         */
        @NameInMap("OssCredential")
        public String ossCredential;

        /**
         * <p>The signature time.</p>
         * 
         * <strong>example:</strong>
         * <p>20261229T160940Z</p>
         */
        @NameInMap("OssDate")
        public String ossDate;

        /**
         * <p>The signature version.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS4-HMAC-SHA256</p>
         */
        @NameInMap("OssSignatureVersion")
        public String ossSignatureVersion;

        /**
         * <p>The upload policy.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJleHBpcmF0aW9uIjoiMjAyNi0xMi0yOVQxNjoyNDo0MC43MzRaIiwiY29uZGl0aW9ucyI6W3siYnVja2V0IjoiZ3RtLXRyYW5zbGF0ZS1zZXJ2aWNlLXByb2QifSx7Ingtb3NzLXNpZ25hdHVyZS12ZXJzaW9uIjoiT1NTNC1ITUFDLVNIQTI1NiJ9LHsieC1vc3MtY3JlZGVudGlhbCI6IlNUUy5qcGlvYlZxR2pTZ2NhM2FzOExNU1FzcGNvLzIwMjYxMjI5L2NuLXpoYW5namlha291L29zcy9hbGl5dW5fdjRfcmVxdWVzdCJ9LHsieC1vc3MtZGF0ZSI6IjIwMjYxMjI5VDE2MDk0MFoifSx7Ingtb3NzLXNlY3VyaXR5LXRva2VuIjoiQ0FJUzRBSjFxNkZ0NUIyeWZTaklpN1BjSk5qaW5KaEw1S1dJWXhYUWx6Z1pRZHg5bkxYSWpUejJJSGhNZjNGdEF1d2Z0L1UwbVdGVzdmb1NscnA2U0p0SVhsZUNadEY5NG94TjloMmdiNGZiNHpaa05uWEExTS9MSTNPYUxqS205dTJ3Q3J5TFliR3dVL09wYkUrKzVVMFg2TERtZERLa2NrVzRPSm1TOC9CT1pjZ1dXUS9LQmxndlJxMGhSRzFZcGRRZEtHSGFPTnUwTHhmdW1SQ3dOa2R6dlJkbWdtNE5nc2JXZ08va3MwT0MxQUNubXJkTS9kdXBlc0wwTVBNQlpza3ZENDJIdThWdGJiZkUzU0pxN0J4SHlieDdscVFzKzAyYzVvbkdXd1FLdjB6ZllyR0pvNE0wY0Y5akxxY21IdXRZdHZINmp2bHhwdUdXakludDFSZEdNS1JIWGo3WUFaeTYzZERZQ0hSdG0yZWN0MTJSMFIzdXBUUHZYdkdkMjJ0TUNmbnJLSnJJOTRkdkFHdlJHTTRSTzlETHE1NVdHZUZicnoycFAweXZ1ay9Zbi9TN0FTdUdFL1FFU1RhaFBUdjd0UVJjRHZzV0N5V01YOEVnQWZhK0dzZHVHb0FCckFQU21uNmM2Uzk3TlU4N3NVT0ZyVkUxYWxjZGpOdUhZQXAxUlpQeWg2YU11QnViaGlrQ0JFQVhFZndMakw2U0RLMXE4ZkZxSmx5VjVFOU5tV0RaY09ZVGZCMVhQNWZqcFdUNWVjRjkrZktva21JdFZGQlRvK2NZS0xBVHZ6ZTdpMEhNbkhwa0JIT2RxcUp5M3BqbW1Kd3RmOU4zdzZHMkJobUlocEZZZXRjZ0FBPT0ifSxbImNvbnRlbnQtbGVuZ3RoLXJhbmdlIiwxLDIwOTcxNTJdLFsiZXEiLCIkc3VjY2Vzc19hY3Rpb25fc3RhdHVzIiwiMjAwIl0sWyJlcSIsIiRrZXkiLCJ2aWRlby10cmFuc2xhdGUvY3VzdG9tLXN1YnRpdGxlLzY4NjQ1L3VwbG9hZC9zdWJ0aXRsZS5zcnQi****</p>
         */
        @NameInMap("Policy")
        public String policy;

        /**
         * <p>The security token.</p>
         * 
         * <strong>example:</strong>
         * <p>CAIS4AJ1q6Ft5B2yfSjIi7PcJNjinJhL5KWIYxXQlzgZQdx9nLXIjTz2IHhMf3FtAuwft/U0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb4zZkNnXA1M/LI3OaLjKm9u2wCryLYbGwU/OpbE++5U0X6LDmdDKkckW4OJmS8/BOZcgWWQ/KBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO/ks0OC1ACnmrdM/dupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs+02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnrKJrI94dvAGvRGM4RO9DLq55WGeFbrz2pP0yvuk/Yn/S7ASuGE/QESTahPTv7tQRcDvsWCyWMX8EgAfa+GsduGoABrAPSmn6c6S97NU87sUOFrVE1alcdjNuHYAp1RZPyh6aMuBubhikCBEAXEfwLjL6SDK1q8fFqJlyV5E9NmWDZcOYTfB1XP5fjpWT5ecF9+fKokmItVFBTo+cYKLATvze7i0HMnHpkBHOdqqJy3pjmmJwtf9N3w6G2BhmIhpFYetcg****</p>
         */
        @NameInMap("SecurityToken")
        public String securityToken;

        /**
         * <p>The signature.</p>
         * 
         * <strong>example:</strong>
         * <p>4f43116fdd823b46f3f9972d2c448f87bbb61f8ed186897aaf737af38df4****</p>
         */
        @NameInMap("Signature")
        public String signature;

        public static GetSubtitleUploadCredentialResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetSubtitleUploadCredentialResponseBodyData self = new GetSubtitleUploadCredentialResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetSubtitleUploadCredentialResponseBodyData setDir(String dir) {
            this.dir = dir;
            return this;
        }
        public String getDir() {
            return this.dir;
        }

        public GetSubtitleUploadCredentialResponseBodyData setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public Long getExpireTime() {
            return this.expireTime;
        }

        public GetSubtitleUploadCredentialResponseBodyData setHost(String host) {
            this.host = host;
            return this;
        }
        public String getHost() {
            return this.host;
        }

        public GetSubtitleUploadCredentialResponseBodyData setObjectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }
        public String getObjectKey() {
            return this.objectKey;
        }

        public GetSubtitleUploadCredentialResponseBodyData setOssCredential(String ossCredential) {
            this.ossCredential = ossCredential;
            return this;
        }
        public String getOssCredential() {
            return this.ossCredential;
        }

        public GetSubtitleUploadCredentialResponseBodyData setOssDate(String ossDate) {
            this.ossDate = ossDate;
            return this;
        }
        public String getOssDate() {
            return this.ossDate;
        }

        public GetSubtitleUploadCredentialResponseBodyData setOssSignatureVersion(String ossSignatureVersion) {
            this.ossSignatureVersion = ossSignatureVersion;
            return this;
        }
        public String getOssSignatureVersion() {
            return this.ossSignatureVersion;
        }

        public GetSubtitleUploadCredentialResponseBodyData setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

        public GetSubtitleUploadCredentialResponseBodyData setSecurityToken(String securityToken) {
            this.securityToken = securityToken;
            return this;
        }
        public String getSecurityToken() {
            return this.securityToken;
        }

        public GetSubtitleUploadCredentialResponseBodyData setSignature(String signature) {
            this.signature = signature;
            return this;
        }
        public String getSignature() {
            return this.signature;
        }

    }

}
