// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAklessTmpIdentityForPartnerResponseBody extends TeaModel {
    /**
     * <p>The business response data. If the call is successful, it contains the temporary credentials for the selected zero-trust role.</p>
     */
    @NameInMap("Data")
    public GetAklessTmpIdentityForPartnerResponseBodyData data;

    /**
     * <p>The business error code. If the call fails, you can use this code along with the Code in the gateway response to identify the cause of the failure.</p>
     * 
     * <strong>example:</strong>
     * <p>Param.Validation.Error</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The business error message. If the call fails, you can troubleshoot the issue by using this message along with the Message and request ID in the gateway response.</p>
     * 
     * <strong>example:</strong>
     * <p>Parameter %s%s</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <p>The ID of the request. Provide this value for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01234567-89AB-CDEF-0123-456789ABCDEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the business call is successful. A value of true indicates that you can read Data.Credentials. A value of false indicates that credential retrieval failed.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetAklessTmpIdentityForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAklessTmpIdentityForPartnerResponseBody self = new GetAklessTmpIdentityForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAklessTmpIdentityForPartnerResponseBody setData(GetAklessTmpIdentityForPartnerResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAklessTmpIdentityForPartnerResponseBodyData getData() {
        return this.data;
    }

    public GetAklessTmpIdentityForPartnerResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAklessTmpIdentityForPartnerResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAklessTmpIdentityForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAklessTmpIdentityForPartnerResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetAklessTmpIdentityForPartnerResponseBodyDataCredentials extends TeaModel {
        /**
         * <p>The ciphertext of the temporary AccessKey ID. Decode it by using standard Base64, take the first 16 bytes as the initialization vector, and decrypt the remaining bytes by using AES/CBC/PKCS5Padding.</p>
         * 
         * <strong>example:</strong>
         * <p>AQEBAQEBAQEBAQEBAQEBATGaJNzEdbS0zT+Sgseto+jKej8wWgHwzjOczWVj8AGR</p>
         */
        @NameInMap("EncryptedAccessKeyId")
        public String encryptedAccessKeyId;

        /**
         * <p>The ciphertext of the temporary AccessKey secret. Decode it by using standard Base64, take the first 16 bytes as the initialization vector, and decrypt the remaining bytes by using AES/CBC/PKCS5Padding.</p>
         * 
         * <strong>example:</strong>
         * <p>AgICAgICAgICAgICAgICAs+sp9yHakZDA+poFujaJexJbkzXm6PqZwKvcU02cIpA</p>
         */
        @NameInMap("EncryptedAccessKeySecret")
        public String encryptedAccessKeySecret;

        /**
         * <p>The ciphertext of the temporary security token. Decode it by using standard Base64, take the first 16 bytes as the initialization vector, and decrypt the remaining bytes by using AES/CBC/PKCS5Padding.</p>
         * 
         * <strong>example:</strong>
         * <p>AwMDAwMDAwMDAwMDAwMDAzRAieKgJULKm3/u+5GoCPQvvekE5/6+8sjz+1FNHYzA</p>
         */
        @NameInMap("EncryptedSecurityToken")
        public String encryptedSecurityToken;

        public static GetAklessTmpIdentityForPartnerResponseBodyDataCredentials build(java.util.Map<String, ?> map) throws Exception {
            GetAklessTmpIdentityForPartnerResponseBodyDataCredentials self = new GetAklessTmpIdentityForPartnerResponseBodyDataCredentials();
            return TeaModel.build(map, self);
        }

        public GetAklessTmpIdentityForPartnerResponseBodyDataCredentials setEncryptedAccessKeyId(String encryptedAccessKeyId) {
            this.encryptedAccessKeyId = encryptedAccessKeyId;
            return this;
        }
        public String getEncryptedAccessKeyId() {
            return this.encryptedAccessKeyId;
        }

        public GetAklessTmpIdentityForPartnerResponseBodyDataCredentials setEncryptedAccessKeySecret(String encryptedAccessKeySecret) {
            this.encryptedAccessKeySecret = encryptedAccessKeySecret;
            return this;
        }
        public String getEncryptedAccessKeySecret() {
            return this.encryptedAccessKeySecret;
        }

        public GetAklessTmpIdentityForPartnerResponseBodyDataCredentials setEncryptedSecurityToken(String encryptedSecurityToken) {
            this.encryptedSecurityToken = encryptedSecurityToken;
            return this;
        }
        public String getEncryptedSecurityToken() {
            return this.encryptedSecurityToken;
        }

    }

    public static class GetAklessTmpIdentityForPartnerResponseBodyData extends TeaModel {
        /**
         * <p>The ciphertext strings of the three temporary credentials returned in the same call. Decrypt them separately and use them as a set.</p>
         */
        @NameInMap("Credentials")
        public GetAklessTmpIdentityForPartnerResponseBodyDataCredentials credentials;

        public static GetAklessTmpIdentityForPartnerResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAklessTmpIdentityForPartnerResponseBodyData self = new GetAklessTmpIdentityForPartnerResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAklessTmpIdentityForPartnerResponseBodyData setCredentials(GetAklessTmpIdentityForPartnerResponseBodyDataCredentials credentials) {
            this.credentials = credentials;
            return this;
        }
        public GetAklessTmpIdentityForPartnerResponseBodyDataCredentials getCredentials() {
            return this.credentials;
        }

    }

}
