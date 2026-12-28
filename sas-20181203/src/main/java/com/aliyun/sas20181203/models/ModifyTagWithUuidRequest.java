// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyTagWithUuidRequest extends TeaModel {
    /**
     * <p>The type of the asset to be modified. Valid values:</p>
     * <ul>
     * <li><strong>ecs</strong>: servers, including Alibaba Cloud and non-Alibaba Cloud servers.</li>
     * <li><strong>cloud_product</strong>: cloud services.</li>
     * </ul>
     * <blockquote>
     * <p>If you do not specify this parameter, the default asset type is <strong>ecs</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("MachineTypes")
    public String machineTypes;

    /**
     * <p>The ID of the member account (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The ID of the tag to be modified.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeGroupedTags~~">DescribeGroupedTags</a> operation to query the ID of the asset tag.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3897941</p>
     */
    @NameInMap("TagId")
    public String tagId;

    /**
     * <p>The list of names of the tags to be modified. Separate multiple tag names with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeGroupedTags~~">DescribeGroupedTags</a> operation to query the list of names of the asset tags.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ac,ad</p>
     */
    @NameInMap("TagList")
    public String tagList;

    /**
     * <p>The configuration information of the servers for host asset tag management. This parameter is in JSON format and includes the following fields:</p>
     * <ul>
     * <li><strong>Target</strong>: the UUID of the server to be added or removed.</li>
     * <li><strong>targetType</strong>: the add mode for effective assets. Valid values:<ul>
     * <li><strong>uuid</strong>: Add by single server.</li>
     * <li><strong>groupId</strong>: Add by server group.</li>
     * </ul>
     * </li>
     * <li><strong>flag</strong>: the specific operation on the asset. Valid values:<ul>
     * <li><strong>del</strong>: Remove the server from the rule.</li>
     * <li><strong>add</strong>: Add the server to the rule.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;target&quot;:&quot;inet-7c676676-06fa-432e-90fb-b802e5d6****&quot;,&quot;targetType&quot;:&quot;uuid&quot;,&quot;flag&quot;:&quot;add&quot;}]</p>
     */
    @NameInMap("Target")
    public String target;

    /**
     * <p>The list of UUIDs of the asset instances under the tag to be modified. Separate multiple UUIDs with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to query the list of UUIDs of the asset instances under the asset tag. If this parameter is left empty, all asset instances under the tag specified by the <strong>TagList</strong> parameter are cleared.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>e2737dc3-78f4-4653-a986-dc5fad4b****,c189f0e3-df22-42d5-a73d-02c05667****</p>
     */
    @NameInMap("UuidList")
    public String uuidList;

    public static ModifyTagWithUuidRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyTagWithUuidRequest self = new ModifyTagWithUuidRequest();
        return TeaModel.build(map, self);
    }

    public ModifyTagWithUuidRequest setMachineTypes(String machineTypes) {
        this.machineTypes = machineTypes;
        return this;
    }
    public String getMachineTypes() {
        return this.machineTypes;
    }

    public ModifyTagWithUuidRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyTagWithUuidRequest setTagId(String tagId) {
        this.tagId = tagId;
        return this;
    }
    public String getTagId() {
        return this.tagId;
    }

    public ModifyTagWithUuidRequest setTagList(String tagList) {
        this.tagList = tagList;
        return this;
    }
    public String getTagList() {
        return this.tagList;
    }

    public ModifyTagWithUuidRequest setTarget(String target) {
        this.target = target;
        return this;
    }
    public String getTarget() {
        return this.target;
    }

    public ModifyTagWithUuidRequest setUuidList(String uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public String getUuidList() {
        return this.uuidList;
    }

}
