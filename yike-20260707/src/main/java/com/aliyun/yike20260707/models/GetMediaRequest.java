// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetMediaRequest extends TeaModel {
    /**
     * <p>Specifies the validity period, in seconds, of the file URL that requires authentication for access.</p>
     * 
     * <strong>example:</strong>
     * <p>3600</p>
     */
    @NameInMap("AuthTimeout")
    public Long authTimeout;

    /**
     * <p>The business configuration, which is a JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;UrlType&quot;:&quot;raw&quot;}</p>
     */
    @NameInMap("BizConfig")
    public String bizConfig;

    /**
     * <p>This parameter is currently unavailable.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-shanghai.aliyuncs.com/example.mp4">https://example-bucket.oss-cn-shanghai.aliyuncs.com/example.mp4</a></p>
     */
    @NameInMap("InputURL")
    public String inputURL;

    /**
     * <p>Specifies whether to query public media assets.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsPublicAsset")
    public Boolean isPublicAsset;

    /**
     * <p>The media asset ID. If specified, the system queries based on this ID and verifies whether it is a valid MediaId.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong>20b48fb04483915d4f2cd8ac</strong></strong></p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>The project ID, used to filter media assets under a specified project. If both this parameter and ProductionId in BizConfig are specified, ProjectId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>pd_123456</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The custom unique identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>md435****36754</p>
     */
    @NameInMap("ReferenceId")
    public String referenceId;

    public static GetMediaRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMediaRequest self = new GetMediaRequest();
        return TeaModel.build(map, self);
    }

    public GetMediaRequest setAuthTimeout(Long authTimeout) {
        this.authTimeout = authTimeout;
        return this;
    }
    public Long getAuthTimeout() {
        return this.authTimeout;
    }

    public GetMediaRequest setBizConfig(String bizConfig) {
        this.bizConfig = bizConfig;
        return this;
    }
    public String getBizConfig() {
        return this.bizConfig;
    }

    public GetMediaRequest setInputURL(String inputURL) {
        this.inputURL = inputURL;
        return this;
    }
    public String getInputURL() {
        return this.inputURL;
    }

    public GetMediaRequest setIsPublicAsset(Boolean isPublicAsset) {
        this.isPublicAsset = isPublicAsset;
        return this;
    }
    public Boolean getIsPublicAsset() {
        return this.isPublicAsset;
    }

    public GetMediaRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public GetMediaRequest setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public GetMediaRequest setReferenceId(String referenceId) {
        this.referenceId = referenceId;
        return this;
    }
    public String getReferenceId() {
        return this.referenceId;
    }

}
