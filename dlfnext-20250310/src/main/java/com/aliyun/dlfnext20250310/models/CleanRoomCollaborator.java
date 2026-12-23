// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomCollaborator extends TeaModel {
    /**
     * <p>参与方在 Clean Room 中的唯一别名，同时作为分析 SQL 中引用资产的数据库前缀（&lt;参与方别名&gt;.&lt;资产别名&gt;）。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_a</p>
     */
    @NameInMap("alias")
    public String alias;

    /**
     * <p>参与方记录创建时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>邀请或添加该参与方的调用方主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("createdBy")
    public String createdBy;

    /**
     * <p>参与方角色，取值：CREATOR（创建者）、COLLABORATOR（协作方）。</p>
     * 
     * <strong>example:</strong>
     * <p>COLLABORATOR</p>
     */
    @NameInMap("role")
    public String role;

    /**
     * <p>参与方当前加入状态，取值：INVITED（已邀请待加入）、JOINED（已加入）。</p>
     * 
     * <strong>example:</strong>
     * <p>JOINED</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>参与方所属阿里云主账号 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public Long tenantId;

    /**
     * <p>参与方状态最近一次更新时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735693200000</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    /**
     * <p>最近一次更新该参与方记录的调用方主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::9876543210987654:root</p>
     */
    @NameInMap("updatedBy")
    public String updatedBy;

    public static CleanRoomCollaborator build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomCollaborator self = new CleanRoomCollaborator();
        return TeaModel.build(map, self);
    }

    public CleanRoomCollaborator setAlias(String alias) {
        this.alias = alias;
        return this;
    }
    public String getAlias() {
        return this.alias;
    }

    public CleanRoomCollaborator setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CleanRoomCollaborator setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    public String getCreatedBy() {
        return this.createdBy;
    }

    public CleanRoomCollaborator setRole(String role) {
        this.role = role;
        return this;
    }
    public String getRole() {
        return this.role;
    }

    public CleanRoomCollaborator setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CleanRoomCollaborator setTenantId(Long tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public Long getTenantId() {
        return this.tenantId;
    }

    public CleanRoomCollaborator setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public CleanRoomCollaborator setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }
    public String getUpdatedBy() {
        return this.updatedBy;
    }

}
