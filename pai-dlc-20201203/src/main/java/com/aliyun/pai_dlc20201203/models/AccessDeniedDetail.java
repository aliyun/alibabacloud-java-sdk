// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class AccessDeniedDetail extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>paidlc:GetPaiDashboard</p>
     */
    @NameInMap("AuthAction")
    public String authAction;

    /**
     * <strong>example:</strong>
     * <p>201432896739125508</p>
     */
    @NameInMap("AuthPrincipalDisplayName")
    public String authPrincipalDisplayName;

    /**
     * <strong>example:</strong>
     * <p>1204093482560110</p>
     */
    @NameInMap("AuthPrincipalOwnerId")
    public String authPrincipalOwnerId;

    /**
     * <strong>example:</strong>
     * <p>SubUser</p>
     */
    @NameInMap("AuthPrincipalType")
    public String authPrincipalType;

    /**
     * <strong>example:</strong>
     * <p>AQIBIAAA</p>
     */
    @NameInMap("EncodedDiagnosticMessage")
    public String encodedDiagnosticMessage;

    /**
     * <strong>example:</strong>
     * <p>ImplicitDeny</p>
     */
    @NameInMap("NoPermissionType")
    public String noPermissionType;

    /**
     * <strong>example:</strong>
     * <p>AccountLevelIdentityBasedPolicy</p>
     */
    @NameInMap("PolicyType")
    public String policyType;

    public static AccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
        AccessDeniedDetail self = new AccessDeniedDetail();
        return TeaModel.build(map, self);
    }

    public AccessDeniedDetail setAuthAction(String authAction) {
        this.authAction = authAction;
        return this;
    }
    public String getAuthAction() {
        return this.authAction;
    }

    public AccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
        this.authPrincipalDisplayName = authPrincipalDisplayName;
        return this;
    }
    public String getAuthPrincipalDisplayName() {
        return this.authPrincipalDisplayName;
    }

    public AccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
        this.authPrincipalOwnerId = authPrincipalOwnerId;
        return this;
    }
    public String getAuthPrincipalOwnerId() {
        return this.authPrincipalOwnerId;
    }

    public AccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
        this.authPrincipalType = authPrincipalType;
        return this;
    }
    public String getAuthPrincipalType() {
        return this.authPrincipalType;
    }

    public AccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
        this.encodedDiagnosticMessage = encodedDiagnosticMessage;
        return this;
    }
    public String getEncodedDiagnosticMessage() {
        return this.encodedDiagnosticMessage;
    }

    public AccessDeniedDetail setNoPermissionType(String noPermissionType) {
        this.noPermissionType = noPermissionType;
        return this;
    }
    public String getNoPermissionType() {
        return this.noPermissionType;
    }

    public AccessDeniedDetail setPolicyType(String policyType) {
        this.policyType = policyType;
        return this;
    }
    public String getPolicyType() {
        return this.policyType;
    }

}
