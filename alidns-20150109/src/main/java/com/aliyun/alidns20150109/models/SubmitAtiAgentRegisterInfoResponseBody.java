// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class SubmitAtiAgentRegisterInfoResponseBody extends TeaModel {
    /**
     * <p>The detailed information about the access denial. This field is returned only when RAM authentication fails.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The unique request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6856BCF6-11D6-4D7E-AC53-FD579933522B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The agent status. Valid values:</p>
     * <ul>
     * <li>Draft: The agent registration form is being filled out and has not been officially submitted. In the draft status, only modification and detail viewing operations are supported.</li>
     * <li>Private CA Pending Issuance: The agent registration has been officially submitted. Alibaba Cloud has completed the ACME DNS-01 pre-check and submitted the registration information and generated DNS records to CNNIC. The system is waiting for CNNIC to approve the application, issue the private CA, and complete the TL sealing.</li>
     * <li>DNS Pending Verification: CNNIC has approved the application, issued the private CA certificate, and completed the TL sealing, but the user&quot;s DNS records have not been verified. The system is waiting for the user to add the corresponding DNS records in the domain name resolution and complete the verification.</li>
     * <li>Active: All processes are completed. The private CA certificate has been issued, the TL has been sealed, and the DNS records have been verified. The agent is activated and can be discovered and trusted by the entire network.</li>
     * <li>Expired: The agent identity certificate has expired, and the user has not updated the certificate within the validity period.</li>
     * <li>Revoked: The agent certificate has been revoked, the DNS records have been cleared, and the agent cannot be discovered or trusted. This status cannot be reverted to Active.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Private CA Pending Issuance</p>
     */
    @NameInMap("Status")
    public Boolean status;

    public static SubmitAtiAgentRegisterInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitAtiAgentRegisterInfoResponseBody self = new SubmitAtiAgentRegisterInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitAtiAgentRegisterInfoResponseBody setAccessDeniedDetail(SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public SubmitAtiAgentRegisterInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitAtiAgentRegisterInfoResponseBody setStatus(Boolean status) {
        this.status = status;
        return this;
    }
    public Boolean getStatus() {
        return this.status;
    }

    public static class SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The unauthorized operation that was attempted.</p>
         * 
         * <strong>example:</strong>
         * <p>AddRspDomainServerHoldStatusForGateway</p>
         */
        @NameInMap("AuthAction")
        public String authAction;

        /**
         * <p>The display name of the authorized principal.</p>
         * 
         * <strong>example:</strong>
         * <p>2015555733387XXXX</p>
         */
        @NameInMap("AuthPrincipalDisplayName")
        public String authPrincipalDisplayName;

        /**
         * <p>The ID of the authorized principal owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10469733312XXX</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The identity type.</p>
         * 
         * <strong>example:</strong>
         * <p>SubUser</p>
         */
        @NameInMap("AuthPrincipalType")
        public String authPrincipalType;

        /**
         * <p>The encoded full diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>AQEAAAAAaNIARXXXXUQwNjE0LUQzN0XXXXVEQy1BQzExLTMzXXXXNTkxRjk1Ng==</p>
         */
        @NameInMap("EncodedDiagnosticMessage")
        public String encodedDiagnosticMessage;

        /**
         * <p>The cause of the authentication failure. Valid values:</p>
         * <ul>
         * <li>ExplicitDeny: Explicitly denied.</li>
         * <li>ImplicitDeny: Implicitly denied.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ImplicitDeny</p>
         */
        @NameInMap("NoPermissionType")
        public String noPermissionType;

        /**
         * <p>The policy type.</p>
         * 
         * <strong>example:</strong>
         * <p>DlpSend</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        public static SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail self = new SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public SubmitAtiAgentRegisterInfoResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

}
