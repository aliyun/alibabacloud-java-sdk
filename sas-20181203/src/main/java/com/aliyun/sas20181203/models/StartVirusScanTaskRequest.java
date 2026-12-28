// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class StartVirusScanTaskRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The assets on which to execute the virus scan. You can select servers or server groups to scan for viruses. This parameter is represented as a character string format converted from a JSON array and contains the following fields:</p>
     * <ul>
     * <li><strong>type</strong>: The Asset Type on which to execute the virus scan. Valid values:<ul>
     * <li><strong>groupId</strong>: server group.</li>
     * <li><strong>uuid</strong>: server.</li>
     * </ul>
     * </li>
     * <li><strong>name</strong>: The name of the server or server group.</li>
     * <li><strong>target</strong>: The asset on which to execute the virus scan. Valid values:<ul>
     * <li>If <strong>type</strong> is set to <strong>groupId</strong>, set this field to the ID of the server group. You can invoke the <a href="~~DescribeAllGroups~~">DescribeAllGroups</a> operation to obtain the server group ID.</li>
     * <li>If <strong>type</strong> is set to <strong>uuid</strong>, set this field to the UUID of the server. You can invoke the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain the server UUID.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;type&quot;:&quot;uuid&quot;,&quot;name&quot;:&quot;Host001&quot;,&quot;target&quot;:&quot;503201a7-14c6-4280-801b-1169ed42****&quot;}]</p>
     */
    @NameInMap("TargetInfo")
    public String targetInfo;

    public static StartVirusScanTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        StartVirusScanTaskRequest self = new StartVirusScanTaskRequest();
        return TeaModel.build(map, self);
    }

    public StartVirusScanTaskRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public StartVirusScanTaskRequest setTargetInfo(String targetInfo) {
        this.targetInfo = targetInfo;
        return this;
    }
    public String getTargetInfo() {
        return this.targetInfo;
    }

}
