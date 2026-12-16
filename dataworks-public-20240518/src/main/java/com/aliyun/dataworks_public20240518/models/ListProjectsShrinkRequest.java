// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListProjectsShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the Alibaba Cloud resource group to which the workspace belongs. You can log on to the <a href="https://resourcemanager.console.aliyun.com/resource-groups">Resource Management console</a> and go to the Resource Groups page to obtain the ID. You can use this parameter to query the details of workspaces that belong to the specified resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmzbn****</p>
     */
    @NameInMap("AliyunResourceGroupId")
    public String aliyunResourceGroupId;

    /**
     * <p>The list of tags. You can use this parameter to query the details of workspaces that have any of the specified tag key-value pairs.</p>
     */
    @NameInMap("AliyunResourceTags")
    public String aliyunResourceTagsShrink;

    /**
     * <p>Specifies whether to query only standard mode workspaces. If you set this parameter to <code>true</code>, only workspaces with an independent development environment enabled are returned. If you set this parameter to <code>false</code> or leave it empty, workspaces in both modes are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DevEnvironmentEnabled")
    public Boolean devEnvironmentEnabled;

    /**
     * <p>Specifies whether the development role is disabled. Valid values:</p>
     * <ul>
     * <li>false: The development role is enabled. This is the default value.</li>
     * <li>true: The development role is disabled.</li>
     * </ul>
     * <p>You can use this parameter to query the details of workspaces based on whether the development role is enabled or disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DevRoleDisabled")
    public Boolean devRoleDisabled;

    /**
     * <p>The IDs of the DataWorks workspaces. You can use this parameter to query the details of specific workspaces by their IDs.</p>
     */
    @NameInMap("Ids")
    public String idsShrink;

    /**
     * <p>The names of the DataWorks workspaces. You can use this parameter to query the details of specific workspaces by their names.</p>
     */
    @NameInMap("Names")
    public String namesShrink;

    /**
     * <p>The page number of the requested data.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Default value: 10. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies whether to query only workspaces with PAI node scheduling enabled. If you set this parameter to <code>true</code>, only workspaces with this feature enabled are returned. If you set this parameter to <code>false</code> or leave it empty, a conditional query is performed based on other conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("PaiTaskEnabled")
    public Boolean paiTaskEnabled;

    /**
     * <p>The workspace status. Valid values:</p>
     * <ul>
     * <li>Available: The workspace runs normally.</li>
     * <li>Initializing: The workspace is being initialized.</li>
     * <li>InitFailed: The workspace fails to be initialized.</li>
     * <li>Forbidden: The workspace is manually disabled.</li>
     * <li>Deleting: The workspace is being deleted.</li>
     * <li>DeleteFailed: The workspace fails to be deleted.</li>
     * <li>Frozen: The workspace is frozen due to an overdue payment.</li>
     * <li>Updating: The workspace is being updated.</li>
     * <li>UpdateFailed: The workspace fails to be updated.</li>
     * </ul>
     * <p>You can use this parameter to query the details of workspaces that are in the specified status.</p>
     * 
     * <strong>example:</strong>
     * <p>Available</p>
     */
    @NameInMap("Status")
    public String status;

    public static ListProjectsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListProjectsShrinkRequest self = new ListProjectsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListProjectsShrinkRequest setAliyunResourceGroupId(String aliyunResourceGroupId) {
        this.aliyunResourceGroupId = aliyunResourceGroupId;
        return this;
    }
    public String getAliyunResourceGroupId() {
        return this.aliyunResourceGroupId;
    }

    public ListProjectsShrinkRequest setAliyunResourceTagsShrink(String aliyunResourceTagsShrink) {
        this.aliyunResourceTagsShrink = aliyunResourceTagsShrink;
        return this;
    }
    public String getAliyunResourceTagsShrink() {
        return this.aliyunResourceTagsShrink;
    }

    public ListProjectsShrinkRequest setDevEnvironmentEnabled(Boolean devEnvironmentEnabled) {
        this.devEnvironmentEnabled = devEnvironmentEnabled;
        return this;
    }
    public Boolean getDevEnvironmentEnabled() {
        return this.devEnvironmentEnabled;
    }

    public ListProjectsShrinkRequest setDevRoleDisabled(Boolean devRoleDisabled) {
        this.devRoleDisabled = devRoleDisabled;
        return this;
    }
    public Boolean getDevRoleDisabled() {
        return this.devRoleDisabled;
    }

    public ListProjectsShrinkRequest setIdsShrink(String idsShrink) {
        this.idsShrink = idsShrink;
        return this;
    }
    public String getIdsShrink() {
        return this.idsShrink;
    }

    public ListProjectsShrinkRequest setNamesShrink(String namesShrink) {
        this.namesShrink = namesShrink;
        return this;
    }
    public String getNamesShrink() {
        return this.namesShrink;
    }

    public ListProjectsShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListProjectsShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListProjectsShrinkRequest setPaiTaskEnabled(Boolean paiTaskEnabled) {
        this.paiTaskEnabled = paiTaskEnabled;
        return this;
    }
    public Boolean getPaiTaskEnabled() {
        return this.paiTaskEnabled;
    }

    public ListProjectsShrinkRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
