// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class DownloadControlPolicy extends TeaModel {
    @NameInMap("Description")
    public String description;

    @NameInMap("DevTags")
    public java.util.List<String> devTags;

    @NameInMap("DeviceGroupIds")
    public java.util.List<String> deviceGroupIds;

    @NameInMap("DownloadAction")
    public String downloadAction;

    @NameInMap("MatchExpression")
    public DownloadControlMatchExpression matchExpression;

    @NameInMap("MatchMode")
    public String matchMode;

    @NameInMap("PolicyId")
    public String policyId;

    @NameInMap("PolicyName")
    public String policyName;

    @NameInMap("PopHintConfig")
    public DownloadControlHintConfig popHintConfig;

    @NameInMap("Priority")
    public Integer priority;

    @NameInMap("Status")
    public String status;

    @NameInMap("TargetIds")
    public java.util.List<String> targetIds;

    @NameInMap("TargetType")
    public String targetType;

    @NameInMap("UserGroupIds")
    public java.util.List<String> userGroupIds;

    public static DownloadControlPolicy build(java.util.Map<String, ?> map) throws Exception {
        DownloadControlPolicy self = new DownloadControlPolicy();
        return TeaModel.build(map, self);
    }

    public DownloadControlPolicy setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DownloadControlPolicy setDevTags(java.util.List<String> devTags) {
        this.devTags = devTags;
        return this;
    }
    public java.util.List<String> getDevTags() {
        return this.devTags;
    }

    public DownloadControlPolicy setDeviceGroupIds(java.util.List<String> deviceGroupIds) {
        this.deviceGroupIds = deviceGroupIds;
        return this;
    }
    public java.util.List<String> getDeviceGroupIds() {
        return this.deviceGroupIds;
    }

    public DownloadControlPolicy setDownloadAction(String downloadAction) {
        this.downloadAction = downloadAction;
        return this;
    }
    public String getDownloadAction() {
        return this.downloadAction;
    }

    public DownloadControlPolicy setMatchExpression(DownloadControlMatchExpression matchExpression) {
        this.matchExpression = matchExpression;
        return this;
    }
    public DownloadControlMatchExpression getMatchExpression() {
        return this.matchExpression;
    }

    public DownloadControlPolicy setMatchMode(String matchMode) {
        this.matchMode = matchMode;
        return this;
    }
    public String getMatchMode() {
        return this.matchMode;
    }

    public DownloadControlPolicy setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public DownloadControlPolicy setPolicyName(String policyName) {
        this.policyName = policyName;
        return this;
    }
    public String getPolicyName() {
        return this.policyName;
    }

    public DownloadControlPolicy setPopHintConfig(DownloadControlHintConfig popHintConfig) {
        this.popHintConfig = popHintConfig;
        return this;
    }
    public DownloadControlHintConfig getPopHintConfig() {
        return this.popHintConfig;
    }

    public DownloadControlPolicy setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }
    public Integer getPriority() {
        return this.priority;
    }

    public DownloadControlPolicy setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DownloadControlPolicy setTargetIds(java.util.List<String> targetIds) {
        this.targetIds = targetIds;
        return this;
    }
    public java.util.List<String> getTargetIds() {
        return this.targetIds;
    }

    public DownloadControlPolicy setTargetType(String targetType) {
        this.targetType = targetType;
        return this;
    }
    public String getTargetType() {
        return this.targetType;
    }

    public DownloadControlPolicy setUserGroupIds(java.util.List<String> userGroupIds) {
        this.userGroupIds = userGroupIds;
        return this;
    }
    public java.util.List<String> getUserGroupIds() {
        return this.userGroupIds;
    }

}
