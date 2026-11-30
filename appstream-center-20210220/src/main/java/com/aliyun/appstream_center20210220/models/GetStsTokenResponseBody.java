// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210220.models;

import com.aliyun.tea.*;

public class GetStsTokenResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CCF92035-6231-5ABB-930E-1E003C32****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The details of the temporary identity credential.</p>
     */
    @NameInMap("StsTokenModel")
    public GetStsTokenResponseBodyStsTokenModel stsTokenModel;

    public static GetStsTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStsTokenResponseBody self = new GetStsTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStsTokenResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetStsTokenResponseBody setStsTokenModel(GetStsTokenResponseBodyStsTokenModel stsTokenModel) {
        this.stsTokenModel = stsTokenModel;
        return this;
    }
    public GetStsTokenResponseBodyStsTokenModel getStsTokenModel() {
        return this.stsTokenModel;
    }

    public static class GetStsTokenResponseBodyStsTokenModel extends TeaModel {
        /**
         * <p>The end user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>The logon token.</p>
         * 
         * <strong>example:</strong>
         * <p>v185fdd7f6d39fa7861981639366085772e150a390a5bb7b43c4e62440d94fc392b945770e1596cebe90085ce0af4d****</p>
         */
        @NameInMap("LoginToken")
        public String loginToken;

        /**
         * <p>The region where the user profile is stored.</p>
         * 
         * <strong>example:</strong>
         * <p>cn_hangzhou</p>
         */
        @NameInMap("ProfileRegion")
        public String profileRegion;

        /**
         * <p>The logon session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>be4be09e-cd00-4b4c-add7-11b4d8****</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>The temporary identity credential.</p>
         * 
         * <strong>example:</strong>
         * <p>sts****</p>
         */
        @NameInMap("StsToken")
        public String stsToken;

        /**
         * <p>The tenant ID (Alibaba Cloud account UID).</p>
         * 
         * <strong>example:</strong>
         * <p>105552640689****</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetStsTokenResponseBodyStsTokenModel build(java.util.Map<String, ?> map) throws Exception {
            GetStsTokenResponseBodyStsTokenModel self = new GetStsTokenResponseBodyStsTokenModel();
            return TeaModel.build(map, self);
        }

        public GetStsTokenResponseBodyStsTokenModel setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public GetStsTokenResponseBodyStsTokenModel setLoginToken(String loginToken) {
            this.loginToken = loginToken;
            return this;
        }
        public String getLoginToken() {
            return this.loginToken;
        }

        public GetStsTokenResponseBodyStsTokenModel setProfileRegion(String profileRegion) {
            this.profileRegion = profileRegion;
            return this;
        }
        public String getProfileRegion() {
            return this.profileRegion;
        }

        public GetStsTokenResponseBodyStsTokenModel setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetStsTokenResponseBodyStsTokenModel setStsToken(String stsToken) {
            this.stsToken = stsToken;
            return this;
        }
        public String getStsToken() {
            return this.stsToken;
        }

        public GetStsTokenResponseBodyStsTokenModel setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

}
