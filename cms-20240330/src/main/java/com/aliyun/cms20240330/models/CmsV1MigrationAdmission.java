// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CmsV1MigrationAdmission extends TeaModel {
    /**
     * <p>对当前目标主账号实时判断的新迁移资格；不替代 RAM、账号归属与 Workspace 校验。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("newMigrationAllowed")
    public Boolean newMigrationAllowed;

    /**
     * <p>规范化策略的摘要，不包含 UID 名单，也不是授权凭据。</p>
     * 
     * <strong>example:</strong>
     * <p>03ac8b5b92cb9c2675119d64c31d2520c069647aa9b88979df1bb115472c02b4</p>
     */
    @NameInMap("policyRevision")
    public String policyRevision;

    /**
     * <p>CMSV1_MIGRATION_NOT_ADMITTED 表示未放行；CMSV1_MIGRATION_POLICY_UNAVAILABLE 表示策略不可用。历史仍可查询。</p>
     * 
     * <strong>example:</strong>
     * <p>CMSV1_MIGRATION_NOT_ADMITTED</p>
     */
    @NameInMap("reason")
    public String reason;

    public static CmsV1MigrationAdmission build(java.util.Map<String, ?> map) throws Exception {
        CmsV1MigrationAdmission self = new CmsV1MigrationAdmission();
        return TeaModel.build(map, self);
    }

    public CmsV1MigrationAdmission setNewMigrationAllowed(Boolean newMigrationAllowed) {
        this.newMigrationAllowed = newMigrationAllowed;
        return this;
    }
    public Boolean getNewMigrationAllowed() {
        return this.newMigrationAllowed;
    }

    public CmsV1MigrationAdmission setPolicyRevision(String policyRevision) {
        this.policyRevision = policyRevision;
        return this;
    }
    public String getPolicyRevision() {
        return this.policyRevision;
    }

    public CmsV1MigrationAdmission setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

}
