// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateCrossCloudImportPipelineRunAdvanceRequest extends TeaModel {
    /**
     * <p>The release notes.</p>
     * 
     * <strong>example:</strong>
     * <p>Publish premium statistics</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the release package.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SIT to UAT</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The HTTP or HTTPS OSS download URL of the release package that can be read by the destination workspace. The URL can contain up to 4,096 characters, including signature parameters. You can also pass a local release package file stream by using the file upload method of the SDK.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/package.zip">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/package.zip</a></p>
     */
    @NameInMap("PackageSource")
    public java.io.InputStream packageSourceObject;

    /**
     * <p>The ID of the destination workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateCrossCloudImportPipelineRunAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCrossCloudImportPipelineRunAdvanceRequest self = new CreateCrossCloudImportPipelineRunAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public CreateCrossCloudImportPipelineRunAdvanceRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateCrossCloudImportPipelineRunAdvanceRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateCrossCloudImportPipelineRunAdvanceRequest setPackageSourceObject(java.io.InputStream packageSourceObject) {
        this.packageSourceObject = packageSourceObject;
        return this;
    }
    public java.io.InputStream getPackageSourceObject() {
        return this.packageSourceObject;
    }

    public CreateCrossCloudImportPipelineRunAdvanceRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
