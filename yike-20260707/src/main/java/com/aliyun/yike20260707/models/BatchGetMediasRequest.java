// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class BatchGetMediasRequest extends TeaModel {
    /**
     * <p>The validity period of the authenticated file access URL. Unit: seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>3600</p>
     */
    @NameInMap("AuthTimeout")
    public Long authTimeout;

    /**
     * <p>The business configurations in JSON string format.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;test&quot;:&quot;codex&quot;}</p>
     */
    @NameInMap("BizConfig")
    public String bizConfig;

    /**
     * <p>Specifies whether to query public media assets.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsPublicAsset")
    public Boolean isPublicAsset;

    /**
     * <p>The IDs of all media assets to be queried, separated by commas.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong><strong>b48fb04483915d4f2cd8</strong></strong></strong>,<strong><strong><strong>c48fb37407365d4f2cd8</strong></strong></strong></p>
     */
    @NameInMap("MediaIds")
    public String mediaIds;

    /**
     * <p>The project ID, used to filter media assets under a specified project. If both ProjectId and ProductionId in BizConfig are specified, ProjectId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>pd_123456</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The custom unique identifiers defined by the customer.</p>
     * 
     * <strong>example:</strong>
     * <p>md435<strong><strong>36754,md435</strong></strong>34138</p>
     */
    @NameInMap("ReferenceIds")
    public String referenceIds;

    /**
     * <p>Specifies whether to return dynamic metadata.</p>
     */
    @NameInMap("ReturnDynamicMeta")
    public Boolean returnDynamicMeta;

    public static BatchGetMediasRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchGetMediasRequest self = new BatchGetMediasRequest();
        return TeaModel.build(map, self);
    }

    public BatchGetMediasRequest setAuthTimeout(Long authTimeout) {
        this.authTimeout = authTimeout;
        return this;
    }
    public Long getAuthTimeout() {
        return this.authTimeout;
    }

    public BatchGetMediasRequest setBizConfig(String bizConfig) {
        this.bizConfig = bizConfig;
        return this;
    }
    public String getBizConfig() {
        return this.bizConfig;
    }

    public BatchGetMediasRequest setIsPublicAsset(Boolean isPublicAsset) {
        this.isPublicAsset = isPublicAsset;
        return this;
    }
    public Boolean getIsPublicAsset() {
        return this.isPublicAsset;
    }

    public BatchGetMediasRequest setMediaIds(String mediaIds) {
        this.mediaIds = mediaIds;
        return this;
    }
    public String getMediaIds() {
        return this.mediaIds;
    }

    public BatchGetMediasRequest setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public BatchGetMediasRequest setReferenceIds(String referenceIds) {
        this.referenceIds = referenceIds;
        return this;
    }
    public String getReferenceIds() {
        return this.referenceIds;
    }

    public BatchGetMediasRequest setReturnDynamicMeta(Boolean returnDynamicMeta) {
        this.returnDynamicMeta = returnDynamicMeta;
        return this;
    }
    public Boolean getReturnDynamicMeta() {
        return this.returnDynamicMeta;
    }

}
