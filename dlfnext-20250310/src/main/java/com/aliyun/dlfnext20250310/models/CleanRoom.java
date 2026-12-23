// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoom extends TeaModel {
    /**
     * <p>该 Clean Room 允许使用的计算运行时类型列表，创建后不可修改，当前支持 MANAGED_SANDBOX。</p>
     */
    @NameInMap("allowedRuntimes")
    public java.util.List<String> allowedRuntimes;

    /**
     * <p>当前调用方所属账号在该 Clean Room 中的参与方别名。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_a</p>
     */
    @NameInMap("callerAlias")
    public String callerAlias;

    /**
     * <p>当前调用方是否拥有该 Clean Room 的分析运行权限（EXECUTE_CLEAN_ROOM_TASK），仅 GetCleanRoom 和 UpdateCleanRoom 返回。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("callerCanExecute")
    public Boolean callerCanExecute;

    /**
     * <p>当前调用方是否拥有该 Clean Room 的管理权限（主账号或具备租户管理权限的调用方返回 true），仅 GetCleanRoom 和 UpdateCleanRoom 返回。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("callerCanManage")
    public Boolean callerCanManage;

    /**
     * <p>当前调用方所属账号在该 Clean Room 中的成员状态，取值：INVITED（待接受邀请）、JOINED（已加入）。</p>
     * 
     * <strong>example:</strong>
     * <p>JOINED</p>
     */
    @NameInMap("callerStatus")
    public String callerStatus;

    /**
     * <p>Clean Room 唯一标识，由服务端生成，格式为 cr- 加 UUID。</p>
     * 
     * <strong>example:</strong>
     * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("cleanRoomId")
    public String cleanRoomId;

    /**
     * <p>Clean Room 名称，在创建者账号内唯一，创建后不可修改。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_analytics_room</p>
     */
    @NameInMap("cleanRoomName")
    public String cleanRoomName;

    /**
     * <p>Clean Room 内全部参与方信息（含创建者与被邀请方），仅 GetCleanRoom 和 UpdateCleanRoom 返回。</p>
     */
    @NameInMap("collaborators")
    public java.util.List<CleanRoomCollaborator> collaborators;

    /**
     * <p>Clean Room 备注信息，最长 256 个字符。</p>
     * 
     * <strong>example:</strong>
     * <p>多方联合营销分析空间</p>
     */
    @NameInMap("comment")
    public String comment;

    /**
     * <p>Clean Room 创建时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>创建该 Clean Room 的调用方主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("createdBy")
    public String createdBy;

    /**
     * <p>由空间创建者配置的分析结果输出目标列表，仅向已加入（JOINED）参与方在 GetCleanRoom 和 UpdateCleanRoom 中返回。</p>
     */
    @NameInMap("outputDestinations")
    public java.util.List<CleanRoomOutputDestination> outputDestinations;

    /**
     * <p>创建该 Clean Room 的阿里云主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("owner")
    public String owner;

    /**
     * <p>创建该 Clean Room 的阿里云主账号 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("ownerTenantId")
    public Long ownerTenantId;

    /**
     * <p>Clean Room 当前状态，取值：ACTIVE（正常运行）。</p>
     * 
     * <strong>example:</strong>
     * <p>ACTIVE</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>Clean Room 最近一次更新时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735693200000</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    /**
     * <p>最近一次更新该 Clean Room 的调用方主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("updatedBy")
    public String updatedBy;

    public static CleanRoom build(java.util.Map<String, ?> map) throws Exception {
        CleanRoom self = new CleanRoom();
        return TeaModel.build(map, self);
    }

    public CleanRoom setAllowedRuntimes(java.util.List<String> allowedRuntimes) {
        this.allowedRuntimes = allowedRuntimes;
        return this;
    }
    public java.util.List<String> getAllowedRuntimes() {
        return this.allowedRuntimes;
    }

    public CleanRoom setCallerAlias(String callerAlias) {
        this.callerAlias = callerAlias;
        return this;
    }
    public String getCallerAlias() {
        return this.callerAlias;
    }

    public CleanRoom setCallerCanExecute(Boolean callerCanExecute) {
        this.callerCanExecute = callerCanExecute;
        return this;
    }
    public Boolean getCallerCanExecute() {
        return this.callerCanExecute;
    }

    public CleanRoom setCallerCanManage(Boolean callerCanManage) {
        this.callerCanManage = callerCanManage;
        return this;
    }
    public Boolean getCallerCanManage() {
        return this.callerCanManage;
    }

    public CleanRoom setCallerStatus(String callerStatus) {
        this.callerStatus = callerStatus;
        return this;
    }
    public String getCallerStatus() {
        return this.callerStatus;
    }

    public CleanRoom setCleanRoomId(String cleanRoomId) {
        this.cleanRoomId = cleanRoomId;
        return this;
    }
    public String getCleanRoomId() {
        return this.cleanRoomId;
    }

    public CleanRoom setCleanRoomName(String cleanRoomName) {
        this.cleanRoomName = cleanRoomName;
        return this;
    }
    public String getCleanRoomName() {
        return this.cleanRoomName;
    }

    public CleanRoom setCollaborators(java.util.List<CleanRoomCollaborator> collaborators) {
        this.collaborators = collaborators;
        return this;
    }
    public java.util.List<CleanRoomCollaborator> getCollaborators() {
        return this.collaborators;
    }

    public CleanRoom setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public CleanRoom setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CleanRoom setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    public String getCreatedBy() {
        return this.createdBy;
    }

    public CleanRoom setOutputDestinations(java.util.List<CleanRoomOutputDestination> outputDestinations) {
        this.outputDestinations = outputDestinations;
        return this;
    }
    public java.util.List<CleanRoomOutputDestination> getOutputDestinations() {
        return this.outputDestinations;
    }

    public CleanRoom setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public CleanRoom setOwnerTenantId(Long ownerTenantId) {
        this.ownerTenantId = ownerTenantId;
        return this;
    }
    public Long getOwnerTenantId() {
        return this.ownerTenantId;
    }

    public CleanRoom setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CleanRoom setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public CleanRoom setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }
    public String getUpdatedBy() {
        return this.updatedBy;
    }

}
