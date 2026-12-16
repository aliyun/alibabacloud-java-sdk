// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateBusinessRequest extends TeaModel {
    /**
     * <p>The ID of the business flow.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/173945.html">ListBusiness</a> operation to obtain the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>300001</p>
     */
    @NameInMap("BusinessId")
    public Long businessId;

    /**
     * <p>The name of the business flow.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/173945.html">ListBusiness</a> operation to obtain the name.</p>
     * 
     * <strong>example:</strong>
     * <p>firstBusiness</p>
     */
    @NameInMap("BusinessName")
    public String businessName;

    /**
     * <p>The description of the business flow.</p>
     * 
     * <strong>example:</strong>
     * <p>modified from first business</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The owner of the business flow.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/173945.html">ListBusiness</a> operation to obtain the owner.</p>
     * 
     * <strong>example:</strong>
     * <p>34842****</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The ID of the DataWorks workspace. You can <a href="https://dataworks.console.aliyun.com/workspace/list">log on to the DataWorks console</a> and go to the workspace configuration page to obtain the workspace ID. You must specify either this parameter or the <code>ProjectIdentifier</code> parameter to determine the DataWorks workspace for this API call.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The name of the DataWorks workspace. You can log on to the <a href="https://dataworks.console.aliyun.com/workspace/list">DataWorks console</a> and go to the workspace configuration page to obtain the workspace name. You must specify either this parameter or the <code>ProjectId</code> parameter to determine the DataWorks workspace for this API call.</p>
     * 
     * <strong>example:</strong>
     * <p>project_dw</p>
     */
    @NameInMap("ProjectIdentifier")
    public String projectIdentifier;

    public static UpdateBusinessRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateBusinessRequest self = new UpdateBusinessRequest();
        return TeaModel.build(map, self);
    }

    public UpdateBusinessRequest setBusinessId(Long businessId) {
        this.businessId = businessId;
        return this;
    }
    public Long getBusinessId() {
        return this.businessId;
    }

    public UpdateBusinessRequest setBusinessName(String businessName) {
        this.businessName = businessName;
        return this;
    }
    public String getBusinessName() {
        return this.businessName;
    }

    public UpdateBusinessRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateBusinessRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public UpdateBusinessRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public UpdateBusinessRequest setProjectIdentifier(String projectIdentifier) {
        this.projectIdentifier = projectIdentifier;
        return this;
    }
    public String getProjectIdentifier() {
        return this.projectIdentifier;
    }

}
