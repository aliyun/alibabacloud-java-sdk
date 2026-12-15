// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomCollaborator extends TeaModel {
    /**
     * <p>The unique alias of the participant in the Clean Room, which also serves as the database prefix for referencing assets in analytical SQL statements (<participant alias>.<asset alias>).</p>
     * 
     * <strong>example:</strong>
     * <p>partner_a</p>
     */
    @NameInMap("alias")
    public String alias;

    /**
     * <p>The time when the participant record was created. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>The ARN of the caller principal that invited or added the participant.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("createdBy")
    public String createdBy;

    /**
     * <p>The role of the participant. Valid values:</p>
     * <ul>
     * <li>CREATOR: The creator.</li>
     * <li>COLLABORATOR: The collaborator.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>COLLABORATOR</p>
     */
    @NameInMap("role")
    public String role;

    /**
     * <p>The current join status of the participant. Valid values:</p>
     * <ul>
     * <li>INVITED: The participant is invited and pending to join.</li>
     * <li>JOINED: The participant has joined.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>JOINED</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The ID of the Alibaba Cloud account to which the participant belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public Long tenantId;

    /**
     * <p>The time when the participant status was last updated. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1735693200000</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    /**
     * <p>The ARN of the caller principal that last updated the participant record.</p>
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
