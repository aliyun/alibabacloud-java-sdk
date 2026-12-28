// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteVulAutoRepairConfigRequest extends TeaModel {
    /**
     * <p>The vulnerability alias.</p>
     * 
     * <strong>example:</strong>
     * <p>RHSA-2017:0184-Important: mysql security update</p>
     */
    @NameInMap("AliasName")
    public String aliasName;

    /**
     * <p>The list of configuration IDs to delete.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListVulAutoRepairConfig~~">ListVulAutoRepairConfig</a> operation to retrieve configuration IDs.</p>
     * </blockquote>
     */
    @NameInMap("ConfigIdList")
    public java.util.List<Long> configIdList;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud accounts).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The vulnerability type. Valid values: </p>
     * <ul>
     * <li>cve: Linux software vulnerability. </li>
     * <li>sys: Windows system vulnerability.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cve</p>
     */
    @NameInMap("Type")
    public String type;

    public static DeleteVulAutoRepairConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteVulAutoRepairConfigRequest self = new DeleteVulAutoRepairConfigRequest();
        return TeaModel.build(map, self);
    }

    public DeleteVulAutoRepairConfigRequest setAliasName(String aliasName) {
        this.aliasName = aliasName;
        return this;
    }
    public String getAliasName() {
        return this.aliasName;
    }

    public DeleteVulAutoRepairConfigRequest setConfigIdList(java.util.List<Long> configIdList) {
        this.configIdList = configIdList;
        return this;
    }
    public java.util.List<Long> getConfigIdList() {
        return this.configIdList;
    }

    public DeleteVulAutoRepairConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DeleteVulAutoRepairConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
