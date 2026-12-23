// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateOrUpdateAssetGroupRequest extends TeaModel {
    /**
     * <p>The ID of the server group for which you want to modify the server list.</p>
     * <blockquote>
     * <p>When you modify the relationship between an asset and an asset group, you must specify the ID of the asset group to be modified. You can call the <a href="~~DescribeAllGroups~~">DescribeAllGroups</a> operation to retrieve the ID. If you do not specify this parameter, this operation creates a new asset group.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>55426</p>
     */
    @NameInMap("GroupId")
    public Long groupId;

    /**
     * <p>The name of the server group for which you want to create or modify the server list.</p>
     * <blockquote>
     * <p>When you modify the relationship between a server and a server group, you must specify the name of the server group to be modified. You can invoke the <a href="~~DescribeAllGroups~~">DescribeAllGroups</a> operation to retrieve the name. If the GroupId request parameter is not specified, this operation creates a new asset group, and you must specify this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("GroupName")
    public String groupName;

    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The UUIDs of the servers in the server group to be created or modified. Separate multiple UUIDs with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to retrieve the UUIDs of the servers.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>aq12-<em><strong>,s23</strong></em></p>
     */
    @NameInMap("Uuids")
    public String uuids;

    public static CreateOrUpdateAssetGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateOrUpdateAssetGroupRequest self = new CreateOrUpdateAssetGroupRequest();
        return TeaModel.build(map, self);
    }

    public CreateOrUpdateAssetGroupRequest setGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }
    public Long getGroupId() {
        return this.groupId;
    }

    public CreateOrUpdateAssetGroupRequest setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public CreateOrUpdateAssetGroupRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateOrUpdateAssetGroupRequest setUuids(String uuids) {
        this.uuids = uuids;
        return this;
    }
    public String getUuids() {
        return this.uuids;
    }

}
