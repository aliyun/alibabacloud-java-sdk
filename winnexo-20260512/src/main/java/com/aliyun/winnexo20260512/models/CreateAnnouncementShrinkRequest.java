// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateAnnouncementShrinkRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If specified, the operation is performed as the user identified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The returned content.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>The system will be maintained tonight</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The display page. Valid values: ALL, FRONTEND, and BACKEND.</p>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("displayPage")
    public String displayPage;

    /**
     * <p>The display type and group label.</p>
     * 
     * <strong>example:</strong>
     * <p>LIST</p>
     */
    @NameInMap("displayType")
    public String displayType;

    /**
     * <p>The custom effective end time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-21T14:00:00+08:00</p>
     */
    @NameInMap("effectiveEnd")
    public String effectiveEnd;

    /**
     * <p>The effective start time in ISO 8601 format with a time zone. If not specified, the announcement takes effect immediately.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-20T14:00:00+08:00</p>
     */
    @NameInMap("effectiveStart")
    public String effectiveStart;

    /**
     * <p>The identifier of the proxy user, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The identifier of the proxy user, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The priority. Valid values:</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GENERAL</p>
     */
    @NameInMap("priority")
    public String priority;

    /**
     * <p>Specifies whether to publish the announcement immediately after creation.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("publishNow")
    public Boolean publishNow;

    /**
     * <p>The list of system role codes. This parameter is used when targetRoleMode is set to SPECIFIED.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;SYSTEM_ADMIN&quot;]</p>
     */
    @NameInMap("targetRoleCodes")
    public String targetRoleCodesShrink;

    /**
     * <p>The target role scope. Valid values: ALL and SPECIFIED.</p>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("targetRoleMode")
    public String targetRoleMode;

    /**
     * <p>The list of target tenant IDs. This parameter is used when targetTenantMode is set to SPECIFIED.</p>
     * 
     * <strong>example:</strong>
     * <p>[10000]</p>
     */
    @NameInMap("targetTenantIds")
    public String targetTenantIdsShrink;

    /**
     * <p>The target tenant scope. Valid values: ALL and SPECIFIED.</p>
     * 
     * <strong>example:</strong>
     * <p>ALL</p>
     */
    @NameInMap("targetTenantMode")
    public String targetTenantMode;

    /**
     * <p>The ID of the tenant where the announcement takes effect.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The title of the reserved meeting.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>System maintenance notice</p>
     */
    @NameInMap("title")
    public String title;

    public static CreateAnnouncementShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAnnouncementShrinkRequest self = new CreateAnnouncementShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateAnnouncementShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public CreateAnnouncementShrinkRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public CreateAnnouncementShrinkRequest setDisplayPage(String displayPage) {
        this.displayPage = displayPage;
        return this;
    }
    public String getDisplayPage() {
        return this.displayPage;
    }

    public CreateAnnouncementShrinkRequest setDisplayType(String displayType) {
        this.displayType = displayType;
        return this;
    }
    public String getDisplayType() {
        return this.displayType;
    }

    public CreateAnnouncementShrinkRequest setEffectiveEnd(String effectiveEnd) {
        this.effectiveEnd = effectiveEnd;
        return this;
    }
    public String getEffectiveEnd() {
        return this.effectiveEnd;
    }

    public CreateAnnouncementShrinkRequest setEffectiveStart(String effectiveStart) {
        this.effectiveStart = effectiveStart;
        return this;
    }
    public String getEffectiveStart() {
        return this.effectiveStart;
    }

    public CreateAnnouncementShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public CreateAnnouncementShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public CreateAnnouncementShrinkRequest setPriority(String priority) {
        this.priority = priority;
        return this;
    }
    public String getPriority() {
        return this.priority;
    }

    public CreateAnnouncementShrinkRequest setPublishNow(Boolean publishNow) {
        this.publishNow = publishNow;
        return this;
    }
    public Boolean getPublishNow() {
        return this.publishNow;
    }

    public CreateAnnouncementShrinkRequest setTargetRoleCodesShrink(String targetRoleCodesShrink) {
        this.targetRoleCodesShrink = targetRoleCodesShrink;
        return this;
    }
    public String getTargetRoleCodesShrink() {
        return this.targetRoleCodesShrink;
    }

    public CreateAnnouncementShrinkRequest setTargetRoleMode(String targetRoleMode) {
        this.targetRoleMode = targetRoleMode;
        return this;
    }
    public String getTargetRoleMode() {
        return this.targetRoleMode;
    }

    public CreateAnnouncementShrinkRequest setTargetTenantIdsShrink(String targetTenantIdsShrink) {
        this.targetTenantIdsShrink = targetTenantIdsShrink;
        return this;
    }
    public String getTargetTenantIdsShrink() {
        return this.targetTenantIdsShrink;
    }

    public CreateAnnouncementShrinkRequest setTargetTenantMode(String targetTenantMode) {
        this.targetTenantMode = targetTenantMode;
        return this;
    }
    public String getTargetTenantMode() {
        return this.targetTenantMode;
    }

    public CreateAnnouncementShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public CreateAnnouncementShrinkRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
